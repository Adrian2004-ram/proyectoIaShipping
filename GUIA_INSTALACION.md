# 🚀 GUÍA DE INSTALACIÓN Y USO

## 📋 Requisitos Previos

- **Java 17+** instalado
- **Maven 3.6+** instalado
- **Git** (opcional)
- **Navegador web moderno**

## 📦 Instalación

### 1. Descargar el Proyecto
```bash
cd /home/adrian/Documentos/DWES
# El proyecto ya está en: /shopping_cart
```

### 2. Instalar Dependencias
```bash
cd shopping_cart
mvn clean install
```

### 3. Compilar el Proyecto
```bash
mvn compile
```

## ▶️ Ejecución

### Opción 1: Con Maven
```bash
mvn spring-boot:run
```

### Opción 2: Con Java directamente
```bash
mvn clean package
java -jar target/shopping_cart-0.0.1-SNAPSHOT.jar
```

### Opción 3: Desde el IDE
- Abrira `ShoppingCartApplication.java`
- Click derecho → Run As → Java Application

## 🌐 Acceder a la Aplicación

Una vez ejecutada, acceda en el navegador:

```
http://localhost:8080/
```

## 📍 Navegación de la Aplicación

### Página 1: Inicio
```
URL: http://localhost:8080/
- Presenta la aplicación
- Botón para comenzar compra
- Muestra cupones disponibles
```

### Página 2: Carrito (PASO 1)
```
URL: http://localhost:8080/cart
- Agregar productos
- Ver tabla de productos
- Modificar cantidades
- Eliminar productos
- Aplicar cupones
- Ver totales
```

### Página 3: Direcciones (PASO 2)
```
URL: http://localhost:8080/checkout/addresses
- Completar dirección de facturación
- Completar dirección de envío
- Opción "Usar misma dirección"
- Validaciones automáticas
```

### Página 4: Pago (PASO 3)
```
URL: http://localhost:8080/checkout/payment
- Seleccionar método de pago
- Completar datos según método:
  * Tarjeta: número, nombre, fecha, CVV
  * PayPal: email
  * Transferencia: datos simulados
```

### Página 5: Confirmación (PASO 4)
```
URL: http://localhost:8080/checkout/completed
- Número de orden
- Confirmación de pago
- Resumen completo
- Opción para nueva compra
```

## 🧪 Pruebas Rápidas

### Prueba 1: Carrito Básico
1. Ir a http://localhost:8080/cart
2. Agregar un producto:
   - Nombre: "Laptop Dell XPS"
   - Precio: 999.99
   - Cantidad: 1
3. Click en "Agregar"
4. Verificar que aparece en la tabla

### Prueba 2: Aplicar Cupón
1. En el carrito, buscar "Aplicar Cupón"
2. Escribir: "DISCOUNT10"
3. Click en "Aplicar"
4. Verificar que el descuento (10%) se aplica

### Prueba 3: Checkout Completo
1. Carrito con al menos 1 producto
2. Click en "Continuar con el Checkout"
3. Completar datos de dirección:
   - Nombre: Juan García López
   - Calle: Calle Principal 123
   - Ciudad: Madrid
   - CP: 28001
   - País: España
4. Click en "Continuar con Pago"
5. Seleccionar método (ej: Tarjeta)
6. Completar datos de pago
7. Click en "Confirmar Pago"
8. Ver página de confirmación

## 💳 Datos de Prueba para Pago

### Tarjeta de Crédito (ACEPTADA)
```
Número: 4532 1234 5678 9010
Titular: Juan García
Fecha: 12/25
CVV: 123
```

### Tarjeta de Crédito (RECHAZADA - OPCIONAL)
```
Número: 4000 0000 0000 0002
Titular: Juan García
Fecha: 12/25
CVV: 123
```

### PayPal
```
Email: usuario@example.com
```

### Transferencia Bancaria
```
IBAN: ES9121000418450200051332
BIC: BBVAESMMXXX
Titular: TIENDA ONLINE S.L.
Estado: PENDIENTE
```

## 💰 Cupones de Prueba

Pruebe cada cupón:

```
DISCOUNT10  → Descuento 10%
DISCOUNT20  → Descuento 20%
WELCOME5    → Descuento 5%
MINUS5      → Descuento €5
MINUS10     → Descuento €10
FREESHIP    → Descuento €2.50

Cupón inválido: INVALIDO
```

## 🔍 Solución de Problemas

### Error: "Puerto 8080 ya en uso"
```bash
# Cambiar puerto en application.properties
server.port=8081
```

### Error: "Compilación fallida"
```bash
# Limpiar caché de Maven
mvn clean
mvn install
```

### Error: "Base de datos no encontrada"
```
La aplicación NO requiere base de datos
Los datos se almacenan en sesión
Si quiere BD, ver application.properties
```

### Sesión perdida
```
Esto es normal. Los datos se almacenan en sesión.
Para persistencia, configura BD en application.properties
```

## 📊 Estructura de Logs

Durante la ejecución verá logs como:

```
Started ShoppingCartApplication
Tomcat started on port(s): 8080
Application startup completed
```

## 🛠️ Configuración Adicional

### Cambiar puerto
Editar `application.properties`:
```properties
server.port=9000
```

### Configurar base de datos MySQL
Editar `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/shopping_cart
spring.datasource.username=root
spring.datasource.password=tu_contraseña
```

### Cambiar nivel de logs
Editar `application.properties`:
```properties
logging.level.root=INFO
logging.level.com.iesvdm=DEBUG
```

## 🎨 Personalizaciones

### Cambiar colores
Editar `static/css/style.css`:
```css
--primary-gradient: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
```

### Cambiar cupones disponibles
Editar `service/CouponService.java`:
```java
coupons.put("MYCOUPON", new Coupon(...));
```

### Agregar métodos de pago
Editar `service/CheckoutService.java`:
```java
case "NEW_METHOD":
    return processNewMethodPayment(checkout);
```

## 📱 Prueba en Móvil

### Desde otra máquina en la red
```
Obtener IP local:
  Linux/Mac: ifconfig | grep inet
  Windows: ipconfig

Acceder desde otro dispositivo:
  http://{IP_LOCAL}:8080/
```

## 🔐 Aspectos de Seguridad

La aplicación incluye:
- ✅ Validación en servidor
- ✅ Prevención de inyección SQL (JPA)
- ✅ Manejo seguro de sesiones
- ✅ CSRF protection (Thymeleaf)
- ✅ Input sanitization

## 📈 Monitoreo

### Ver métricas
```
http://localhost:8080/actuator/health
```

### Logs en tiempo real
```bash
# Durante la ejecución
tail -f target/spring.log
```

## ✅ Checklist de Verificación

- [ ] Aplicación inicia sin errores
- [ ] Página de inicio carga
- [ ] Puedo agregar productos
- [ ] Puedo modificar cantidades
- [ ] Puedo aplicar cupones
- [ ] Puedo completar checkout
- [ ] Recibo confirmación
- [ ] Puedo hacer nueva compra

## 🆘 Contacto/Soporte

Para problemas:
1. Revisar logs de consola
2. Verificar requisitos previos
3. Limpiar caché Maven: `mvn clean`
4. Reiniciar aplicación

## 📚 Documentación Adicional

Consultar:
- `README_APLICACION.md` - Documentación técnica
- `RESUMEN_PROYECTO.md` - Resumen de componentes
- Javadoc en código fuente

## 🎓 Modificaciones Recomendadas

Para aprender más, intente:
1. Agregar más cupones
2. Cambiar colores del diseño
3. Agregar nuevos métodos de pago
4. Conectar una base de datos MySQL
5. Agregar autenticación de usuarios
6. Implementar envío de emails
7. Agregar historial de pedidos

## 🚀 Próximos Pasos

Una vez familiarizado:
1. Integrar base de datos persistente
2. Agregar sistema de usuarios
3. Implementar pasarela de pago real
4. Agregar búsqueda de productos
5. Crear panel de administración

---

**¡Listo para usar!** 🎉

Si todo funciona correctamente, la aplicación está lista para producción.

