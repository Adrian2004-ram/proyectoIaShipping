package com.iesvdm.shopping_cart.respository;

import com.iesvdm.shopping_cart.model.OrderItem;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * Repositorio para la entidad OrderItem
 * Proporciona operaciones CRUD y consultas personalizadas para artículos de órdenes
 */
@Repository
public class OrderItemRepository {

    private final List<OrderItem> orderItems = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    /**
     * Guarda un nuevo artículo de orden
     * @param orderItem artículo de orden a guardar
     * @return artículo guardado
     */
    public OrderItem save(OrderItem orderItem) {
        if (orderItem.getId() == null) {
            orderItem.setId(idCounter.getAndIncrement());
        }
        orderItems.removeIf(oi -> oi.getId().equals(orderItem.getId()));
        orderItems.add(orderItem);
        return orderItem;
    }

    /**
     * Obtiene un artículo de orden por ID
     * @param id ID del artículo
     * @return Optional con el artículo si existe
     */
    public Optional<OrderItem> findById(Long id) {
        return orderItems.stream().filter(oi -> oi.getId().equals(id)).findFirst();
    }

    /**
     * Obtiene todos los artículos de órdenes
     * @return Lista de todos los artículos
     */
    public List<OrderItem> findAll() {
        return new ArrayList<>(orderItems);
    }

    /**
     * Elimina un artículo de orden por ID
     * @param id ID del artículo a eliminar
     * @return true si fue eliminado, false si no existe
     */
    public boolean deleteById(Long id) {
        return orderItems.removeIf(oi -> oi.getId().equals(id));
    }

    /**
     * Elimina un artículo de orden
     * @param orderItem artículo a eliminar
     * @return true si fue eliminado, false si no existe
     */
    public boolean delete(OrderItem orderItem) {
        return orderItems.remove(orderItem);
    }

    /**
     * Cuenta el total de artículos
     * @return cantidad de artículos
     */
    public long count() {
        return orderItems.size();
    }

    /**
     * Verifica si existe un artículo con el ID especificado
     * @param id ID del artículo
     * @return true si existe, false si no
     */
    public boolean existsById(Long id) {
        return orderItems.stream().anyMatch(oi -> oi.getId().equals(id));
    }

    /**
     * Busca todos los artículos de una orden específica
     * @param orderId ID de la orden
     * @return Lista de artículos de la orden
     */
    public List<OrderItem> findByCustomerOrderId(Long orderId) {
        return orderItems.stream()
                .filter(oi -> oi.getCustomerOrder() != null && oi.getCustomerOrder().getId().equals(orderId))
                .collect(Collectors.toList());
    }

    /**
     * Busca todos los artículos de un producto específico
     * @param productId ID del producto
     * @return Lista de artículos que contienen ese producto
     */
    public List<OrderItem> findByProductId(Long productId) {
        return orderItems.stream()
                .filter(oi -> oi.getProduct() != null && oi.getProduct().getId().equals(productId))
                .collect(Collectors.toList());
    }

    /**
     * Busca artículos por nombre de producto
     * @param productName nombre del producto
     * @return Lista de artículos con ese nombre de producto
     */
    public List<OrderItem> findByProductNameContainingIgnoreCase(String productName) {
        return orderItems.stream()
                .filter(oi -> oi.getProductName().toLowerCase().contains(productName.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene el total de artículos vendidos
     * @return Cantidad total de artículos vendidos
     */
    public Long getTotalQuantitySold() {
        return orderItems.stream()
                .mapToLong(OrderItem::getQuantity)
                .sum();
    }

    /**
     * Obtiene el total de ingresos por artículos
     * @return Suma de todos los totales de línea
     */
    public Double getTotalRevenue() {
        return orderItems.stream()
                .mapToDouble(oi -> oi.getLineTotal().doubleValue())
                .sum();
    }

    /**
     * Obtiene los artículos más vendidos
     * @return Lista de artículos ordenados por cantidad descendente
     */
    public List<OrderItem> findMostSoldItems() {
        return orderItems.stream()
                .sorted((oi1, oi2) -> oi2.getQuantity().compareTo(oi1.getQuantity()))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene el precio promedio de los artículos vendidos
     * @return Precio promedio
     */
    public Optional<BigDecimal> findAverageUnitPrice() {
        double average = orderItems.stream()
                .collect(Collectors.averagingDouble(oi -> oi.getUnitPrice().doubleValue()));
        return average > 0 ? Optional.of(BigDecimal.valueOf(average)) : Optional.empty();
    }

    /**
     * Obtiene el precio más alto de los artículos
     * @return Precio máximo
     */
    public Optional<BigDecimal> findMaxUnitPrice() {
        return orderItems.stream()
                .map(OrderItem::getUnitPrice)
                .max(BigDecimal::compareTo);
    }

    /**
     * Obtiene el precio más bajo de los artículos
     * @return Precio mínimo
     */
    public Optional<BigDecimal> findMinUnitPrice() {
        return orderItems.stream()
                .map(OrderItem::getUnitPrice)
                .min(BigDecimal::compareTo);
    }

    /**
     * Cuenta artículos de una orden específica
     * @param orderId ID de la orden
     * @return Cantidad de artículos en la orden
     */
    public long countByCustomerOrderId(Long orderId) {
        return orderItems.stream()
                .filter(oi -> oi.getCustomerOrder() != null && oi.getCustomerOrder().getId().equals(orderId))
                .count();
    }

    /**
     * Busca artículos con cantidad mayor a
     * @param quantity cantidad mínima
     * @return Lista de artículos con esa cantidad o superior
     */
    public List<OrderItem> findByQuantityGreaterThanEqual(Integer quantity) {
        return orderItems.stream()
                .filter(oi -> oi.getQuantity().compareTo(quantity) >= 0)
                .collect(Collectors.toList());
    }

    /**
     * Busca artículos con cantidad menor a
     * @param quantity cantidad máxima
     * @return Lista de artículos con esa cantidad o inferior
     */
    public List<OrderItem> findByQuantityLessThanEqual(Integer quantity) {
        return orderItems.stream()
                .filter(oi -> oi.getQuantity().compareTo(quantity) <= 0)
                .collect(Collectors.toList());
    }

    /**
     * Busca artículos en un rango de cantidad
     * @param minQuantity cantidad mínima
     * @param maxQuantity cantidad máxima
     * @return Lista de artículos en el rango
     */
    public List<OrderItem> findByQuantityRange(Integer minQuantity, Integer maxQuantity) {
        return orderItems.stream()
                .filter(oi -> oi.getQuantity().compareTo(minQuantity) >= 0 &&
                        oi.getQuantity().compareTo(maxQuantity) <= 0)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene los artículos más caros (por unitPrice)
     * @return Lista de artículos ordenados por precio descendente
     */
    public List<OrderItem> findMostExpensiveItems() {
        return orderItems.stream()
                .sorted((oi1, oi2) -> oi2.getUnitPrice().compareTo(oi1.getUnitPrice()))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene los artículos más baratos (por unitPrice)
     * @return Lista de artículos ordenados por precio ascendente
     */
    public List<OrderItem> findCheapestItems() {
        return orderItems.stream()
                .sorted((oi1, oi2) -> oi1.getUnitPrice().compareTo(oi2.getUnitPrice()))
                .collect(Collectors.toList());
    }

    /**
     * Busca artículos por rango de precio
     * @param minPrice precio mínimo
     * @param maxPrice precio máximo
     * @return Lista de artículos en el rango de precio
     */
    public List<OrderItem> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return orderItems.stream()
                .filter(oi -> oi.getUnitPrice().compareTo(minPrice) >= 0 &&
                        oi.getUnitPrice().compareTo(maxPrice) <= 0)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todos los artículos sin producto asociado (eliminados)
     * @return Lista de artículos sin producto
     */
    public List<OrderItem> findOrphanedItems() {
        return orderItems.stream()
                .filter(oi -> oi.getProduct() == null)
                .collect(Collectors.toList());
    }
}

