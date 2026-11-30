import java.util.Scanner;

public class Petshop {
    private static final int CAPACIDADE_MAXIMA_AGUA = 30;
    private static final int CAPACIDADE_MAXIMA_SHAMPOO = 10;
    private static final int CONSUMO_AGUA_BANHO = 10;
    private static final int CONSUMO_SHAMPOO_BANHO = 2;
    private static final int CONSUMO_AGUA_LIMPEZA = 3;
    private static final int CONSUMO_SHAMPOO_LIMPEZA = 1;
    private static final int QUANTIDADE_ABASTECIMENTO = 2;

    private static int litrosAgua = 0;
    private static int litrosShampoo = 0;
    private static boolean temPetNaMaquina = false;
    private static boolean petEstaLimpo = false;
    private static boolean maquinaEstaLimpa = true;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int opcao;
            do {
                exibirMenu();
                opcao = scanner.nextInt();

                switch (opcao) {
                    case 1 -> darBanho();
                    case 2 -> abastecerAgua();
                    case 3 -> abastecerShampoo();
                    case 4 -> verificarNivelAgua();
                    case 5 -> verificarNivelShampoo();
                    case 6 -> verificarPetNaMaquina();
                    case 7 -> colocarPetNaMaquina();
                    case 8 -> retirarPetDaMaquina();
                    case 9 -> limparMaquina();
                    case 0 -> System.out.println("Encerrando o controle do petshop.");
                    default -> System.out.println("Opção inválida. Escolha uma opção do menu.");
                }
            } while (opcao != 0);
        }
    }

    private static void exibirMenu() {
        System.out.println("\n===== Controle de banho do petshop =====");
        System.out.println("1 - Dar banho no pet");
        System.out.println("2 - Abastecer água (2 litros)");
        System.out.println("3 - Abastecer shampoo (2 litros)");
        System.out.println("4 - Verificar nível de água");
        System.out.println("5 - Verificar nível de shampoo");
        System.out.println("6 - Verificar se tem pet na máquina");
        System.out.println("7 - Colocar pet na máquina");
        System.out.println("8 - Retirar pet da máquina");
        System.out.println("9 - Limpar máquina");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void darBanho() {
        if (!temPetNaMaquina) {
            System.out.println("Não há pet na máquina. Coloque um pet antes de iniciar o banho.");
            return;
        }
        if (!maquinaEstaLimpa) {
            System.out.println("A máquina está suja. Limpe-a antes de dar o banho.");
            return;
        }
        if (litrosAgua < CONSUMO_AGUA_BANHO || litrosShampoo < CONSUMO_SHAMPOO_BANHO) {
            System.out.println("Água ou shampoo insuficiente para realizar o banho.");
            return;
        }
        if (petEstaLimpo) {
            System.out.println("Este pet já está limpo.");
            return;
        }

        litrosAgua -= CONSUMO_AGUA_BANHO;
        litrosShampoo -= CONSUMO_SHAMPOO_BANHO;
        petEstaLimpo = true;
        System.out.println("Banho realizado! Foram utilizados 10 litros de água e 2 litros de shampoo.");
    }

    private static void abastecerAgua() {
        if (litrosAgua + QUANTIDADE_ABASTECIMENTO > CAPACIDADE_MAXIMA_AGUA) {
            System.out.printf("Abastecimento não realizado. A capacidade máxima é de %d litros de água.%n",
                    CAPACIDADE_MAXIMA_AGUA);
            return;
        }
        litrosAgua += QUANTIDADE_ABASTECIMENTO;
        System.out.printf("Foram adicionados 2 litros de água. Nível atual: %d litros.%n", litrosAgua);
    }

    private static void abastecerShampoo() {
        if (litrosShampoo + QUANTIDADE_ABASTECIMENTO > CAPACIDADE_MAXIMA_SHAMPOO) {
            System.out.printf("Abastecimento não realizado. A capacidade máxima é de %d litros de shampoo.%n",
                    CAPACIDADE_MAXIMA_SHAMPOO);
            return;
        }
        litrosShampoo += QUANTIDADE_ABASTECIMENTO;
        System.out.printf("Foram adicionados 2 litros de shampoo. Nível atual: %d litros.%n", litrosShampoo);
    }

    private static void verificarNivelAgua() {
        System.out.printf("Nível de água: %d/%d litros.%n", litrosAgua, CAPACIDADE_MAXIMA_AGUA);
    }

    private static void verificarNivelShampoo() {
        System.out.printf("Nível de shampoo: %d/%d litros.%n", litrosShampoo, CAPACIDADE_MAXIMA_SHAMPOO);
    }

    private static void verificarPetNaMaquina() {
        System.out.println(temPetNaMaquina ? "Há um pet na máquina." : "A máquina está vazia.");
    }

    private static void colocarPetNaMaquina() {
        if (temPetNaMaquina) {
            System.out.println("A máquina já contém um pet. Só é permitido um pet por vez.");
        } else if (!maquinaEstaLimpa) {
            System.out.println("A máquina está suja. Limpe-a antes de colocar outro pet.");
        } else {
            temPetNaMaquina = true;
            petEstaLimpo = false;
            System.out.println("Pet colocado na máquina.");
        }
    }

    private static void retirarPetDaMaquina() {
        if (!temPetNaMaquina) {
            System.out.println("Não há pet para retirar.");
            return;
        }

        temPetNaMaquina = false;
        if (!petEstaLimpo) {
            maquinaEstaLimpa = false;
            System.out.println("Pet retirado. Como ele não foi limpo, a máquina precisa ser limpa antes de receber outro pet.");
        } else {
            System.out.println("Pet limpo retirado da máquina.");
        }
        petEstaLimpo = false;
    }

    private static void limparMaquina() {
        if (temPetNaMaquina) {
            System.out.println("Retire o pet antes de limpar a máquina.");
            return;
        }
        if (maquinaEstaLimpa) {
            System.out.println("A máquina já está limpa.");
            return;
        }
        if (litrosAgua < CONSUMO_AGUA_LIMPEZA || litrosShampoo < CONSUMO_SHAMPOO_LIMPEZA) {
            System.out.println("Água ou shampoo insuficiente para limpar a máquina. São necessários 3 litros de água e 1 litro de shampoo.");
            return;
        }

        litrosAgua -= CONSUMO_AGUA_LIMPEZA;
        litrosShampoo -= CONSUMO_SHAMPOO_LIMPEZA;
        maquinaEstaLimpa = true;
        System.out.println("Máquina limpa! Foram utilizados 3 litros de água e 1 litro de shampoo.");
    }
}
