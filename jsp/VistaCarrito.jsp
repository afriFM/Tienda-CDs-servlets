<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Carrito de la compra</title>
    <link rel="stylesheet" type="text/css" href="estilo.css">
</head>

<body>
    <h1>Carrito de la compra</h1>
    
    <!-- Si el carrito está vacío, aviso -->
    <c:choose>
        <c:when test="${carrito.vacio}">
            <p><i>El carrito esta vacio.</i></p>
        </c:when>

        <c:otherwise>
            <table width="80%">
                <tr>
                    <th>Titulo del CD</th>
                    <th>Cantidad</th>
                    <th>Precio por unidad</th>
                    <th>Importe</th>
                    <th>Eliminar</th>
                </tr>
                <c:forEach var="cd" items="${carrito.listaCD}" varStatus="status">
                    <tr>
                        <td>${cd.descripcion}</td>
                        <td>${cd.cantidad}</td>
                        <td>${cd.precio}</td>
                        <td>${cd.importe}</td>
                        <td>
                            <!-- para eliminar un cd del carrito se manda el indice del cd -->
                            <form action="tienda" method="get">
                                <input type="hidden" name="indice" value="${status.index}">
                                <!-- Se manda el formulario con nombre eliminar -->
                                <input type="submit" name = "eliminar" value="Eliminar">
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
            <br>
            <!-- Mostramos tabla con el precio total -->
            <table width="20%">
                <tr>
                    <th>Precio total</th>
                </tr>
                <tr>
                    <td> ${carrito.importeTotal}</td>
                </tr>
            </table>
            <br>
        </c:otherwise>
    </c:choose>

    <div class="botones">
        <!-- boton seguir comprando -->
        <form action="tienda" method="get">
            <!-- Se manda el formulario con nombre volver -->
            <!-- el input oculto sirve para identificar la acción -->
            <input type="hidden" name="volver" value="volver">
            <input type="image" src="imagenes/tienda.avif" width="200" height="200" alt="Seguir comprando">
            <p>Sigo comprando</p>
        </form>

        <!-- boton pagar, solo se puede si el carrito no está vacío -->
        <c:if test="${!carrito.vacio}">
            <form action="tienda" method="get">
                <!-- Se manda el formulario con nombre pagar -->
                <!-- el input oculto sirve para identificar la acción -->
                <input type="hidden" name="pagar" value="pagar">
                <input type="image" src="imagenes/cajera.avif" width="200" height="200" alt="Ir a pagar">
                <p>Me largo a pagar</p>
            </form>
        </c:if>
    </div>

</body>
</html>