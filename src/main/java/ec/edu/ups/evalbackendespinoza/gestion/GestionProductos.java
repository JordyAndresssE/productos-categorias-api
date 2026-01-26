package ec.edu.ups.evalbackendespinoza.gestion;

import java.util.List;

import ec.edu.ups.evalbackendespinoza.dao.CategoriaDAO;
import ec.edu.ups.evalbackendespinoza.dao.ProductosDAO;
import ec.edu.ups.evalbackendespinoza.modelo.Categoria;
import ec.edu.ups.evalbackendespinoza.modelo.Productos;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

@Stateless
public class GestionProductos {
	
	@Inject
	private ProductosDAO productosDAO;
	
	@Inject
	private CategoriaDAO categoriaDAO;
	
	public void guardarProducto(Productos producto) {
		if (producto.getId() == null || producto.getId().isEmpty()) {
			throw new IllegalArgumentException("El ID del producto no puede ser nulo o vacio");
		}
		
		if (producto.getCategoria() == null || producto.getCategoria().getId() == null) {
			throw new IllegalArgumentException("El producto debe tener una categoria asignada");
		}
		
		Categoria categoria = categoriaDAO.read(producto.getCategoria().getId());
		if (categoria == null) {
			throw new IllegalArgumentException("La categoria no existe");
		}
		
		producto.setCategoria(categoria);
		
		Productos productoExistente = productosDAO.read(producto.getId());
		if (productoExistente != null) {
			productosDAO.update(producto);
		} else {
			productosDAO.insert(producto);
		}
	}
	
	public Productos obtenerProducto(String id) {
		return productosDAO.read(id);
	}
	
	public List<Productos> obtenerTodosProductos() {
		return productosDAO.getAll();
	}
	
	public void eliminarProducto(String id) {
		productosDAO.delete(id);
	}
	
	public boolean existeProducto(String id) {
		return productosDAO.read(id) != null;
	}

}
