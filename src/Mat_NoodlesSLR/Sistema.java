
package Mat_NoodlesSLR;

import java.util.ArrayList;
import java.util.Iterator;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.FileNotFoundException;

public class Sistema {
    
    private ArrayList<Pedido> pedidos;

    public Sistema() {

        pedidos = new ArrayList<>();

    }
    
    public void agregarPedido(Pedido pedido){
    
        pedidos.add(pedido);
    
    }
    
    public Pedido buscarPedido(int numero) {
        for (Pedido p : pedidos) {
            if (p.getNumeroPedido() == numero) {
                return p;
            }
        }
        return null;
    }
    
    public void listarPedido(){
    
        for (Pedido p : pedidos) {

            System.out.println(p);

        }
    
    }
    
    public void eliminarPedido(int numero) {

        Iterator<Pedido> it = pedidos.iterator();

        while (it.hasNext()) {

            Pedido p = it.next();

            if (p.getNumeroPedido() == numero) {

                it.remove();
            
            }
        }
    }
    public void exportarTXT() {

        try (PrintWriter pw = new PrintWriter(
                new BufferedWriter(new FileWriter("pedidos.txt")))) {

            for (Pedido p : pedidos) {

                pw.println("Pedido: " + p.getNumeroPedido());
                pw.println("Cliente: " + p.getCliente().getNombre() + " "
                        + p.getCliente().getApellido());
                pw.println("Canal: " + p.getMedioventa());
                pw.println("Importe: $" + p.calcularTotal());
                pw.println();

            }

            System.out.println("Archivo generado correctamente.");

        } catch (IOException e) {

            System.out.println("Error al escribir el archivo.");

        }

    }

    public void guardarPedidos() {

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("pedidos.dat"))) {

            out.writeObject(pedidos);

            System.out.println("Pedidos guardados correctamente.");

        } catch (IOException e) {

            System.out.println("Error al guardar los pedidos.");

        }

    }
    
    public void recuperarPedidos() {

        try (ObjectInputStream in = new ObjectInputStream( new FileInputStream("pedidos.dat"))) {

            pedidos = (ArrayList<Pedido>) in.readObject();

            System.out.println("Pedidos recuperados correctamente.");

        } catch (FileNotFoundException e) {

            System.out.println("El archivo no existe.");

        } catch (ClassNotFoundException e) {

            System.out.println("Error al recuperar los datos.");

        } catch (IOException e) {

            System.out.println("Error de lectura.");

        }

    }
}
