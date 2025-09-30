import java.util.Scanner;
import java.util.ArrayList;
public class Biblioteca {
    static ArrayList<Membro> membros = new ArrayList<>();
    static ArrayList<ItemAcervo> acervo = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar Membro");
            System.out.println("2 - Cadastrar Livro");
            System.out.println("3 - Cadastrar Revista");
            System.out.println("4 - Cadastrar Mídia Digital");
            System.out.println("5 - Exibir Acervo");
            System.out.println("6 - Reservar Item");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();  // Consumir a quebra de linha

            switch (opcao) {
                case 1:
                    cadastrarMembro();
                    break;
                case 2:
                    cadastrarLivro();
                    break;
                case 3:
                    cadastrarRevista();
                    break;
                case 4:
                    cadastrarMidiaDigital();
                    break;
                case 5:
                    exibirAcervo();
                    break;
                case 6:
                    reservarItem();
                    break;
                case 7:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 7);
    }

    // Cadastrar Membro
    private static void cadastrarMembro() {
        System.out.print("Digite o nome do membro: ");
        String nome = scanner.nextLine();
        System.out.print("Digite o ID do membro: ");
        int id = scanner.nextInt();
        scanner.nextLine();  // Consumir a quebra de linha
        membros.add(new Membro(nome, id));
        System.out.println("Membro cadastrado com sucesso!");
    }

    // Cadastrar Livro
    private static void cadastrarLivro() {
        System.out.print("Digite o título do livro: ");
        String titulo = scanner.nextLine();
        System.out.print("Digite o autor do livro: ");
        String autor = scanner.nextLine();
        System.out.print("Digite o número de páginas do livro: ");
        int paginas = scanner.nextInt();
        scanner.nextLine();  // Consumir a quebra de linha
        acervo.add(new Livro(titulo, autor, paginas));
        System.out.println("Livro cadastrado com sucesso!");
    }

    // Cadastrar Revista
    private static void cadastrarRevista() {
        System.out.print("Digite o título da revista: ");
        String titulo = scanner.nextLine();
        System.out.print("Digite o autor da revista: ");
        String autor = scanner.nextLine();
        System.out.print("Digite a edição da revista: ");
        int edicao = scanner.nextInt();
        scanner.nextLine();  // Consumir a quebra de linha
        acervo.add(new Revista(titulo, autor, edicao));
        System.out.println("Revista cadastrada com sucesso!");
    }

    // Cadastrar Mídia Digital
    private static void cadastrarMidiaDigital() {
        System.out.print("Digite o título da mídia digital: ");
        String titulo = scanner.nextLine();
        System.out.print("Digite o autor da mídia digital: ");
        String autor = scanner.nextLine();
        System.out.print("Digite o formato da mídia digital: ");
        String formato = scanner.nextLine();
        acervo.add(new MidiaDigital(titulo, autor, formato));
        System.out.println("Mídia Digital cadastrada com sucesso!");
    }

    // Exibir Acervo
    private static void exibirAcervo() {
        System.out.println("\n=== ACERVO ===");
        for (ItemAcervo item : acervo) {
            item.exibirFichaCatalografica();
            System.out.println("-------------------");
        }
    }

    // Reservar Item
    private static void reservarItem() {
        System.out.println("\nEscolha um item para reservar (Digite o número correspondente):");
        for (int i = 0; i < acervo.size(); i++) {
            System.out.println((i + 1) + " - " + acervo.get(i).titulo);
        }
        int opcao = scanner.nextInt();
        if (opcao > 0 && opcao <= acervo.size()) {
            ItemAcervo item = acervo.get(opcao - 1);
            if (item instanceof Reservavel) {
                ((Reservavel) item).reservar();
            } else {
                System.out.println("Este item não pode ser reservado.");
            }
        } else {
            System.out.println("Opção inválida.");
        }
    }
}