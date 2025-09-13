package br.unipar.devbackend.cadastroaluno;

import br.unipar.devbackend.cadastroaluno.dao.AlunoDAO;
import br.unipar.devbackend.cadastroaluno.dao.EnderecoDAO;
import br.unipar.devbackend.cadastroaluno.model.Aluno;
import br.unipar.devbackend.cadastroaluno.model.Endereco;
import br.unipar.devbackend.cadastroaluno.service.ViaCepService;
import br.unipar.devbackend.cadastroaluno.util.EntityManagerUtil;
import jakarta.xml.bind.JAXBException;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class MainAtividade {

    public static void main(String[] args) throws JAXBException, IOException {

        Scanner s = new Scanner(System.in);
        System.out.println("Digite seu CEP: ");
        String cep = s.nextLine();

        System.out.println("Você digitou o cep: " + cep);

        EntityManagerUtil.getEmf();

        EnderecoDAO endDAO = new EnderecoDAO(EntityManagerUtil.getEntityManager());
        List<Endereco> enderecosList = endDAO.findByCep(cep);

        if (enderecosList.isEmpty()) {
            System.out.println("Cep não existe no banco de dados");

            Endereco novoEndereco = ViaCepService.consultaAPI(cep);
            System.out.println("Endereço retornado pela API ViaCEP:");
            System.out.println(novoEndereco.toString());

            novoEndereco.setDataCadastro(LocalDateTime.now());

            EnderecoDAO endNovoDAO =  new EnderecoDAO(EntityManagerUtil.getEntityManager());
            endNovoDAO.inserirEndereco(novoEndereco);

        } else {
            System.out.println("CEP encontrado!");

            System.out.println("Vamos cadastrar um novo aluno para esse endereço!");
            Aluno aluno = new Aluno();
            System.out.println("Digite o nome do aluno");
            aluno.setNome(s.nextLine());
            System.out.println("Digite o RA do aluno");
            aluno.setRa(s.nextLine());
            System.out.println("Digite o telefone do aluno");
            aluno.setTelefone(s.nextLine());
            System.out.println("Digite o email do aluno");
            aluno.setEmail(s.nextLine());
            System.out.println("Digite a data de nascimento do aluno");
            aluno.setData_nasc(new java.util.Date(s.nextLine()));

            AlunoDAO aluDAO = new AlunoDAO(EntityManagerUtil.getEntityManager());
            aluDAO.inserirAluno(aluno);

            for (Endereco endereco : enderecosList) { //foreach - ele percorre toda a lista
                EnderecoDAO enderecoDAO = new EnderecoDAO(EntityManagerUtil.getEntityManager());

                endereco.setAluno(aluno);
                enderecoDAO.editarEndereco(endereco);

            }




        }

        EntityManagerUtil.closeEntityManagerFactory();

    }

}
