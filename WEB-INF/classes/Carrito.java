import java.io.Serializable;
import java.util.ArrayList;

public class Carrito implements Serializable{
    private ArrayList<CD> listaCD;

    //constructor vacio necesaario para javabean
    public Carrito(){
        this.listaCD=new ArrayList<CD>();
    }

    //Añadir un cd al carrito
    public void anhadirCD(String desc, int cant){
        for(CD cd:listaCD){
            if(cd.getDescripcion().equals(desc)){
                cd.setCantidad(cd.getCantidad()+cant);
                return;
            }
        }
        //si no está lo añadimos
        listaCD.add(new CD(desc, cant));
    }

    //eliminar un cd del carrito
    public void eliminarCD(int pos){
        if (pos>=0 && pos<listaCD.size()){
            listaCD.remove(pos);
        }
    }

    //vaciar el carrito entero
    public void vaciar(){
        listaCD.clear();
    }

    //sumo total de todos los cds del carrito
    public double getImporteTotal(){
        double total=0;
        for (CD cd:listaCD){
            total+=cd.getImporte();
        }
        return total;
    }

    //devuelve true si el carrito no tiene cds
    public boolean isVacio() {
        return listaCD.isEmpty();
    }

    public ArrayList<CD> getListaCD(){ 
        return listaCD; 
    }

    public void setListaCD(ArrayList<CD> lista){ 
        this.listaCD = lista; 
    }
}
