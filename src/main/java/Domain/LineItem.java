package Domain;
//Class Created

public class LineItem {

  //Adding Atributes
    private Producto producto;
    private Integer cantidad;
    private Double precioUnitario;

    //Calling constructor
    public LineItem(){

    }

    //After research, it's better to use setter to apply validations

    public LineItem(Producto producto, Integer cantidad, Double precioUnitario) {
        setProducto(producto);
        setCantidad(cantidad);
        setPrecioUnitario(precioUnitario);
    }
//Getter and Setters


    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(Double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    //Method
    public  Double calcularSubtotal(){
        return  cantidad*precioUnitario;
    }
}