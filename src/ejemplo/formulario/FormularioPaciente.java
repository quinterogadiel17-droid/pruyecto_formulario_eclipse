package ejemplo.formulario;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class FormularioPaciente extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField textNombre;
    private JTextField textEdad;
    private JTextField textEPS;
    private JCheckBox chckbxTyC;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    FormularioPaciente frame = new FormularioPaciente();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public FormularioPaciente() {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setForeground(Color.BLACK);
        lblNombre.setFont(new Font("Tahoma", Font.ITALIC, 11));
        lblNombre.setBounds(10, 43, 60, 14);
        contentPane.add(lblNombre);

        JLabel lblEdad = new JLabel("Edad:");
        lblEdad.setFont(new Font("Tahoma", Font.ITALIC, 11));
        lblEdad.setBounds(10, 83, 60, 14);
        contentPane.add(lblEdad);

        JLabel lblEPS = new JLabel("EPS:");
        lblEPS.setFont(new Font("Tahoma", Font.ITALIC, 11));
        lblEPS.setBounds(10, 120, 60, 14);
        contentPane.add(lblEPS);

        textNombre = new JTextField();
        textNombre.setFont(new Font("Tahoma", Font.ITALIC, 11));
        textNombre.setBounds(66, 40, 147, 20);
        contentPane.add(textNombre);

        textEdad = new JTextField();
        textEdad.setBounds(66, 80, 147, 20);
        contentPane.add(textEdad);

        textEPS = new JTextField();
        textEPS.setBounds(66, 117, 147, 20);
        contentPane.add(textEPS);

        chckbxTyC = new JCheckBox("Términos y Condiciones");
        chckbxTyC.setFont(new Font("Tahoma", Font.ITALIC, 11));
        chckbxTyC.setBounds(7, 159, 180, 23);
        contentPane.add(chckbxTyC);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setFont(new Font("Tahoma", Font.ITALIC, 11));
        btnGuardar.setBounds(154, 197, 94, 30);
        contentPane.add(btnGuardar);

        btnGuardar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                String nombre = textNombre.getText();
                String edadTexto = textEdad.getText();
                String eps = textEPS.getText();

                // Validar campos vacíos
                if (nombre.isBlank() || edadTexto.isBlank() || eps.isBlank()) {
                    JOptionPane.showMessageDialog(null, "Hay campos vacíos");
                    return;
                }

                // Validar TyC
                if (!chckbxTyC.isSelected()) {
                    JOptionPane.showMessageDialog(null,
                            "Debe aceptar los términos y condiciones");
                    return;
                }

                try {

                    int edad = Integer.parseInt(edadTexto);

                    // Validar rango de edad
                    if (edad <= 0 || edad > 100) {

                        JOptionPane.showMessageDialog(null,
                                "Edad inválida (Debe ser entre 1 y 100)");

                    } else {

                        try {

                            Connection conexion = DriverManager.getConnection(
                                    "jdbc:mysql://localhost/hospital",
                                    "root",
                                    ""
                            );

                            String sql = "INSERT INTO pacientes(nombre, edad, eps) VALUES(?, ?, ?)";

                            PreparedStatement ps = conexion.prepareStatement(sql);

                            ps.setString(1, nombre);
                            ps.setInt(2, edad);
                            ps.setString(3, eps);

                            ps.executeUpdate();

                            JOptionPane.showMessageDialog(null,
                                    "Paciente: " + nombre +
                                    "\nEdad: " + edad +
                                    "\nEPS: " + eps +
                                    "\n\n¡Registro guardado correctamente!");

                            conexion.close();

                        }catch (Exception error) {
                            JOptionPane.showMessageDialog(null,
                                    "Error de conexión: " + error.getMessage());
                                error.printStackTrace();
                            }
                    }

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(null,
                            "Error: formato de edad inválido. Ingrese solo números.");
                }
            }
        });
    }
}