package dao;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import model.Aluno;
import model.Conexao;
import java.util.*;
import java.util.concurrent.ExecutionException;

public class AlunoDAO {

    private Firestore db = FirebaseConexao.conectar();

    // Inserir aluno
    public void inserir(Aluno a) {
        try {
            db.collection("alunos")
                    .document(String.valueOf(a.getIdMatricula()))
                    .set(a)
                    .get();
            System.out.println("✅ Aluno inserido no Firestore: " + a.getNmNome());
        } catch (Exception e) {
            System.out.println("❌ Erro ao inserir aluno: " + e.getMessage());
        }
    }

    // Listar alunos
    public List<Aluno> listar() {
        List<Aluno> lista = new ArrayList<>();
        try {
            ApiFuture<QuerySnapshot> future = db.collection("alunos").get();
            for (QueryDocumentSnapshot doc : future.get().getDocuments()) {
                lista.add(doc.toObject(Aluno.class));
            }
        } catch (Exception e) {
            System.out.println("❌ Erro ao listar alunos: " + e.getMessage());
        }
        return lista;
    }

    // Buscar por ID
    public Aluno buscarPorId(int idMatricula) {
        try {
            DocumentSnapshot doc = db.collection("alunos")
                    .document(String.valueOf(idMatricula))
                    .get()
                    .get();
            if (doc.exists()) {
                return doc.toObject(Aluno.class);
            }
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("❌ Erro ao buscar aluno: " + e.getMessage());
        }
        return null;
    }

    // Atualizar
    public void atualizar(Aluno a) {
        try {
            db.collection("alunos")
                    .document(String.valueOf(a.getIdMatricula()))
                    .set(a)
                    .get();
            System.out.println("✏️ Aluno atualizado: " + a.getNmNome());
        } catch (Exception e) {
            System.out.println("❌ Erro ao atualizar aluno: " + e.getMessage());
        }
    }

    // Deletar
    public void deletar(int idMatricula) {
        try {
            db.collection("alunos")
                    .document(String.valueOf(idMatricula))
                    .delete()
                    .get();
            System.out.println("🗑️ Aluno excluído: " + idMatricula);
        } catch (Exception e) {
            System.out.println("❌ Erro ao excluir aluno: " + e.getMessage());
        }
    }
}
