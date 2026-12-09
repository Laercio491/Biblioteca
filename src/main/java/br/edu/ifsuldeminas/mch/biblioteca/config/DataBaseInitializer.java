package br.edu.ifsuldeminas.mch.biblioteca.config;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import br.edu.ifsuldeminas.mch.biblioteca.model.Categoria;
import br.edu.ifsuldeminas.mch.biblioteca.model.Livro;
import br.edu.ifsuldeminas.mch.biblioteca.model.Usuario;
import br.edu.ifsuldeminas.mch.biblioteca.model.Emprestimo;
import br.edu.ifsuldeminas.mch.biblioteca.model.Funcionario;

import br.edu.ifsuldeminas.mch.biblioteca.repos.CategoriaRepository;
import br.edu.ifsuldeminas.mch.biblioteca.repos.LivroRepository;
import br.edu.ifsuldeminas.mch.biblioteca.repos.UsuarioRepository;
import br.edu.ifsuldeminas.mch.biblioteca.repos.EmprestimoRepository;
import br.edu.ifsuldeminas.mch.biblioteca.repos.FuncionarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.transaction.Transactional;

@Component
@Transactional
public class DataBaseInitializer implements CommandLineRunner {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        // Criando o funcionario inicial para acesso administrativo
        if (!funcionarioRepository.existsByEmail("admin@biblioteca.com")) {
            Funcionario funcionario = new Funcionario();
            funcionario.setNome("Administrador da Biblioteca");
            funcionario.setCpf("00000000000");
            funcionario.setEmail("admin@biblioteca.com");
            funcionario.setSenha(passwordEncoder.encode("admin123"));
            funcionario.setCargo("Administrador");
            funcionarioRepository.save(funcionario);
        }

        // Criando categorias
        if (categoriaRepository.count() == 0) {

            Categoria informatica = new Categoria();
            informatica.setNome("Informatica");
            informatica.setDescricao("Livros sobre computadores e programação");
            informatica.setCodigo(101);
            informatica.setOrdem(1);

            Categoria literatura = new Categoria();
            literatura.setNome("Literatura");
            literatura.setDescricao("Livros de romances e literatura brasileira");
            literatura.setCodigo(102);
            literatura.setOrdem(2);

            Categoria ciencias = new Categoria();
            ciencias.setNome("Ciências");
            ciencias.setDescricao("Livros sobre ciência e conhecimentos gerais");
            ciencias.setCodigo(103);
            ciencias.setOrdem(3);

            categoriaRepository.saveAll(List.of(informatica, literatura, ciencias));
        }

        // Criando usuários
        if (usuarioRepository.count() == 0) {

            Usuario laercio = new Usuario();
            laercio.setNome("Laércio Antônio");
            laercio.setCpf("12345678900");
            laercio.setEmail("laercio@gmail.com");
            laercio.setTelefone("(35)99999-1111");
            laercio.setEndereco("Rua das Flores, Machado");

            Usuario maria = new Usuario();
            maria.setNome("Maria Silva");
            maria.setCpf("98765432100");
            maria.setEmail("maria@gmail.com");
            maria.setTelefone("(35)99999-2222");
            maria.setEndereco("Rua São Paulo, Machado");

            Usuario flavio = new Usuario();
            flavio.setNome("Flávio Souza");
            flavio.setCpf("11122233344");
            flavio.setEmail("flavio@gmail.com");
            flavio.setTelefone("(35)99999-3333");
            flavio.setEndereco("Rua Minas Gerais, Alfenas");

            usuarioRepository.saveAll(List.of(laercio, maria, flavio));
        }

        // Buscando categorias cadastradas
        List<Categoria> categorias = categoriaRepository.findAll();

        // Criando livros
        if (livroRepository.count() == 0 && categorias.size() >= 3) {

            Livro livro1 = new Livro();
            livro1.setTitulo("Java: Como Programar");
            livro1.setAutor("Paul Deitel");
            livro1.setIsbn("9788543025009");
            livro1.setEditora("Pearson");
            livro1.setAnoPublicacao(2017);
            livro1.setQuantidade(5);
            livro1.setCategoria(categorias.get(0));

            Livro livro2 = new Livro();
            livro2.setTitulo("Dom Casmurro");
            livro2.setAutor("Machado de Assis");
            livro2.setIsbn("9788525406958");
            livro2.setEditora("Ãtica");
            livro2.setAnoPublicacao(1899);
            livro2.setQuantidade(3);
            livro2.setCategoria(categorias.get(1));

            Livro livro3 = new Livro();
            livro3.setTitulo("Uma Breve História do Tempo");
            livro3.setAutor("Stephen Hawking");
            livro3.setIsbn("9788521201442");
            livro3.setEditora("Intrinseca");
            livro3.setAnoPublicacao(1988);
            livro3.setQuantidade(4);
            livro3.setCategoria(categorias.get(2));

            livroRepository.saveAll(List.of(livro1, livro2, livro3));
        }

        // Buscando usuÃ¡rios e livros cadastrados
        List<Usuario> usuarios = usuarioRepository.findAll();
        List<Livro> livros = livroRepository.findAll();

        // Criando emprÃ©stimos
        if (emprestimoRepository.count() == 0
                && usuarios.size() >= 3
                && livros.size() >= 3) {

            Emprestimo emprestimo1 = new Emprestimo();
            emprestimo1.setDataEmprestimo(LocalDate.now().minusDays(5));
            emprestimo1.setDataDevolucao(LocalDate.now().plusDays(10));
            emprestimo1.setStatus("Em andamento");
            emprestimo1.setUsuario(usuarios.get(0));
            emprestimo1.setLivro(livros.get(0));

            Emprestimo emprestimo2 = new Emprestimo();
            emprestimo2.setDataEmprestimo(LocalDate.now().minusDays(15));
            emprestimo2.setDataDevolucao(LocalDate.now().minusDays(5));
            emprestimo2.setStatus("Devolvido");
            emprestimo2.setUsuario(usuarios.get(1));
            emprestimo2.setLivro(livros.get(1));

            Emprestimo emprestimo3 = new Emprestimo();
            emprestimo3.setDataEmprestimo(LocalDate.now().minusDays(2));
            emprestimo3.setDataDevolucao(LocalDate.now().plusDays(13));
            emprestimo3.setStatus("Em andamento");
            emprestimo3.setUsuario(usuarios.get(2));
            emprestimo3.setLivro(livros.get(2));

            emprestimoRepository.saveAll(
                    List.of(emprestimo1, emprestimo2, emprestimo3)
            );
        }

        // Exibindo os dados cadastrados no console
        System.out.println("===== DADOS DA BIBLIOTECA =====");
        System.out.println("Acesso inicial: admin@biblioteca.com / admin123 (altere a senha apos o primeiro acesso)");

        for (Categoria categoria : categoriaRepository.findAll()) {
            System.out.println("Categoria: " + categoria.getNome());
        }

        for (Livro livro : livroRepository.findAll()) {
            System.out.println(
                    "Livro: " + livro.getTitulo()
                    + " | Categoria: " + livro.getCategoria().getNome()
            );
        }

        for (Usuario usuario : usuarioRepository.findAll()) {
            System.out.println(
                    "Usuário: " + usuario.getNome()
                    + " | Email: " + usuario.getEmail()
            );
        }

        for (Emprestimo emprestimo : emprestimoRepository.findAll()) {
            System.out.println(
                    "Emprestimo: " + emprestimo.getLivro().getTitulo()
                    + " | Usuário: " + emprestimo.getUsuario().getNome()
                    + " | Status: " + emprestimo.getStatus()
            );
        }

        System.out.println("===============================");
    }
}
