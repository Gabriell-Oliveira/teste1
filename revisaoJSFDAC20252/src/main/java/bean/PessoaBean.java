package bean;

import javax.faces.bean.ManagedBean;

@ManagedBean
public class PessoaBean {
	private String nome;
	
	public void salvar() {
		System.out.println("Nome: " + nome.toUpperCase());
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

}
