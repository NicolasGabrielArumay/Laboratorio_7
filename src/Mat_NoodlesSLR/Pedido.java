package Mat_NoodlesSLR;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

public class Pedido implements Serializable{

    private Cliente cliente;
    private MedioVenta medioventa;
    private ArrayList<Producto> productos;
    private double total;
    private int numeroPedido;
    private static int contador = 1000;

    public Pedido() {
        productos = new ArrayList<>();
        numeroPedido = contador++;
    }

    public Pedido(Cliente cliente, MedioVenta medioVenta, ArrayList productos, double total) {
        this.cliente = cliente;
        this.medioventa = medioVenta;
        this.productos = productos;
        this.total = total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public MedioVenta getMedioventa() {
        return medioventa;
    }

    public void setMedioventa(MedioVenta medioventa) {
        this.medioventa = medioventa;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }
    
    @Override
    public String toString() {

        return "Pedido: " + numeroPedido
                + "\n" + cliente
                + "\nMedio de venta: " + medioventa
                + "\nProductos: " + productos
                + "\nTotal: $" + calcularTotal();

    }

    public void pedirMedioVenta() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Medio de venta:");
        System.out.println("1 - Telefono");
        System.out.println("2 - Web");
        System.out.println("3 - Redes Sociales");

        int opcion = sc.nextInt();
        sc.nextLine();

        switch (opcion) {
            case 1:
                medioventa = MedioVenta.TELEFONO;
                break;
            case 2:
                medioventa = MedioVenta.WEB;
                break;
            case 3:
                medioventa = MedioVenta.REDES_SOCIALES;
                break;
            default:
                throw new IllegalArgumentException("Medio de venta invalido");
        }
    }

    public void agregarProducto(Producto producto) {

        productos.add(producto);

    }

    public double calcularTotal() {

        double total = 0;

         for (Producto p : productos) {

            switch (p.getTipo()) {

                case FIDEOS_AL_HUEVO:
                    total += p.getCantidad() * 500;
                    break;

                case NOQUIS:
                    total += p.getCantidad() * 700;
                    break;

                case RAVIOLES:
                    total += p.getCantidad() * 1500;
                    break;

                case AGNOLOTIS:
                    total += p.getCantidad() * 1800;
                    break;
                default:
                    throw new AssertionError(p.getTipo().name());

            }
        }

        return total;
    }
    public void mostrarResumen() {

        System.out.println("===== RESUMEN =====");
        System.out.println(cliente);
        System.out.println("Medio de venta: " + medioventa);

        for (Producto p : productos) {
            System.out.println(p);
        }

        System.out.println("Importe: $" + calcularTotal());
    }
}