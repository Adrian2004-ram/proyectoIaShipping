# 🛒 Carrito de Compras - Spring Boot + Thymeleaf

Una aplicación web completa de carrito de compras con un proceso de checkout en 4 pasos. Implementada con Spring Boot, Thymeleaf y Bootstrap 5.

## 📋 Características

### Paso 1: Carrito de Compras
- ✅ Agregar productos dinámicamente
- ✅ Modificar cantidades
- ✅ Eliminar productos
- ✅ Ver subtotales y totales
- ✅ Aplicar cupones de descuento
- ✅ Mostrar descuentos aplicados

### Paso 2: Direcciones
- 📍 Dirección de Facturación
- 📦 Dirección de Envío
- ✓ Opción "Usar la misma dirección para envío"
- ✅ Validación completa de datos

### Paso 3: Métodos de Pago
- 💳 Tarjeta de Crédito/Débito
- 🅿️ PayPal
- 🏦 Transferencia Bancaria (simulada)
- ✅ Simulación de procesos de pago

### Paso 4: Confirmación
- 🎉 Confirmación de compra
- 📋 Resumen completo
- 🔑 Número de orden generado automáticamente
- 🛒 Opción para nueva compra

## 🎯 Cupones Disponibles

| Código | Tipo | Valor |
|--------|------|-------|
| DISCOUNT10 | Porcentaje | 10% |
| DISCOUNT20 | Porcentaje | 20% |
| WELCOME5 | Porcentaje | 5% |
| MINUS5 | Fijo | €5.00 |
| MINUS10 | Fijo | €10.00 |
| FREESHIP | Fijo | €2.50 |

## 🏗️ Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com/iesvdm/shopping_cart/
│   │       ├── controller/
│   │       │   ├── HomeController.java
│   │       │   └── ShoppingCart.java (Principal)
│   │       ├── service/
│   │       │   ├── CartService.java
│   │       │   ├── CheckoutService.java
│   │       │   └── CouponService.java
│   │       ├── dto/
│   │       │   ├── CartItemDTO.java
│   │       │   ├── ShoppingCartDTO.java
│   │       │   ├── BillingAddressDTO.java
│   │       │   ├── ShippingAddressDTO.java
│   │       │   ├── CardPaymentDTO.java
│   │       │   ├── PayPalPaymentDTO.java
│   │       │   ├── BankTransferPaymentDTO.java
│   │       │   ├── CheckoutDTO.java
│   │       │   └── OrderResponseDTO.java
│   │       ├── model/
│   │       │   ├── Coupon.java
│   │       │   ├── Product.java
│   │       │   ├── CustomerOrder.java
│   │       │   └── OrderItem.java
│   │       └── respository/
│   │           ├── CouponRepository.java
│   │           ├── ProductRepository.java
│   │           ├── OrderRepository.java
│   │           └── OrderItemRepository.java
│   └── resources/
│       ├── templates/
│       │   ├── index.html (Inicio)
│       │   └── cart/
│       │       ├── index.html (Paso 1)
│       │       ├── checkout-addresses.html (Paso 2)
│       │       ├── checkout-payment.html (Paso 3)
│       │       └── checkout-completed.html (Paso 4)
│       └── static/
│           └── css/
│               └── style.css
```

## 🛠️ Tecnologías Utilizadas

- **Backend:** Spring Boot 3.x
- **Template Engine:** Thymeleaf 3.x
- **Frontend:** HTML5, Bootstrap 5.3
- **Base de Datos:** MySQL (Modelos + Repositorios preparados)
- **Validación:** Jakarta Validation
- **Build:** Maven
- **Java:** 17+

## 🚀 Rutas de la Aplicación

| Ruta | Método | Descripción |
|------|--------|-------------|
| `/` | GET | Página de inicio |
| `/cart` | GET | Ver carrito |
| `/cart/add` | POST | Agregar producto |
| `/cart/update` | POST | Actualizar cantidad |
| `/cart/remove` | POST | Eliminar producto |
| `/cart/apply-coupon` | POST | Aplicar cupón |
| `/cart/remove-coupon` | POST | Eliminar cupón |
| `/cart/checkout` | POST | Proceder al checkout |
| `/checkout/addresses` | GET/POST | Formulario de direcciones |
| `/checkout/payment` | GET/POST | Formulario de pago |
| `/checkout/completed` | GET | Confirmación |
| `/cart/clear` | POST | Vaciar carrito |
| `/cart/new-order` | POST | Nueva compra |

## 💾 Almacenamiento de Datos

La aplicación utiliza **sesiones HTTP** para almacenar:
- Carrito de compras (`cart`)
- Información de checkout (`checkout`)
- Respuesta de pago (`orderResponse`)

No se requiere base de datos para el funcionamiento básico. Los datos se guardan en memoria durante la sesión del usuario.

## ✅ Validaciones

Todas las clases utilizan **Jakarta Validation** (@NotNull, @NotBlank, @Size, @Pattern, etc.):

### Carrito
- Nombre del producto: 3-255 caracteres
- Precio: Mayor que 0, máximo 999999.99
- Cantidad: Mayor que 0, máximo 999999

### Direcciones
- Nombre: 3-255 caracteres (obligatorio)
- Calle: 3-255 caracteres (obligatorio)
- Ciudad: 2-100 caracteres (obligatorio)
- Código Postal: 3-20 caracteres con patrón
- País: 2-100 caracteres (obligatorio)

### Pago
- Tarjeta: 13-19 dígitos
- Nombre del titular: 3-255 caracteres
- Fecha: Formato MM/YY
- CVV: 3-4 dígitos
- Email PayPal: Validación de email

## 🎨 Diseño UI/UX

- **Gradiente Principal:** #667eea → #764ba2
- **Indicador de Pasos:** Visual con círculos y líneas
- **Mensajes Flash:** Alertas con auto-cierre después de 5 segundos
- **Animaciones:** Transiciones suaves y efectos hover
- **Responsive:** Optimizado para móviles y desktop

## 📱 Características Especiales

1. **Indicador Visual de Pasos:** Muestra claramente en qué paso está el usuario
2. **Resumen del Carrito:** Visible en todas las páginas del checkout
3. **Validación en Tiempo Real:** Previene errores antes de enviar datos
4. **Simulación de Pagos:**
   - Tarjeta: Rechaza números terminados en "0002"
   - PayPal: Acepta cualquier email válido
   - Transferencia: Muestra datos IBAN simulados
5. **Generación de ID de Orden:** Formato ORD-YYYYMMDD-XXXXX

## 🔒 Seguridad

- Validación de datos en cliente y servidor
- Protección contra inyecciones SQL (preparadas en JPA)
- Manejo seguro de sesiones
- Sanitización de entrada de usuarios

## 🔧 Configuración

### application.properties
```properties
spring.application.name=shopping_cart
spring.datasource.url=jdbc:mysql://localhost:3306/shopping_cart
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

## 📦 Dependencias Principales

```xml
<!-- Spring Boot Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- Thymeleaf -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>

<!-- Validation -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>

<!-- Lombok -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
</dependency>

<!-- MySQL -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
</dependency>
```

## 🎓 Concepto Educativo

Esta aplicación demuestra:
- Manejo de sesiones en Spring Boot
- Formularios multi-paso con Thymeleaf
- Lógica de negocio (carrito, cupones, totales)
- Patrones MVC y capas de servicio
- Validaciones de datos
- UI/UX responsive
- Simulación de procesos reales

## 📝 Notas

- La aplicación NO conecta con gateways de pago reales
- Los datos se almacenan solo en sesión (se pierden al cerrar el navegador)
- Todos los métodos de pago son simulados
- Para producción, implementar base de datos persistente

## 🎉 Uso Rápido

1. Acceda a `http://localhost:8080/`
2. Agregue productos al carrito
3. Aplique un cupón (ej: DISCOUNT10)
4. Proceda al checkout
5. Complete direcciones
6. Seleccione método de pago
7. Confirme para completar

## 📞 Soporte

Para cambios o mejoras en la aplicación, modifique los archivos correspondientes en las carpetas de servicios o controllers.

---

**Versión:** 1.0  
**Última actualización:** Diciembre 2024  
**Autor:** Desarrollo Web con Spring Boot

