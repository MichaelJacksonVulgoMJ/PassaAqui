import java.util.ArrayList;
import java.util.List;
public class Alocacoes {
    protected int valor;
    protected String descricao;
    protected String cidade;
    protected String estado;
    protected String pais;
    protected String numero;
    protected String bairro;
    protected String rua;
    protected int avaliacoes;
    protected double notas;


    public Alocacoes(int valor, String descricao, String cidade, String estado, String pais, String numero, String bairro, String rua, int avaliacoes, double notas){
        this.valor = valor;
        this.descricao = descricao;
        this.cidade = cidade;
        this.estado = estado;
        this.pais = pais;
        this.numero = numero;
        this.bairro = bairro;
        this.rua = rua;
        this.avaliacoes = avaliacoes;
        this.notas = notas;
    }

}
