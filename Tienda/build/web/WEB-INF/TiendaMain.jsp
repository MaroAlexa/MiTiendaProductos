<%-- 
    Document   : TiendaMain
    Created on : 20 jun 2026, 2:52:56 p. m.
    Author     : Jessica
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="TiendaTipoProduct.TipoProduct"%>
<%@page import="Tienda.Producto"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
        <title>JSP Page</title>
    </head>
    <body>
<% 
    List<Producto> productoList = (List<Producto>) request.getAttribute("listProductos");
%>

<div class="container">
    <h1>Productos </h1>
    <form action="ProductoServlet" method="POST">
        <div class="form-floating mb-3">
            <input type="text" name="nombre" class="form-control" id="floatingInput" placeholder="name@example.com">
            <label for="floatingInput">Nombre</label>
        </div>
        <div class="form-floating mb-3">
            <input type="text" name="precio" class="form-control" id="floatingInput" placeholder="name@example.com">
            <label for="floatingInput">Precio</label>
        </div>
        <div class="form-floating mb-3">
            <input type="number" name="stock" class="form-control" id="floatingInput" placeholder="name@example.com">
            <label for="floatingInput">Stock</label>
        </div>

        <hr>
        <button class="btn btn-primary" type="submit">Submit</button>
    </form>
    <hr>
    <table class="table table-hover">
        <thead>
            <tr>
                <th scope="col">ID</th>
                <th scope="col">Nombre</th>
                <th scope="col">Precio</th>
                <th scope="col">Stock</th>
            </tr>
        </thead>
        <tbody>
            <% for (Producto producto : productoList) { %>
            <tr>
                <th><%= producto.getProductID()%></th>
                <th><%= producto.getNombre()%></th>
                <th><%= producto.getPrecio() %></th>
                <th><%= producto.getStock() %></th>
            </tr>
            <% } %>
        </tbody>
    </table>
</div>

</body>
</html>
