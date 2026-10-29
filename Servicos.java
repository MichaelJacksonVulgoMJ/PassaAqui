public class Servicos extends Alocacoes {
    private double tempoReal;

    public Servicos(int valor, String descricao, String endereco, int avaliacoes, double notas, double tempoReal) {
        super(valor, descricao, endereco, avaliacoes, notas);
        this.tempoReal = tempoReal;
    }
