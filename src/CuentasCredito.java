import java.time.LocalDate;

public class CuentasCredito {
    //Atributos
    private Cuentas cuenta;
    private double limiteCredito;
    private String tipo;

    public CuentasCredito(String numeroCuenta, double interes, LocalDate emision, LocalDate vencimiento, double limiteCredito, String tipo) {

        cuenta = new Cuentas(numeroCuenta, 0, interes, emision, vencimiento);
        this.limiteCredito = limiteCredito;
        this.tipo = tipo;
    }

    public void pagar(double monto) {

        if (cuenta.estaVencida()) {
            System.out.println("Cuenta vencida.");
            return;
        }

        if ((cuenta.getSaldo() + monto) > limiteCredito) {
            System.out.println("Supera el límite de crédito.");
            return;
        }

        cuenta.setSaldo(cuenta.getSaldo() + monto);
    }

    public void abonar(double monto) {

        double nuevoSaldo = cuenta.getSaldo() - monto;

        if (nuevoSaldo < 0) {
            nuevoSaldo = 0;
        }

        cuenta.setSaldo(nuevoSaldo);
    }

    @Override
    public String toString() {
        return "CuentaCredito{" +
                "tipo='" + tipo + '\'' +
                ", limite=" + limiteCredito +
                ", deuda=" + cuenta.getSaldo() +
                '}';
    }
}
