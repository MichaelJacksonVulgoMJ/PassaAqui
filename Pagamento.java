import java.time.LocalDate;
import java.time.LocalDateTime;

public class Pagamento {
    private int id;
    private double valor;
    private LocalDateTime dataPagamento;
    private String metodo;
    private String status;

    public Pagamento(int id, double valor, LocalDateTime dataPagamento, String metodo, String status){
        this.id=id;
        this.valor=valor;
        this.dataPagamento=dataPagamento;
        this.metodo=metodo;
        this.status=status;
    }

    public double CalcularPagamento(double valor){
        return this.valor;
    }
    public void estornar(double valor){
        System.out.println("Valor estornado para sua conta");
    }
    public String checarStatus(String status){
        return status;
    }
}
