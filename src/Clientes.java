import java.util.ArrayList;

public class Clientes {
    //Atributos
    private String nombreCompleto;
    private String cedula;
    private String sexo;
    private String correoElectronico;
    private String profesion;
    private String direccion;
    private String contrasenia;
    private ArrayList<Cuentas> cuentas;

    //Constructor

    public Clientes(String nombreCompleto, String cedula, String sexo, String correoElectronico, String profesion, String direccion, String contrasenia, ArrayList<Cuentas> cuentas) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.sexo = sexo;
        this.correoElectronico = correoElectronico;
        this.profesion = profesion;
        this.direccion = direccion;
        this.contrasenia = contrasenia;
        this.cuentas = new ArrayList<>();
    }

    //Metodo

    public void agregarCuenta(Cuentas cuenta) {//Con este metodo se agrega cuenta
        cuentas.add(cuenta);//La cuenta recibida se agrega a lista
    }

    public ArrayList<Cuentas> getCuentas() {//Con este otro se devuelve la lista de cuentas del cliente
        return cuentas;
    }

    @Override
    public String toString() { //Metodo toString
        return "Cliente{" +
                "nombre='" + nombreCompleto + '\'' +
                ", cedula='" + cedula + '\'' +
                ", correo='" + correoElectronico + '\'' +
                '}';
    }
}
