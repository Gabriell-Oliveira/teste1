package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import enttidades.PessoaNQ;
import util.JPAUtil;

public class PessoaDao {
	public static void salvar(PessoaNQ p) {
		EntityManager em = JPAUtil.criarEntityManager();
		em.getTransaction().begin();
		em.persist(p);
		em.getTransaction().commit();
		em.close();
	}
	
	public static List<PessoaNQ> listarTodos(){
		EntityManager em = JPAUtil.criarEntityManager();
		Query q = em.createQuery("select p from PessoaNQ p");
		List<PessoaNQ> lista = q.getResultList();
		em.close();
		return lista;
	}
	
	public static List<PessoaNQ> listarTodosNQ(){
		EntityManager em = JPAUtil.criarEntityManager();
		Query q = em.createNamedQuery("listarTodas");
		List<PessoaNQ> lista = q.getResultList();
		em.close();
		return lista;
	}
	
	public static List<PessoaNQ> listarTodosMaiores(){
		EntityManager em = JPAUtil.criarEntityManager();
		Query q = em.createNamedQuery("listarTodasMaiores");
		List<PessoaNQ> lista = q.getResultList();
		em.close();
		return lista;
	}
	
	public static List<PessoaNQ> listarTodosMaioresIdade(Integer idade){
		EntityManager em = JPAUtil.criarEntityManager();
		Query q = em.createNamedQuery("listarTodasMaioresIdade");
		q.setParameter("idadeP", idade);
		List<PessoaNQ> lista = q.getResultList();
		em.close();
		return lista;
	}
}
