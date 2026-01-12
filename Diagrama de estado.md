```mermaid
stateDiagram
    [*] --> Recibido: Numero de Orden
    Recibido --> Asignado
    Asignado --> EnReparacion
    EnReparacion --> Reparado
    EnReparacion --> NoReparable
    Reparado --> Facturado
    NoReparable --> Notificado
    Facturado --> Entregado
    Notificado --> Entregado
    Entregado --> [*]

```
```mermaid
stateDiagram
    [*] --> Facturacion: Facturacion
    Facturacion --> GenerandoFactura : Aprobar Reparación
    GenerandoFactura --> FacturaGenerada : Factura Creada
    FacturaGenerada --> EsperandoPago : Enviar Factura al Cliente
    EsperandoPago --> PagoRealizado : Cliente Realiza el Pago
    PagoRealizado --> ConfirmandoPago : Registrar Pago en el Sistema
    ConfirmandoPago --> PagoConfirmado : Pago Registrado
    PagoConfirmado --> FacturacionCompleta
    FacturacionCompleta --> [*]

```
```mermaid
stateDiagram
    [*] --> Consulta: Cliente
    Consulta --> SolicitandoReparacion : Lleva Equipo
    SolicitandoReparacion --> EsperandoDiagnostico : Entrega artefacto
    EsperandoDiagnostico --> AprobandoReparacion : Recibe diagnóstico
    AprobandoReparacion --> EsperandoReparacion : Aprueba reparación
    AprobandoReparacion --> RetirandoSinReparacion : No aprueba reparación
    EsperandoReparacion --> EsperandoNotificacion : Reparación en proceso
    EsperandoNotificacion --> RealizandoPago : Recibe notificación de reparación
    RealizandoPago --> RecibiendoArtefacto : Realiza el pago
    RecibiendoArtefacto --> [*] : Recibe el artefacto reparado
    RetirandoSinReparacion --> [*] : Recoge el artefacto sin reparar

```
```mermaid
stateDiagram
    [*] --> Disponible: Jefe_Tecnico
    Disponible --> RecibiendoOrdenes : Recibir nueva orden
    RecibiendoOrdenes --> AsignandoTareas : Asignar tarea a Técnico
    AsignandoTareas --> Supervisando : Supervisar reparación
    Supervisando --> RevisandoEstado : Recibir notificación de estado
    RevisandoEstado --> OrdenCompletada : Confirmar reparación completada
    RevisandoEstado --> NoReparable : Confirmar artefacto no reparable
    OrdenCompletada --> Disponible
    NoReparable --> Disponible

```