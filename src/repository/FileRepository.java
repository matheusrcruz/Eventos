package repository;

import model.Evento;
import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileRepository {
    private static final String FILE_NAME = "events.data";
    private static final String SEPARATOR = "\\|"; // Regex para o split
    private static final String RAW_SEPARATOR = "|";

    public void salvarDados(List<Evento> eventos) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Evento e : eventos) {
                writer.println(e.toString());
            }
        } catch (IOException e) {
            System.err.println("❌ Erro ao gravar no arquivo: " + e.getMessage());
        }
    }

    public List<Evento> carregarDados() {
        List<Evento> eventos = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) return eventos;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;

                try {
                    String[] p = linha.split(SEPARATOR);

                    if (p.length >= 6) {
                        Evento ev = new Evento();
                        ev.setId(Integer.parseInt(p[0]));
                        ev.setNome(p[1]);
                        ev.setEndereco(p[2]);
                        ev.setCategoria(p[3]);
                        ev.setHorario(LocalDateTime.parse(p[4]));
                        ev.setDescricao(p[5]);

                        if (p.length > 6 && !p[6].equalsIgnoreCase("NONE")) {
                            String[] ids = p[6].split(",");
                            for (String idStr : ids) {
                                if (!idStr.trim().isEmpty()) {
                                    ev.getParticipantesIds().add(Integer.parseInt(idStr.trim()));
                                }
                            }
                        }
                        eventos.add(ev);
                    }
                } catch (Exception ex) {
                    System.err.println("⚠️ Pulando linha mal formatada: " + linha);
                }
            }
        } catch (IOException e) {
            System.err.println("❌ Erro ao ler arquivo: " + e.getMessage());
        }
        return eventos;
    }
}