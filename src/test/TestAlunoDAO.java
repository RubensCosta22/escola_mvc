package test;

import dao.AlunoDAO;
import model.Aluno;
import java.util.Date;

public class TestAlunoDAO {

    public static void main(String[] args) {
        AlunoDAO dao = new AlunoDAO();

        // Inserir exemplo
        Aluno a = new Aluno();
        a.setIdMatricula(1);
        a.setNmNome("Maria Souza");
        a.setNrRG(123456);
        a.setDsSexo('F');
        a.setDtNasc(new Date());
        a.setNmEndereco("Rua das Flores, 321");
        a.setNrSemestre(2);
        a.setDsStatusAluno("Ativa");
        a.setIdTurma(101);

        dao.inserir(a);

        // Listar
        dao.listar().forEach(aluno
                -> System.out.println(aluno.getNmNome() + " (" + aluno.getIdMatricula() + ")")
        );
    }
}
