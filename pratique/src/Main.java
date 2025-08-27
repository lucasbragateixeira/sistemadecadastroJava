import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
public class Main {

    private static final String ARQUIVO_EVENTOS = "eventos.dat";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Evento> eventosList = carregarEventosDoArquivo();

        // Criar usuário
        System.out.print("Digite seu nome: ");
        String nomeUsuario = scanner.nextLine();
        System.out.print("Digite seu e-mail: ");
        String emailUsuario = scanner.nextLine();
        System.out.print("Digite sua idade: ");
        int idadeUsuario = Integer.parseInt(scanner.nextLine());
        Usuario usuario = new Usuario(nomeUsuario, emailUsuario, idadeUsuario);

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Cadastrar novo evento");
            System.out.println("2. Exibir todos os eventos");
            System.out.println("3. Confirmar participação em um evento");
            System.out.println("4. Cancelar participação");
            System.out.println("5. Listar meus eventos confirmados");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");
            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    System.out.print("Digite o nome do evento: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite o endereço do evento: ");
                    String endereco = scanner.nextLine();
                    System.out.print("Digite a categoria do evento (Festa/Show/Esporte): ");
                    String categoria = scanner.nextLine();
                    System.out.print("Digite o horário do evento (formato: dd/MM/yyyy HH:mm): ");
                    String horarioStr = scanner.nextLine();
                    LocalDateTime horario = LocalDateTime.parse(horarioStr, FORMATTER);
                    System.out.print("Digite a descrição do evento: ");
                    String descricao = scanner.nextLine();

                    Evento evento = new Evento(nome, endereco, categoria, horario, descricao);
                    eventosList.add(evento);
                    System.out.println("Evento cadastrado com sucesso!");
                    break;

                case "2":
                    if (eventosList.isEmpty()) {
                        System.out.println("Não há eventos cadastrados.");
                    } else {
                        eventosList.sort(Comparator.comparing(Evento::getHorario));
                        System.out.println("\n--- Eventos Cadastrados ---");
                        for (int i = 0; i < eventosList.size(); i++) {
                            System.out.println(i + " - " + eventosList.get(i));
                            System.out.println("-------------------------");
                        }
                    }
                    break;

                case "3":
                    System.out.print("Digite o índice do evento para confirmar participação: ");
                    int indiceConfirmar = Integer.parseInt(scanner.nextLine());
                    if (indiceConfirmar >= 0 && indiceConfirmar < eventosList.size()) {
                        usuario.participarEvento(eventosList.get(indiceConfirmar));
                    } else {
                        System.out.println("Índice inválido.");
                    }
                    break;

                case "4":
                    usuario.listarEventosConfirmados();
                    System.out.print("Digite o índice do evento que deseja cancelar (na lista acima): ");
                    int indiceCancelar = Integer.parseInt(scanner.nextLine());
                    if (indiceCancelar >= 0 && indiceCancelar < usuario.getEventosConfirmados().size()) {
                        usuario.cancelarEvento(usuario.getEventosConfirmados().get(indiceCancelar));
                    } else {
                        System.out.println("Índice inválido.");
                    }
                    break;

                case "5":
                    usuario.listarEventosConfirmados();
                    break;

                case "6":
                    salvarEventosNoArquivo(eventosList);
                    System.out.println("Saindo do sistema. Os eventos foram salvos.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static void salvarEventosNoArquivo(List<Evento> eventos) {
        try (FileOutputStream fos = new FileOutputStream(ARQUIVO_EVENTOS);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(eventos);
        } catch (IOException e) {
            System.err.println("Erro ao salvar eventos: " + e.getMessage());
        }
    }

    private static List<Evento> carregarEventosDoArquivo() {
        File arquivo = new File(ARQUIVO_EVENTOS);
        if (arquivo.exists()) {
            try (FileInputStream fis = new FileInputStream(arquivo);
                 ObjectInputStream ois = new ObjectInputStream(fis)) {
                return (List<Evento>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Erro ao carregar eventos: " + e.getMessage());
            }
        }
        return new ArrayList<>();
    }
}