package br.unipar.devbackend.cadastroaluno.dao;

import br.unipar.devbackend.cadastroaluno.model.Aluno;
import jakarta.persistence.EntityManager;

import java.util.List;

public class AlunoDAO {

    //metodos de crud
    //create (x) / read (x) / update (x) / delete (x)

    EntityManager em;

    public AlunoDAO(EntityManager em) {this.em = em;}

    public List FindAll(){
        return em.createQuery("select a from Aluno a, Aluno.class")
                .getResultList();
    }

    public Aluno findByRA(String ra) {
        return em.createQuery("SELECT a FROM Aluno a WHERE a.ra = :ra", Aluno.class)
                .setParameter("ra", ra).getSingleResult();
    }

    public Aluno findById(Long id){
        return em.find(Aluno.class, id);
    }

    public Aluno inserirAluno (Aluno aluno) {
        try {
            em.getTransaction().begin(); // abrimos a transação com o bd
            em.persist(aluno); // insert - inserindo o aluno no bd
            em.getTransaction().commit(); // confirma que é isso mesmo
            return aluno; // retorna o aluno com ID (gerado no bd)
        } catch (Exception ex) {
            em.getTransaction().rollback(); // desfazer a operação
            System.out.println("Algo de errado não deu certo: " + ex.getMessage());
            return null;
        } finally{
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManager fechado com sucesso!");
            }
        }
    }

    public Aluno editarAluno(Aluno aluno) {
        try {
            em.getTransaction().begin(); // abrimos a transação com o bd
            em.merge(aluno); // update - editando o aluno no bd
            em.getTransaction().commit(); // confirma que é isso mesmo
            return aluno; // retorna o aluno com ID (gerado no bd)
        } catch (Exception ex) {
            em.getTransaction().rollback(); // desfazer a operação
            System.out.println("Algo de errado não deu certo: " + ex.getMessage());
            return null;
        } finally{
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManager fechado com sucesso!");
            }
        }
    }

    public Boolean deletarAluno(Aluno aluno) {
        try {
            em.getTransaction().begin(); // abrimos a transação com o bd
            em.remove(aluno); // delete - remove o aluno no bd
            em.getTransaction().commit(); // confirma que é isso mesmo
            return true; // retorna que deu certo a exclusão
        } catch (Exception ex) {
            em.getTransaction().rollback(); // desfazer a operação
            System.out.println("Algo de errado não deu certo: " + ex.getMessage());
            return false;
        } finally{
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManager fechado com sucesso!");
            }
        }
    }


}
