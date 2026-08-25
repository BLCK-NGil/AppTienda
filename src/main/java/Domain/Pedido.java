package Domain;

import java.time.LocalDateTime;

public class Pedido {

    // Atributos
    private Integer id;
    private LocalDateTime fecha;
    private String state;

    // Constructores
    public Pedido() {
    }

    public Pedido(Integer id, LocalDateTime fecha, String state) {
        this.id = id;
        this.fecha = fecha;
        this.state = state;
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    // Métodos
    public void createPedido() {

    }

    public void selectAll() {

    }

    public void selectPedidoById(int id) {

    }

    public void update() {

    }

    public void deletePedidoById(int id) {

    }

    public void calcularTotal() {

    }
}