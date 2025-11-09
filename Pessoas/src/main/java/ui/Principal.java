package ui;

import dao.PessoaDao;
import enttidades.PessoaNQ;

public class Principal {
	public static void main(String[] args) {
//		PessoaNQ p1 = new PessoaNQ();
//		p1.setIdade(5);
//		p1.setNome("Chico");
//		PessoaDao.salvar(p1);

		System.out.println(PessoaDao.listarTodos());
		System.out.println(PessoaDao.listarTodosNQ());
		System.out.println(PessoaDao.listarTodosMaiores());
		System.out.println(PessoaDao.listarTodosMaioresIdade(19));
	}
}
