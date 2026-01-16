//c:\Users\teste\Documents\Projetos\img\festval-1300x500.png

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaLogin extends JFrame {

    // Classe interna para o painel com imagem de fundo
    class PainelComFundo extends JPanel {
        private Image imagem;

        public PainelComFundo(String caminho) {
            this.imagem = new ImageIcon(caminho).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            // Desenha a imagem ocupando todo o painel
            g.drawImage(imagem, 0, 0, getWidth(), getHeight(), this);
            
            // Opcional: Escurecer um pouco o fundo para o login destacar
            g.setColor(new Color(0, 0, 0, 50)); 
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public TelaLogin() {
        setTitle("Sistema de Manutenção Industrial - Login");
        
        // Abre em tela cheia
        setExtendedState(JFrame.MAXIMIZED_BOTH); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- 1. Criar o painel de fundo ---
        // COLOQUE O CAMINHO DA SUA IMAGEM AQUI (Ex: "C:/fotos/fundo.jpg")
        PainelComFundo painelPrincipal = new PainelComFundo("c:/Users/teste/Documents/Projetos/img/festval-1300x500.png");
        painelPrincipal.setLayout(new GridBagLayout()); // GridBagLayout centraliza itens facilmente

        // --- 2. Criar o formulário de login (o quadrado central) ---
        JPanel loginCard = new JPanel();
        loginCard.setLayout(new GridLayout(6, 1, 5, 5));
        loginCard.setPreferredSize(new Dimension(350, 300)); // Tamanho fixo do menu central
        loginCard.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        loginCard.setBackground(new Color(0, 0, 0, 200));// Branco com leve transparência
        


        // Componentes
        JLabel lblUsuario = new JLabel("Usuário:");
        lblUsuario.setForeground(Color.WHITE); // Cor branca
        lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 18)); // Aumentado para 18

        JTextField txtUsuario = new JTextField();
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 16));


        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setForeground(Color.WHITE); // Cor branca
        lblSenha.setFont(new Font("Segoe UI", Font.BOLD, 18)); // Aumentado para 18

        JPasswordField txtSenha = new JPasswordField();
        txtSenha.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JButton btnLogin = new JButton("Entrar");

        // Estilização (seguindo seu padrão industrial)
        Color corBotao = new Color(0, 102, 204);
        btnLogin.setBackground(corBotao);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));

        // Adicionando componentes ao card central
        loginCard.add(lblUsuario);
        loginCard.add(txtUsuario);
        loginCard.add(lblSenha);
        loginCard.add(txtSenha);
        loginCard.add(new JLabel("")); // Espaço vazio
        loginCard.add(btnLogin);

        // --- 3. Ação do Botão ---
        btnLogin.addActionListener(e -> {
            String usuario = txtUsuario.getText();
            String senha = new String(txtSenha.getPassword());

            if (usuario.equals("admin") && senha.equals("123")) {
                JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");
            } else {
                JOptionPane.showMessageDialog(null, "Usuário ou senha inválidos.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Adiciona o card de login centralizado no painel de fundo
        painelPrincipal.add(loginCard);

        // Define o painel de fundo como o conteúdo principal da janela
        setContentPane(painelPrincipal);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }
}


