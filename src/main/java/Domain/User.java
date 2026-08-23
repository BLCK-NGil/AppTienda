package Domain;

public class User {
    private Integer id;
    private String name;
    private String lastName;
    private String phone;
    private String password;

    public User() {
    }

    public User(Integer id, String name, String lastName, String phone, String password) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.phone = phone;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean autenticar(){

    }

    public void create(){

    }

    public void selectAll(){

    }

    public void selectById(){

    }

    public void update(){

    }
    public void deleteById(int id){

    }
}
