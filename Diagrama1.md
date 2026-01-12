```mermaid
classDiagram
    class Cliente {
        +String nombre
        +String direccion
        +String telefono
        +void solicitarReparacion(Artefacto artefacto)
    }

    class Recepcionista {
        +String nombre
        +void registrarArtefacto(Cliente cliente, Artefacto artefacto)
        +void asignarTarea(Orden orden)
        +void registrarPago(double monto)
    }

    class JefeTecnico {
        +String nombre
        +void asignarTarea(Tecnico tecnico, Orden orden)
    }

    class Tecnico {
        +String nombre
        +void repararArtefacto(Artefacto artefacto)
        +void notificarEstado(Orden orden)
    }

    class Artefacto {
        +String tipo
        +String modelo
        +String numeroSerie
        +String descripcionProblema
    }

    class Orden {
        +int numeroOrden
        +String estado
        +Artefacto artefacto
        +void actualizarEstado(String nuevoEstado)
    }

    class Facturacion {
        +int numeroFactura
        +double monto
        +void generarFactura(Orden orden)
    }

    class Notificacion {
        +int idNotificacion
        +String mensaje
        +void enviarNotificacion(Cliente cliente, String mensaje)
    }

    class Repuesto {
        +String nombre
        +String codigo
        +double precio
        +int cantidad
    }

    class InventarioRepuesto {
        +void agregarRepuesto(Repuesto repuesto)
        +void actualizarCantidad(Repuesto repuesto, int nuevaCantidad)
        +Repuesto buscarRepuesto(String codigo)
    }

    Cliente --> Recepcionista : solicitarReparacion
    Recepcionista --> Orden : crear
    Recepcionista --> JefeTecnico : asignarTarea
    JefeTecnico --> Tecnico : asignarTarea
    Tecnico --> Artefacto : reparar
    Tecnico --> Orden : actualizarEstado
    Orden --> Facturacion : generarFactura
    Facturacion --> Cliente : emitirFactura
    Notificacion --> Cliente : enviarNotificacion
    Repuesto --> InventarioRepuesto : registrarRepuesto

```
