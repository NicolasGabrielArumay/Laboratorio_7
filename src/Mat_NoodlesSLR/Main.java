package Mat_NoodlesSLR;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sistema sistema = new Sistema();
        int opc;
        
       do {
            opc = menu(sc);
            try {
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
                        
                               producto.cargarProducto();
                           

                           pedido.agregarProducto(producto);

                           System.out.println("Desea agregar otro producto? (S/N)");
                           seguir = sc.next().toUpperCase().charAt(0);
                       }
                       
                       sistema.agregarPedido(pedido);
                       break;

                   case 2:

                       System.out.println("Ingrese numero de pedido que desea buscar: ");
                       int pedidoDeseado = sc.nextInt();
                       pedido = sistema.buscarPedido(pedidoDeseado);

                       if (pedido != null) {
                           System.out.println(pedido);
                       } else {
                           System.out.println("Pedido inexistente.");
                       }
                       break;
                   case 3:

                       sistema.listarPedido();
                       break;

                   case 4:
                       System.out.println("Ingrese numero de pedido que desea eliminar: ");
                       int eliminarPedido = sc.nextInt();

                       sistema.eliminarPedido(eliminarPedido);
                       break;

                   case 5:
                       sistema.exportarTXT();
                       break;

                   case 6:
                       sistema.guardarPedidos();
                       break;

                   case 7:
                       sistema.recuperarPedidos();
                       break;
                   case 8:
                       System.out.println("Gracias por utilizar MAT-NOODLES SRL.");
                       break;

                   default:
                       System.out.println("Opción inválida.");
               }

           }catch (InputMismatchException ime) { 
                System.out.println("Tipo de dato incorrecto");
                sc.nextLine();
                
           }catch (PedidoInvalidoException e) { 
               System.out.println(e.getMessage()); 
               
           }catch (IllegalArgumentException iae) { 
               System.out.println(iae.getMessage()); 
               
           }catch (ArithmeticException ae) { 
               System.out.println(ae.getMessage()); 
               
           }catch (Exception e) { 
               System.out.println("Error inesperado"); 
               e.printStackTrace(); 
               
           }
       }while (opc != 8);
    }
    
    static public int menu(Scanner sc){
        System.out.println("===== MAT-NOODLES SRL =====");
        System.out.println("""
                           1. Agregar pedido
                           2. Buscar pedido
                           3. Listar pedidos
                           4. Eliminar pedido
                           5. Exportar pedidos a TXT
                           6. Guardar pedidos (Serializacion)
                           7. Recuperar pedidos (Deserializacion)
                           8. Salir"""); 
        System.out.println("Opcion: ");
        int opc = sc.nextInt();
        
        return opc;
    }
}

    
