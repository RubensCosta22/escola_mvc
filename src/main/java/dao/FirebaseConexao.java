package dao;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import model.Conexao;
import com.google.firebase.FirebaseOptions;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import java.io.InputStream;
// Adicionar esta importação para logs de erro mais claros
import java.io.IOException;

public class FirebaseConexao {

    private static Firestore db;

    public static Firestore conectar() {
        if (db != null) {
            return db;
        }

        try {
            // ✅ CORREÇÃO FINAL: Usa getResourceAsStream com a barra (/) 
            // para acessar a raiz do classpath (src/main/resources)
            InputStream serviceAccount = FirebaseConexao.class
                    .getClassLoader()
                    .getResourceAsStream("firebase-key.json"); // Removendo a barra aqui é mais robusto quando usado com getClassLoader

            if (serviceAccount == null) {
                // Se o arquivo não for encontrado, ele lança uma exceção aqui
                throw new IOException("Arquivo de credenciais 'firebase-key.json' não encontrado. Verifique se ele está em 'src/main/resources/'.");
            }

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
                System.out.println("✅ Firebase inicializado com sucesso!");
            }

            db = FirestoreClient.getFirestore();
            System.out.println("✅ Conexão Firestore estabelecida.");
            return db;

        } catch (Exception e) {
            // Este erro é acionado se o arquivo não for encontrado ou se houver erro de IO
            System.err.println("❌ Erro ao conectar Firebase: " + e.getMessage());
            e.printStackTrace();
            return null; // Retorna nulo, o que causa o erro no AlunoDAO
        }
    }
}
