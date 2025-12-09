package com.iesvdm.shopping_cart.respository;

import com.iesvdm.shopping_cart.model.Coupon;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * Repositorio para la entidad Coupon
 * Proporciona operaciones CRUD y consultas personalizadas para cupones de descuento
 */
@Repository
public class CouponRepository {

    private final List<Coupon> coupons = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    /**
     * Guarda un nuevo cupón
     * @param coupon cupón a guardar
     * @return cupón guardado
     */
    public Coupon save(Coupon coupon) {
        if (coupon.getId() == null) {
            coupon.setId(idCounter.getAndIncrement());
        }
        coupons.removeIf(c -> c.getId().equals(coupon.getId()));
        coupons.add(coupon);
        return coupon;
    }

    /**
     * Obtiene un cupón por ID
     * @param id ID del cupón
     * @return Optional con el cupón si existe
     */
    public Optional<Coupon> findById(Long id) {
        return coupons.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    /**
     * Obtiene todos los cupones
     * @return Lista de todos los cupones
     */
    public List<Coupon> findAll() {
        return new ArrayList<>(coupons);
    }

    /**
     * Elimina un cupón por ID
     * @param id ID del cupón a eliminar
     * @return true si fue eliminado, false si no existe
     */
    public boolean deleteById(Long id) {
        return coupons.removeIf(c -> c.getId().equals(id));
    }

    /**
     * Elimina un cupón
     * @param coupon cupón a eliminar
     * @return true si fue eliminado, false si no existe
     */
    public boolean delete(Coupon coupon) {
        return coupons.remove(coupon);
    }

    /**
     * Cuenta el total de cupones
     * @return cantidad de cupones
     */
    public long count() {
        return coupons.size();
    }

    /**
     * Verifica si existe un cupón con el ID especificado
     * @param id ID del cupón
     * @return true si existe, false si no
     */
    public boolean existsById(Long id) {
        return coupons.stream().anyMatch(c -> c.getId().equals(id));
    }

    /**
     * Busca un cupón por su código
     * @param code código del cupón
     * @return Optional con el cupón si existe
     */
    public Optional<Coupon> findByCode(String code) {
        return coupons.stream().filter(c -> c.getCode().equals(code)).findFirst();
    }

    /**
     * Busca todos los cupones activos
     * @return Lista de cupones activos
     */
    public List<Coupon> findByActiveTrue() {
        return coupons.stream().filter(Coupon::getActive).collect(Collectors.toList());
    }

    /**
     * Busca todos los cupones inactivos
     * @return Lista de cupones inactivos
     */
    public List<Coupon> findByActiveFalse() {
        return coupons.stream().filter(c -> !c.getActive()).collect(Collectors.toList());
    }

    /**
     * Busca cupones válidos en una fecha específica
     * @param currentDate fecha a validar
     * @return Lista de cupones válidos en esa fecha
     */
    public List<Coupon> findValidCoupons(LocalDateTime currentDate) {
        return coupons.stream()
                .filter(c -> c.getActive() &&
                        c.getValidFrom() != null &&
                        c.getValidTo() != null &&
                        !c.getValidFrom().isAfter(currentDate) &&
                        !c.getValidTo().isBefore(currentDate))
                .collect(Collectors.toList());
    }

    /**
     * Busca cupones que expiran pronto
     * @param startDate fecha de inicio del rango
     * @param endDate fecha de fin del rango
     * @return Lista de cupones que expiran en el rango
     */
    public List<Coupon> findExpiringCoupons(LocalDateTime startDate, LocalDateTime endDate) {
        return coupons.stream()
                .filter(c -> c.getActive() &&
                        c.getValidTo() != null &&
                        !c.getValidTo().isBefore(startDate) &&
                        !c.getValidTo().isAfter(endDate))
                .sorted((c1, c2) -> c1.getValidTo().compareTo(c2.getValidTo()))
                .collect(Collectors.toList());
    }

    /**
     * Busca cupones por tipo de descuento
     * @param discountType tipo de descuento (PERCENTAGE o FIXED)
     * @return Lista de cupones del tipo especificado
     */
    public List<Coupon> findByDiscountType(String discountType) {
        return coupons.stream().filter(c -> c.getDiscountType().equals(discountType)).collect(Collectors.toList());
    }

    /**
     * Busca cupones por descripción
     * @param description descripción del cupón
     * @return Lista de cupones que contienen la descripción
     */
    public List<Coupon> findByDescriptionContainingIgnoreCase(String description) {
        return coupons.stream()
                .filter(c -> c.getDescription() != null &&
                        c.getDescription().toLowerCase().contains(description.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Cuenta los cupones activos
     * @return Cantidad de cupones activos
     */
    public long countByActiveTrue() {
        return coupons.stream().filter(Coupon::getActive).count();
    }

    /**
     * Cuenta los cupones inactivos
     * @return Cantidad de cupones inactivos
     */
    public long countByActiveFalse() {
        return coupons.stream().filter(c -> !c.getActive()).count();
    }
}

