package vista;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import dao.FuncionarioDAO;
import modelo.Funcionario;

public class VistaPrincipal extends JFrame {
    // Componentes de la interfaz
    private JTextField txtDocumento, txtNombres, txtApellidos, txtIdDepto, txtSalario;
    private JTextArea txtConsola;
    private JButton btnGuardar, btnListar, btnModificar, btnEliminar;
    private FuncionarioDAO dao; // Conexión con el patrón DAO

    public VistaPrincipal() {
        dao = new FuncionarioDAO();

        // Configuración de la ventana principal
        setTitle("Gestión de Funcionarios");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana en la pantalla
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR: FORMULARIO ---
        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Funcionario"));

        panelFormulario.add(new JLabel("  Documento:"));
        txtDocumento = new JTextField();
        panelFormulario.add(txtDocumento);

        panelFormulario.add(new JLabel("  Nombres:"));
        txtNombres = new JTextField();
        panelFormulario.add(txtNombres);

        panelFormulario.add(new JLabel("  Apellidos:"));
        txtApellidos = new JTextField();
        panelFormulario.add(txtApellidos);

        panelFormulario.add(new JLabel("  ID Departamento (1=Contratación, 2=Planeación, 3=Hacienda):"));
        txtIdDepto = new JTextField();
        panelFormulario.add(txtIdDepto);

        panelFormulario.add(new JLabel("  Salario:"));
        txtSalario = new JTextField();
        panelFormulario.add(txtSalario);

        // --- PANEL CENTRAL: BOTONES ---
        JPanel panelBotones = new JPanel();
        btnGuardar = new JButton("Guardar (Crear)");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnListar = new JButton("Listar Todos");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnListar);

        // --- PANEL INFERIOR: CONSOLA DE RESULTADOS ---
        txtConsola = new JTextArea();
        txtConsola.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtConsola);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Base de Datos"));
        scrollPane.setPreferredSize(new Dimension(580, 250));

        // Agregar los paneles a la ventana
        add(panelFormulario, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        // --- EVENTOS DE LOS BOTONES (Aquí se manejan las Excepciones) ---

        btnGuardar.addActionListener(e -> {
            try {
                Funcionario f = new Funcionario();
                f.setDocumento(txtDocumento.getText());
                f.setNombres(txtNombres.getText());
                f.setApellidos(txtApellidos.getText());
                f.setIdDepartamento(Integer.parseInt(txtIdDepto.getText())); // Posible NumberFormatException
                f.setSalario(Double.parseDouble(txtSalario.getText()));      // Posible NumberFormatException

                if (dao.registrar(f)) {
                    JOptionPane.showMessageDialog(this, "Funcionario guardado exitosamente.");
                    limpiarCampos();
                    btnListar.doClick(); // Simula un clic en Listar para actualizar la vista
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: El Departamento y el Salario deben ser números.", "Error de validación", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnListar.addActionListener(e -> {
            try {
                txtConsola.setText(""); // Limpiar la pantalla
                List<Funcionario> lista = dao.listar();
                for (Funcionario f : lista) {
                    txtConsola.append("Doc: " + f.getDocumento() + 
                                      " | " + f.getNombres() + " " + f.getApellidos() + 
                                      " | Depto N°: " + f.getIdDepartamento() + 
                                      " | Salario: $" + f.getSalario() + "\n");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al listar", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnModificar.addActionListener(e -> {
            try {
                Funcionario f = new Funcionario();
                f.setDocumento(txtDocumento.getText()); // Busca por documento
                f.setNombres(txtNombres.getText());
                f.setApellidos(txtApellidos.getText());
                f.setIdDepartamento(Integer.parseInt(txtIdDepto.getText()));
                f.setSalario(Double.parseDouble(txtSalario.getText()));

                if (dao.modificar(f)) {
                    JOptionPane.showMessageDialog(this, "Funcionario modificado exitosamente.");
                    limpiarCampos();
                    btnListar.doClick();
                } else {
                    JOptionPane.showMessageDialog(this, "No se encontró ningún funcionario con ese documento.", "Aviso", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: Revisa que el ID del departamento y el salario sean números.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        btnEliminar.addActionListener(e -> {
            try {
                String documento = txtDocumento.getText();
                if (documento.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Por favor, escribe el documento del funcionario que deseas eliminar.");
                    return;
                }
                
                int confirmacion = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas eliminar al funcionario con documento: " + documento + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
                if (confirmacion == JOptionPane.YES_OPTION) {
                    if (dao.eliminar(documento)) {
                        JOptionPane.showMessageDialog(this, "Funcionario eliminado exitosamente.");
                        limpiarCampos();
                        btnListar.doClick();
                    } else {
                        JOptionPane.showMessageDialog(this, "No se encontró el documento en la base de datos.");
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
    }

    // Método auxiliar para limpiar los cuadros de texto
    private void limpiarCampos() {
        txtDocumento.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtIdDepto.setText("");
        txtSalario.setText("");
    }

    // --- PUNTO DE ARRANQUE DE LA APLICACIÓN ---
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VistaPrincipal().setVisible(true);
        });
    }
}