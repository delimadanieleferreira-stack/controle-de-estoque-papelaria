
package estoque;

import java.util.Scanner;
import java.util.ArrayList;

public class MenuCadastro { // abre a classe

    public static void main(String[] args) { // abre o main

        Scanner entrada = new Scanner(System.in);

        ArrayList<Produto> produtos = new ArrayList<>();

        String usuario;
        String senha;

        String usuarioCorreto = "vendedor";
        String senhaCorreta = "1234";

        int tentativas = 0;

        while (tentativas < 3) {

            System.out.println("Digite seu usuário:");
            usuario = entrada.nextLine();

            System.out.println("Digite sua senha:");
            senha = entrada.nextLine();

            if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {

                System.out.println("Login realizado com sucesso!");
                System.out.println("Bem-vindo ao sistema de estoque!");

                int opcao = 0;

                while (opcao != 4) {

                    System.out.println("\n-------------");
                    System.out.println("SISTEMA DE ESTOQUE");
                    System.out.println("-------------");
                    System.out.println("1 - Incluir dados");
                    System.out.println("2 - Consultar dados");
                    System.out.println("3 - Relatório de saída");
                    System.out.println("4 - Sair");

                    System.out.println("Digite uma opção:");
                    opcao = entrada.nextInt();

                    if (opcao == 1) {

                        System.out.println("\n-------------");
                        System.out.println("CADASTRO DE PRODUTO");
                        System.out.println("-------------");

                        System.out.println("Digite o código do produto:");
                        int codigo = entrada.nextInt();

                        entrada.nextLine();

                        System.out.println("Digite o nome do produto:");
                        String nome = entrada.nextLine();

                        System.out.println("Digite a quantidade em estoque:");
                        int quantidade = entrada.nextInt();

                        Produto produto = new Produto(codigo, nome, quantidade);

                        produtos.add(produto);

                        System.out.println("Produto cadastrado com sucesso!");

                    } else if (opcao == 2) {

                        System.out.println("\n-------------");
                        System.out.println("CONSULTAR PRODUTO");
                        System.out.println("-------------");

                        System.out.println("Digite o código do produto:");
                        int codigoBusca = entrada.nextInt();

                        boolean encontrado = false;

                        for (Produto produto : produtos) {

                            if (produto.getCodigo() == codigoBusca) {

                                System.out.println("Código: " + produto.getCodigo());
                                System.out.println("Nome: " + produto.getNome());
                                System.out.println("Quantidade: " + produto.getQuantidade());

                                encontrado = true;
                            }
                        }

                        if (encontrado == false) {

                            System.out.println("Produto não encontrado!");
                        }

                    } else if (opcao == 3) {

                        System.out.println("\n-------------");
                        System.out.println("RELATÓRIO DE ESTOQUE");
                        System.out.println("-------------");

                        if (produtos.isEmpty()) {

                            System.out.println("Nenhum produto cadastrado.");

                        } else {

                            for (Produto produto : produtos) {

                                System.out.println("--------------------------");
                                System.out.println("Código: " + produto.getCodigo());
                                System.out.println("Nome: " + produto.getNome());
                                System.out.println("Quantidade: " + produto.getQuantidade());

                            }

                            System.out.println("--------------------------");
                        }

                    } else if (opcao == 4) {

                        System.out.println("Saindo do sistema!");

                    } else {

                        System.out.println("Opção inválida!");
                    }
                }

                break;

            } else {

                System.out.println("Usuário ou senha incorretos!");
                tentativas++;
            }
        }

        if (tentativas == 3) {

            System.out.println("Número máximo de tentativas atingido!");
            System.out.println("Sistema bloqueado.");
        }

        entrada.close();

    } // fecha o main

} // fecha a classe
