public class Experiencias extends Alocacoes{
    private double tempoTotal;

    public Experiencias(int valor, String descricao, String cidade, String estado, String pais, String numero, String bairro, String rua, int avaliacoes, double notas,  double tempoTotal){
        super(valor, descricao, cidade, estado, pais, numero, bairro, rua, avaliacoes, notas);
        this.tempoTotal = tempoTotal;
    }

    public void definirTempoSessao(int tempoTotal){
        if (tempoTotal>0){
            this.tempoTotal = tempoTotal;
        } else{
            System.out.println("Tempo invalido, coloque um tempo acima de 0");
        }
    }
    public double getTempoSessao() {
        return this.tempoTotal;
    }
}
