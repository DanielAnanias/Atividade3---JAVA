package atividadeDeRevisao.service;

import atividadeDeRevisao.Produto;

import java.util.*;
import java.util.stream.Collectors;

public class PedidoService {

    public List<Produto> receberProdutos(List<Produto> produtos){

        Set<String> descricao = new HashSet<>();

        return produtos;
    }

    public Set<String> nome(List<Produto> produtos){

        return produtos.stream().map(Produto::getDescricao).collect(Collectors.toSet());
    }

    public Map<String, Double> nomePreco(List<Produto> produtos, double valor){

        return produtos.stream().filter(p -> p.getPreco() > valor).collect(Collectors.toMap(Produto::getDescricao, Produto::getPreco, (existente, novo) -> existente));
    }

    public List<Produto> filtrarPrecos(List<Produto> produtos, double valor){

        return produtos.stream().filter(p -> p.getPreco() > valor).collect(Collectors.toList());
    }

    public Optional<Produto> maisCaro(List<Produto> produtos){

        return produtos.stream().max(Comparator.comparing(Produto::getPreco));
    }

    public Optional<Produto> maisBarato(List<Produto> produtos){

        return produtos.stream().min(Comparator.comparing(Produto::getPreco));
    }

    public double somaProdutos(List<Produto> produtos){

        return produtos.stream().mapToDouble(Produto::getPreco).sum();
    }

    public double mediaProdutos(List<Produto> produtos){

        return produtos.stream().mapToDouble(Produto::getPreco).average().orElse(0.0);
    }

    public Map<String, List<Produto>> separarCategorias(List<Produto> produtos){

        return produtos.stream().collect(Collectors.groupingBy(Produto::getCategoria));
    }
}

