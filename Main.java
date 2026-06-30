/**
 * Classe Main — Passo 4: Exemplo Completo de Uso
 *
 * Demonstra o fluxo completo de operacao da blockchain:
 * criacao, adicao de transacoes, mineracao e validacao.
 */
public class Main {

    public static void main(String[] args) {

        // Criando a blockchain com dificuldade 4
        Blockchain bc = new Blockchain(4);

        // Adicionando transacoes ao pool de pendentes
        bc.adicionarTransacao("Alice", "Bob", 10.0);
        bc.adicionarTransacao("Bob", "Carlos", 5.5);
        bc.adicionarTransacao("Carlos", "Diana", 3.0);

        // Minerando o primeiro bloco de transacoes
        Bloco bloco1 = bc.minerar("Minerador_01");

        // Adicionando mais transacoes
        bc.adicionarTransacao("Diana", "Eva", 2.0);
        bc.adicionarTransacao("Eva", "Alice", 1.5);

        // Minerando o segundo bloco
        Bloco bloco2 = bc.minerar("Minerador_01");

        // Validando a integridade de toda a cadeia
        System.out.println("\n--- Validacao ---");
        bc.validarCadeia();

        // Exibindo a cadeia completa
        System.out.println("\n--- Cadeia Completa ---");
        for (Bloco bloco : bc.getCadeia()) {
            System.out.println("\nBloco #" + bloco.getIndice() + ":");
            System.out.println("  Timestamp: " + bloco.getTimestamp());
            System.out.println("  Hash: " + bloco.getHash());
            System.out.println("  Hash Anterior: " + bloco.getHashAnterior().substring(0, 20) + "...");
            System.out.println("  Nonce: " + bloco.getNonce());
            System.out.println("  Transacoes: " + bloco.getTransacoes().size());
            for (Transacao tx : bloco.getTransacoes()) {
                System.out.println("    " + tx);
            }
        }

        // Tentativa de adulteracao (demonstracao)
        System.out.println("\n--- Simulacao de Adulteracao ---");
        bc.getCadeia().get(1).getTransacoes().get(0).setValor(999.0);
        System.out.println("Transacao adulterada no bloco #1");
        bc.validarCadeia(); // Deve retornar ERRO
    }
}
