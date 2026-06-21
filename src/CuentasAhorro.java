import java.time.LocalDate;

public class CuentasAhorro {

    private Cuentas cuenta;

    public CuentasAhorro(String numeroCuenta, double saldo, double interes, LocalDate emision, LocalDate vencimiento) {

        if (saldo < 100) {
            throw new IllegalArgumentException(
                    "La cuenta ahorro se debe abrir con al mínimo $100");
        }

        cuenta = new Cuentas(numeroCuenta, saldo,
                interes, emision, vencimiento);
    }

    //Getter

    public Cuentas getCuenta() {
        return cuenta;
    }

    public void depositar(double monto) {
        cuenta.depositar(monto);
    }

    public void pagar(double monto) {

        if (cuenta.estaVencida()) {
            System.out.println("Cuenta vencida.");
            return;
        }

        if ((cuenta.getSaldo() - monto) < 100) {
            System.out.println("No puede bajar de $100.");
            return;
        }

        cuenta.pagar(monto);
    }

    @Override
    public String toString() {
        return "CuentaAhorro -> " + cuenta;
    }
}
