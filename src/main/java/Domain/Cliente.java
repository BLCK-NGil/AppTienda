package Domain;

public class Cliente extends User {
	private String direccionEnvio;

	public Cliente() {
	}

	public Cliente(Integer id, String name, String lastName, String phone, String password, String direccionEnvio) {
		super(id, name, lastName, phone, password);
		this.direccionEnvio = direccionEnvio;
	}

	public String getDireccionEnvio() {
		return direccionEnvio;
	}

	public void setDireccionEnvio(String direccionEnvio) {
		this.direccionEnvio = direccionEnvio;
	}

	public void realizarPedido(Pedido pedido) {
		pedido.setState("Creado");
	}
}
