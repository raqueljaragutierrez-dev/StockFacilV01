/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.stockfacil.controller;

import com.stockfacil.dao.ProveedorDAO;
import com.stockfacil.model.Proveedor;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/proveedores")
public class ProveedorServlet extends HttpServlet {

    //creamos objeto de la clase ProveedorDAO q permite acceder a los metodos encargados de  trabajar con los proveedores den la base d datos
    //ProveedorDAO es la clase q contiene los metodos para trabajar con los proveedores en la base d datos. dao es el nombre d la variable q guarda la referencia al objeto
    // new ProveedorDAO() crea un nuevo objeto d la clase Proveedor
    private final ProveedorDAO dao = new ProveedorDAO();

    //doGet: este metodo muestra infromacion y formularios,por ejemplo: Listar: mostrar todos los proveedores, Nuevo: mostrar el formulario para registrar un proveedor
    //Editar: buscar un proveedor por su Id y mostrar sus datos en el formulario
    //doPost: este metodo procesa operaciones lo utilizamos para las acciones q envian datos o modifican la informacion
    //por ejemplo: Guardar: validar los datos y registrar un proveedor nuevo o actualizar uno existente
    //Desactivar: cambiar el estado del proveedor para q deje de estar activo
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String accion = req.getParameter("accion");
        if (accion == null) {
            accion = "lista";
        }
        try {
            switch (accion) {
                case "lista":
                    req.setAttribute("proveedores", dao.lista());
                    mostrar("proveedores/lista", req, resp);
                    break;
                case "nuevo":
                    Proveedor nuevo = new Proveedor();
                    nuevo.setActivo(true);
                    req.setAttribute("proveedor", nuevo);
                    mostrar("proveedores/form", req, resp);
                    break;
                case "editar":
                    int id = Integer.parseInt(req.getParameter("id"));
                    Proveedor proveedor = dao.buscarPorId(id);
                    if (proveedor == null) {
                        resp.sendRedirect("proveedores");
                        return;
                    }
                    req.setAttribute("proveedor", proveedor);
                    mostrar("proveedores/form", req, resp);
                    break;
                default:
                    resp.sendRedirect("proveedores");
                    break;
            }
        } catch (SQLException | NumberFormatException e) {
            throw new ServletException("Error al consultar proveedores.", e);
        }
    }

    //procesar operaciones, cuando se guarda o se desacctiva un proveedor se ejecuta este metodo
    //HttpServletRequest req representa la solicitud q llega desde el navegador, por medio d req obtenemos los datos q el usuario escribio o selecciono en el formulario
    //HttpServletResponse resp representa la respuesta q el servidor enviara al navegador
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");//establece q lo datos enviados desde el formulario deben interpretarse utilizando la codificacion UTF-8
        String accion = req.getParameter("accion");//obtiene la accion solicitada, en el formulario tenemos la linea q contiene a accion
        try {//si aacion es null utiliza una cadena vacia, si accion tiene un valor utiliza ese valor
            switch (accion == null ? "" : accion) {
                case "guardar"://si la variable accion contiene el la palabra guardar
                    guardar(req, resp);//llama al metodo guardar q se encarga de validar los datos y registrar un proveedor nuevo o actualizar uno existente
                    break;
                case "desactivar":
                    int id = Integer.parseInt(req.getParameter("id"));//aqui se obtiene el identificador dl proveedor q se desea desactivar
                    dao.desactivar(id);//llama al metodo desactivar 
                    resp.sendRedirect("proveedores");//redirige al navegador a la direccion d proveedores, xq cuando se desactiva un proveedor que el usuario regrese a la lista de proveedores
                    break;
            }
        } catch (SQLException | NumberFormatException e) {
            throw new ServletException("Error al Procesar proveedores.", e);
        }
    }

    //VALIDAR Y GUARDAR PROVEEDOR
    private void guardar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        String nombre = req.getParameter("nombre");
        String cedula = req.getParameter("cedulaJuridica");
        String telefono = req.getParameter("telefono");
        String correo = req.getParameter("correo");
        nombre = nombre == null ? "" : nombre.trim();
        cedula = cedula == null ? "" : cedula.trim();
        telefono = telefono == null ? "" : telefono.trim();
        correo = correo == null ? "" : correo.trim();
        String idTexto = req.getParameter("idProveedor");
        int id = 0;
        if (idTexto != null && !idTexto.trim().isEmpty()) {
            id = Integer.parseInt(idTexto);
        }
        Proveedor p = new Proveedor();
        p.setIdProveedor(id);
        p.setNombre(nombre);
        p.setCedulaJuridica(cedula);
        p.setTelefono(telefono);
        p.setCorreo(correo);
        //conservar el estado del proveedor al editar
        if (id > 0) {
            Proveedor existente = dao.buscarPorId(id);
            if (existente == null) {
                resp.sendRedirect("proveedores");
                return;
            }
            // Obtener el estado de la casilla Activo
            p.setActivo(req.getParameter("activo") != null);
            //p.setActivo(existente.isActivo());
        } else {
            p.setActivo(true);
        }
        List<String> errores = new ArrayList<>();
        //validar nombre
        if (nombre.isEmpty()) {
            errores.add("El nombre es obligatorio");
        }
        //validar cedula
        if (cedula.isEmpty()) {
            errores.add("La cedula juridica es obligatoria");
        } else if (dao.existeCedula(cedula, id)) {
            errores.add("Ya existe un proveedor con esa cedula juridica.");
        }
        //validar telefono
        if (!telefono.isEmpty() && !telefono.matches("\\d{8}")) {
            errores.add("El telefono debe contener exactamente 8 digitos.");
        }
        //validar correo
        if (!correo.isEmpty() && !correo.contains("@")) {
            errores.add("El correo debe contener el simbolo @.");
        }
        //mostrar los errores juntos
        if (!errores.isEmpty()) {
            req.setAttribute("errores", errores);
            req.setAttribute("proveedor", p);
            mostrar("proveedores/form", req, resp);
            return;
        }
        //insertar o actualizar
        if (id == 0) {
            dao.insertar(p);
        } else {
            dao.actualizar(p);
        }
        //regresar a la lista
        resp.sendRedirect("proveedores");
    }

    private void mostrar(String vista, HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/" + vista + ".jsp").forward(req, resp);
    }

}
