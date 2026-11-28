import java.util.ArrayList;
import java.util.List;

public class UrnaController {
    private TelaUrna tela;
    private List<Candidato> candidatos;
    private List<Voto> votosRegistrados; // Simulando o banco de dados
    private String cargoAtual;

    public UrnaController(TelaUrna tela) {
        this.tela = tela;
        this.votosRegistrados = new ArrayList<>();

        // Cadastrando candidatos fictícios
        candidatos = new ArrayList<>();
        candidatos.add(new Candidato(12345, "Zé da Silva (Vereador)", "Vereador"));
        candidatos.add(new Candidato(54321, "Maria Souza (Vereadora)", "Vereador"));
        candidatos.add(new Candidato(12, "João Prefeito", "Prefeito"));
        candidatos.add(new Candidato(34, "Ana Candidata", "Prefeito"));
    }

    public void iniciarVotacao() {
        this.cargoAtual = "Vereador";
        tela.mostrarTelaVotacao(cargoAtual);
    }

    public void confirmarVoto(int numeroDigitado) {
        // Salva o voto (mesmo que seja nulo)
        votosRegistrados.add(new Voto(numeroDigitado, cargoAtual));
        System.out.println("Voto salvo no sistema: " + numeroDigitado + " para " + cargoAtual);

        // Se acabou de votar para Vereador, vai para Prefeito
        if (cargoAtual.equals("Vereador")) {
            this.cargoAtual = "Prefeito";
            tela.mostrarTelaVotacao(cargoAtual);
        } else {
            // Se acabou de votar para Prefeito, encerra
            tela.mostrarTelaFim();
        }
    }

    public Candidato buscarCandidato(int numero) {
        for (Candidato c : candidatos) {
            if (c.numero == numero && c.cargo.equals(cargoAtual)) {
                return c;
            }
        }
        return null; // Voto nulo
    }

    // Método para o botão "Próximo Eleitor" na tela final
    public void proximoEleitor() {
        tela.mostrarTelaInicial();
    }
}