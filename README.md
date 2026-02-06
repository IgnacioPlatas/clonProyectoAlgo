[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/cGHEVCeI)
# TPG - 2c2025 - Manejando por la ciudad - Grupo NOMBRE

## Integrantes:

1. CORVATTA, JULIETA ABRIL - 112676 (Delegado)
2. PLATAS, IGNACIO FACUNDO - 112698

## Entregables:

1. [Informe de complejidad algorítmica](https://docs.google.com/document/d/11iGW-OjEVmieTLct11TbGxnzk7kBnyDGjYT1wUx6qoQ/edit?usp=sharing)
2. [Video de demostración del programa](https://drive.google.com/file/d/18-zsHBRgrw0kA4-Twv5CFvcf4qsRo2g3/view?usp=sharing)
3. [UML](https://drive.google.com/file/d/17Lmo3erz2eX83I8sNQN0-_sslcPw1ArB/view?usp=sharing)

## Proyecto

El proyecto está configurado usando [Maven](https://maven.apache.org/),
y puede ser compilado, empaquetado y probado fácilmente usando los siguientes comandos:

### Compilar

```
mvn compile
```

### Empaquetar

```
mvn package
```

### Pruebas

```
mvn test
```

## Aclaraciones para el corrector

- El costo de mantenimiento de los vehículos se descuenta automáticamente al comenzar cada nuevo día dentro del juego.
Este cobro se realiza de forma interna por el sistema y no se muestra ningún aviso al jugador, ya que forma parte de una mecánica automática asociada al paso del tiempo.
Por este motivo, el jugador debe considerar que sus créditos disminuirán con el avance de los días, aun cuando no reciba una notificación explícita indicando que se realizó el cobro.
- El garaje principal cuenta con una capacidad máxima inicial de 5 vehículos.
  El jugador puede seguir comprando vehículos aun cuando el garaje se encuentre lleno; sin embargo, estos vehículos adicionales no estarán disponibles para su uso inmediato, ya que se almacenan en un garaje auxiliar.
El juego no informa al jugador cuando un vehículo es enviado al garaje auxiliar, por lo que este comportamiento se produce de manera implícita al superar la capacidad del garaje principal.
Para poder utilizar los vehículos almacenados en el garaje auxiliar, el jugador deberá comprar espacios adicionales para ampliar el garaje principal.
Únicamente los vehículos que se encuentren dentro del garaje principal podrán ser seleccionados y utilizados en las misiones.