package atividadeDeRevisao;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private List<Produto> produtos;

    public Pedido() {

        this.produtos = new ArrayList<>();
    }

    public void cadastrarProduto(Produto produto){

        produtos.add(produto);
    }

    public List<Produto> getProdutos() {
        return produtos;
    }
}
