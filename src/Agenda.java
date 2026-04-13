import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Agenda {
    static void main(String[] args) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String nomeDoEvento = "Dentista";
        LocalDateTime hoje = LocalDateTime.now();
        Evento evento = new Evento(nomeDoEvento ,hoje,DiaDaSemana.SEGUNDA);

        evento.exibirEvento();

        ZonedDateTime horaConvertidaGMT = hoje.atZone(ZoneId.systemDefault()).withZoneSameInstant(ZoneId.of("GMT"));
        System.out.println("Data e hora (GMT): " + horaConvertidaGMT.format(fmt));

        LocalDateTime novaData = hoje.plusDays(5);
        System.out.println("Nova data (+5 dias): " + novaData.format(fmt));
        LocalDateTime novaDataGMT = horaConvertidaGMT.plusDays(5).toLocalDateTime();
        System.out.println("Nova data (+5 dias): " + novaDataGMT.format(fmt));

    }
}
