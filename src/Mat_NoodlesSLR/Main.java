package Mat_NoodlesSLR;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pedido> pedidos = new ArrayList<Pedido>();
        int opc = menu(sc);
        
        while (opc != 8) {
            
            switch (opc) {
                case 1:
                    Cliente cliente = new Cliente();
                    cliente.pedirDatos();

                    Pedido pedido = new Pedido();
                    pedido.setCliente(cliente);
                    pedido.pedirMedioVenta();

                    char seguir = 'S';

                    while (seguir != 'N') {

                        Producto producto = new Producto();
                        try {
                            producto.cargarProducto();
                        } catch (PedidoInvalidoException ex) {
                            System.out.println(ex.getMessage());
                        }

                        pedido.agregarProducto(producto);

                        System.out.println("Desea agregar otro producto? (S/N)");
                        seguir = sc.next().toUpperCase().charAt(0);
                    }
                    pedido.calcularTotal();
                    pedido.agregarPedido(pedidos, pedido);
                    break;

                case 2:

                    System.out.println("Ingrese numero de pedido que desea buscar: ");
                    int pedidoDeseado = sc.nextInt();
                    System.out.println("Pedido: " + pedidoDeseado*1000);
                    System.out.println(pedidos.get((pedidoDeseado)-1));
                    
                    break;
                
                case 3:
                    
                    System.out.println("Todos los pedidos disponibles:");
                    
                    Iterator<Pedido> iterator = pedidos.iterator();
                     while (iterator.hasNext()) {

                        pedido = iterator.next();

                        System.out.println(pedido);
                    }
                    break;
                
                case 4:
                    Iterator<Pedido> iteratorRemove = pedidos.iterator();
                    System.out.println("Ingrese numero de pedido que desea eliminar: ");
                    int eliminarPedido = sc.nextInt();
                    
                     while (iteratorRemove.hasNext()) {
                    }
                default:
            }
            
            opc=menu(sc); 
        }    
        /*try{
            char otroCliente = 'S';

            while (otroCliente != 'N') {
            Cliente cliente = new Cliente();
            cliente.pedirDatos();

            Pedido pedido = new Pedido(); 
            pedido.setCliente(cliente);
            pedido.pedirMedioVenta();

            char seguir = 'S';

            while (seguir != 'N') {

                Producto producto = new Producto();
                producto.cargarProducto();
                
                pedido.agregarProducto(producto);
                
                System.out.println("Desea agregar otro producto? (S/N)");
                seguir = sc.next().toUpperCase().charAt(0);
            }
            
            
            pedido.mostrarResumen();

            System.out.println("Ingresar otro cliente? (S/N)");
            otroCliente = sc.next().toUpperCase().charAt(0);
            }
        }

        catch (InputMismatchException e) {
            System.out.println("Tipo de dato incorrecto");
        }
        catch (PedidoInvalidoException e) {
            System.out.println(e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Error inesperado");
            e.printStackTrace();
        }*/
    }
    
    static public int menu(Scanner sc){
        System.out.println("===== MAT-NOODLES SRL =====");
        System.out.println("1. Agregar pedido\n" +
        "2. Buscar pedido\n" +
        "3. Listar pedidos\n" +
        "4. Eliminar pedido\n" +
        "5. Exportar pedidos a TXT\n" +
        "6. Guardar pedidos (Serializacion)\n" +
        "7. Recuperar pedidos (Deserializacion)\n" +
        "8. Salir"); 
        System.out.println("Opcion: ");
        int opc = sc.nextInt();
        
        return opc;
    }
    static public void agregarPedido(){
    
    
    
    }
}

    
