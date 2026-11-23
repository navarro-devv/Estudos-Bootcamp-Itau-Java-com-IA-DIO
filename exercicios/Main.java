import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        System.out.println("===== Exercícios de Java =====");
        System.out.println("1: Tabuada");
        System.out.println("2: Cálculo do IMC");
        System.out.println("3: Pares ou ímpares");
        System.out.println("4: Divisão com resto zero");
        System.out.println("5: Controle de carro");
        System.out.println("Escolha um exercício: ");

        int escolha = System.in.read() - '0';
        switch (escolha) {
            case 1:
                exercicio1();
                break;
            case 2:
                exercicio2();
                break;
            case 3:
                exercicio3();
                break;
            case 4:
                exercicio4();
                break;
            case 5:
                exercicio5();
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    public static void exercicio1 () {
        var scanner = new Scanner (System.in);
        System.out.println("Insira um número de 1 à 10: ");
        var num = scanner.nextInt();
        System.out.printf("===== Tabuada do %s =====\n", num);
        for (var i = 1; i <= 10; i++) {
            var res = num * i;
            System.out.printf("%s x %s = %s\n", num, i, res);
        }
    }

    public static void exercicio2 () {
        var scan = new Scanner(System.in);
        System.out.println("Insira a sua altura: ");
        float altura = Float.parseFloat(scan.next());
        System.out.println("Insira o seu peso (em kg): ");
        var peso = scan.nextInt();
        float imc = peso / (altura * altura);
        System.out.printf("Seu IMC é de: %s\n", imc);
        if (imc <= 18.5) {
            System.out.println("Você está baixo do peso.");
        } else if (imc < 24.9) {
            System.out.println("Você está com o peso ideal.");
        } else if (imc < 29.9) {
            System.out.println("Você está levemente acima do peso.");
        } else if (imc < 34.9) {
            System.out.println("Você está com obesidade grau I.");
        } else if (imc < 39.9) {
            System.out.println("Você está com obesidade grau II (Severa).");
        } else {
            System.out.println("Você está com obesidade grau III (Mórbida).");
            }
        }

    public static void exercicio3 () {
        var scan = new Scanner(System.in);
        System.out.println("===== Par ou Ímpar =====");
        System.out.println("Insira um número: ");
        var num1 = scan.nextInt();
        System.out.println("Insira um número maior que o primeiro: ");
        var num2 = scan.nextInt();
        System.out.println("Escolha entre par ou ímpar: ");
        System.out.println("1: ímpar");
        System.out.println("2: par");
        var escolha = scan.nextInt();
        if (escolha == 2) {
            System.out.println("Exibindo intervalo dos pares");
            for (var i = num1; i <= num2; i++) {
                if (i % 2 == 0) {
                    System.out.println(i);
                }
            }
        } else if (escolha == 1) {
            System.out.println("Exibindo intervalo dos ímpares");
            for (var i = num1; i <= num2; i++) {
                if (i % 2 != 0) {
                    System.out.println(i);
                }
            }
        }
    }

    public static void exercicio4 () {
        var scan = new Scanner(System.in);

        System.out.println("Insira um número inicial fixo: ");
        var num1 = scan.nextInt();

        if (num1 == 0) {
            System.out.println("O número inicial não pode ser zero.");
            return;
        }

        while (true) {
            System.out.println("Insira um número para ser divido: ");
            var num2 = scan.nextInt();

            if (num2 < num1) {
                System.out.println("Número ignorado!");
                continue;
            }

            if (num2 % num1 != 0) {
                    System.out.println("Divisão com resto maior que 0. Encerrando...");
                    break;
            }

            System.out.println("Divisão com resto zero!");
            }
        }

    public static void exercicio5 () {
        var scan = new Scanner(System.in);
        int velocidade = 0;
        boolean carroLigado = false;
        int marcha = 0;
        System.out.println("O carro está desligado, em ponto morto e com sua velocidade em 0km");
        System.out.println("O carro desligado não pode realizar nenhuma função");
        System.out.println("Você deseja ligar o carro?");
        System.out.println("1 - Sim");
        System.out.println("2 - Não");
        int opcao = scan.nextInt();
        // Ligando o carro
        if (opcao == 1) {
            System.out.println("Carro ligado!");
            carroLigado = true;
        } else if (opcao == 2) {
            System.out.println("O carro se manterá desligado");
            return;
        } else {
            System.out.println("Insira um dos valores indicados");
            return;
        }
        System.out.println("O veículo possui 6 marchas e para acelerar, você deve sair do ponto morto / marcha 0");
        System.out.println("Deseja mudar para a próxima marcha?");
        System.out.println("1 - Sim");
        System.out.println("2 - Não");
        int mudarDeMarcha = scan.nextInt();
        if (mudarDeMarcha == 2 && marcha == 0) {
            System.out.println("O carro está no ponto morto, portanto ainda não pode acelerar!");
        } else if (mudarDeMarcha == 1) {
            marcha++;
            System.out.printf("Agora você está na %s° marcha e pode acelerar\n", marcha);
            System.out.println("Deseja acelerar o carro em 1km?");
            System.out.println("1 - Sim");
            System.out.println("2 - Não");
            int acelerarCarro = scan.nextInt();
            if (acelerarCarro == 1) {
                velocidade++;
            }
            do {
                System.out.printf("O carro está ligado e está na %s° marcha\n", marcha);
                System.out.printf("A velocidade atual é de %skm\n", velocidade);
                System.out.println("==========================");
                System.out.println("O que você deseja fazer?");
                System.out.println("1 - Mudar para próxima marcha");
                System.out.println("2 - Aumentar a velocidade em 1km");
                System.out.println("3 - Reduzir a velocidade em 1km");
                System.out.println("4 - Virar para a esquerda");
                System.out.println("5 - Virar para a direita");
                System.out.println("6 - Desligar o carro");
                System.out.println("7 - Ponto morto (marcha zero)");
                int escolha = scan.nextInt();
                if (escolha == 1) {
                    if (marcha == 1 && velocidade >= 20) {
                        marcha++;
                    } else if (marcha == 2 && velocidade >= 40) {
                        marcha++;
                    } else if (marcha == 3 && velocidade >= 60) {
                        marcha++;
                    } else if (marcha == 4 && velocidade >= 80) {
                        marcha++;
                    } else if (marcha == 5 && velocidade >= 100) {
                        marcha++;
                    } else if (marcha == 6){
                        System.out.println("Você chegou na última marcha!");
                    } else {
                        System.out.println("Você deve ter uma velocidade maior do que 20km para cada marcha a ser trocada");
                        System.out.println("==========================");
                    }
                } else if (escolha == 2) {
                    if (marcha == 1 && velocidade < 20) {
                        velocidade++;
                    } else if (marcha == 2 && velocidade > 20 && velocidade < 40) {
                        velocidade++;
                    } else if (marcha == 3 && velocidade > 40 && velocidade < 60) {
                        velocidade++;
                    } else if (marcha == 4 && velocidade > 60 && velocidade < 80) {
                        velocidade++;
                    } else if (marcha == 5 && velocidade > 80 && velocidade < 100) {
                        velocidade++;
                    } else if (marcha == 6 && velocidade > 100 && velocidade < 120) {
                        velocidade++;
                    } else {
                        System.out.println("Você precisa estar nas marchas corretas para aumentar a velocidade!");
                    }
                } else if (escolha == 3) {
                    if (velocidade > 0) {
                        velocidade--;
                        System.out.println("Velocidade diminuida em 1km");
                    } else {
                        System.out.println("O carro já está parado!");
                    }
                } else if (escolha == 4) {
                    if (velocidade > 0 && velocidade <= 40) {
                        System.out.println("Você virou para a esquerda!");
                        System.out.println("==========================");
                    } else {
                        System.out.println("O carro só pode virar para esquerda se sua velocidade estiver entre 1km e 40km");
                    }
                } else if (escolha == 5) {
                    if (velocidade > 0 && velocidade <= 40) {
                        System.out.println("Você virou para a direita!");
                        System.out.println("==========================");
                    } else {
                        System.out.println("O carro só pode virar para direita se sua velocidade estiver entre 1km e 40km");
                    }
                } else if (escolha == 6) {
                    if (marcha == 0 && velocidade == 0) {
                        carroLigado = false;
                        System.out.println("Carro desligado!");
                    } else {
                        System.out.println("O carro só poderá ser desligado se estiver em ponto morto (marcha 0) e com velocidade em 0km");
                    }
                } else if (escolha == 7 && velocidade == 0) {
                    marcha = 0;
                    System.out.println("O carro está em ponto morto (marcha 0)!");
                    System.out.println("==========================");
                } else {
                    System.out.println("O veículo precisa estar parado para entrar em ponto morto!");
                }
            } while (carroLigado);
        }
    }
}
