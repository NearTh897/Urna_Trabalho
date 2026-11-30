import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import java.io.FileInputStream;

public class FirebaseConfig {
    public static Firestore db;

    public static void inicializar() {
        try {
            FileInputStream serviceAccount = new FileInputStream("caminho/para/serviceAccountKey.json");

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            FirebaseApp.initializeApp(options);
            db = FirestoreClient.getFirestore();
            System.out.println("Conexão com o Firestore estabelecida com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
