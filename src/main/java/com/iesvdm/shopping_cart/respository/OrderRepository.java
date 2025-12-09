package com.iesvdm.shopping_cart.respository;

import com.iesvdm.shopping_cart.model.CustomerOrder;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * Repositorio para la entidad CustomerOrder
 * Proporciona operaciones CRUD y consultas personalizadas para órdenes de compra
 */
@Repository
public class OrderRepository {

    private final List<CustomerOrder> orders = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    /**
     * Guarda una nueva orden
     * @param order orden a guardar
     * @return orden guardada
     */
    public CustomerOrder save(CustomerOrder order) {
        if (order.getId() == null) {
            order.setId(idCounter.getAndIncrement());
        }
        orders.removeIf(o -> o.getId().equals(order.getId()));
        orders.add(order);
        return order;
    }

    /**
     * Obtiene una orden por ID
     * @param id ID de la orden
     * @return Optional con la orden si existe
     */
    public Optional<CustomerOrder> findById(Long id) {
        return orders.stream().filter(o -> o.getId().equals(id)).findFirst();
    }

    /**
     * Obtiene todas las órdenes
     * @return Lista de todas las órdenes
     */
    public List<CustomerOrder> findAll() {
        return new ArrayList<>(orders);
    }

    /**
     * Elimina una orden por ID
     * @param id ID de la orden a eliminar
     * @return true si fue eliminada, false si no existe
     */
    public boolean deleteById(Long id) {
        return orders.removeIf(o -> o.getId().equals(id));
    }

    /**
     * Elimina una orden
     * @param order orden a eliminar
     * @return true si fue eliminada, false si no existe
     */
    public boolean delete(CustomerOrder order) {
        return orders.remove(order);
    }

    /**
     * Cuenta el total de órdenes
     * @return cantidad de órdenes
     */
    public long count() {
        return orders.size();
    }

    /**
     * Verifica si existe una orden con el ID especificado
     * @param id ID de la orden
     * @return true si existe, false si no
     */
    public boolean existsById(Long id) {
        return orders.stream().anyMatch(o -> o.getId().equals(id));
    }

    /**
     * Busca una orden por su número único
     * @param orderNumber número de la orden
     * @return Optional con la orden si existe
     */
    public Optional<CustomerOrder> findByOrderNumber(String orderNumber) {
        return orders.stream().filter(o -> o.getOrderNumber().equals(orderNumber)).findFirst();
    }

    /**
     * Busca todas las órdenes con un estado específico
     * @param status estado de la orden (PENDING, SHIPPED, COMPLETED, CANCELLED)
     * @return Lista de órdenes con el estado especificado
     */
    public List<CustomerOrder> findByStatus(String status) {
        return orders.stream().filter(o -> o.getStatus().equals(status)).collect(Collectors.toList());
    }

    /**
     * Busca todas las órdenes con un estado de pago específico
     * @param paymentStatus estado del pago (PENDING, PAID, FAILED, REFUNDED)
     * @return Lista de órdenes con el estado de pago especificado
     */
    public List<CustomerOrder> findByPaymentStatus(String paymentStatus) {
        return orders.stream().filter(o -> o.getPaymentStatus().equals(paymentStatus)).collect(Collectors.toList());
    }

    /**
     * Busca todas las órdenes de un país específico de facturación
     * @param billingCountry país de facturación
     * @return Lista de órdenes del país especificado
     */
    public List<CustomerOrder> findByBillingCountry(String billingCountry) {
        return orders.stream().filter(o -> o.getBillingCountry().equals(billingCountry)).collect(Collectors.toList());
    }

    /**
     * Busca todas las órdenes de un país específico de envío
     * @param shippingCountry país de envío
     * @return Lista de órdenes del país especificado
     */
    public List<CustomerOrder> findByShippingCountry(String shippingCountry) {
        return orders.stream().filter(o -> o.getShippingCountry().equals(shippingCountry)).collect(Collectors.toList());
    }

    /**
     * Busca todas las órdenes con un método de pago específico
     * @param paymentMethod método de pago (CREDIT_CARD, PAYPAL, DEBIT_CARD)
     * @return Lista de órdenes con el método de pago especificado
     */
    public List<CustomerOrder> findByPaymentMethod(String paymentMethod) {
        return orders.stream().filter(o -> o.getPaymentMethod().equals(paymentMethod)).collect(Collectors.toList());
    }

    /**
     * Busca todas las órdenes creadas en un rango de fechas
     * @param startDate fecha de inicio
     * @param endDate fecha de fin
     * @return Lista de órdenes creadas en el rango de fechas
     */
    public List<CustomerOrder> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return orders.stream()
                .filter(o -> !o.getCreatedAt().isBefore(startDate) && !o.getCreatedAt().isAfter(endDate))
                .sorted((o1, o2) -> o2.getCreatedAt().compareTo(o1.getCreatedAt()))
                .collect(Collectors.toList());
    }

    /**
     * Busca todas las órdenes que utilizaron un cupón específico
     * @param couponId ID del cupón
     * @return Lista de órdenes que utilizaron el cupón
     */
    public List<CustomerOrder> findByCouponId(Long couponId) {
        return orders.stream()
                .filter(o -> o.getCoupon() != null && o.getCoupon().getId().equals(couponId))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene el total de ventas (sum de finalTotal)
     * @return Suma de todos los totales finales
     */
    public Double getTotalSales() {
        return orders.stream()
                .mapToDouble(o -> o.getFinalTotal().doubleValue())
                .sum();
    }

    /**
     * Obtiene el total de ventas para un estado específico
     * @param status estado de la orden
     * @return Suma de los totales finales para el estado especificado
     */
    public Double getTotalSalesByStatus(String status) {
        return orders.stream()
                .filter(o -> o.getStatus().equals(status))
                .mapToDouble(o -> o.getFinalTotal().doubleValue())
                .sum();
    }

    /**
     * Obtiene el total de descuentos aplicados
     * @return Suma de todos los descuentos
     */
    public Double getTotalDiscounts() {
        return orders.stream()
                .mapToDouble(o -> o.getDiscountTotal().doubleValue())
                .sum();
    }

    /**
     * Cuenta el número de órdenes con un estado específico
     * @param status estado de la orden
     * @return Cantidad de órdenes con ese estado
     */
    public long countByStatus(String status) {
        return orders.stream().filter(o -> o.getStatus().equals(status)).count();
    }

    /**
     * Cuenta el número de órdenes con un estado de pago específico
     * @param paymentStatus estado del pago
     * @return Cantidad de órdenes con ese estado de pago
     */
    public long countByPaymentStatus(String paymentStatus) {
        return orders.stream().filter(o -> o.getPaymentStatus().equals(paymentStatus)).count();
    }

    /**
     * Obtiene todas las órdenes pendientes de pago
     * @return Lista de órdenes con estado de pago PENDING
     */
    public List<CustomerOrder> findPendingPayments() {
        return orders.stream()
                .filter(o -> "PENDING".equals(o.getPaymentStatus()))
                .sorted((o1, o2) -> o2.getCreatedAt().compareTo(o1.getCreatedAt()))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todas las órdenes completadas
     * @return Lista de órdenes con estado COMPLETED
     */
    public List<CustomerOrder> findCompletedOrders() {
        return orders.stream()
                .filter(o -> "COMPLETED".equals(o.getStatus()))
                .sorted((o1, o2) -> o2.getCreatedAt().compareTo(o1.getCreatedAt()))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todas las órdenes en proceso (PENDING o SHIPPED)
     * @return Lista de órdenes en proceso
     */
    public List<CustomerOrder> findOrdersInProgress() {
        return orders.stream()
                .filter(o -> "PENDING".equals(o.getStatus()) || "SHIPPED".equals(o.getStatus()))
                .sorted((o1, o2) -> o2.getCreatedAt().compareTo(o1.getCreatedAt()))
                .collect(Collectors.toList());
    }

    /**
     * Busca órdenes por nombre de cliente en facturación
     * @param billingName nombre del cliente
     * @return Lista de órdenes del cliente
     */
    public List<CustomerOrder> findByBillingNameContainingIgnoreCase(String billingName) {
        return orders.stream()
                .filter(o -> o.getBillingName().toLowerCase().contains(billingName.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Busca órdenes por nombre de cliente en envío
     * @param shippingName nombre del cliente
     * @return Lista de órdenes para el cliente
     */
    public List<CustomerOrder> findByShippingNameContainingIgnoreCase(String shippingName) {
        return orders.stream()
                .filter(o -> o.getShippingName().toLowerCase().contains(shippingName.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene la orden más reciente
     * @return La orden más recientemente creada
     */
    public Optional<CustomerOrder> findMostRecentOrder() {
        return orders.stream()
                .max((o1, o2) -> o1.getCreatedAt().compareTo(o2.getCreatedAt()));
    }

    /**
     * Busca órdenes por ciudad de facturación
     * @param city ciudad de facturación
     * @return Lista de órdenes de la ciudad
     */
    public List<CustomerOrder> findByBillingCity(String city) {
        return orders.stream().filter(o -> o.getBillingCity().equals(city)).collect(Collectors.toList());
    }

    /**
     * Busca órdenes por ciudad de envío
     * @param city ciudad de envío
     * @return Lista de órdenes para esa ciudad
     */
    public List<CustomerOrder> findByShippingCity(String city) {
        return orders.stream().filter(o -> o.getShippingCity().equals(city)).collect(Collectors.toList());
    }
}

