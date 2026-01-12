Esta es su nueva *bóveda*.

Cree una nota de algo, [[cree un enlace]], o pruebe [el Importador](https://help.obsidian.md/Plugins/Importer)!


# 09-10-2024
## Prueba 1

### Encabezado 3

```cpp
#include<iostream>
using namespace std;
	int main(){
		string X;
		cin>>X;
		cout<<"Hola Mundo"<<X<<endl;
		return 0;
	}
```


# Casos de uso
## Relaciones de caso de uso
| Relacion       | Simbolo     | Siginificado |
| -------------- | ----------- | ------------ |
| Comunicacion   | Line        |              |
| Incluye        | <-------    |              |
| Extension      | -------->   |              |
| Generalizacion | Arrow Right |              |
### Desarrollo del alcance del sistema
- Definicion : alcance estable los limites del sistema
- Factores clave
- Presupuesto
- Tiempo
- Actores
- Limites
- Cambio en el alcance: a medida que el proyecto avanza, el presupuesto, tiempo y comprension del sistema puede alterar el diagrama y el alcance
#### Desarrollo de diagramas de caso de uso
- Para crear un diagrama de un caso de uso, empiece por pedir a los usuarios una lista de todo lo que el sistema deba hacer por ellos. Esto se puede realizar mediante entrevistas, en una sesion de dise;o de aplicacion conjunta o a traves de otras sesiones guiadas en equipo. el analista tambien puede utilizar sesinoes de historias agiles para desarrollar casos de uso.

#### Desarrollo de escenarios de casos de uso
- Nombre del caso: Reserva de citas para veterinaria
- Área: Reserva de cita
- Actores: Cliente
- Interesados: Veterinario
- Descripción: Permitir al cliente, realizar una reserva para la atención de su mascota

| Pasos a realizar                                                             | Indicadores para los pasos                                                                                                                                                                                       |
| ---------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Desarrollar una página web                                                   | Desarrollar una página mostrar la descripción de la veterinaria, realizar reserva de citas                                                                                                                       |
| Cuando se seleccione la opción de "Reserva de cita"                          | cuando se seleccione esa opción, el cliente debe ser redirigido a una web donde rellene un formulario con sus datos personales y los de su mascota, además de tener un botón "siguiente" para continuar          |
| Una vez llenado el formulario de registro y dar clic en el botón "siguiente" | cuando se seleccione la opción siguiente, el cliente debe ser redirigido a una web donde pueda visualizar los horarios y fechas disponibles para realizar una cita y tener un botón "registrar" para continuar   |
| Una vez presionado el botón "registrar"                                      | cuando se seleccione la opción registrar, el cliente debe ser redirigido a una web para confirmar lo que es la reserva, una vez confirmado se realiza el registro de la reserva en la base de datos del programa |
|                                                                              |                                                                                                                                                                                                                  |

### Administración de proyectos
- El analista debe dominar habilidades claves para iniciar, planificar y administrar proyectos, programar fechas y tiempos, además de optimizar la productividad del equipo.
- El analista colabora con los usuarios para definir los problemas actuales de la empresa, y si un proyecto es aprobado, se utiliza una planificación detallada con herramientas como gráficos de Grantt y diagramas PERT.
### preguntas de negocios relacionadas con los objetivos de la empresa

- Cuales son los propósitos de la empresa?
- Es una empresa con o sin fines de lucro?
- Planea la compañía crecer o expandirse?
- cual es la postura de la empresa en cuanto a la tecnología?
- cual es el presupuesto que la empresa tiene asignado para la TI?
- el personal de la empresa tiene la experiencia requerida?
El analista debe realizar una entrevista de seguimiento para obtener información más precisa sobre los objetivos
Si no hay suficientes fondos para desarrollar el sistema completo, primero es necesario completar los objetivos más críticos
- Los usuarios son quienes pueden identificar mejor los objetivos más críticos(con la ayuda de los analistas), ya que son expertos de dominio en su área de negocios.
- Técnica de ponderación de cada objetivo


| Hola mundo | código |
| ---------- | ------ |
|            |        |


```mermaid
sequenceDiagram;
actor Cliente;
actor Recepcionista;
Recepcionista --) Cliente: Pedir Datos;
Cliente--) Recepcionista: Proporcionar Datos
Recepcionista--)Recepcionista: Registrar Artefacto
Recepcionista--) Cliente: Entregar Comprobando
```

```mermaid
sequenceDiagram;
actor Jefé Tecnico;
actor Técnico;
Jefé Tecnico --) Técnico: Asignar Tarea;
Técnico--)Jefé Tecnico: Confirmar recepción de tarea;
```


```mermaid
sequenceDiagram;
actor Tecnico;
actor jefe_tecnico;
Tecnico --) Tecnico: Realizar_diagnostico
Tecnico --) jefe_tecnico: informar solucion
```

```mermaid
sequenceDiagram;
actor jefe_tecnico;
actor recepcionista;
jefe_tecnico --) jefe_tecnico: registrar solucion;
jefe_tecnico --) recepcionista: informar solucion;
```

```mermaid
sequenceDiagram
actor recepcionista
participant consulta_sistema
actor cliente
cliente --) recepcionista: consulta artefacto
recepcionista ->> consulta_sistema: se puede reparar?
alt Tiene_Solucion
	consulta_sistema -->> recepcionista: tiene solucion
	recepcionista ->> cliente: se puede reparar
	else No_tiene_solucion
		consulta_sistema -->> recepcionista: no tiene solucion
		recepcionista ->> cliente: no se puede reparar
end
```


```mermaid
sequenceDiagram
actor cliente
actor recepcionista
recepcionista --) cliente: cobrar_servicio
cliente --) recepcionista: pagar_servicio
recepcionista --) recepcionista: registar_entrega_artefacto
```

```mermaid
sequenceDiagram
actor Cliente;
actor Recepcion;
actor Sistema;
Recepcion--)Sistema: Generar factura;
Sistema--)Recepcion: Factura generada;
Recepcion--)Cliente: Entregar factura;
Cliente--)Recepcion: Realizar pago;
Recepcion--)Sistema: Registrar pago;
Sistema--)Recepcion: Confirmación de pago;
Recepcion--)Cliente: Entregar artefacto;
```

