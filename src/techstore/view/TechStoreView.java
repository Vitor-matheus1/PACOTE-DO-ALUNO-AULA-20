package techstore.view;

import techstore.model.Produto;
import techstore.util.FormatadorUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * View grafica em Java Swing para a TechStore (Aula 20).
 * Preserva a separacao MVC: nao contem regras de negocio nem altera estoque.
 */
public class TechStoreView extends JFrame {
    private final JTextField campoProduto;
    private final JTextField campoQuantidade;
    private final JButton botaoConsultar;
    private final JButton botaoVender;
    private final JLabel labelNomeResultado;
    private final JLabel labelEstoqueResultado;
    private final JLabel labelPrecoResultado;
    private final JLabel labelMensagem;

    public TechStoreView() {
        super("TechStore - Controle de Estoque (Aula 20)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Cabecalho
        JPanel painelCabecalho = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel labelTitulo = new JLabel("TechStore - Consulta e Venda de Produtos");
        labelTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        painelCabecalho.add(labelTitulo);

        // Formulario central
        JPanel painelCentro = new JPanel(new GridLayout(5, 2, 8, 8));
        painelCentro.add(new JLabel("Nome do Produto:"));
        campoProduto = new JTextField(18);
        painelCentro.add(campoProduto);

        painelCentro.add(new JLabel("Quantidade (para venda):"));
        campoQuantidade = new JTextField(10);
        painelCentro.add(campoQuantidade);

        painelCentro.add(new JLabel("Produto encontrado:"));
        labelNomeResultado = new JLabel("-");
        painelCentro.add(labelNomeResultado);

        painelCentro.add(new JLabel("Preco unitario:"));
        labelPrecoResultado = new JLabel("-");
        painelCentro.add(labelPrecoResultado);

        painelCentro.add(new JLabel("Estoque disponivel:"));
        labelEstoqueResultado = new JLabel("-");
        painelCentro.add(labelEstoqueResultado);

        // Painel de acoes
        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        botaoConsultar = new JButton("Consultar");
        botaoVender = new JButton("Registrar Venda");
        painelAcoes.add(botaoConsultar);
        painelAcoes.add(botaoVender);

        // Rodape de status/mensagens
        JPanel painelRodape = new JPanel(new BorderLayout(5, 5));
        painelRodape.add(painelAcoes, BorderLayout.NORTH);
        labelMensagem = new JLabel("Informe o nome do produto (ex.: Mouse, Teclado, Monitor).", SwingConstants.CENTER);
        painelRodape.add(labelMensagem, BorderLayout.SOUTH);

        painelPrincipal.add(painelCabecalho, BorderLayout.NORTH);
        painelPrincipal.add(painelCentro, BorderLayout.CENTER);
        painelPrincipal.add(painelRodape, BorderLayout.SOUTH);

        setContentPane(painelPrincipal);
        pack();
        setMinimumSize(new Dimension(420, 260));
        setLocationRelativeTo(null);
    }

    public String getNomeProdutoDigitado() {
        return campoProduto.getText().trim();
    }

    public String getQuantidadeDigitada() {
        return campoQuantidade.getText().trim();
    }

    public void exibirProduto(Produto produto) {
        labelNomeResultado.setText(produto.getNome());
        labelPrecoResultado.setText(FormatadorUtil.formatarMoeda(produto.getPreco()));
        labelEstoqueResultado.setText(String.valueOf(produto.getEstoque()));
    }

    public void limparProduto() {
        labelNomeResultado.setText("-");
        labelPrecoResultado.setText("-");
        labelEstoqueResultado.setText("-");
    }

    public void exibirMensagem(String mensagem) {
        labelMensagem.setText(mensagem);
    }

    public void adicionarAcaoConsultar(ActionListener listener) {
        botaoConsultar.addActionListener(listener);
    }

    public void adicionarAcaoVender(ActionListener listener) {
        botaoVender.addActionListener(listener);
    }
}
