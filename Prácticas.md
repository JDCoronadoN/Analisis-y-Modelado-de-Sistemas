# Ejercicio Nro.1
## 5-11-2024
```mermaid
sequenceDiagram
actor Cliente
actor Recepcionista
participant programa
actor Jefe_Tecnico
actor Tecnico

Cliente --) Recepcionista: solicita reparacion
Recepcionista--)Cliente: Recibe artefacto
Recepcionista--)programa: crea un formulario para el cliente
programa--) Recepcionista: Datos ingresados con exito
Recepcionista--) Jefe_Tecnico: Asigna reparacion
Jefe_Tecnico-->>Tecnico: asignar tarea
alt Confirmar
	Tecnico-->>Jefe_Tecnico: confirmar aceptacion
	Jefe_Tecnico-->>programa: registrar asignacion
	Jefe_Tecnico-->>programa: actualizar estado: en proceso
else Denegar
	Tecnico-->>Jefe_Tecnico: denegar aceptacion
	Jefe_Tecnico-->>programa: actualizar estado: en asignacion
end
Cliente--)Recepcionista: consultar estado
Recepcionista-->>programa: consultar estado
alt Finalizado
	programa-->>Recepcionista: finalizado
	Recepcionista-->>Cliente: informar estado
else Proceso
	programa-->>Recepcionista: En proceso
	Recepcionista-->>Cliente: informar estado
end
Alt tiene_solucion
	Tecnico-->> Jefe_Tecnico: Tiene solucion
	Jefe_Tecnico-->>programa: actualizar estado a solucionado
	Jefe_Tecnico-->>programa: agregar detalles y costo
else no_tiene_solucion
	Tecnico-->>Jefe_Tecnico: No tiene solucion
	Jefe_Tecnico-->>programa: actualizar estado a sin solucion
	Jefe_Tecnico-->>programa: agregar detalles y cobrar 20bs
end
Cliente-->>Recepcionista: recoger artefacto
alt Solucionado
	programa-->>Recepcionista: solucionado
	programa-->>Recepcionista: detallar factura y cobrar
	Recepcionista-->>Cliente: entrega artefacto
	Cliente-->>Recepcionista: pagar
	Recepcionista-->>programa: registrar pago y concluir servicio
else Sin_solucion
	programa-->>Recepcionista: sin solucion
	programa-->>Recepcionista: detallar factura y cobrar 20bs
	Recepcionista-->>Cliente: entregar artefacto
	Cliente-->>Recepcionista: pagar
	Recepcionista-->>programa: registrar pago y concluir servicio
end	


```
