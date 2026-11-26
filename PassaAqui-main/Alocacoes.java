import java.util.ArrayList;
import java.util.List;
public class Alocacoes {
    private int valor;
    private String descricao;
    private String cidade;
    private String estado;
    private String pais;
    private String numero;
    private String bairro;
    private String rua;
    private int avaliacoes;
    private double notas;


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


    public int getValor() {
        return valor;
    }


    public void setValor(int valor) {
        this.valor = valor;
    }


    public String getDescricao() {
        return descricao;
    }


    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


    public String getCidade() {
        return cidade;
    }


    public void setCidade(String cidade) {
        this.cidade = cidade;
    }


    public String getEstado() {
        return estado;
    }


    public void setEstado(String estado) {
        this.estado = estado;
    }


    public String getPais() {
        return pais;
    }


    public void setPais(String pais) {
        this.pais = pais;
    }


    public String getNumero() {
        return numero;
    }


    public void setNumero(String numero) {
        this.numero = numero;
    }


    public String getBairro() {
        return bairro;
    }


    public void setBairro(String bairro) {
        this.bairro = bairro;
    }


    public String getRua() {
        return rua;
    }


    public void setRua(String rua) {
        this.rua = rua;
    }


    public int getAvaliacoes() {
        return avaliacoes;
    }


    public void setAvaliacoes(int avaliacoes) {
        this.avaliacoes = avaliacoes;
    }


    public double getNotas() {
        return notas;
    }


    public void setNotas(double notas) {
        this.notas = notas;
    }


    @Override
    public String toString() {
        return descricao + " | " + cidade + "/" + estado + " - " + pais
            + " | R$ " + valor + " | nota " + notas + " (" + avaliacoes + " avaliacoes)";
    }

    
}
