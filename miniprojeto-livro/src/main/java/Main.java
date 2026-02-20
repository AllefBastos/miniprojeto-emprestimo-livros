import exceptions.LivroIndisponivelException;
import model.Aluno;
import model.Livro;
import model.Professor;
import model.Usuario;
import service.BibliotecaService;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Livro livro1 = new Livro("GOT - Gelo e Fogo", "RR. Martin");
        Livro livro2 = new Livro("Java Básico", "Autor A");
        Livro livro3 = new Livro("POO Avançado", "Autor B");

        List<Livro> listaLivros = new ArrayList<>();

        listaLivros.add(livro1);
        listaLivros.add(livro2);
        listaLivros.add(livro3);

        BibliotecaService biblioteca = new BibliotecaService(listaLivros);

        Usuario aluno = new Aluno("Allef", "allef@email.com");
        Usuario professor = new Professor("Maria", "maria@email.com");

        biblioteca.listarLivrosDisponiveis();

        try {
            biblioteca.emprestarLivro(livro1, aluno);
            biblioteca.emprestarLivro(livro1, professor);
        } catch (LivroIndisponivelException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        biblioteca.devolverLivro(livro1);

        biblioteca.listarLivrosDisponiveis();

    }
}
