package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {
	
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	private String nome = null;
	private String email = null;
	private LocalDate aniversario = null;
	
	public Cliente() {}
	
	public Cliente(String nome, String email, LocalDate aniversario) {
		this.nome = nome;
		this.email = email;
		this.aniversario = aniversario;
	}

	public String getNome() {
		return this.nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return this.email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getAniversario() {
		return this.aniversario;
	}
	public void setAniversario(LocalDate aniversario) {
		this.aniversario = aniversario;
	}
	
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Cliente: " + nome);
		sb.append(" (" + aniversario.format(formato) + ")");
		sb.append(" - " + email);
		
		return sb.toString();
	}
}
