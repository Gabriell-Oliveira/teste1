package enttidades;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;

@NamedQuery(name = "listarTodas", query = "select p from PessoaNQ p")
@NamedQuery(name = "listarTodasMaiores", query = "select p from PessoaNQ p where p.idade >= 18")
@NamedQuery(name = "listarTodasMaioresIdade", query = "select p from PessoaNQ p where p.idade >= :idadeP")
@Entity
public class PessoaNQ {
	@Id
	@GeneratedValue
	private Integer id;
	private String nome;
	private Integer idade;
	
	@Override
	public String toString() {
		return id + " - " + nome + " - " + idade;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Integer getIdade() {
		return idade;
	}
	public void setIdade(Integer idade) {
		this.idade = idade;
	}
	
	
}
