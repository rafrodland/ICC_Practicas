# Práctica 6 --- Entrada de datos y cierre de la Cabaña del Misterio.
## Hola a todos

Este proyecto contiene tres programas:

- **PiInteractivo**: Aproxima el valor de pi con el método Monte Carlo lanzando la cantidad de dardos indicada por el usuario (Actividad 1.1).

- **BinarioInteractivo**: Convierte un numero entero positivo que ingrese el usuario a binario y pregunta si se quiere ingresar otro numero (Actividad 1.2).

- **CabanaDelMisterio**: Deja que el usuario ingrese datos para que sean procesados por un sistema de prestamos, y te lleva a un menu donde se puede calcular el interes compuesto, simple, compararlos, cambiar el capital o salirse, y solo tienes un numero limitado de acciones o errores (Actividad 2.1).

## Estructura

```
Practica05/
|-- Readme.md (este documento)
|-- src/    código fuente (.java)
|-- bin/    archivos compilados (.class)
|-- docs/   reporte en pdf
|-- docs/images/ capturas de pantalla
```

## Cómo compilar y ejecutar

Desde la carpeta `Practica06`:

```
javac -d bin src/*.java
```
Para compilar todos los archivos en `src/` y guardar el resultado en `bin/`

```
java -cp bin PiInteractivo
java -cp bin BinarioInteractivo
java -cp bin CabanaDelMisterio
```
Para ejecutar un *bytecode* de la clase elegida.

## Ejemplos de uso.

### PiInteractivo
```text
===================================================================

Ingresa los dardos a lanzar: 100

===================================================================

Se lanzaron 100 dardos a un circulo 
Dentro del circulo cayeron 85 dardos 
Lo que nos da una aproximación de pi de 3.400000 

===================================================================
```

### BinarioInteractivo
```text
===================================================================

Ingrese el numero que desea convertir a binario: 50
El numero 50 en binario es: 110010

===================================================================

¿Quiere convertir otro numero? (S/N):
```

### CabanaDelMisterio
```text
=============================================================================================

Ingrese el nombre completo del cliente: Robbie
Ingrese la clasificacion del cliente: E
Ingrese el capital prestado: 12899
Ingrese la tasa base: 15
Ingrese el plazo en meses: 21

=============================================================================================

##### Sistema de prestamos de la Cabania del misterio #####
> Las operaciones disponibles son
1) Cotizar con interes simple.
2) Cotizar con interes compuesto.
3) Comparar interes simple y compuesto.
4) Cambiar el capital del prestamo.
0) Salir.
> Por favor, elige una opción :1

=============================================================================================

### Opción 1 : Cotización de interés simple ###

- Nombre del cliente: Robbie
- Clasificacion: E
- Prestamo de: $12899.00 
- Tasa del: 15.0%
- Plazo de: 21 meses
> Interes simple: $3385.99 
> Total con interes simple: $16284.99 

=============================================================================================
```


