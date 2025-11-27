package io.github.tempjunior.exercicios.monitoralogs.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Tarefa {
    private String descricao;
    private boolean concluida;
    private LocalDate dataCriacao;
    private LocalTime horaCriacao;
    private LocalTime dataDeConclusao = null;

    public Tarefa(String descricao) {
        this.descricao = descricao;
        this.concluida = false;
        this.dataCriacao = LocalDate.now();
        this.horaCriacao = LocalTime.now();
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalTime getDataDeConclusao() {
        return dataDeConclusao;
    }

    public void setDataDeConclusao(LocalTime dataDeConclusao) {
        this.dataDeConclusao = dataDeConclusao;
    }

    public void setHoraCriacao(LocalTime horaCriacao) {
        this.horaCriacao = horaCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public LocalTime getHoraCriacao() {
        return horaCriacao;
    }

    @Override
    public String toString() {
        return "Tarefa{" +
                "descricao='" + descricao + '\'' +
                ", concluida=" + concluida +
                ", dataCriacao=" + dataCriacao +
                ", horaCriacao=" + horaCriacao +
                '}';
    }
}
