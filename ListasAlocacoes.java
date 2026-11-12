import java.util.List;
public class ListasAlocacoes{
    private List<Alocacoes> listaDeAlocacoes;

    public void addAloc(Alocacoes alocacoes){
        this.listaDeAlocacoes.add(alocacoes);
        System.out.println("Imovel cadastrado com sucesso!")
    }
    public void listarTodos() {
        System.out.println("--- Alocacoes Cadastradas ---");
        for (Alocacoes p : listaDeAlocacoes) {
            System.out.println(p);
        }
}