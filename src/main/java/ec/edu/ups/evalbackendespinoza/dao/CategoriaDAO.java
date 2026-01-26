package ec.edu.ups.evalbackendespinoza.dao;

import java.util.List;

import ec.edu.ups.evalbackendespinoza.modelo.Categoria;
import ec.edu.ups.evalbackendespinoza.modelo.Productos;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Stateless
public class CategoriaDAO {
	
	@PersistenceContext(unitName = "evalbackendespinozaPersistenceUnit")
	private EntityManager em;
	
	public void insert(Categoria categoria) {
		em.persist(categoria);
	}
	
	public void update(Categoria categoria) {
		em.merge(categoria);
	}
	
	public Categoria read(String pk) {
		return em.find(Categoria.class, pk);
	}
	
	public void delete(String pk) {
		Categoria categoria = em.find(Categoria.class, pk);
		if (categoria != null) {
			em.remove(categoria);
		}
	}
	
	public List<Categoria> getAll(){
		String jpql = "SELECT c FROM Categoria c";
		return em.createQuery(jpql, Categoria.class).getResultList();
	}
	
}
