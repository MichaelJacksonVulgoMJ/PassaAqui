public class Usuario {
    private int id;
    private String nome;
    private int telefone;
    private String email;
    private int senha;
    private int quantidadeDeAvaliacoes;
    private String tipo;

    public Usuario(int id, String nome, int telefone, String email, int senha, int quantidadeDeAvaliacoes, String tipo){
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.senha = senha;
        this.quantidadeDeAvaliacoes = quantidadeDeAvaliacoes;
        this.tipo = tipo;
    }

    public void Cadastrar(String nome, int telefone, String email, int senha, String tipo){
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.senha = senha;
        this.tipo = tipo;
    }
}
