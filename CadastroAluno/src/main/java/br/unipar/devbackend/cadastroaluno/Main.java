package br.unipar.devbackend.cadastroaluno;

import br.unipar.devbackend.cadastroaluno.dao.AlunoDAO;
import br.unipar.devbackend.cadastroaluno.model.Aluno;
import br.unipar.devbackend.cadastroaluno.model.Endereco;
import br.unipar.devbackend.cadastroaluno.util.EntityManagerUtil;
import jakarta.persistence.EntityManager;

import java.util.Date;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        EntityManagerUtil.getEmf(); // abrindo o sistema e a conexão com o bd

        Aluno aluno = new Aluno();
        aluno.setNome("Juvenal Amaral");
        aluno.setRa("60004869");
        aluno.setTelefone("(45) 98593-2694");
        aluno.setEmail("jujuama@gmail.com");
        aluno.setData_nasc(new Date("01/09/2007"));

        AlunoDAO alunoDao = // criamos o objeto DAO (Data Access Object) responsável pelas transações com o bd
                new AlunoDAO(EntityManagerUtil.getEntityManager()); // no construtor passamos uma nova EM
        alunoDao.inserirAluno(aluno); // solicitamos que ele insira o novo aluno no bd

        EntityManagerUtil.closeEntityManagerFactory(); // fechando o sistema e a conexão com o bd

    }
}