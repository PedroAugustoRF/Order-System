package entities;

public class ItemOrdem {
	private Integer quantidade = null;
	private Double preco = null;
	private Produto produto = null;
	
	public ItemOrdem(Integer quantidade, Double preco, Produto produto) {
		this.quantidade = quantidade;
		this.preco = preco;
		this.produto = produto;
	}

	public Integer getQuantidade() {
		return this.quantidade;
	}
	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

	public Double getPreco() {
		return this.preco;
	}
	public void setPreco(Double preco) {
		this.preco = preco;
	}
	
	public Produto getProduto() {
		return this.produto;
	}
	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public Double valorTotal() {
		return preco * quantidade;
	}
	
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Produto: " + getProduto().getNome());
		sb.append("\nPreço: R$" + String.format("%.2f",getPreco()));
		sb.append("\nQuantidade: " + getQuantidade());
		sb.append("\nValor total: R$" + valorTotal());
		return sb.toString();
	}
}
