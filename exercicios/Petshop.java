import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        var scan = new Scanner(System.in);
        System.out.println("Olá! Como você gostaria de ser chamado (a)?");
        var apelido = scan.next();
        System.out.printf("Bem vindo ao nosso petshop %s!\n", apelido);
        int litrosAgua = 0;
        int litrosShampoo = 0;
        boolean temPetNaMaquina = false;
        boolean petEstaLimpo = false;
        boolean maquinaEstaLimpa = true;
        boolean maquinaLigada = true;
        do {
            // Menu principal da máquina
            System.out.println("Antes de dar banho no seu pet, é necessário verificar as condições da máquina: ");
            System.out.println("1 - Verificar nível de água");
            System.out.println("2 - Verificar o nível de shampoo");
            System.out.println("3 - Verificar se tem pet na máquina de banho");
            System.out.println("4 - Limpar máquina");
            System.out.println("5 - Continuar para o banho");
            System.out.println("6 - Desligar a máquina");
            var opcao = scan.nextInt();
            if (opcao == 1) {
                // Verificando o nível de água
                scan.nextLine();
                System.out.printf("O nível de água da máquina é de: %s\n", litrosAgua);
                System.out.println("Cada banho realizado irá consumir 10 litros de água");
                if (litrosAgua < 10) {
                    System.out.println("Quantidade de água insuficiente para dar banho no pet. É necessário abastecer a máquina!");
                    System.out.println("A máquina tem capacidade máxima de 30 litros de água");
                    System.out.println("Deseja abastecer a máquina com 2 litros de água? (s/n)");
                    String resposta = scan.nextLine();
                    if (resposta.equals("s") && litrosAgua +2 <= 30) {
                        System.out.println("Ok, abastecendo a máquina com 2 litros de água!");
                        litrosAgua += 2;
                    } else {
                        System.out.println("Abastecimento negado manualmente ou capacidade máxima de água atingida.");
                    }
                } else {
                    System.out.println("A máquina possui água suficiente para o banho. Agora, verifique o nível de shampoo.");
                }
            } else if (opcao == 2) {
                // Verificando o nível de shampoo
                scan.nextLine();
                System.out.printf("Na máquina contém %s litros de shampoo\n", litrosShampoo);
                System.out.println("Cada banho realizado irá consumir 2 litros de shampoo");
                if (litrosShampoo < 2) {
                    System.out.println("Banho impossibilitado. Abasteça a máquina com shampoo!");
                    System.out.println("A máquina tem capacidade máxima de 10 litros de shampoo");
                    System.out.println("Deseja abastecer a máquina com 2 litros de shampoo? (s/n)");
                    String resposta = scan.nextLine();
                    if (resposta.equals("s") && litrosShampoo +2 <= 10) {
                        System.out.println("Ok, abastecendo a máquina com 2 litros de shampoo!");
                        litrosShampoo += 2;
                    } else {
                        System.out.println("Abastecimento negado manualmente ou capacidade máxima de shampoo atingida.");
                    }
                } else {
                    System.out.println("A máquina possui shampoo suficiente para o banho. Agora, verifique se possui um pet no banho");
                }
            } else if (opcao == 3) {
                // Verificar se tem pet na maquina de banho
                scan.nextLine();
                System.out.println("É permitido somente 1 pet por vez na máquina de banho");
                if (temPetNaMaquina) {
                    System.out.println("Para dar banho em seu pet, é necessário tirar o pet atual da máquina");
                    System.out.println("Se o pet for retirado da máquina sem estar limpo, será necessário limpar a máquina para permitir a entrada de outro pet");
                    System.out.printf("O pet que está na máquina está limpo? (%s) Deseja tirar o pet atual da máquina? (s/n)\n", petEstaLimpo);
                    String resposta = scan.nextLine();
                    if (resposta.equals("s")) {
                        System.out.println("Ok. Pet retirado da máquina!");
                        temPetNaMaquina = false;
                        if (!petEstaLimpo) {
                            System.out.println("A máquina de banho foi suja, é necessário limpar a máquina antes de seu uso!");
                            maquinaEstaLimpa = false;
                        }
                    } else {
                        System.out.println("O pet permanecerá na máquina.");
                    }
                } else if (!temPetNaMaquina) {
                    System.out.println("A máquina de banho está vazia. Você pode continuar!");
                }
            } else if (opcao == 4) {
                // Limpar a máquina de banho
                scan.nextLine();
                if (!maquinaEstaLimpa) {
                    System.out.println("É necessário limpar a máquina de banho antes de dar banho em seu pet");
                    System.out.println("A limpeza da máquina irá consumir 3 litros de água e 1 litro de shampoo");
                    System.out.println("Deseja limpar a máquina de banhos? (s/n)");
                    String resposta = scan.nextLine();
                    if (resposta.equals("s") && litrosAgua >= 3 && litrosShampoo >= 1 && !temPetNaMaquina) {
                        litrosAgua -= 3;
                        litrosShampoo -= 1;
                        maquinaEstaLimpa = true;
                        System.out.println("Limpeza na máquina de banhos realizada!");
                    } else {
                        System.out.println("Limpeza da máquina negada manualmente ou quantidade de água e/ou shampoo insuficiente(s)!");
                    }
                } else {
                    System.out.println("A máquina de banhos já está limpa!");
                }
            } else if (opcao == 5) {
                // Continuar para o banho
                scan.nextLine();
                if (litrosAgua >= 10 && litrosShampoo >= 2 && maquinaEstaLimpa && !temPetNaMaquina) {
                    System.out.println("Condições atendidas. Você pode dar banho em seu pet");
                    System.out.println("Agora, coloque seu pet na máquina para darmos um banho nele!");
                    System.out.println("Deseja colocar seu pet na máquina? (s/n)");
                    String resposta = scan.nextLine();
                    if (resposta.equals("s")) {
                        temPetNaMaquina = true;
                        petEstaLimpo = false;
                        System.out.println("Pet colocado na máquina!");
                        System.out.println("Deseja dar um banho em seu pet? (s/n)");
                        String resposta2 = scan.nextLine();
                        if (resposta2.equals("s")) {
                            System.out.println("Dando banho em seu pet");
                            litrosAgua -= 10;
                            litrosShampoo -= 2;
                            System.out.println(".........................");
                            System.out.println("=========================");
                            System.out.println("Banho finalizado!");
                            petEstaLimpo = true;
                            System.out.println("Deseja retirar seu pet da máquina? (s/n)");
                            String resposta1 = scan.nextLine();
                            if (resposta1.equals("s")) {
                                System.out.println("Pet retirado da máquina!");
                                temPetNaMaquina = false;
                                if (!petEstaLimpo) {
                                    System.out.println("A máquina de banho foi suja, é necessário limpar a máquina antes de seu uso!");
                                    maquinaEstaLimpa = false;
                                }
                            } else {
                                System.out.println("O pet permanecerá na máquina");
                            }
                        }
                    } else {
                        System.out.println("Máquina vazia. Coloque seu pet na máquina para dar um banho nele!");
                    }
                } else {
                    System.out.println("As condições para dar banho no pet não foram atendidas. Verifique as condições da máquina!");
                }
            } else if (opcao == 6) {
                // Desligando a máquina
                scan.nextLine();
                if (temPetNaMaquina) {
                    System.out.println("A máquina não pode ser desligada com um pet dentro dela");
                    System.out.println("Deseja retirar o pet de dentro da máquina? (s/n)");
                    String resposta1 = scan.nextLine();
                    if (resposta1.equals("s")) {
                        System.out.println("Pet retirado da máquina!");
                        temPetNaMaquina = false;
                        System.out.println("A máquina pode ser desligada");
                    } else {
                        System.out.println("A máquina não pode ser desligada com um pet dentro dela!");
                    }
                }
                System.out.println("Deseja desligar a máquina (s/n)?");
                String resposta1 = scan.nextLine();
                if (resposta1.equals("s")) {
                    System.out.println("Desligando máquina...");
                    maquinaLigada = false;
                } else {
                    System.out.println("A máquina permacerá ligada.");
                }
            }
        } while (maquinaLigada);
    }
}
