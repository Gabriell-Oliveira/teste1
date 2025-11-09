package Bean;

import java.util.List;

import javax.faces.bean.ManagedBean;

import dados.BD;
import entidades.Filme;

@ManagedBean
public class FilmeBean {
	private Filme filme = new Filme();
	private List<Filme> filmes;
	
	public void salvar() {
		BD.insert(filme);
		filme = new Filme();
	}

	public Filme getFilme() {
		return filme;
	}

	public void setFilme(Filme filme) {
		this.filme = filme;
	}

	public List<Filme> getFilmes() {
		filmes = BD.select();
		return filmes;
	}

	public void setFilmes(List<Filme> filmes) {
		this.filmes = filmes;
	}
}
