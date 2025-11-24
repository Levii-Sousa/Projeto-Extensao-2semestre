package br.com.estoque;

import br.com.estoque.dao.ProdutoDAO;
import br.com.estoque.model.Produto;


import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProdutoDAO dao = new ProdutoDAO();

        while (true) {
            System.out.println("\n--- SISTEMA DE ESTOQUE ---");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Atualizar produto");
            System.out.println("4 - Deletar produto");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");

            int op = sc.nextInt();
            sc.nextLine(); // limpar buffer

            if (op == 1) {
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                System.out.print("Preço: ");
                double preco = sc.nextDouble();

                System.out.print("Quantidade: ");
                int quantidade = sc.nextInt();

                System.out.print("Categoria ID: ");
                int categoriaId = sc.nextInt();

                Produto p = new Produto(nome, preco, quantidade, categoriaId);
                dao.inserir(p);
            }
            else if (op == 2) {
                List<Produto> lista = dao.listar();
                System.out.println("\n--- PRODUTOS ---");
                for (Produto p : lista) {
                    System.out.println(
                        p.getId() + " - " +
                        p.getNome() + " | R$" +
                        p.getPreco() + " | Qtd: " +
                        p.getQuantidade() + " | Cat: " +
                        p.getCategoriaId()
                    );
                }
            }
            else if (op == 3) {
                System.out.print("ID do produto: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Novo nome: ");
                String nome = sc.nextLine();

                System.out.print("Novo preço: ");
                double preco = sc.nextDouble();

                System.out.print("Nova quantidade: ");
                int quantidade = sc.nextInt();

                System.out.print("Novo categoriaId: ");
                int categoriaId = sc.nextInt();

                Produto p = new Produto(nome, preco, quantidade, categoriaId);
                p.setId(id);

                dao.atualizar(p);
            }
            else if (op == 4) {
                System.out.print("ID do produto para deletar: ");
                int id = sc.nextInt();
                dao.deletar(id);
            }
            else if (op == 5) {
                System.out.println("Saindo...");
                break;
            }
        }

        sc.close();
    }
}