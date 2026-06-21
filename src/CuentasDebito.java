import java.time.LocalDate;

public class CuentasDebito {
    private Cuentas cuenta;

    public CuentasDebito(String numeroCuenta, double saldo, double interes, LocalDate emision, LocalDate vencimiento) {

        cuenta = new Cuentas(numeroCuenta, saldo, interes, emision, vencimiento);
    }

    public void depositar(double monto) {
        cuenta.depositar(monto);
    }

    public void pagar(double monto) {

        if (cuenta.estaVencida()) {
            System.out.println("La cuenta vencida");
            return;
        }

        if ((cuenta.getSaldo() - monto) < 0) {
            System.out.println("El saldo insuficiente");
            return;
        }

        cuenta.pagar(monto);
    }

    public Cuentas getCuenta() {
        return cuenta;
    }

    @Override
    public String toString() {
        return "La cuenta de debito es: " + cuenta;
    }
}
