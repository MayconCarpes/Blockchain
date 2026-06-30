import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Classe Bloco — Passo 1
 *
 * Representa a unidade fundamental da blockchain.
 * Cada bloco armazena um indice sequencial, o timestamp de criacao,
 * uma lista de transacoes, o hash do bloco anterior e um nonce.
 */
public class Bloco {

    private int indice;
    private String timestamp;
    private List<Transacao> transacoes;
    private String hashAnterior;
    private int nonce;
    private String hash;

    public Bloco(int indice, List<Transacao> transacoes, String hashAnterior, int nonce) {
        this.indice = indice;
        this.timestamp = LocalDateTime.now().toString();
        this.transacoes = transacoes;
        this.hashAnterior = hashAnterior;
        this.nonce = nonce;
        this.hash = calcularHash();
    }

    public Bloco(int indice, List<Transacao> transacoes, String hashAnterior) {
        this(indice, transacoes, hashAnterior, 0);
    }

    /**
     * Serializa os dados do bloco e aplica a funcao hash SHA-256,
     * gerando um identificador unico de 64 caracteres hexadecimais.
     */
    public String calcularHash() {
        try {
            // Serializa os dados do bloco em uma string ordenada
            StringBuilder conteudo = new StringBuilder();
            conteudo.append("hash_anterior:").append(hashAnterior).append("|");
            conteudo.append("indice:").append(indice).append("|");
            conteudo.append("nonce:").append(nonce).append("|");
            conteudo.append("timestamp:").append(timestamp).append("|");
            conteudo.append("transacoes:[");
            for (int i = 0; i < transacoes.size(); i++) {
                Transacao tx = transacoes.get(i);
                conteudo.append("{");
                conteudo.append("destinatario:").append(tx.getDestinatario()).append(",");
                conteudo.append("remetente:").append(tx.getRemetente()).append(",");
                conteudo.append("timestamp:").append(tx.getTimestamp()).append(",");
                conteudo.append("valor:").append(tx.getValor());
                conteudo.append("}");
                if (i < transacoes.size() - 1) {
                    conteudo.append(",");
                }
            }
            conteudo.append("]");

            // Aplica SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(conteudo.toString().getBytes("UTF-8"));

            // Converte para string hexadecimal
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException | java.io.UnsupportedEncodingException e) {
            throw new RuntimeException("Erro ao calcular hash: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Bloco(indice=" + indice
                + ", hash=" + hash.substring(0, 16) + "..."
                + ", transacoes=" + transacoes.size() + ")";
    }

    // Getters e Setters

    public int getIndice() {
        return indice;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public List<Transacao> getTransacoes() {
        return transacoes;
    }

    public String getHashAnterior() {
        return hashAnterior;
    }

    public int getNonce() {
        return nonce;
    }

    public void setNonce(int nonce) {
        this.nonce = nonce;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }
}
