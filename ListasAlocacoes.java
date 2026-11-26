import java.util.List;
import java.util.ArrayList;

public class ListasAlocacoes{
    private List<Alocacoes> listaDeAlocacoes = new ArrayList<>();

    public void addAloc(Alocacoes alocacoes){
        this.listaDeAlocacoes.add(alocacoes);
        System.out.println("Imovel cadastrado com sucesso!");
    }
    public void listarTodos() {
        System.out.println("--- Alocacoes Cadastradas ---");
        if (listaDeAlocacoes.isEmpty()) {
            System.out.println("Nenhuma alocacao cadastrada.");
            return;
        }
        else{
            for (Alocacoes p : listaDeAlocacoes) {
                System.out.println(p);
            }
        }
    }
}