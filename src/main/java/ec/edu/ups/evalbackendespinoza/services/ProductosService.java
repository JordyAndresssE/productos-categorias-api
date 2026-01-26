package ec.edu.ups.evalbackendespinoza.services;

import java.util.List;

import ec.edu.ups.evalbackendespinoza.gestion.GestionProductos;
import ec.edu.ups.evalbackendespinoza.modelo.Productos;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/productos")
public class ProductosService {
	
	@Inject
	private GestionProductos gestionProductos;
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response obtenerTodosProductos() {
		try {
			List<Productos> productos = gestionProductos.obtenerTodosProductos();
			return Response.ok(productos).build();
		} catch (Exception e) {
			Error error = new Error(500, "Error interno", "Error al obtener los productos: " + e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error).build();
		}
	}
	
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response guardarProducto(Productos producto) {
		try {

			if (producto == null) {
				Error error = new Error(400, "Datos invalidos", "El producto no puede ser nulo");
				return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
			}
			
			if (producto.getId() == null || producto.getId().trim().isEmpty()) {
				Error error = new Error(400, "Datos invalidos", "El ID del producto es obligatorio");
				return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
			}
			
			if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
				Error error = new Error(400, "Datos invalidos", "El nombre del producto es obligatorio");
				return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
			}
			
			if (producto.getPrecio() <= 0) {
				Error error = new Error(400, "Datos invalidos", "El precio del producto debe ser mayor a cero");
				return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
			}
			
			if (producto.getCategoria() == null || producto.getCategoria().getId() == null) {
				Error error = new Error(400, "Datos invalidos", "El producto debe tener una categoría asignada");
				return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
			}
			
			gestionProductos.guardarProducto(producto);
			
			return Response.status(Response.Status.CREATED).entity(producto).build();
		} catch (IllegalArgumentException e) {
			Error error = new Error(400, "Datos invlidos", e.getMessage());
			return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
		} catch (Exception e) {
			Error error = new Error(500, "Error interno", "Error al guardar el producto: " + e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error).build();
		}
	}

}
