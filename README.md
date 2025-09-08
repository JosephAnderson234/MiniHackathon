# 🚀 Hackathon Backend con Spring Boot + JPA + DTOs + Error Handling

## **Tema: Sistema de Gestión de Pedidos en un Marketplace Multivendedor** 🛒

La idea: un backend que gestione **clientes, vendedores, productos y pedidos** en un marketplace estilo Amazon/Mercado Libre, pero simplificado.

---

## **Estructura del dominio**

### **Entidades**

1. `Customer` → (id, name, email, phone)
2. `Vendor` → (id, name, email)
3. `Product` → (id, name, price, stock, vendor)
4. `Order` → (id, customer, List<OrderItem>, total, status \[CREATED, PAID, SHIPPED])
5. `OrderItem` → (id, product, quantity, subtotal)

---

## **Repositorios**

* `CustomerRepository`
* `VendorRepository`
* `ProductRepository`
* `OrderRepository`
* `OrderItemRepository`

---

## **DTOs esperados**

* `ProductDTO` (id, name, price, stock, vendorName)
* `OrderDTO` (id, customerName, total, status, items: List<OrderItemDTO>)
* `OrderItemDTO` (productName, quantity, subtotal)

---

## **Endpoints a desarrollar**

### **Nivel Básico (CRUDs)**

* `GET /products` → listar productos con stock y nombre del vendedor.
* `POST /customers` → registrar cliente.
* `POST /vendors` → registrar vendedor.
* `POST /products` → registrar producto.

### **Nivel Intermedio (Reglas de negocio)**

* `POST /orders` → crear pedido:

    * Se recibe `customerId` y lista de `{productId, quantity}`.
    * Validar que el stock sea suficiente → sino `OutOfStockException`.
    * Calcular total automáticamente.
* `PUT /orders/{id}/pay` → marcar como pagado.
* `PUT /orders/{id}/ship` → marcar como enviado.

### **Nivel Avanzado (Error handling + validaciones)**

* Manejo global de errores (`@ControllerAdvice`):

    * `CustomerNotFoundException` → 404.
    * `VendorNotFoundException` → 404.
    * `ProductNotFoundException` → 404.
    * `OutOfStockException` → 400.
    * `OrderNotFoundException` → 404.
* Validar duplicados: si se intenta registrar un `Customer` con email ya existente → `DuplicateEmailException`.

---


