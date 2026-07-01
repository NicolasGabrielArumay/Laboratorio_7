
package Mat_NoodlesSLR;

import java.util.ArrayList;

public class Sistema {
    
    public void AgregarPedido(Pedido pedido, ArrayList<Pedido> pedidos){
    
        pedidos.add(pedido);
    
    }
    
    public void BuscarPedido(ArrayList<Pedido> pedidos, int posicion){

        pedidos.get(posicion);

    }
    
    public void ListarPedido(){
    
    
    
    }
}
