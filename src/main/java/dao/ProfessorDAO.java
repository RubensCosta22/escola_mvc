package dao;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import java.util.*;
import model.Professor;

public class ProfessorDAO {

    private Firestore db;

    public ProfessorDAO() {
        this.db = FirebaseConexao.conectar();
    }

    // Inserir professor
    public void inserir(Professor p) {
        try {
            if (db == null) {
                System.err.println("❌ Erro: Firestore não inicializado.");
                return;
            }

            db.collection("professores").add(p);
            System.out.println("✅ Professor inserido com sucesso!");
        } catch (Exception e) {
            System.err.println("❌ Erro ao inserir professor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Atualizar professor
    public void atualizar(String idDocumento, Professor p) {
        try {
            if (db == null) {
                System.err.println("❌ Erro: Firestore não inicializado.");
                return;
            }

            DocumentReference docRef = db.collection("professores").document(idDocumento);
            docRef.set(p);
            System.out.println("✅ Professor atualizado com sucesso!");
        } catch (Exception e) {
            System.err.println("❌ Erro ao atualizar professor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Deletar professor
    public void deletar(String idDocumento) {
        try {
            if (db == null) {
                System.err.println("❌ Erro: Firestore não inicializado.");
                return;
            }

            db.collection("professores").document(idDocumento).delete();
            System.out.println("🗑️ Professor removido com sucesso!");
        } catch (Exception e) {
            System.err.println("❌ Erro ao deletar professor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Buscar professor por ID (documento do Firestore)
    public Professor buscarPorId(String idDocumento) {
        try {
            DocumentSnapshot doc = db.collection("professores").document(idDocumento).get().get();
            if (doc.exists()) {
                return doc.toObject(Professor.class);
            }
        } catch (Exception e) {
            System.err.println("❌ Erro ao buscar professor: " + e.getMessage());
        }
        return null;
    }

    // Listar todos os professores
    public List<Professor> listar() {
        List<Professor> professores = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = db.collection("professores").get();
            for (QueryDocumentSnapshot doc : future.get().getDocuments()) {
                professores.add(doc.toObject(Professor.class));
            }
        } catch (Exception e) {
            System.err.println("❌ Erro ao listar professores: " + e.getMessage());
        }
        return professores;
    }
}
