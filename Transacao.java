import java.time.LocalDateTime;

/**
 * Classe Transacao
 *
 * Representa uma transacao na blockchain, contendo remetente,
 * destinatario, valor e timestamp.
 */
public class Transacao {

    private String remetente;
    private String destinatario;
    private double valor;
    private String timestamp;

    public Transacao(String remetente, String destinatario, double valor) {
        this.remetente = remetente;
        this.destinatario = destinatario;
        this.valor = valor;
        this.timestamp = LocalDateTime.now().toString();
    }

    public Transacao(String remetente, String destinatario, double valor, String timestamp) {
        this.remetente = remetente;
        this.destinatario = destinatario;
        this.valor = valor;
        this.timestamp = timestamp;
    }

    public String getRemetente() {
        return remetente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return remetente + " -> " + destinatario + ": " + valor;
    }
}
