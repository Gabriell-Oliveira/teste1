package dados;

import java.util.ArrayList;
import java.util.List;

import entidades.Filme;

public class BD {
	private static List<Filme> dados = new ArrayList<Filme>();
	
	public static void insert(Filme f) {
		dados.add(f);
	}
	
	public static List<Filme> select(){
		return dados;
	}
}
