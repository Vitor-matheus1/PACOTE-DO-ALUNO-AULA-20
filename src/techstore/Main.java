package techstore;

import techstore.controller.TechStoreController;
import techstore.dao.ProdutoDAO;
import techstore.model.Produto;
import techstore.view.TechStoreView;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Inicia a interface na Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            ProdutoDAO produtoDAO = new ProdutoDAO();
            produtoDAO.salvar(new Produto("Mouse", 120.00, 10));
            produtoDAO.salvar(new Produto("Teclado", 350.00, 5));
            produtoDAO.salvar(new Produto("Monitor", 1100.00, 3));

            TechStoreView view = new TechStoreView();
            new TechStoreController(produtoDAO, view);
            view.setVisible(true);
        });
    }
}
