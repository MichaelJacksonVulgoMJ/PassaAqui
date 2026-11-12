public class Servicos extends Alocacoes {
    private double tempoReal;

    public Servicos(int valor, String descricao, String cidade, String estado, String pais, String numero, String bairro, String rua, int avaliacoes, double notas,  double tempoReal) {
        super(valor, descricao, cidade, estado, pais, numero, bairro, rua, avaliacoes, notas);
        this.tempoReal = tempoReal;
    }
}