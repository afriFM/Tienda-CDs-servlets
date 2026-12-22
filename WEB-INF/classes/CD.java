import java.io.Serializable;
import java.util.StringTokenizer;

public class CD implements Serializable{
    private String descripcion; //descripcion entero con los |
    private String titulo;
    private String artista;
    private String pais;
    private double precio;
    private int cantidad;

    //constructor vacio necesaario para javabean
    public CD(){
        this.descripcion="";
        this.titulo="";
        this.artista="";
        this.pais="";
        this.precio=0;
        this.cantidad=0;
    }

    public CD(String desc, int cant){
        this.descripcion=desc;
        this.cantidad=cant;
        dividirDesc(descripcion);
    }

    //funcion para dividir los campos de la descripcion
    private void dividirDesc(String desc){
        StringTokenizer t = new StringTokenizer(desc,"|");
        this.titulo=t.nextToken().trim();
        this.artista=t.nextToken().trim();
        this.pais=t.nextToken().trim();
        String precioStr=t.nextToken().trim();
        precioStr = precioStr.replace("$", "").trim();
        this.precio = Double.parseDouble(precioStr);
    }

    public String getDescripcion(){ 
        return descripcion; 
    }
    
    public void setDescripcion(String desc){ 
        this.descripcion=desc; 
        dividirDesc(desc); 
    }

    public String getTitulo(){
        return titulo; 
    }

    public void setTitulo(String tit){ 
        this.titulo=tit; 
    }

    public String getArtista(){ 
        return artista; 
    }
    
    public void setArtista(String art){
        this.artista=art; 
    }

    public String getPais(){
        return pais; 
    }

    public void setPais(String pais){ 
        this.pais=pais; 
    }

    public double getPrecio(){ 
        return precio; 
    }

    public void setPrecio(double prec){ 
        this.precio=prec; 
    }

    public int getCantidad(){ 
        return cantidad; 
    }
    
    public void setCantidad(int cant){
        this.cantidad=cant; 
    }

    //precio del cd por cantidad que se va a comprar
    public double getImporte(){ 
        double imp = precio * cantidad;
        return imp; 
    }
}
