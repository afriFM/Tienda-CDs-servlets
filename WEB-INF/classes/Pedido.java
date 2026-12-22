import java.io.Serializable;

public class Pedido implements Serializable{
    private int id;
    private double importeTotal;
    private String emailUsuario;

    //constructor vacio necesaario para javabean
    public Pedido(){
        this.id=0;
        this.importeTotal=0;
        this.emailUsuario="";
    }

    public int getId(){ 
        return id; 
    }

    public void setId(int id){
        this.id=id; 
    }

    public double getImporteTotal(){ 
        return importeTotal; 
    }

    public void setImporteTotal(double imp){ 
        this.importeTotal=imp; 
    }

    public String getEmailUsuario(){ 
        return emailUsuario; 
    }

    public void setEmailUsuario(String email){ 
        this.emailUsuario=email; 
    }
}
