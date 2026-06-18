import java.util.Scanner;

public class Morty {

    private String nome;
    private int fome;
    private int felicidade;
    private int cansaco;
    private int idade;

    public Morty(String nome) {
        this.nome = nome;
        this.fome = 20;
        this.felicidade = 80;
        this.cansaco = 0;
        this.idade = 0;
    }

    public void alimentar() {
        fome -= 20;
        if (fome < 0) fome = 0;
        System.out.println(nome + " foi alimentado!");
    }

    public void brincar() {
        felicidade += 15;
        if (felicidade > 100) felicidade = 100;
        cansaco += 20;
        System.out.println(nome + " brincou!");
    }

    public void descansar(int horas) {
        int reducao = (int) (cansaco * (horas / 8.0));
        cansaco -= reducao;
        if (cansaco < 0) cansaco = 0;
        System.out.println(nome + " descansou por " + horas + " hora(s)!");
    }

    public void passarTempo() {
        fome += 3;
        if (fome > 100) fome = 100;
        felicidade -= 3;
        if (felicidade < 0) felicidade = 0;
        cansaco += 10;
        if (cansaco > 100) cansaco = 100;
        idade += 1;
    }

    public void verificarStatus() {
        System.out.println("\n--- Status de " + nome + " ---");
        System.out.println("Idade:       " + idade);
        System.out.println("Fome:        " + fome);
        System.out.println("Felicidade:  " + felicidade);
        System.out.println("Cansaço:     " + cansaco);
        System.out.println("----------------------------\n");
    }

    public boolean perdeu() {
        if (fome >= 100) {
            System.out.println(nome + " morreu de fome. Você perdeu!");
            return true;
        }
        if (cansaco >= 100) {
            System.out.println(nome + " ficou exausto demais. Você perdeu!");
            return true;
        }
        if (felicidade <= 0) {
            System.out.println(nome + " ficou muito triste. Você perdeu!");
            return true;
        }
        return false;
    }

    public boolean ganhou() {
        return idade >= 50;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Morty");
        System.out.println("Um alien quadrado vermelho cheio de personalidade.\n");

        System.out.print("Digite o nome do seu pet: ");
        String nome = scanner.nextLine();

        Morty pet = new Morty(nome);

        System.out.println("\nBem-vindo, " + nome + "!\n");

        while (true) {
            pet.passarTempo();

            if (pet.perdeu()) break;

            if (pet.ganhou()) {
                System.out.println(nome + " chegou à idade 50. Você venceu!");
                break;
            }

            pet.verificarStatus();

            System.out.println("O que você quer fazer?");
            System.out.println("1 - Alimentar");
            System.out.println("2 - Brincar");
            System.out.println("3 - Descansar");
            System.out.println("4 - Verificar status");
            System.out.print("Escolha: ");

            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    pet.alimentar();
                    break;
                case 2:
                    pet.brincar();
                    break;
                case 3:
                    System.out.print("Por quantas horas? (máx 8): ");
                    int horas = scanner.nextInt();
                    if (horas < 1) horas = 1;
                    if (horas > 8) horas = 8;
                    pet.descansar(horas);
                    break;
                case 4:
                    pet.verificarStatus();
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}
