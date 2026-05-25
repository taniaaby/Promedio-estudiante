package guia4;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class FormularioPromedio extends JFrame {

    // Componentes de la interfaz gráfica
    private JTextField txtAlumno, txtParcial, txtGuia, txtControlLectura;
    private JComboBox<String> cbxGuia, cbxControlLectura;
    private JButton btnCalcular, btnContacto;

    public FormularioPromedio() {
        // 1. Configuración básica del contenedor principal
        setTitle("Cálculo de Promedios - UTEC");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); // Diseño libre (Absolute Layout)
        setLocationRelativeTo(null); // Centra la ventana en la pantalla

        // 2. Etiquetas y Campos de Texto del Formulario
        JLabel lblAlumno = new JLabel("NOMBRE ALUMNO:");
        lblAlumno.setBounds(30, 50, 150, 25);
        add(lblAlumno);

        txtAlumno = new JTextField();
        txtAlumno.setBounds(180, 50, 200, 25);
        add(txtAlumno);

        JLabel lblParcial = new JLabel("PARCIAL (60%):");
        lblParcial.setBounds(30, 100, 150, 25);
        add(lblParcial);

        txtParcial = new JTextField();
        txtParcial.setBounds(180, 100, 200, 25);
        add(txtParcial);

        JLabel lblGuia = new JLabel("GUÍA:");
        lblGuia.setBounds(30, 150, 150, 25);
        add(lblGuia);

        txtGuia = new JTextField();
        txtGuia.setBounds(180, 150, 200, 25);
        add(txtGuia);

        JLabel lblCL = new JLabel("CONTROL DE LECTURA:");
        lblCL.setBounds(30, 200, 150, 25);
        add(lblCL);

        txtControlLectura = new JTextField();
        txtControlLectura.setBounds(180, 200, 200, 25);
        txtControlLectura.setEnabled(false); // Inicia deshabilitado por defecto
        add(txtControlLectura);

        // 3. Panel de Porcentajes (ComboBoxes)
        JLabel lblPorcentajes = new JLabel("PORCENTAJES:");
        lblPorcentajes.setBounds(420, 50, 150, 25);
        add(lblPorcentajes);

        // ComboBox para el porcentaje de la Guía
        String[] opcionesGuia = {"40%", "20%"};
        cbxGuia = new JComboBox<>(opcionesGuia);
        cbxGuia.setBounds(420, 150, 150, 25);
        add(cbxGuia);

        // ComboBox para el porcentaje del Control de Lectura
        String[] opcionesCL = {"SIN PONDERACIÓN", "20%"};
        cbxControlLectura = new JComboBox<>(opcionesCL);
        cbxControlLectura.setBounds(420, 200, 150, 25);
        cbxControlLectura.setEnabled(false); // Inicia deshabilitado por defecto
        add(cbxControlLectura);

        // 4. Botones de Acción
        btnCalcular = new JButton("CALCULAR PROMEDIO");
        btnCalcular.setBounds(180, 280, 200, 35);
        add(btnCalcular);

        btnContacto = new JButton("CONTACTO");
        btnContacto.setBounds(420, 330, 150, 35);
        add(btnContacto);

        // ====================================================================
        // EVENTO: Control dinámico de la interfaz (Habilitar/Deshabilitar)
        // ====================================================================
        cbxGuia.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    String seleccion = cbxGuia.getSelectedItem().toString();
                    
                    if (seleccion.equals("40%")) {
                        // Deshabilita los campos de control de lectura y limpia su contenido
                        txtControlLectura.setText("");
                        txtControlLectura.setEnabled(false);
                        cbxControlLectura.setSelectedIndex(0); // Cambia a "SIN PONDERACIÓN"
                        cbxControlLectura.setEnabled(false);
                    } else if (seleccion.equals("20%")) {
                        // Habilita los campos para meter la nota de control de lectura
                        txtControlLectura.setEnabled(true);
                        cbxControlLectura.setSelectedIndex(1); // Cambia a "20%"
                        cbxControlLectura.setEnabled(true);
                    }
                }
            }
        });

        // ====================================================================
        // EVENTO: Botón Calcular Promedio
        // ====================================================================
        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularNotaFinal();
            }
        });

        // ====================================================================
        // EVENTO: Botón de Contacto
        // ====================================================================
        btnContacto.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // RECUERDA: Cambia estos textos con tus datos reales de la UTEC
                String infoContacto = "--- DATOS DEL DESARROLLADOR ---\n\n"
                                    + "Nombre Completo: Tania Abigail Orantes\n"
                                    + "Número de Carné: [2906712024]";
                
                JOptionPane.showMessageDialog(null, infoContacto, "Contacto", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    // ====================================================================
    // MÉTODO: Lógica matemática y validación de notas
    // ====================================================================
    private void calcularNotaFinal() {
        String nombre = txtAlumno.getText().trim();
        String strParcial = txtParcial.getText().trim();
        String strGuia = txtGuia.getText().trim();
        String seleccionGuia = cbxGuia.getSelectedItem().toString();

        // 1. Validar que los campos obligatorios básicos no estén vacíos
        if (nombre.isEmpty() || strParcial.isEmpty() || strGuia.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, completa los campos del alumno, parcial y guía.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Convertir las notas de texto a formato numérico
            double notaParcial = Double.parseDouble(strParcial);
            double notaGuia = Double.parseDouble(strGuia);
            double notaCL = 0.0;
            double promedioFinal = 0.0;

            // Validar que las notas ingresadas estén dentro del rango lógico (0 a 10)
            if (notaParcial < 0 || notaParcial > 10 || notaGuia < 0 || notaGuia > 10) {
                JOptionPane.showMessageDialog(this, "Las notas deben estar entre 0.0 y 10.0", "Error de Rango", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 2. Evaluar el caso según la selección de porcentajes
            if (seleccionGuia.equals("40%")) {
                // Fórmula estándar: Parcial 60% + Guía 40%
                promedioFinal = (notaParcial * 0.60) + (notaGuia * 0.40);
            } else {
                // Si la guía es 20%, el control de lectura es obligatorio
                String strCL = txtControlLectura.getText().trim();
                if (strCL.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Debes ingresar la nota del Control de Lectura.", "Campo Vacío", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                notaCL = Double.parseDouble(strCL);
                if (notaCL < 0 || notaCL > 10) {
                    JOptionPane.showMessageDialog(this, "La nota del Control de Lectura debe estar entre 0.0 y 10.0", "Error de Rango", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Fórmula extendida: Parcial 60% + Guía 20% + Control de Lectura 20%
                promedioFinal = (notaParcial * 0.60) + (notaGuia * 0.20) + (notaCL * 0.20);
            }

            // 3. Determinar el estado del alumno (Pasa con 6.0 o más)
            String estado = (promedioFinal >= 6.0) ? "APROBÓ" : "REPROBÓ";

            // 4. Mostrar el resultado final en pantalla
            String resultado = "Estudiante: " + nombre + "\n"
                             + "Promedio Final obtenido: " + String.format("%.2f", promedioFinal) + "\n"
                             + "Estado del alumno: ¡" + estado + "!";

            JOptionPane.showMessageDialog(this, resultado, "Resultado del Promedio", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Asegúrate de ingresar solo números válidos en los campos de notas.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // Ejecución segura de la interfaz gráfica en el hilo de Swing
        SwingUtilities.invokeLater(() -> {
            new FormularioPromedio().setVisible(true);
        });
    }
}
