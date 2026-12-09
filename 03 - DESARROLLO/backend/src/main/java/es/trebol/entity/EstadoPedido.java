package es.trebol.entity;

/**
 * Estados de un pedido. PROVISIONAL: la lista definitiva está pendiente de confirmar
 * (debe coincidir con la restricción {@code ck_pedido_estado} del esquema SQL).
 */
public enum EstadoPedido {
    PENDIENTE,
    EN_PREPARACION,
    ENVIADO,
    ENTREGADO,
    CANCELADO
}
