package application;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Scanner;

import entities.Cliente;
import entities.ItemOrdem;
import entities.Ordem;
import entities.Produto;
import entities.enums.StatusOrdem;

public class Aplicacao {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Entre com os dados do Cliente: ");
		System.out.println("Nome: ");
		String nome = sc.nextLine();
		
		System.out.println("Email: ");
		String email = sc.nextLine();
		
		System.out.println("Aniversário: <AAAA-MM-DD>");
		LocalDate aniversario = LocalDate.parse(sc.nextLine());
	
		Cliente cliente = new Cliente(nome, email, aniversario);
		
		System.out.println("Entre com o estado do pedido: ");
		String status = sc.nextLine();
		StatusOrdem statusEnum = StatusOrdem.valueOf(status.toUpperCase().replace(" ", "_"));
		
		Ordem ordem = new Ordem(LocalDateTime.now(), statusEnum, cliente);
		
		System.out.println("Quantos produtos nesse pedido? ");
		int qtdProduto = sc.nextInt();
		sc.nextLine();
		
		for (int i = 1; i <= qtdProduto; i++) {
			System.out.println("Nome do produto: ");
			String produto = sc.nextLine();
			
			System.out.println("Preço do produto: ");
			Double preco = sc.nextDouble();
			sc.nextLine();
			
			System.out.println("Quantidade: ");
			Integer quantidade = sc.nextInt();
			sc.nextLine();
			
			Produto produtos = new Produto(produto, preco);
			ItemOrdem itemOrdem = new ItemOrdem(quantidade, preco, produtos);
			
			ordem.adicionarItem(itemOrdem);
		}
		
		System.out.println(ordem);
		
		sc.close();
	}
}
