package techstore.controller;

import techstore.dao.ProdutoDAO;
import techstore.model.Produto;
import techstore.view.TechStoreView;

/**
 * Controller que coordena as acoes vindas da View Swing com o DAO e o Model.
 */
public class TechStoreController {
    private final ProdutoDAO produtoDAO;
    private final TechStoreView view;

    public TechStoreController(ProdutoDAO produtoDAO, TechStoreView view) {
        this.produtoDAO = produtoDAO;
        this.view = view;
        configurarEventos();
    }

    private void configurarEventos() {
        view.adicionarAcaoConsultar(e -> consultarProduto());
        view.adicionarAcaoVender(e -> registrarVenda());
    }

    private void consultarProduto() {
        String nome = view.getNomeProdutoDigitado();
        if (nome.isEmpty()) {
            view.limparProduto();
            view.exibirMensagem("Informe um nome de produto valido.");
            return;
        }

        Produto produto = produtoDAO.buscarPorNome(nome);
        if (produto == null) {
            view.limparProduto();
            view.exibirMensagem("Produto nao encontrado: " + nome);
            return;
        }

        view.exibirProduto(produto);
        view.exibirMensagem("Consulta realizada com sucesso.");
    }

    private void registrarVenda() {
        String nome = view.getNomeProdutoDigitado();
        if (nome.isEmpty()) {
            view.exibirMensagem("Informe o nome do produto para vender.");
            return;
        }

        Produto produto = produtoDAO.buscarPorNome(nome);
        if (produto == null) {
            view.limparProduto();
            view.exibirMensagem("Produto nao encontrado: " + nome);
            return;
        }

        String qtdTexto = view.getQuantidadeDigitada();
        int quantidade;
        try {
            quantidade = Integer.parseInt(qtdTexto);
        } catch (NumberFormatException ex) {
            view.exibirMensagem("Quantidade invalida. Digite um numero inteiro.");
            return;
        }

        boolean realizada = produto.vender(quantidade);
        view.exibirProduto(produto);
        if (realizada) {
            view.exibirMensagem("Venda realizada: " + quantidade + "x " + produto.getNome() + ".");
        } else {
            view.exibirMensagem("Venda recusada: quantidade invalida ou estoque insuficiente.");
        }
    }
}
