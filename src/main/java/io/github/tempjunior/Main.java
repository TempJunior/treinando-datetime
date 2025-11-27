package io.github.tempjunior;

import java.time.*;
import java.time.format.DateTimeFormatter;


public class Main {
    public static void main(String[] args) {
        LocalDate dataCompra = LocalDate.now();
        LocalDate dataPrimeiraParcela = LocalDate.of(2025, 12, 27);
        //Quero que a segunda parcela seja 30 dias após a primeira parcela
        var dataSegundaParcela = dataPrimeiraParcela.plusDays(30);

        if (dataPrimeiraParcela.isEqual(LocalDate.now())){
            System.out.println("A primeira vence hoje.");
        }else {
            System.out.println("A primeira parcela não vence hoje.");
        }

        System.out.println("Data compra: " + dataCompra);
        System.out.println("Data primeira parcela: " + dataPrimeiraParcela);
        System.out.println("Data segunda parcela: " + dataSegundaParcela);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Data formatada da compra: " + dataCompra.format(formatter));

        ZonedDateTime dataConclusaoCompra = ZonedDateTime.now();
        System.out.println("Data e hora da conclusão da compra: " + dataConclusaoCompra);
        ZonedDateTime dataCompraNY = dataConclusaoCompra.withZoneSameInstant(ZoneId.of("America/New_York"));
        System.out.println("Data e hora da conclusão da compra em Nova York: " + dataCompraNY);

        LocalTime inicio = LocalTime.of(9, 0);
        LocalTime fim = LocalTime.of(18, 29);
        Duration duracao = Duration.between(inicio, fim);
        System.out.println("Horário trabalhado: " + duracao.toHours() + " horas e " + duracao.toMinutesPart() + " minutos.");

        LocalDate dataPagamento = LocalDate.parse("2025-12-27");
        Period periodoAtePagamento = Period.between(dataCompra, dataPagamento);
        System.out.println("Período até o pagamento: " + periodoAtePagamento.getMonths() + " meses e " + periodoAtePagamento.getDays() + " dias.");
    }
}