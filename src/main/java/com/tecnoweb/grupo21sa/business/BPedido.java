package com.tecnoweb.grupo21sa.business;

import com.tecnoweb.grupo21sa.config.ConfigDB;
import com.tecnoweb.grupo21sa.config.DatabaseConnection;
import com.tecnoweb.grupo21sa.data.DPedido;
import java.util.Arrays;
import java.util.List;

public class BPedido {

    private final DPedido dPedido;

    public BPedido() {
        ConfigDB cfg = new ConfigDB();
        this.dPedido = new DPedido(new DatabaseConnection(
            cfg.getUser(), cfg.getPassword(), cfg.getHost(), cfg.getPort(), cfg.getDbName()));
    }

    public String save(int usuarioId, String direccion, String telefono, String referencia) throws Exception {
        if (direccion.isBlank()) throw new Exception("La direccion no puede estar vacia.");
        if (telefono.isBlank())  throw new Exception("El telefono no puede estar vacio.");
        String[] r = dPedido.save(usuarioId, direccion, telefono, referencia);
        if (r == null) throw new Exception("No se pudo crear el pedido. Verifique el ID de usuario.");
        return String.format("=== PEDIDO CREADO ===\nID: %s | Estado: %s | Fecha: %s\n" +
                "Ahora use: pedido addProducto (%s, productoId, cantidad)", r[0], r[2], r[1], r[0]);
    }

    public String addProducto(int pedidoId, int productoId, int cantidad) throws Exception {
        if (cantidad <= 0) throw new Exception("La cantidad debe ser mayor a 0.");
        double stock = dPedido.getStockProducto(productoId);
        if (stock < 0) throw new Exception("Producto ID " + productoId + " no encontrado.");
        if (stock < cantidad) throw new Exception("Stock insuficiente. Stock actual: " + (int)stock);
        double precio = dPedido.getPrecioProducto(productoId);
        if (!dPedido.addProducto(pedidoId, productoId, cantidad, precio))
            throw new Exception("Error al agregar producto al pedido.");
        return String.format("Producto ID %d agregado al pedido #%d | Cant: %d | Precio: Bs. %.2f | Subtotal: Bs. %.2f",
                productoId, pedidoId, cantidad, precio, precio * cantidad);
    }

    public String removeProducto(int pedidoId, int productoId) throws Exception {
        if (!dPedido.removeProducto(pedidoId, productoId))
            throw new Exception("No se encontro ese producto en el pedido.");
        return "Producto ID " + productoId + " removido del pedido #" + pedidoId;
    }

    public String updateEstado(int id, String estado) throws Exception {
        estado = estado.trim().toUpperCase();
        if (!Arrays.asList("PENDIENTE","CONFIRMADO","ENVIADO","ENTREGADO").contains(estado))
            throw new Exception("Estado invalido. Use: PENDIENTE, CONFIRMADO, ENVIADO o ENTREGADO.");
        if (!dPedido.updateEstado(id, estado))
            throw new Exception("No se encontro pedido con ID: " + id);
        return "=== PEDIDO ACTUALIZADO ===\nPedido #" + id + " -> Estado: " + estado;
    }

    public String delete(int id) throws Exception {
        if (!dPedido.delete(id))
            throw new Exception("No se pudo cancelar. Solo se pueden cancelar pedidos en estado PENDIENTE.");
        return "Pedido #" + id + " cancelado.";
    }

    public List<String[]> findAll()                     { return dPedido.findAll(); }
    public String[]       findById(int id)               { return dPedido.findById(id); }
    public List<String[]> getDetalle(int id)             { return dPedido.getDetalle(id); }
    public List<String[]> findByUsuario(int usuarioId)   { return dPedido.findByUsuario(usuarioId); }
    public List<String[]> findByEstado(String estado)    { return dPedido.findByEstado(estado); }
}
