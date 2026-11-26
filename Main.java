import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListasAlocacoes listaDeAlocacoes = new ListasAlocacoes();
        
        //Cadastro do usuario
        Usuario usuario = new Usuario(1, "Michael", "123456789", "michael@example.com", "senha123", 0, "h");

        //Cadastro de alocacoes
        listaDeAlocacoes.addAloc(new Alocacoes(1000, "Casa com piscina perto da praia", "João Pessoa", "PB", "Brasil", "123", "Tambau", "Av. Negrao de lima", 12, 4.5));

        listaDeAlocacoes.addAloc(new Experiencias(120, "Passeio de buggy pelas dunas", "Natal", "RN", "Brasil","S/N", "Ponta Negra", "Praia de Genipabu", 30, 4.9, 210));
        
        listaDeAlocacoes.addAloc(new Servicos(80, "Cafe da manha no quarto", "Campina Grande", "PB", "Brasil","45", "Centro", "Rua Maciel Pinheiro", 8, 4.5, 60));
        
        int opcao;
        do { //Laco que faz o codigo rodar ate que a opcao seja 0, que significa sair do programa
            System.out.println("\n===== PassaAqui =====");
            System.out.println("1 - Cadastrar alocacao");
            System.out.println("2 - Listar alocacoes");
            System.out.println("3 - Simular pagamento");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = lerInt(sc); //Le o que foi digitado e converte para inteiro, caso nao seja um numero, pede para digitar novamente

            switch (opcao) { //Switch case que faz o programa executar a opcao escolhida
                case 1: //Cada case representa uma opcao do menu, e chama a funcao correspondente
                    cadastrarAlojamento(sc, listaDeAlocacoes);
                    break;
                case 2:
                    listaDeAlocacoes.listarTodos();
                    break;
                case 3:
                    Pagamento p = new Pagamento(1, 250.0, LocalDateTime.now(), "PIX", "APROVADO");
                    p.estornar(250.0);
                    break;
                case 0:
                    System.out.println("Ate logo, " + usuario.getNome() + "!");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);

        sc.close();
    }


    private static void cadastrarAlojamento(Scanner sc, ListasAlocacoes lista) { //Funcao que cadastra um alojamento, pedindo os dados do usuario e adicionando na lista de alocacoes
        System.out.print("Valor da diaria: ");
        int valor = lerInt(sc);
        System.out.print("Descricao: ");
        String descricao = sc.nextLine();
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();
        System.out.print("Estado: ");
        String estado = sc.nextLine();
        System.out.print("Pais: ");
        String pais = sc.nextLine();
        System.out.print("Rua: ");
        String rua = sc.nextLine();
        System.out.print("Numero: ");
        String numero = sc.nextLine();
        System.out.print("Bairro: ");
        String bairro = sc.nextLine();
        System.out.print("Tipo (s para servicos, a para alojamento ou e para experiencias): ");
        String tipo = sc.nextLine();

        if (tipo=="a"){
            System.out.print("Quantidade de quartos: ");
            int quartos = lerInt(sc);
            System.out.print("Tamanho(m2): ");
            int tamanho = lerInt(sc);
            lista.addAloc(new Alojamento(valor, descricao, cidade, estado, pais, numero, bairro, rua, 0, 0.0, quartos, tamanho)); //Adiciona o alojamento na lista de alocacoes, ja comeca com nota zero e zero avaliacoes, pois ainda nao foi avaliado por ninguem
        } else if (tipo=="s"){
            System.out.print("Tempo total(Em minutos): ");
            int tempoReal = lerInt(sc);
            lista.addAloc(new Servicos(valor, descricao, cidade, estado, pais, numero, bairro, rua, 0, 0.0, tempoReal)); //Adiciona o alojamento na lista de alocacoes, ja comeca com nota zero e zero avaliacoes, pois ainda nao foi avaliado por ninguem
        } else {
            System.out.print("Tempo total(Em minutos): ");
            int tempoReal = lerInt(sc);
            lista.addAloc(new Servicos(valor, descricao, cidade, estado, pais, numero, bairro, rua, 0, 0.0, tempoReal)); //Adiciona o alojamento na lista de alocacoes, ja comeca com nota zero e zero avaliacoes, pois ainda nao foi avaliado por ninguem
        }
    }

    private static int lerInt(Scanner sc) { //Funcao que le um numero inteiro do teclado, caso o usuario digite algo que nao seja um numero, pede para digitar novamente
    while (true) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.print("Digite um numero valido: ");
        }
    }

    }
}


