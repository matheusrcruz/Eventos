package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Evento {
    private int id;
    private String nome;
    private String endereco;
    private String categoria;
    private LocalDateTime horario;
    private String descricao;
    private final List<Integer> participantesIds = new ArrayList<>();

    public Evento() {
    }

    public Evento(String nome, String endereco, String categoria, LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
    }


    public boolean jaPassou() {

        return LocalDateTime.now().isAfter(this.horario);
    }

    public boolean estaAcorrer() {
        LocalDateTime agora = LocalDateTime.now();
        return (agora.isAfter(this.horario) || agora.isEqual(this.horario))
                && agora.isBefore(this.horario.plusHours(3));
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getCategoria() {
        return categoria;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public String getDescricao() {
        return descricao;
    }

    public List<Integer> getParticipantesIds() {
        return participantesIds;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setHorario(LocalDateTime horario) {
        this.horario = horario;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        String ids = participantesIds.isEmpty() ? "NONE" :
                participantesIds.stream().map(String::valueOf).collect(Collectors.joining(","));

        return id + "|" + nome + "|" + endereco + "|" + categoria + "|" + horario + "|" + descricao + "|" + ids;
    }
}