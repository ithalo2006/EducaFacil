

package view;

import javax.swing.*;

public class LoginView extends JFrame {

    private JTextField usuario;
    private JPasswordField senha;
    private JButton entrar;

    public LoginView() {

        setTitle("Educa Fácil");
        setSize(300, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel titulo = new JLabel("LOGIN");
        titulo.setBounds(120, 20, 100, 30);
        add(titulo);

        JLabel lblUsuario = new JLabel("Usuário:");
        lblUsuario.setBounds(30, 60, 80, 25);
        add(lblUsuario);

        usuario = new JTextField();
        usuario.setBounds(100, 60, 140, 25);
        add(usuario);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(30, 100, 80, 25);
        add(lblSenha);

        senha = new JPasswordField();
        senha.setBounds(100, 100, 140, 25);
        add(senha);

        entrar = new JButton("Entrar");
        entrar.setBounds(100, 140, 100, 30);
        add(entrar);

        entrar.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {

        String user = usuario.getText();
        String pass = new String(senha.getPassword());

        if (user.equals("admin") && pass.equals("123")) {

            JOptionPane.showMessageDialog(this,
                    "Login realizado!");

            new SistemaView();

            dispose();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Login inválido.");
        }
    }
}