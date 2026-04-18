package service;

import model.Evento;
import repository.FileRepository;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EventoService {
    private final List<Evento> eventos;
    private final FileRepository repository = new FileRepository();

    public EventoService() {
        this.eventos = repository.carregarDados();
    }

    public void adicionarEvento(Evento e) {
        e.setId(eventos.size() + 1);
        eventos.add(e);
        repository.salvarDados(eventos);
    }

    public void confirmarPresenca(int eventoId, int usuarioId) {
        eventos.stream()
                .filter(e -> e.getId() == eventoId)
                .findFirst()
                .ifPresent(e -> {
                    if (!e.getParticipantesIds().contains(usuarioId)) {
                        e.getParticipantesIds().add(usuarioId);
                        repository.salvarDados(eventos);
                        System.out.println("✅ Presença confirmada!");
                    } else {
                        System.out.println("⚠️ Você já está confirmado neste evento.");
                    }
                });
    }


    public void cancelarPresenca(int eventoId, int usuarioId) {
        eventos.stream()
                .filter(e -> e.getId() == eventoId)
                .findFirst()
                .ifPresent(e -> {
                    boolean removido = e.getParticipantesIds().remove(Integer.valueOf(usuarioId));
                    if (removido) {
                        repository.salvarDados(eventos);
                        System.out.println("❌ Participação cancelada.");
                    }
                });
    }


    public List<Evento> listarMeusEventos(int usuarioId) {
        return eventos.stream()
                .filter(e -> e.getParticipantesIds().contains(usuarioId))
                .collect(Collectors.toList());
    }

    public List<Evento> listarOrdenados() {
        return eventos.stream()
                .sorted(Comparator.comparing(Evento::getHorario))
                .collect(Collectors.toList());
    }

    public List<Evento> listarHistorico() {
        return eventos.stream()
                .filter(Evento::jaPassou)
                .collect(Collectors.toList());
    }

    public void verificarNotificacoes() {
        long ocorrendo = eventos.stream().filter(Evento::estaAcorrer).count();
        if (ocorrendo > 0) {
            System.out.println("\n🔔 NOTIFICAÇÃO: Você tem " + ocorrendo + " evento(s) ocorrendo agora na sua cidade!");
            eventos.stream()
                    .filter(Evento::estaAcorrer)
                    .forEach(e -> System.out.println("   -> " + e.getNome() + " em " + e.getEndereco()));
        }
    }

    public Evento buscarPorId(int id) {
        return eventos.stream().filter(e -> e.getId() == id).findFirst().orElse(null);
    }
}