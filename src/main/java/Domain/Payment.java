package Domain;

import java.time.LocalDateTime;

public class Payment {

    private Integer id;
    private Double monto;
    private String metodoPago;
    private LocalDateTime fechaPago;
    private String estadoPago;

    //Constructor sin parametros
    public Payment() {
    }

    //Constructor con parametros


    public Payment(Integer id, Double monto, String metodoPago, LocalDateTime fechaPago, String estadoPago) {
        this.id = id;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.fechaPago = fechaPago;
        this.estadoPago = estadoPago;
    }

    // Getter and Setter


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public LocalDateTime getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }

    //metodos

    public void createProducto(){

    }
    public void selectAll(){

    }
    public void selectProductoByid(Integer id){
    }
    public void update(){

    }
    public void deleteProductoByid(Integer id){
    }
    public void reducirStock(){

    }


}

