/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.gui.comun;
import com.practica.practica1_2026.dao.UsuarioDAO;
import com.practica.practica1_2026.gui.admin.PantallaAdmin;
import com.practica.practica1_2026.gui.jugador.PantallaInicio;
import com.practica.practica1_2026.gui.superadmin.PantallaSuperAdmin;
import com.practica.practica1_2026.modelo.Usuario;
import com.practica.practica1_2026.util.Estilos;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 *
 * @author ludwi
 */

public class PantallaLogin extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnLogin;
    private JLabel lblMensaje;
    private UsuarioDAO usuarioDAO;

    public PantallaLogin() {
        usuarioDAO = new UsuarioDAO();
        configurarVentana();
        construirUI();
    }

    private void configurarVentana() {
        setTitle("Pizza Express Tycoon - Iniciar Sesion");
        setSize(450, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(Estilos.FONDO_OSCURO);
    }

    private void construirUI() {
        setLayout(new BorderLayout());

        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(Estilos.ROJO_PIZZA);
        panelTitulo.setLayout(new BoxLayout(panelTitulo, BoxLayout.Y_AXIS));
        panelTitulo.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));

        JLabel lblLogo = new JLabel("🍕", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Arial", Font.PLAIN, 56));
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitulo = new JLabel("Pizza Express Tycoon", SwingConstants.CENTER);
        lblTitulo.setFont(Estilos.FUENTE_TITULO);
        lblTitulo.setForeground(Estilos.TEXTO_CLARO);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSubtitulo = new JLabel("IPC2 - Primer Semestre 2026", SwingConstants.CENTER);
        lblSubtitulo.setFont(Estilos.FUENTE_PEQUENA);
        lblSubtitulo.setForeground(Estilos.AMARILLO_QUESO);
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelTitulo.add(lblLogo);
        panelTitulo.add(Box.createRigidArea(new Dimension(0, 8)));
        panelTitulo.add(lblTitulo);
        panelTitulo.add(Box.createRigidArea(new Dimension(0, 4)));
        panelTitulo.add(lblSubtitulo);

        JPanel panelFormulario = new JPanel();
        panelFormulario.setBackground(Estilos.FONDO_PANEL);
        panelFormulario.setLayout(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        JLabel lblTitForm = new JLabel("Inicia Sesion");
        lblTitForm.setFont(Estilos.FUENTE_SUBTITULO);
        lblTitForm.setForeground(Estilos.TEXTO_CLARO);
        gbc.gridy = 0;
        panelFormulario.add(lblTitForm, gbc);

        gbc.gridy = 1;
        panelFormulario.add(crearLabel("Usuario"), gbc);

        txtUsuario = crearTextField();
        gbc.gridy = 2;
        panelFormulario.add(txtUsuario, gbc);

        gbc.gridy = 3;
        panelFormulario.add(crearLabel("Contraseña"), gbc);

        txtContrasena = new JPasswordField();
        estilizarTextField(txtContrasena);
        gbc.gridy = 4;
        panelFormulario.add(txtContrasena, gbc);

        btnLogin = new JButton("Entrar al juego");
        btnLogin.setBackground(Estilos.ROJO_PIZZA);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(Estilos.FUENTE_SUBTITULO);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setPreferredSize(new Dimension(200, 42));
        gbc.gridy = 5;
        gbc.insets = new Insets(16, 0, 8, 0);
        panelFormulario.add(btnLogin, gbc);

        lblMensaje = new JLabel(" ");
        lblMensaje.setFont(Estilos.FUENTE_PEQUENA);
        lblMensaje.setForeground(new Color(220, 80, 80));
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 0, 0);
        panelFormulario.add(lblMensaje, gbc);

        add(panelTitulo, BorderLayout.NORTH);
        add(panelFormulario, BorderLayout.CENTER);

        btnLogin.addActionListener(e -> intentarLogin());
        txtContrasena.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) intentarLogin();
            }
        });
        txtUsuario.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) txtContrasena.requestFocus();
            }
        });
    }

    private void intentarLogin() {
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword()).trim();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            lblMensaje.setText("Por favor ingresa usuario y contrasena.");
            return;
        }

        btnLogin.setEnabled(false);
        btnLogin.setText("Verificando...");

        new SwingWorker<Usuario, Void>() {
            @Override
            protected Usuario doInBackground() {
                return usuarioDAO.login(usuario, contrasena);
            }

            @Override
            protected void done() {
                try {
                    Usuario u = get();
                    if (u == null) {
                        lblMensaje.setText("Usuario o contrasena incorrectos.");
                        btnLogin.setEnabled(true);
                        btnLogin.setText("Entrar al juego");
                        txtContrasena.setText("");
                        return;
                    }
                    dispose();
                    String rol = u.getRol().getNombre();
                    switch (rol) {
                        case "SUPERADMIN":
                            new PantallaSuperAdmin(u).setVisible(true);
                            break;
                        case "ADMIN_TIENDA":
                            new PantallaAdmin(u).setVisible(true);
                            break;
                        case "JUGADOR":
                            new PantallaInicio(u).setVisible(true);
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Rol no reconocido: " + rol);
                    }
                } catch (Exception ex) {
                    lblMensaje.setText("Error de conexion a la base de datos.");
                    btnLogin.setEnabled(true);
                    btnLogin.setText("Entrar al juego");
                }
            }
        }.execute();
    }

    private JLabel crearLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(Estilos.TEXTO_GRIS);
        lbl.setFont(Estilos.FUENTE_PEQUENA);
        return lbl;
    }

    private JTextField crearTextField() {
        JTextField tf = new JTextField();
        estilizarTextField(tf);
        return tf;
    }

    private void estilizarTextField(JTextField tf) {
        tf.setBackground(Estilos.FONDO_CARD);
        tf.setForeground(Estilos.TEXTO_CLARO);
        tf.setCaretColor(Estilos.TEXTO_CLARO);
        tf.setFont(Estilos.FUENTE_NORMAL);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 85)),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        tf.setPreferredSize(new Dimension(200, 36));
    }
}