import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class tienda extends HttpServlet {
    TiendaDAO dao = new TiendaDAO();

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        //sesion para tener carrito
        HttpSession sesion = request.getSession(true);

        Carrito carrito = (Carrito) sesion.getAttribute("carrito");
        if(carrito == null){
            carrito = new Carrito();
            sesion.setAttribute("carrito", carrito);
        }

        //Redirigir a la vista pedida
        if(request.getParameter("anhadir") != null){
            String cd = request.getParameter("cd");
            String cantidadS = request.getParameter("cantidad");
            if (cd != null && cantidadS != null) {
                int cantidad = Integer.parseInt(cantidadS.trim());
                carrito.anhadirCD(cd, cantidad);
            }

            gotoPage("/jsp/VistaCarrito.jsp", request, response); 

        }else if(request.getParameter("eliminar") != null){
            String indiceS = request.getParameter("indice");
            if (indiceS != null) {
                int indice = Integer.parseInt(indiceS);
                carrito.eliminarCD(indice);
            }

            gotoPage("/jsp/VistaCarrito.jsp", request, response); 

        }else if(request.getParameter("pagar") != null){
            gotoPage("/jsp/VistaFinal.jsp", request, response); 

        }else if(request.getParameter("irSesion") != null){
            gotoPage("/jsp/VistaLogin.jsp", request, response); 

        }else if(request.getParameter("iniciarSesion") != null){
            String email=request.getParameter("email");
            String contrasenha=request.getParameter("contrasenha");
            Usuario usuario = dao.buscarUsuario(email, contrasenha);

            if(usuario != null){  //login correcto
                procesarPedido(request, response, sesion, carrito, usuario);

            }else{ //login incorrecto
                request.setAttribute("errorLogin", "Email o contrasena incorrectos. Intentalo de nuevo.");
                gotoPage("/jsp/VistaLogin.jsp", request, response); 
            }

        }else if(request.getParameter("registro") != null){
            String nombre = request.getParameter("nombre");
            String email = request.getParameter("email");
            String contrasenha = request.getParameter("contrasenha");
            String tipoTarjeta = request.getParameter("tipoTarjeta");
            String numTarjeta = request.getParameter("numTarjeta");

            if(dao.existeUsuario(email)){ //ya existe una cuenta cone ste email
                request.setAttribute("errorLogin", "Ya existe una cuenta con ese email. Inicia sesion.");
                gotoPage("/jsp/VistaLogin.jsp", request, response); 

            }else{ //creamos una cuenta
                Usuario usuario = new Usuario();
                usuario.setNombre(nombre);
                usuario.setEmail(email);
                usuario.setContrasenha(contrasenha);
                usuario.setTipoTarjeta(tipoTarjeta);
                usuario.setNumTarjeta(numTarjeta);

                if(dao.registrarUsuario(usuario)){
                    procesarPedido(request, response, sesion, carrito, usuario);

                }else{
                    request.setAttribute("errorLogin", "Error al registrar el usuario. Intentalo de nuevo.");
                    gotoPage("/jsp/VistaLogin.jsp", request, response); 
                }
            }

        }else if(request.getParameter("volver") != null){
            response.sendRedirect("index.html");

        }else if(request.getParameter("irRegistro") != null){
            gotoPage("/jsp/VistaRegistro.jsp", request, response);

        }else{ //mostrar el carrito por defecto
            gotoPage("/jsp/VistaCarrito.jsp", request, response); 
        }
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    //guardar el pedido en la base de datos e ir a la vista de confirmacion
    private void procesarPedido(HttpServletRequest request, HttpServletResponse response, HttpSession sesion, Carrito carrito, Usuario usuario) throws ServletException, IOException{
        //guardar el pedido en la base de datos
        Pedido pedido=dao.guardarPedido(carrito.getImporteTotal(), usuario.getEmail());

        //datos para la vista de confirmacion
        request.setAttribute("usuario", usuario);
        request.setAttribute("pedido",  pedido);
        request.setAttribute("carrito", carrito);

        //limpiar carrito y cerrar sesion
        sesion.removeAttribute("carrito");
        sesion.invalidate();

        //vista de confirmacion
        gotoPage("/jsp/VistaConfirmacion.jsp", request, response);
    }

    
    private void gotoPage(String address, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
	RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(address);
	dispatcher.forward(request, response);
    }
}
