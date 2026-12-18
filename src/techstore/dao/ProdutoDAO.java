package techstore.dao;

import techstore.model.Produto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * DAO em memoria para a Aula 20 (sem JDBC/MySQL ainda).
 */
public class ProdutoDAO {
    private final List<Produto> bancoEmMemoria = new ArrayList<>();

    public void salvar(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto nao pode ser nulo.");
        }
        bancoEmMemoria.add(produto);
    }

    public Produto buscarPorNome(String nome) {
        if (nome == null || nome.isBlank()) {
            return null;
        }
        for (Produto p : bancoEmMemoria) {
            if (p.getNome().equalsIgnoreCase(nome.trim())) {
                return p;
            }
        }
        return null;
    }

    public List<Produto> listarTodos() {
        return Collections.unmodifiableList(bancoEmMemoria);
    }
}
