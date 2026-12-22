import java.io.Serializable;

public class Usuario implements Serializable{
    private String nombre;
    private String email;
    private String contrasenha;
    private String tipoTarjeta;
    private String numTarjeta;

    //constructor vacio necesaario para javabean
    public Usuario(){
        this.nombre="";
        this.email="";
        this.contrasenha="";
        this.tipoTarjeta="";
        this.numTarjeta="";
    }

    public String getNombre(){ 
        return nombre; 
    }

    public void setNombre(String nom){ 
        this.nombre=nom; 
    }

    public String getEmail(){ 
        return email; 
    }
    
    public void setEmail(String email){ 
        this.email=email; 
    }

    public String getContrasenha(){ 
        return contrasenha; 
    }
    
    public void setContrasenha(String cont){ 
        this.contrasenha=cont; 
    }

    public String getTipoTarjeta(){ 
        return tipoTarjeta; 
    }

    public void setTipoTarjeta(String tarjeta){ 
        this.tipoTarjeta=tarjeta; 
    }

    public String getNumTarjeta(){ 
        return numTarjeta; 
    }

    public void setNumTarjeta(String num){ 
        this.numTarjeta=num; 
    }
}
