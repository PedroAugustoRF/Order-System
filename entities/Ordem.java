package entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import entities.enums.StatusOrdem;

public class Ordem {
	
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/YYYY HH:mm:ss");
	
	private LocalDateTime momento = null;
	private StatusOrdem status = null;
	
	private Cliente cliente = null;
	
	private List<ItemOrdem> itens = new ArrayList<ItemOrdem>();
	
	public Ordem() {}
	
	public Ordem(LocalDateTime momento, StatusOrdem status, Cliente cliente) {
		this.momento = momento;
		this.status = status;
		this.cliente = cliente;
	}

	public LocalDateTime getMomento() {
		return momento;
	}
	public void setMomento(LocalDateTime momento) {
		this.momento = momento;
	}

	public StatusOrdem getStatus() {
		return status;
	}
	public void setStatus(StatusOrdem status) {
		this.status = status;
	}

	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
	public void adicionarItem(ItemOrdem item) {
		this.itens.add(item);
	}
	public void removerItem(ItemOrdem item) {
		this.itens.remove(item);
	}
	
	public double valorTotalOrdem() {
		double soma = 0.0;
		for (ItemOrdem item : itens) {
			soma += item.valorTotal();
		}
		return soma;
	}
	
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Momento do pedido: " + momento.format(formato));
		sb.append("\nStatus da ordem: " + status);
		sb.append("\nCliente: " + cliente);
		sb.append("\nItens do pedido:\n");
		
		for (ItemOrdem item : itens) {
			sb.append(item + "\n");
		}
		
		sb.append("\nValor total: " + String.format("%.2f", valorTotalOrdem()));
		
		return sb.toString();
	}
	
}
