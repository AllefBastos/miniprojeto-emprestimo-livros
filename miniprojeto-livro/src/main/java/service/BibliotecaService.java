package service;

import exceptions.LivroIndisponivelException;
import model.Livro;
import model.Usuario;

import java.util.List;

public class BibliotecaService {

    private List<Livro> livros;

    public BibliotecaService(List<Livro> livros) {
        this.livros = livros;
    }

    public void listarLivrosDisponiveis() {

        System.out.println("Livros disponíveis:");

        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                System.out.println("- " + livro.getTitulo() + " | " + livro.getAutor());
            }
        }
    }

    public void emprestarLivro(Livro livro, Usuario usuario) throws LivroIndisponivelException {

        if (!livro.isDisponivel()) {
            throw new LivroIndisponivelException(
                    "O livro '" + livro.getTitulo() + "' não está disponível."
            );
        }

        livro.setDisponivel(false);
        System.out.println(usuario.getNome() + " realizou o empréstimo do livro: " + livro.getTitulo());
    }

    public void devolverLivro(Livro livro) {
        livro.setDisponivel(true);
        System.out.println("Livro devolvido: " + livro.getTitulo());
    }
}
