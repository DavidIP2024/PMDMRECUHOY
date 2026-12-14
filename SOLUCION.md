# Máquina de estados - Halo de Vigo

## 1. Introducción
El mecanismo tiene dos niveles:
- Nivel 0: Avenida G. Barbón.
- Nivel 1: Plaza de Compostela.

## 2. Estados de la máquina

La máquina tiene cuatro estados:

- **Idle** 
- **MovingUP** 
- **MovingDOWN** 
- **Error** 



## 3. Funcionamiento

Al iniciar el programa, el mecanismo está en el nivel 0 y en estado `Idle`.

Cuando se pulsa un botón:
- Si está en el nivel 0 y se pulsa `nivel_1`, empieza a subir.
- Si está en el nivel 1 y se pulsa `nivel_0`, empieza a bajar.
- Cuando llega al destino, vuelve al estado `Idle`.
- Si se produce un fallo, pasa al estado `Error`.

El nivel actual se guarda en la variable `nivel_actual`.

También he utilizado las variables `boton`, `fallo` y `llegada` para controlar las acciones del mecanismo.

## 4. Diagrama de estados
```mermaid
stateDiagram-v2
[*] --> Idle
Idle --> MovingUP: Pulsar nivel_1
MovingUP --> Idle: Llegada al nivel 1
Idle --> MovingDOWN: Pulsar nivel_0
MovingDOWN --> Idle: Llegada al nivel 0
Idle --> Error: Fallo
MovingUP --> Error: Fallo
MovingDOWN --> Error: Fallo
Error --> Error: Mantener error
```

## 5. Diagrama de secuencia

```mermaid
sequenceDiagram
actor Usuario
participant Gestor
participant Maquina as Máquina de estados

Usuario->>Gestor: Pulsar nivel_1
Gestor->>Maquina: gestor()
Maquina->>Maquina: Leer botón
Maquina->>Maquina: Cambiar a MovingUP
Maquina-->>Gestor: Nivel 2

Usuario->>Gestor: Registrar llegada
Gestor->>Maquina: gestor()
Maquina->>Maquina: Cambiar a Idle
Maquina-->>Gestor: Nivel 1
```



## 6. Decisiones de diseño

- He utilizado `enum class` para representar los niveles y los botones.
- He utilizado `sealed class` para tener los cuatro estados de la máquina.
- He creado funciones dentro de los estados para separar las distintas tareas.
- He utilizado `when` para decidir las transiciones.
- He utilizado variables para guardar el nivel, el botón pulsado, la llegada y los posibles fallos.


## 8. Pruebas
![TESTSRECU.png](TESTSRECU.png)
