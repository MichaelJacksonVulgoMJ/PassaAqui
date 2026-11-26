public class Alojamento extends Alocacoes {
    private int quantidadeDeQuartos;
    private int tamanho;
    private String tipo; 

    public Alojamento(int valor, String descricao, String cidade, String estado, String pais, String numero, String bairro, String rua, int avaliacoes, double notas, 
                      int quantidadeDeQuartos, int tamanho, String tipo) {
        super(valor, descricao, cidade, estado, pais, numero, bairro, rua, avaliacoes, notas);
        this.quantidadeDeQuartos = quantidadeDeQuartos;
        this.tamanho = tamanho;
        this.tipo = tipo;
    }
}
