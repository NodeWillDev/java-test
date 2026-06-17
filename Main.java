import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Repositorio<Livro> repositorio = new Repositorio<>();

        int opcao;

        do {

            System.out.println("\n===== BIBLIOTECA =====");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Listar Livros");
            System.out.println("3 - Ordenar Livros");
            System.out.println("4 - Salvar em Arquivo");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    cadastrarLivro(scanner, repositorio);
                    break;

                case 2:
                    listarLivros(repositorio);
                    break;

                case 3:
                    ordenarLivros(repositorio);
                    break;

                case 4:
                    ArquivoUtil.salvarLivros(
                            repositorio.listar(),
                            "livros.txt");
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void cadastrarLivro(
            Scanner scanner,
            Repositorio<Livro> repositorio) {

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        System.out.print("Autor: ");
        String nomeAutor = scanner.nextLine();

        System.out.println("\nCategorias:");

        CategoriaLivro[] categorias =
                CategoriaLivro.values();

        for (int i = 0; i < categorias.length; i++) {
            System.out.println(
                    (i + 1) + " - " + categorias[i]);
        }

        System.out.print("Escolha: ");
        int categoriaEscolhida =
                scanner.nextInt();

        scanner.nextLine();

        Livro livro = new Livro(
                titulo,
                new Autor(nomeAutor),
                categorias[categoriaEscolhida - 1]
        );

        repositorio.adicionar(livro);

        System.out.println("Livro cadastrado!");
    }

    private static void listarLivros(
            Repositorio<Livro> repositorio) {

        if (repositorio.listar().isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        System.out.println("\n=== LIVROS ===");

        for (Livro livro : repositorio.listar()) {
            livro.exibirInformacoes();
        }
    }

    private static void ordenarLivros(
            Repositorio<Livro> repositorio) {

        Collections.sort(
                repositorio.listar(),
                new Comparator<Livro>() {

                    @Override
                    public int compare(
                            Livro a,
                            Livro b) {

                        return a.getTitulo()
                                .compareToIgnoreCase(
                                        b.getTitulo());
                    }
                });

        System.out.println(
                "Livros ordenados por título.");
    }
}