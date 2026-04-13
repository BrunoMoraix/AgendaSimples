import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {

    private String nomeDoEvento;
    private LocalDateTime dataHora;
    private DiaDaSemana diaDaSemana;

    public Evento(String nomeDoEvento, LocalDateTime dataHora, DiaDaSemana diaDaSemana) {
        this.nomeDoEvento = nomeDoEvento;
        this.dataHora = dataHora;
        this.diaDaSemana = diaDaSemana;
    }

    public void exibirEvento(){
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("Evento: "+ nomeDoEvento);
        System.out.println("Data e Hora: " +  dataHora.format(fmt));
        System.out.println("Dia da semana: " +  diaDaSemana);

    }

}