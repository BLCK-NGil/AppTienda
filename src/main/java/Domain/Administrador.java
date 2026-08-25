package Domain;
//Class Created
public class Administrador extends User{
    //Will add the other Atributes part solely of this class
    //Using Encapsulation to protect the information of the Atributes that are here
    private String codigoEmpleado;
    private String departamento;


    public Administrador(Integer id,
                         String name,
                         String lastName,
                         String phone,
                         String password,
                         String codigoEmpleado,
                         String departamento)
    {

        super(id, name, lastName, phone, password);
        this.codigoEmpleado = codigoEmpleado;
        this.departamento = departamento;

    }
    // Will now add Getters and Setters to control de Data
    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }

    public String getDepartamento() {
        return departamento;
    }
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    //Now I'm going to add the Behavioral Methods(This is actually a PlaceHolder as it won't work without databases and
    // the other assets needed)
    public boolean agregarProducto(Producto producto) {

        if (producto == null) {
            System.out.println("Error, no se puede agregar un producto nulo o vacío");
        }

        System.out.println("Producto '" + producto.getName() + "'agregado por el admin: " + this.getName()


        );








}
