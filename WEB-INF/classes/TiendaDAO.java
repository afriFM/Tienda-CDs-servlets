import java.sql.*;

public class TiendaDAO{
    private static final String host="localhost";
    private static final String database="minitienda";
    private static final String DB_USER="postgres";
    private static final String DB_PASS="1234";
   
    protected void testDriver() throws Exception{
        try{
            Class.forName("org.postgresql.Driver");
            System.out.println("Encontrado el driver de PostgreSQL");
        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL JDBC Driver no encontrado...");
            throw e;
        }
    }

    
    public TiendaDAO(){
        try{
            testDriver();
        }catch(Exception e){
            System.err.println("ERROR: Driver PostgreSQL no disponible. " + "Asegurate de tener postgresql-XX.jar en WEB-INF/lib/");
        }
    }

    protected Connection obtenerConexion() throws Exception {
        String url="";
        try{
            url = "jdbc:postgresql://" + host + "/" + database;
            Connection con = DriverManager.getConnection(url, DB_USER, DB_PASS);
            System.out.println("Conexion establecida con " + url + "...");
            return con;
        }catch(SQLException e){
            System.out.println("Conexion NO establecida con " + url);
            throw e;
        }
    }

    protected int ejecutarOperacion(Connection con, String sqlStatement) throws Exception{
        Statement s = null;
        try{
            s=con.createStatement();
            
            //si incluye returnig necesita el id creado por postgresql
            if (sqlStatement.toUpperCase().contains("RETURNING")){
                ResultSet rs = s.executeQuery(sqlStatement);
                if(rs!=null && rs.next()){
                    int id=rs.getInt(1);
                    rs.close();
                    return id;
                }
                return -1;
            }
            s.executeUpdate(sqlStatement);
            return 1;

        }catch(SQLException e){
            System.out.println("Error ejecutando sentencia SQL: " + e.getMessage());
            throw e;
        }finally{
            try{
                if(s!=null){
                    s.close();
                }
            }catch(SQLException e){}
        }
    }

    protected ResultSet ejecutarConsulta(Connection con, String sqlStatement) throws Exception{
        try{
            Statement s = con.createStatement();
            ResultSet rs= s.executeQuery(sqlStatement);
            return rs;
        }catch(SQLException e){
            System.out.println("Error ejecutando la sentencia SQL");
            throw e;
        }
    }

    //busca un usuario por el email y la contraseña
    public Usuario buscarUsuario(String email, String contr){
        Connection con=null;
        try{
            con=obtenerConexion();
            String sql= "select * from usuarios where email = '" + email + "' and password = '" + contr + "'";
            ResultSet rs = ejecutarConsulta(con, sql);

            if (rs.next()){
                Usuario usu=new Usuario();
                usu.setNombre(rs.getString("nombre"));
                usu.setEmail(rs.getString("email"));
                usu.setTipoTarjeta(rs.getString("tipo_tarjeta"));
                usu.setNumTarjeta(rs.getString("num_tarjeta"));
                rs.close();
                return usu;
            }
            rs.close();

        }catch(Exception e){
            System.err.println("Error al buscar usuario: " + e.getMessage());
        }finally{
            try{ 
                if(con!=null){
                    con.close(); 
                }
            }catch(SQLException e){}
        }
        return null;
    }

    //devuelve true si ya hay un usu registrado con ese email
    public boolean existeUsuario(String email){
        Connection con=null;
        try{
            con=obtenerConexion();
            String sql= "select id from usuarios where email = '" + email + "'";
            ResultSet rs=ejecutarConsulta(con, sql);
            boolean existe=rs.next();
            rs.close();

            return existe;
        }catch(Exception e){
            System.err.println("Error al comprobar usuario: " + e.getMessage());
        }finally{
            try{ 
                if(con!=null){
                    con.close(); 
                }
            }catch(SQLException e){}
        }
        return false;
    }

    //registra un nuevo usuario
    public boolean registrarUsuario(Usuario usu){
        Connection con=null;
        try{
            con=obtenerConexion();
            String sql= "insert into usuarios (nombre, email, password, tipo_tarjeta, num_tarjeta) " + "values ('" + usu.getNombre() + "', '" + usu.getEmail() + "', '" + usu.getContrasenha() + "', '" + usu.getTipoTarjeta() + "', '" + usu.getNumTarjeta() + "')";
            ejecutarOperacion(con, sql);

            return true;
        }catch(Exception e){
            System.err.println("Error al registrar usuario: " + e.getMessage());
        }finally{
            try{ 
                if(con!=null){
                    con.close(); 
                }
            }catch(SQLException e){}
        }
        return false;
    }

    //guarda un pedido en la base de datos y devuelve el pedido con el id generado
    public Pedido guardarPedido(double imp, String email){
        Connection con=null;
        try{
            con=obtenerConexion();
            String sql= "insert into pedidos (importe, email_usuario) values (" + imp + ", '" + email + "') RETURNING id";
            int idGenerado=ejecutarOperacion(con, sql);
            if(idGenerado!= -1){
                Pedido pedido=new Pedido();
                pedido.setId(idGenerado);
                pedido.setImporteTotal(imp);
                pedido.setEmailUsuario(email);
                return pedido;
            }

        }catch(Exception e){
            System.err.println("Error al guardar pedido: " + e.getMessage());
        }finally{
            try{ 
                if(con != null){
                    con.close(); 
                }
            }catch(SQLException e){}
        }
        return null;
    }
}