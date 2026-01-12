
## Introducción
## Antecedentes

## Descripción del sistema

## Planteamiento del problema

## Objetivo general
## Identificación de componentes del sistema
## Clasificación del sistema
## Análisis de requerimientos
## Modelado del sistema
## Metodología de desarrollo de software
## Prototipo del sistema recomendaciones
## Conclusión

```mermaid
sequenceDiagram
	actor Cliente
    actor Vendedor
    actor Administrador
    actor Proveedor
    participant Sistema
    participant Pago

    Cliente->>Vendedor: Consulta producto
    Vendedor->>Sistema: Verificar existencia de producto
    Sistema->>Vendedor: Producto disponible / Producto no disponible
    Vendedor->>Cliente: Informa disponibilidad del producto
    
    alt Producto no disponible
        Vendedor->>Administrador: Solicitar reposición de inventario
        Administrador->>Proveedor: Solicitar productos
        Proveedor->>Administrador: Facilitar productos
        Administrador->>Sistema: Actualizar inventario
        Sistema->>Administrador: Confirmar actualización de inventario
    end
    
    Cliente->>Vendedor: Realizar compra
    Vendedor->>Sistema: Registrar venta
    Sistema->>Pago: Procesar pago
    Pago->>Sistema: Confirmar pago
    Sistema->>Vendedor: Generar factura
    Vendedor->>Cliente: Entregar factura

    Vendedor->>Proveedor: Realizar pago por reposición
    Pago->>Proveedor: Transferir pago
    Pago->>Sistema: Registrar pago
    Sistema->>Administrador: Actualizar registro de pagos

```