import java.time.LocalDate;

public class Cuentas {
    private String numeroCuenta;
    private double saldo;
    private double porcentajeInteres;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;

    //Constructor

    public Cuentas(String numeroCuenta, double saldo, double porcentajeInteres, LocalDate fechaEmision, LocalDate fechaVencimiento) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.porcentajeInteres = porcentajeInteres;
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
    }

    //Getters

    public String getNumeroCuenta() {
        return numeroCuenta; //Para saber el Numero de cuenta
    }

    public double getSaldo() {
        return saldo; //Para saber el saldo de la cuenta
    }

    //Setters

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //Metodos
    public boolean estaVencida() {
        return !fechaVencimiento.isAfter(LocalDate.now()); //Se compara la fecha actual y fecha de vencimiento, para ver si la cuenta venció
    }

    public void generarInteres() { //Para intereses en la cuenta
        saldo += saldo * porcentajeInteres / 100;
    }

    public void depositar(double monto) { //Para depositos
        saldo += monto;
    }

    public void pagar(double monto) {
        saldo -= monto;
    }

    @Override
    public String toString() {
        return "Cuenta{" +
                "numero='" + numeroCuenta + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}
