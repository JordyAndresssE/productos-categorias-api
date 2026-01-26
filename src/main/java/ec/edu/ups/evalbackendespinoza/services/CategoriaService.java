package ec.edu.ups.evalbackendespinoza.services;

import java.util.List;

import ec.edu.ups.evalbackendespinoza.gestion.GestionCategoria;
import ec.edu.ups.evalbackendespinoza.modelo.Categoria;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


@Path("/categorias")
public class CategoriaService {
	
	@Inject
	private GestionCategoria gestionCategoria;
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response obtenerTodasCategorias() {
		try {
			List<Categoria> categorias = gestionCategoria.obtenerTodasCategorias();
			return Response.ok(categorias).build();
		} catch (Exception e) {
			Error error = new Error(500, "Error interno", "Error al obtener las categorías: " + e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error).build();
		}
	}
	
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response guardarCategoria(Categoria categoria) {
		try {
			if (categoria == null) {
				Error error = new Error(400, "Datos invalidos", "La categoria no puede ser nula");
				return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
			}
			
			if (categoria.getId() == null || categoria.getId().trim().isEmpty()) {
				Error error = new Error(400, "Datos invalidos", "El ID de la categoria es obligatorio");
				return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
			}
			
			if (categoria.getNombre() == null || categoria.getNombre().trim().isEmpty()) {
				Error error = new Error(400, "Datos invalidos", "El nombre de la categoria es obligatorio");
				return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
			}
			
			gestionCategoria.guardarCategoria(categoria);
			
			return Response.status(Response.Status.CREATED).entity(categoria).build();
		} catch (IllegalArgumentException e) {
			Error error = new Error(400, "Datos invalidos", e.getMessage());
			return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
		} catch (Exception e) {
			Error error = new Error(500, "Error interno", "Error al guardar la categoria: " + e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error).build();
		}
	}

}
