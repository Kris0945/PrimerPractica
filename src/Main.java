import java.time.LocalDate;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Administrador admin = new Administrador("Juanito Arroyo", "123456789", "admin@bn.com", "Admin123*");

        ArrayList<Cuentas> cuentas = new ArrayList<>();
        Clientes cliente = new Clientes("Ana Corrales","234567891","F","ana@hotmail.com",
                "Maestra","San José, Guadalupe","Ana123*",cuentas);

        CuentasAhorro ahorro = new CuentasAhorro("A001", 500, 2, LocalDate.now(), LocalDate.of(2030,1,1));

        CuentasDebito debito = new CuentasDebito("D001", 300, 1, LocalDate.now(), LocalDate.of(2030,1,1));

        CuentasCredito credito = new CuentasCredito("C001", 3, LocalDate.now(), LocalDate.of(2030,1,1), 5000, "Cashback");

        ahorro.depositar(100);
        ahorro.pagar(200);

        debito.depositar(50);
        debito.pagar(100);

        credito.pagar(1000);
        credito.abonar(300);

        cliente.agregarCuenta(ahorro.getCuenta());
        cliente.agregarCuenta(debito.getCuenta());

        System.out.println(admin);
        System.out.println(cliente);
        System.out.println(ahorro);
        System.out.println(debito);
        System.out.println(credito);

        System.out.println(
                Usuarios.validarContrasenia("Admin123*"));
    }
}
