import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private String email;
    private int idade;
    private List<Evento> eventosConfirmados = new ArrayList<>();

    public Usuario(String nome, String email, int idade) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public void participarEvento(Evento evento) {
        eventosConfirmados.add(evento);
        System.out.println("Confirmação feita no evento: " + evento.getNome());
    }

    public void cancelarEvento(Evento evento) {
        eventosConfirmados.remove(evento);
        System.out.println("Participação cancelada no evento: " + evento.getNome());
    }

    public void listarEventosConfirmados() {
        if (eventosConfirmados.isEmpty()) {
            System.out.println("Nenhum evento confirmado.");
        } else {
            System.out.println("\n--- Eventos Confirmados ---");
            for (Evento e : eventosConfirmados) {
                System.out.println(e);
                System.out.println("-------------------------");
            }
        }
    }

    // ✅ Agora está fora do método listarEventosConfirmados()
    public List<Evento> getEventosConfirmados() {
        return eventosConfirmados;
    }
}
