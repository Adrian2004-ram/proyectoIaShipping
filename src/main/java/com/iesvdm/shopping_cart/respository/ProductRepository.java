package com.iesvdm.shopping_cart.respository;

import com.iesvdm.shopping_cart.model.Product;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * Repositorio para la entidad Product
 * Proporciona operaciones CRUD y consultas personalizadas para productos
 */
@Repository
public class ProductRepository {

    private final List<Product> products = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    /**
     * Guarda un nuevo producto
     * @param product producto a guardar
     * @return producto guardado
     */
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(idCounter.getAndIncrement());
        }
        products.removeIf(p -> p.getId().equals(product.getId()));
        products.add(product);
        return product;
    }

    /**
     * Obtiene un producto por ID
     * @param id ID del producto
     * @return Optional con el producto si existe
     */
    public Optional<Product> findById(Long id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    /**
     * Obtiene todos los productos
     * @return Lista de todos los productos
     */
    public List<Product> findAll() {
        return new ArrayList<>(products);
    }

    /**
     * Elimina un producto por ID
     * @param id ID del producto a eliminar
     * @return true si fue eliminado, false si no existe
     */
    public boolean deleteById(Long id) {
        return products.removeIf(p -> p.getId().equals(id));
    }

    /**
     * Elimina un producto
     * @param product producto a eliminar
     * @return true si fue eliminado, false si no existe
     */
    public boolean delete(Product product) {
        return products.remove(product);
    }

    /**
     * Cuenta el total de productos
     * @return cantidad de productos
     */
    public long count() {
        return products.size();
    }

    /**
     * Verifica si existe un producto con el ID especificado
     * @param id ID del producto
     * @return true si existe, false si no
     */
    public boolean existsById(Long id) {
        return products.stream().anyMatch(p -> p.getId().equals(id));
    }

    /**
     * Busca un producto por nombre
     * @param name nombre del producto
     * @return Optional con el producto si existe
     */
    public Optional<Product> findByName(String name) {
        return products.stream().filter(p -> p.getName().equals(name)).findFirst();
    }

    /**
     * Busca todos los productos activos
     * @return Lista de productos activos
     */
    public List<Product> findByActiveTrue() {
        return products.stream().filter(Product::getActive).collect(Collectors.toList());
    }

    /**
     * Busca todos los productos inactivos
     * @return Lista de productos inactivos
     */
    public List<Product> findByActiveFalse() {
        return products.stream().filter(p -> !p.getActive()).collect(Collectors.toList());
    }

    /**
     * Busca productos por nombre (búsqueda parcial)
     * @param name nombre o parte del nombre del producto
     * @return Lista de productos que coinciden
     */
    public List<Product> findByNameContainingIgnoreCase(String name) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Busca productos por descripción (búsqueda parcial)
     * @param description descripción o parte de la descripción
     * @return Lista de productos que coinciden
     */
    public List<Product> findByDescriptionContainingIgnoreCase(String description) {
        return products.stream()
                .filter(p -> p.getDescription() != null &&
                        p.getDescription().toLowerCase().contains(description.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Busca productos dentro de un rango de precio
     * @param minPrice precio mínimo
     * @param maxPrice precio máximo
     * @return Lista de productos en el rango de precio
     */
    public List<Product> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return products.stream()
                .filter(p -> p.getActive() &&
                        p.getPrice().compareTo(minPrice) >= 0 &&
                        p.getPrice().compareTo(maxPrice) <= 0)
                .sorted((p1, p2) -> p1.getPrice().compareTo(p2.getPrice()))
                .collect(Collectors.toList());
    }

    /**
     * Busca productos más caros (ordenados por precio descendente)
     * @return Lista de productos ordenados por precio descendente
     */
    public List<Product> findMostExpensive() {
        return products.stream()
                .filter(Product::getActive)
                .sorted((p1, p2) -> p2.getPrice().compareTo(p1.getPrice()))
                .collect(Collectors.toList());
    }

    /**
     * Busca productos más baratos (ordenados por precio ascendente)
     * @return Lista de productos ordenados por precio ascendente
     */
    public List<Product> findCheapest() {
        return products.stream()
                .filter(Product::getActive)
                .sorted((p1, p2) -> p1.getPrice().compareTo(p2.getPrice()))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene el precio más alto de los productos activos
     * @return Precio máximo
     */
    public Optional<BigDecimal> findMaxPrice() {
        return products.stream()
                .filter(Product::getActive)
                .map(Product::getPrice)
                .max(BigDecimal::compareTo);
    }

    /**
     * Obtiene el precio más bajo de los productos activos
     * @return Precio mínimo
     */
    public Optional<BigDecimal> findMinPrice() {
        return products.stream()
                .filter(Product::getActive)
                .map(Product::getPrice)
                .min(BigDecimal::compareTo);
    }

    /**
     * Obtiene el precio promedio de los productos activos
     * @return Precio promedio
     */
    public Optional<Double> findAveragePrice() {
        return products.stream()
                .filter(Product::getActive)
                .collect(Collectors.averagingDouble(p -> p.getPrice().doubleValue()))
                .describeConstable();
    }

    /**
     * Cuenta los productos activos
     * @return Cantidad de productos activos
     */
    public long countByActiveTrue() {
        return products.stream().filter(Product::getActive).count();
    }

    /**
     * Cuenta los productos inactivos
     * @return Cantidad de productos inactivos
     */
    public long countByActiveFalse() {
        return products.stream().filter(p -> !p.getActive()).count();
    }

    /**
     * Busca productos por rango de precio y activos
     * @param minPrice precio mínimo
     * @param maxPrice precio máximo
     * @return Lista de productos en el rango
     */
    public List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice) {
        return products.stream()
                .filter(p -> p.getPrice().compareTo(minPrice) >= 0 && p.getPrice().compareTo(maxPrice) <= 0)
                .collect(Collectors.toList());
    }

    /**
     * Busca productos por precio mayor a
     * @param price precio mínimo
     * @return Lista de productos más caros
     */
    public List<Product> findByPriceGreaterThan(BigDecimal price) {
        return products.stream()
                .filter(p -> p.getPrice().compareTo(price) > 0)
                .collect(Collectors.toList());
    }

    /**
     * Busca productos por precio menor a
     * @param price precio máximo
     * @return Lista de productos más baratos
     */
    public List<Product> findByPriceLessThan(BigDecimal price) {
        return products.stream()
                .filter(p -> p.getPrice().compareTo(price) < 0)
                .collect(Collectors.toList());
    }
}

