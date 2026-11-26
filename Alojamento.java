public class Alojamento extends Alocacoes {
    private int quantidadeDeQuartos;
    private int tamanho;

    public Alojamento(int valor, String descricao, String cidade, String estado, String pais, String numero, String bairro, String rua, int avaliacoes, double notas, 
                      int quantidadeDeQuartos, int tamanho) {
        super(valor, descricao, cidade, estado, pais, numero, bairro, rua, avaliacoes, notas);
        this.quantidadeDeQuartos = quantidadeDeQuartos;
        this.tamanho = tamanho;
    }
}
