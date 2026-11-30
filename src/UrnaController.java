import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class UrnaController {
    private TelaUrna tela;
    private List<Candidato> candidatos;
    private String cargoAtual;
    private Firestore db;

    public UrnaController(TelaUrna tela) {
        this.tela = tela;
        conectarFirebase(); // Tenta conectar ao banco

        candidatos = new ArrayList<>();
        candidatos.add(new Candidato(12345, "Zé da Silva (Vereador)", "Vereador"));
        candidatos.add(new Candidato(54321, "Maria Souza (Vereadora)", "Vereador"));
        candidatos.add(new Candidato(12, "João Prefeito", "Prefeito"));
        candidatos.add(new Candidato(34, "Ana Canditada", "Prefeito"));
    }

    private void conectarFirebase() {
        try {
            // Procura o arquivo na pasta resources que ensinamos o IntelliJ a reconhecer
            InputStream serviceAccount = getClass().getClassLoader().getResourceAsStream("serviceAccountKey.json");

            if (serviceAccount == null) {
                System.out.println("AVISO: serviceAccountKey.json nao encontrado. Rodando sem Firebase.");
                return; // O sistema continua funcionando sem o banco (Modo Offline)
            }

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
            }

            this.db = FirestoreClient.getFirestore();
            System.out.println("Firebase conectado com sucesso!");
        } catch (Exception e) {
            System.out.println("AVISO: Falha ao conectar no Firebase. Rodando sem banco.");
        }
    }

    public void iniciarVotacao() {
        this.cargoAtual = "Vereador";
        tela.mostrarTelaVotacao(cargoAtual);
    }

    public void confirmarVoto(int numeroDigitado) {
        Voto novoVoto = new Voto(cargoAtual, String.valueOf(numeroDigitado));

        // Salva no banco em uma Thread separada para não travar a tela do Celeron
        if (db != null) {
            new Thread(() -> {
                try {
                    db.collection("votos").add(novoVoto).get();
                    System.out.println("Voto salvo na nuvem!");
                } catch (Exception e) {
                    System.out.println("Erro ao salvar na nuvem.");
                }
            }).start();
        }

        // Muda a tela
        if (cargoAtual.equals("Vereador")) {
            this.cargoAtual = "Prefeito";
            tela.mostrarTelaVotacao(cargoAtual);
        } else {
            tela.mostrarTelaFim();
        }
    }

    public Candidato buscarCandidato(int numero) {
        for (Candidato c : candidatos) {
            if (c.numero == numero && c.cargo.equals(cargoAtual)) {
                return c;
            }
        }
        return null;
    }

    public void proximoEleitor() {
        tela.mostrarTelaInicial();
    }
}