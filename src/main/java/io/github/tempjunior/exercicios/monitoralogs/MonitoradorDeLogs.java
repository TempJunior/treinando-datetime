package io.github.tempjunior.exercicios.monitoralogs;

import io.github.tempjunior.exercicios.monitoralogs.model.Tarefa;
import io.github.tempjunior.infra.logs.CustomFormatter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.logging.*;

public class MonitoradorDeLogs {
    static private final Logger LOGGER = Logger.getLogger(MonitoradorDeLogs.class.getName());
    static private final LocalDate DATA = LocalDate.now();
    static DateTimeFormatter formatterDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    static DateTimeFormatter formatterTime = DateTimeFormatter.ofPattern("HH:mm");
    static int prazo = 15; // dias

    static {
        try {
            Path logsDir = Path.of("logs");
            if (!logsDir.toFile().exists()) {
                Files.createDirectories(logsDir);
            }

            DATA.format(formatterDate);
            FileHandler fileHandler = new FileHandler("logs/" + DATA +" .txt", true);
            fileHandler.setFormatter(new CustomFormatter());
            fileHandler.setLevel(Level.WARNING);
            LOGGER.addHandler(fileHandler);

            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setFormatter(new CustomFormatter());
            consoleHandler.setLevel(Level.ALL);
            LOGGER.addHandler(consoleHandler);

            LOGGER.setUseParentHandlers(false); // evita handlers duplicados
            LOGGER.setLevel(Level.ALL);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void criaTarefa(Tarefa tarefa){
        if (tarefa != null){
            var data = tarefa.getDataCriacao().format(formatterDate);
            var time = tarefa.getHoraCriacao().format(formatterTime);
            var horario = " criada na data: " + data +
                    " no horario: " + time;

            LOGGER.log(Level.WARNING,"Tarefa " + tarefa.getDescricao() + horario);
            LOGGER.info("Contagem de dias para o fim do prazo da tarefa.");

            var dataDoPrazo = tarefa.getDataCriacao().plusDays(prazo);
            var prazoDeDiasFormatado = dataDoPrazo.format(formatterDate);
            LOGGER.warning("A tarefa " + tarefa.getDescricao() + " tem prazo até o dia " + prazoDeDiasFormatado + ".");
            var diasRestantes = Period.between(tarefa.getDataCriacao(), dataDoPrazo);
            LOGGER.warning("Faltam " + diasRestantes.getDays() + " dias para o fim do prazo da tarefa.");
        }
        else{
            LOGGER.severe("Tentativa de criar tarefa nula.");
            throw new IllegalArgumentException("Tarefa não pode ser nula.");
        }
    }

    public static void finalizaTarefa(Tarefa tarefa){
        tarefa.setConcluida(true);
        LocalDateTime inicio = LocalDateTime.of(tarefa.getDataCriacao(), tarefa.getHoraCriacao());
        LocalDateTime fim = LocalDateTime.now().plusHours(14).plusMinutes(35); // simulação

        if (fim.isBefore(inicio)) {
            fim = fim.plusDays(1);
        }
        tarefa.setDataDeConclusao(fim.toLocalTime());
        var duration = Duration.between(inicio, fim);

        long hours = duration.toHours(); // horas totais
        int minutes = (int) (duration.toMinutes() % 60);

        LOGGER.warning("TAREFA FINALIZADA. A duração da tarefa foi de " + hours + " horas e " + minutes + " minutos.");
    }

    public static void main(String[] args) {
        var tarefa = new Tarefa("Criar sistema de Biometria Facial i9");
        criaTarefa(tarefa);
        finalizaTarefa(tarefa);
    }
}
