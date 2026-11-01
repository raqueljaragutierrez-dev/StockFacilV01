
package com.stockfacil.dao;

import com.stockfacil.config.Conexion;
import com.stockfacil.model.Proveedor;
//hacemos import para la conexion con base d datos
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO {
     //metodo q devuelve todos los proveedores de la tabla
    public List<Proveedor> lista() throws SQLException {
        String sql = "SELECT * FROM proveedor ORDER BY nombre";
        //guardamos en la lista
        List<Proveedor> lista = new ArrayList<>();

        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {//avanza a la siguiente fila
                lista.add(mapear(rs));//llama metodo, 
            }
        }
        return lista;
    }
    //Proveedor: indica que devuelve un objeto de tipo Proveedor. recibe el identificador del proveedor q queremos buscar
   public Proveedor buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM proveedor WHERE id_proveedor = ?";//buscamos todos los campos del proveedor cuyo id_proveedor coinicda con el valor q recibimos
          //abre la conexion y prepara la consulta SQL
        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);//asigna el id, reemplaza el signo ? de la consulta por el id recibido
             //ejecucion de la consulta, ejecuta el SELECT  y guarda los resultados en un ResultSet.
            try (ResultSet rs = ps.executeQuery()) {

                return rs.next() ? mapear(rs) : null;//retorna el resultado
              //si rs.next() encuentra un registro utiliza mapear(rs) para convertirlo en un objeto Proveedor, sino encuentra ningun registro devuelve null
            }

        }

    }
   //mapear carga todas las consultas
    private Proveedor mapear(ResultSet rs) throws SQLException {
        Proveedor c = new Proveedor();//crea un objeto proveedor
        c.setIdProveedor(rs.getInt("id_proveedor"));//obtiene el id
        c.setNombre(rs.getString("nombre"));
        c.setCedulaJuridica(rs.getString("cedula_juridica"));
        c.setTelefono(rs.getString("telefono"));
        c.setCorreo(rs.getString("correo"));
        c.setActivo(rs.getBoolean("activo"));
        return c;//retorna el objeto
    }
    
     public boolean existeCedula(String cedula, int idExcluir) throws SQLException {

        String sql = "SELECT COUNT(*) FROM proveedor WHERE cedula_juridica = ? AND id_proveedor <> ?";

        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cedula);//devuelve cedula

            ps.setInt(2, idExcluir);

            try (ResultSet rs = ps.executeQuery()) {

                rs.next();

                return rs.getInt(1) > 0;

            }

        }
    }
       public void insertar(Proveedor p) throws SQLException {
         //cada signo ? representa un valor q vamos a enviar a la base de datos
        String sql = "INSERT INTO proveedor (nombre, cedula_juridica, telefono, correo) VALUES (?, ?, ?, ?)";

        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());

            ps.setString(2, p.getCedulaJuridica());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getCorreo());

            ps.executeUpdate();//ejecuta la instruccion SQL y realiza la insercion del proveedor en la base de datos

        }
    }
        public void actualizar(Proveedor p) throws SQLException {
         //WHERE id_proveedor le indicamos a MySQL q solamente debe actualizar el proveedor cuyo ID coincida con el q estamos enviando 
        String sql = "UPDATE proveedor SET nombre = ?, cedula_juridica = ?,  telefono=?, correo=?,  activo = ? WHERE id_proveedor = ?";

        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCedulaJuridica());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getCorreo());
            ps.setBoolean(5, p.isActivo());
            ps.setInt(6, p.getIdProveedor());
            ps.executeUpdate();//ejecuta la instruccion SQL y realiza la insercion de los cambios
        }
    }
        public void desactivar(int id) throws SQLException {

        String sql = "UPDATE proveedor SET activo = 0 WHERE id_proveedor = ?";

        try (Connection con = Conexion.obtener(); PreparedStatement ps = con.prepareStatement(sql)) {//se prepara la consulta

            ps.setInt(1, id);//se guarda

            ps.executeUpdate();

        }

    }

}
