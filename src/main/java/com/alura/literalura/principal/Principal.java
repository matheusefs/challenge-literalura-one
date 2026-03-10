package com.literalura.literalura.principal;

import com.literalura.literalura.dto.DadosLivro;
import com.literalura.literalura.dto.DadosResposta;
import com.literalura.literalura.model.Autor;
import com.literalura.literalura.model.Livro;
import com.literalura.literalura.repository.AutorRepository;
import com.literalura.literalura.repository.LivroRepository;
import com.literalura.literalura.service.ConsumoApi;
import com.literalura.literalura.service.ConverteDados;

import java.util.List;
import java.util.Scanner;

public class Principal {

    private static final String URL_BASE = "https://gutendex.com/books/?search=";

    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();

    private LivroRepository livroRepository;
    private AutorRepository autorRepository;

    public Principal(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public void exibeMenu() {
        int opcao = -1;

        while (opcao != 0) {
            String menu = """
                    \n=============================
                    🔖 BEM-VINDO AO LITERALURA
                    =============================
                    1 - Buscar livro por título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em determinado ano
                    5 - Listar livros em português
                    6 - Exibir quantidade de livros por idioma
                    0 - Sair
                    =============================
                    Escolha uma opção:
                    """;

            System.out.println(menu);

            try {
                opcao = Integer.parseInt(leitura.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Opção inválida! Digite um número.");
                continue;
            }

            switch (opcao) {
                case 1 -> buscarLivroPorTitulo();
                case 2 -> listarLivrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 4 -> listarAutoresVivosNoAno();
                case 5 -> listarLivrosPorIdioma("pt");
                case 6 -> exibirQuantidadePorIdioma();
                case 0 -> System.out.println("\n👋 Encerrando o LiterAlura. Até logo!");
                default -> System.out.println("❌ Opção inválida! Tente novamente.");
            }
        }
    }

    // ================================
    // 1 - Buscar livro por título
    // ================================
    private void buscarLivroPorTitulo() {
        System.out.println("\nDigite o título do livro que deseja buscar:");
        String titulo = leitura.nextLine();

        if (livroRepository.existsByTitulo(titulo)) {
            System.out.println("⚠️ Este livro já está registrado no banco de dados!");
            return;
        }

        String url = URL_BASE + titulo.replace(" ", "+");
        String json = consumo.obterDados(url);
        DadosResposta resposta = conversor.obterDados(json, DadosResposta.class);

        if (resposta.resultados().isEmpty()) {
            System.out.println("❌ Nenhum livro encontrado com esse título.");
            return;
        }

        DadosLivro dadosLivro = resposta.resultados().get(0);

        if (dadosLivro.autores().isEmpty()) {
            System.out.println("❌ Livro encontrado mas sem autor registrado.");
            return;
        }

        var dadosAutor = dadosLivro.autores().get(0);

        // Verifica se autor já existe no banco
        Autor autor;
        if (autorRepository.existsByNome(dadosAutor.nome())) {
            autor = autorRepository.findByNome(dadosAutor.nome());
        } else {
            autor = new Autor(dadosAutor.nome(), dadosAutor.anoNascimento(), dadosAutor.anoFalecimento());
            autorRepository.save(autor);
        }

        // Pega o primeiro idioma
        String idioma = dadosLivro.idiomas().isEmpty() ? "desconhecido" : dadosLivro.idiomas().get(0);

        Livro livro = new Livro(dadosLivro.titulo(), idioma, dadosLivro.numeroDownloads(), autor);
        livroRepository.save(livro);

        System.out.println("\n✅ Livro salvo com sucesso!" + livro);
    }

    // ================================
    // 2 - Listar livros registrados
    // ================================
    private void listarLivrosRegistrados() {
        List<Livro> livros = livroRepository.findAll();

        if (livros.isEmpty()) {
            System.out.println("\n⚠️ Nenhum livro registrado ainda.");
            return;
        }

        System.out.println("\n📚 Livros registrados:");
        livros.forEach(System.out::println);
    }

    // ================================
    // 3 - Listar autores registrados
    // ================================
    private void listarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();

        if (autores.isEmpty()) {
            System.out.println("\n⚠️ Nenhum autor registrado ainda.");
            return;
        }

        System.out.println("\n✍️ Autores registrados:");
        autores.forEach(System.out::println);
    }

    // ================================
    // 4 - Listar autores vivos em determinado ano
    // ================================
    private void listarAutoresVivosNoAno() {
        System.out.println("\nDigite o ano para verificar autores vivos:");

        try {
            int ano = Integer.parseInt(leitura.nextLine());
            List<Autor> autores = autorRepository.buscarAutoresVivosNoAno(ano);

            if (autores.isEmpty()) {
                System.out.println("\n⚠️ Nenhum autor vivo encontrado no ano " + ano + ".");
                return;
            }

            System.out.println("\n✍️ Autores vivos em " + ano + ":");
            autores.forEach(System.out::println);

        } catch (NumberFormatException e) {
            System.out.println("❌ Ano inválido! Digite um número.");
        }
    }

    // ================================
    // 5 - Listar livros por idioma
    // ================================
    private void listarLivrosPorIdioma(String idioma) {
        List<Livro> livros = livroRepository.findByIdioma(idioma);

        if (livros.isEmpty()) {
            System.out.println("\n⚠️ Nenhum livro em português encontrado.");
            return;
        }

        System.out.println("\n📚 Livros em português:");
        livros.forEach(System.out::println);
    }

    // ================================
    // 6 - Exibir quantidade por idioma
    // ================================
    private void exibirQuantidadePorIdioma() {
        System.out.println("\n📊 Quantidade de livros por idioma:");
        System.out.println("Português (pt): " + livroRepository.countByIdioma("pt") + " livro(s)");
        System.out.println("Inglês (en): " + livroRepository.countByIdioma("en") + " livro(s)");
        System.out.println("Espanhol (es): " + livroRepository.countByIdioma("es") + " livro(s)");
        System.out.println("Francês (fr): " + livroRepository.countByIdioma("fr") + " livro(s)");
    }
}
