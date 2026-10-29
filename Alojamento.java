public class Alojamento extends Alocacoes {
    private int quantidadeDeQuartos;
    private int tamanho;
    private String tipo; 

    public Alojamento(int valor, String descricao, String endereco, int avaliacoes, double notas, 
                      int quantidadeDeQuartos, int tamanho, String tipo) {
        super(valor, descricao, endereco, avaliacoes, notas);
        this.quantidadeDeQuartos = quantidadeDeQuartos;
        this.tamanho = tamanho;
        this.tipo = tipo;
    }
}
