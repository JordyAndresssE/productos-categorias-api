package ec.edu.ups.evalbackendespinoza.dao;

import java.util.List;
import ec.edu.ups.evalbackendespinoza.modelo.Productos;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;


@Stateless
public class ProductosDAO{
	
	@PersistenceContext(unitName = "evalbackendespinozaPersistenceUnit")
	private EntityManager em;
	
	public void insert(Productos producto) {
		em.persist(producto);
	}
	
	public void update(Productos producto) {
		em.merge(producto);
	}
	
	public Productos read(String pk) {
		return em.find(Productos.class, pk);
	}
	
	public void delete(String pk) {
		Productos producto = em.find(Productos.class, pk);
		if (producto != null) {
			em.remove(producto);
		}
	}
	
	public List<Productos> getAll(){
		String jpql = "SELECT p FROM Productos p";
		return em.createQuery(jpql, Productos.class).getResultList();
	}
	
}