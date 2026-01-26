package ec.edu.ups.evalbackendespinoza.gestion;

import java.util.List;

import ec.edu.ups.evalbackendespinoza.dao.CategoriaDAO;
import ec.edu.ups.evalbackendespinoza.modelo.Categoria;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

@Stateless
public class GestionCategoria {
	
	@Inject
	private CategoriaDAO categoriaDAO;
	
	public void guardarCategoria(Categoria categoria) {
		if (categoria.getId() == null || categoria.getId().isEmpty()) {
			throw new IllegalArgumentException("El ID de la categoria no puede ser nulo o vacío");
		}
		
		Categoria categoriaExistente = categoriaDAO.read(categoria.getId());
		if (categoriaExistente != null) {
			categoriaDAO.update(categoria);
		} else {
			categoriaDAO.insert(categoria);
		}
	}
	

	public Categoria obtenerCategoria(String id) {
		return categoriaDAO.read(id);
	}
	
	public List<Categoria> obtenerTodasCategorias() {
		return categoriaDAO.getAll();
	}
	
	public void eliminarCategoria(String id) {
		categoriaDAO.delete(id);
	}
	
	public boolean existeCategoria(String id) {
		return categoriaDAO.read(id) != null;
	}

}
