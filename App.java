package atividadeDeRevisao;

import atividadeDeRevisao.service.PedidoService;

import java.util.Arrays;
import java.util.List;

public class App {
    static void main(String[] args) {

        List<Produto> produtos = Arrays.asList(

                new Produto("Feijão", 15, "Alimantício"),
                new Produto("Macarrão", 30, "Alimentício"),
                new Produto("Alvejante", 22, "Limpeza")
        );

        PedidoService service = new PedidoService();


        System.out.println(service.nomePreco(produtos, 15));
        System.out.println(service.filtrarPrecos(produtos, 15));
        System.out.println(service.maisBarato(produtos));
        System.out.println(service.maisCaro(produtos));
    }
}
