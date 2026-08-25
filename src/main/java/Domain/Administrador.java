package Domain;

public class Administrador extends User{
}

public class LineaPedido {
    private Producto producto;
    private Integer cantidad;
    private Double precioUnitario;
    public LineaPedido() {}
    public LineaPedido(Producto producto, Integer cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecio();
    }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public Double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(Double precioUnitario) { this.precioUnitario = precioUnitario; }
    public Double calcularSubtotal() {
        return this.cantidad * this.precioUnitario;
    }
}
