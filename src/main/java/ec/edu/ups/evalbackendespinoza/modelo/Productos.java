package ec.edu.ups.evalbackendespinoza.modelo;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "TBL_PRODUCTO")
public class Productos implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "prod_id") 
	private String id;

	@Column(name = "prod_nombre", length = 100) 
	private String nombre;

	@Column(name = "prod_precio") 
	private double precio;
	
	@ManyToOne
	@JoinColumn(name = "cat_id", nullable = false)
	private Categoria categoria;

	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public double getPrecio() {
		return precio;
	}
	
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	public Categoria getCategoria() {
		return categoria;
	}
	
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
}
