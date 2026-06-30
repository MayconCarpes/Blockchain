import java.util.ArrayList;
import java.util.List;

/**
 * Classe Blockchain — Passos 2 e 3
 *
 * Gerencia toda a cadeia de blocos, incluindo a criacao do bloco genesis,
 * a adicao de transacoes, o mecanismo de prova de trabalho (Proof of Work),
 * a mineracao de novos blocos e a validacao da integridade da cadeia.
 */
public class Blockchain {

    private List<Bloco> cadeia;
    private int dificuldade;
    private List<Transacao> transacoesPendentes;
    private double recompensaMineracao;

    public Blockchain(int dificuldade) {
        this.cadeia = new ArrayList<>();
        this.dificuldade = dificuldade;
        this.transacoesPendentes = new ArrayList<>();
        this.recompensaMineracao = 1.0;
        criarBlocoGenesis();
    }

    public Blockchain() {
        this(4);
    }

    /**
     * Cria o bloco inicial da cadeia (sem predecessores).
     */
    private void criarBlocoGenesis() {
        // Hash anterior composto por 64 zeros
        String hashAnteriorGenesis = "0".repeat(64);
        Bloco blocoGenesis = new Bloco(0, new ArrayList<>(), hashAnteriorGenesis);
        blocoGenesis.setHash(proofOfWork(blocoGenesis));
        cadeia.add(blocoGenesis);
        System.out.println("Bloco genesis criado: " + blocoGenesis.getHash().substring(0, 16) + "...");
    }

    /**
     * Retorna o ultimo bloco da cadeia.
     */
    public Bloco obterUltimoBloco() {
        return cadeia.get(cadeia.size() - 1);
    }

    /**
     * Implementa o mecanismo de consenso Proof of Work.
     * Incrementa o nonce ate que o hash do bloco comece
     * com um numero de zeros igual a dificuldade definida.
     */
    public String proofOfWork(Bloco bloco) {
        String prefixoAlvo = "0".repeat(dificuldade);
        int tentativas = 0;

        while (!bloco.getHash().startsWith(prefixoAlvo)) {
            bloco.setNonce(bloco.getNonce() + 1);
            bloco.setHash(bloco.calcularHash());
            tentativas++;
        }

        System.out.println("Bloco minerado em " + tentativas + " tentativas");
        return bloco.getHash();
    }

    /**
     * Adiciona uma transacao a lista de pendentes.
     */
    public void adicionarTransacao(String remetente, String destinatario, double valor) {
        transacoesPendentes.add(new Transacao(remetente, destinatario, valor));
    }

    /**
     * Cria um novo bloco com as transacoes pendentes,
     * executa o Proof of Work e adiciona a cadeia.
     * O minerador recebe uma recompensa como incentivo.
     */
    public Bloco minerar(String enderecoMinerador) {
        if (transacoesPendentes.isEmpty()) {
            System.out.println("Nenhuma transacao pendente para minerar.");
            return null;
        }

        // Recompensa ao minerador
        transacoesPendentes.add(new Transacao("REDE", enderecoMinerador, recompensaMineracao));

        Bloco ultimoBloco = obterUltimoBloco();
        Bloco novoBloco = new Bloco(
                ultimoBloco.getIndice() + 1,
                new ArrayList<>(transacoesPendentes),
                ultimoBloco.getHash()
        );

        System.out.println("\nMinerando bloco #" + novoBloco.getIndice() + "...");
        novoBloco.setHash(proofOfWork(novoBloco));
        cadeia.add(novoBloco);
        transacoesPendentes.clear();

        System.out.println("Hash: " + novoBloco.getHash());
        System.out.println("Transacoes: " + novoBloco.getTransacoes().size());
        return novoBloco;
    }

    /**
     * Percorre toda a cadeia verificando:
     * 1. Se o hash armazenado corresponde ao recalculado
     * 2. Se o encadeamento com o bloco anterior esta correto
     * 3. Se o hash atende a dificuldade exigida
     */
    public boolean validarCadeia() {
        String prefixoAlvo = "0".repeat(dificuldade);

        for (int i = 1; i < cadeia.size(); i++) {
            Bloco blocoAtual = cadeia.get(i);
            Bloco blocoAnterior = cadeia.get(i - 1);

            // Verificacao 1: hash do bloco e valido
            if (!blocoAtual.getHash().equals(blocoAtual.calcularHash())) {
                System.out.println("ERRO: Hash invalido no bloco " + i);
                return false;
            }

            // Verificacao 2: encadeamento com bloco anterior
            if (!blocoAtual.getHashAnterior().equals(blocoAnterior.getHash())) {
                System.out.println("ERRO: Encadeamento quebrado no bloco " + i);
                return false;
            }

            // Verificacao 3: hash atende a dificuldade
            if (!blocoAtual.getHash().startsWith(prefixoAlvo)) {
                System.out.println("ERRO: PoW invalido no bloco " + i);
                return false;
            }
        }

        System.out.println("Blockchain valida! (" + cadeia.size() + " blocos)");
        return true;
    }

    // Getters

    public List<Bloco> getCadeia() {
        return cadeia;
    }

    public int getDificuldade() {
        return dificuldade;
    }
}
