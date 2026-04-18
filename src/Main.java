import model.Evento;
import service.EventoService;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final EventoService eventoService = new EventoService();
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {
        int opcao = -1;

        System.out.println("🌆 BEM-VINDO AO CITY EVENTS MANAGER");

        eventoService.verificarNotificacoes();

        while (opcao != 0) {
            exibirMenu();
            try {
                String entrada = scanner.nextLine();
                opcao = Integer.parseInt(entrada);
                processarOpcao(opcao);
            } catch (NumberFormatException e) {
                System.out.println("❌ Erro: Por favor, digite apenas números.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. 🆕 Cadastrar Evento");
        System.out.println("2. 📅 Listar Próximos Eventos (Ordenados)");
        System.out.println("3. 📜 Ver Histórico (Eventos Passados)");
        System.out.println("4. 🔔 Verificar Eventos Agora");
        System.out.println("5. ✅ Confirmar Minha Presença");
        System.out.println("6. ❌ Cancelar Minha Presença");
        System.out.println("7. 📋 Ver Minha Agenda (Eventos Confirmados)");
        System.out.println("0. 🚪 Sair");
        System.out.print("Escolha: ");
    }

    private static void processarOpcao(int opcao) {
        int idUsuarioLogado = 1;

        switch (opcao) {
            case 1 -> cadastrarEvento();
            case 2 -> listarEventos(eventoService.listarOrdenados(), "PRÓXIMOS EVENTOS");
            case 3 -> listarEventos(eventoService.listarHistorico(), "HISTÓRICO DE EVENTOS");
            case 4 -> eventoService.verificarNotificacoes();
            case 5 -> confirmarParticipacao(idUsuarioLogado);
            case 6 -> cancelarParticipacao(idUsuarioLogado);
            case 7 -> listarEventos(eventoService.listarMeusEventos(idUsuarioLogado), "MINHA AGENDA");
            case 0 -> System.out.println("Encerrando e salvando dados... Até logo!");
            default -> System.out.println("Opção inválida.");
        }
    }

    private static void cadastrarEvento() {
        System.out.println("\n--- NOVO EVENTO ---");
        try {
            System.out.print("Nome do Evento: ");
            String nome = scanner.nextLine();

            System.out.print("Endereço: ");
            String endereco = scanner.nextLine();

            System.out.print("Categoria (Shows/Esportes/Festas): ");
            String categoria = scanner.nextLine();

            System.out.print("Data e Hora (dd/MM/yyyy HH:mm): ");
            String dataStr = scanner.nextLine();
            LocalDateTime horario = LocalDateTime.parse(dataStr, formatter);

            System.out.print("Descrição: ");
            String descricao = scanner.nextLine();

            Evento novo = new Evento(nome, endereco, categoria, horario, descricao);
            eventoService.adicionarEvento(novo);
            System.out.println("✅ Evento cadastrado com sucesso!");

        } catch (Exception e) {
            System.out.println("❌ Erro ao cadastrar: Formato de data inválido. Use dd/MM/yyyy HH:mm");
        }
    }

    private static void confirmarParticipacao(int userId) {
        System.out.print("Digite o ID do evento que deseja participar: ");
        try {
            int idEvento = Integer.parseInt(scanner.nextLine());
            eventoService.confirmarPresenca(idEvento, userId);
        } catch (NumberFormatException e) {
            System.out.println("❌ ID inválido.");
        }
    }

    private static void cancelarParticipacao(int userId) {
        System.out.print("Digite o ID do evento para remover sua presença: ");
        try {
            int idEvento = Integer.parseInt(scanner.nextLine());
            eventoService.cancelarPresenca(idEvento, userId);
        } catch (NumberFormatException e) {
            System.out.println("❌ ID inválido.");
        }
    }

    private static void listarEventos(List<Evento> lista, String titulo) {
        System.out.println("\n--- " + titulo + " ---");
        if (lista.isEmpty()) {
            System.out.println("Nenhum evento encontrado nesta categoria.");
            return;
        }

        for (Evento e : lista) {
            String status = e.estaAcorrer() ? " [🔴 ACONTECENDO AGORA]" : "";
            System.out.printf("ID: %d | [%s] %s - %s (%s)%s%n",
                    e.getId(),
                    e.getHorario().format(formatter),
                    e.getNome(),
                    e.getCategoria(),
                    e.getEndereco(),
                    status);
        }
    }
}