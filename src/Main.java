import java.time.LocalDate;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Administrador admin = new Administrador("Gerald Guido", "1-0234-0385","geraldguido@gmail.com", "Admin888");
        System.out.println(admin.toString());


        Cliente cliente1 = new Cliente("Camila Sanchez","1-0987-0654", 'F',"camila@gmail.com","veterinaria", "Limon","Camila0339");
        Cliente cliente2 = new Cliente("Juan Perez", "2-0334-0556", 'M', "juan@gmail.com", "Ingeniero", "San Jose", "Juan#2026");
        Cliente cliente3 = new Cliente("Maria Rojas", "3-0445-0778", 'F', "maria@gmail.com", "Abogada", "Alajuela", "Maria@123");
        System.out.println(cliente1.toString());
        System.out.println(cliente2.toString());
        System.out.println(cliente3.toString());

        //crear cuentas
        //buena en fecha y minimo 100
        CuentaAhorro ahorro1 = new CuentaAhorro(150.0, 4.5, LocalDate.of(2026, 6, 21), LocalDate.of(2030, 12, 31));
        //buena en fecha y valida
        CuentaDebito debito1 = new CuentaDebito(350.0, 1.5,  LocalDate.of(2026, 6, 21), LocalDate.of(2031, 5, 15));
        // buena en fecha e inicia en 0
        CuentaCredito credito1 = new CuentaCredito(1200.0, "Millas", LocalDate.of(2026, 6, 21), LocalDate.of(2029, 8, 20), 10.0);
        //otra persona
        CuentaDebito debito2 = new CuentaDebito(500.0,2.0,LocalDate.of(2026,6,21),LocalDate.of(2028,10,10));

        // Cuenta vencida
        CuentaDebito cuentaVencida1 = new CuentaDebito(500.0, 2.0, LocalDate.of(2012, 5, 10), LocalDate.of(2022, 5, 10));

        //cuentas al cliente
        cliente1.agregarCuentaAhorro(ahorro1);
        cliente1.agregarCuentaDebito(debito1);
        cliente1.agregarCuentaDebito(cuentaVencida1);
        cliente1.agregarCuentaCredito(credito1);
        cliente2.agregarCuentaDebito(debito2);

        //transacciones
        ahorro1.realizarPago(100.0);  // rechaza por la regla de los $100 mínimos
        ahorro1.realizarDeposito(200.0);  // Sube el saldo

        debito1.realizarPago(100.0);  // Funciona normal y abja el  saldo

        //la cuenta ya vencio
        cuentaVencida1.realizarPago(50.0);

        credito1.realizarPago(400.0); // Aumenta la deuda de la tarjeta de crédito

        //Mostrar reporte cliente
        cliente1.imprimirReporteCuentas();

        ArrayList<Cliente> listaClientesBanco = new ArrayList<>();
        listaClientesBanco.add(cliente1);
        listaClientesBanco.add(cliente2);
        listaClientesBanco.add(cliente3);

        admin.mostrarReporte(listaClientesBanco);
    }
}