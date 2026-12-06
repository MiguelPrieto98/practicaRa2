# Mitos y Leyendas

## ¿Qué hace la aplicación?

Aplicación Android desarrollada en Kotlin que permite gestionar una colección de mitos y leyendas.

La aplicación permite:

- Consultar una lista de mitos y leyendas.
- Añadir nuevos elementos mediante un formulario.
- Visualizar el detalle de cada mito.
- Eliminar un mito concreto.
- Eliminar todos los mitos desde el menú.
- Utilizar la aplicación en español e inglés.
- Utilizar modo claro y modo oscuro.

## Capturas

### Pantalla principal

![Pantalla principal](img/main.png)

### Formulario

![Formulario](img/add.png)

### Detalle

![Detalle](img/details.png)

## Requisitos

- Android Studio: Rabbit 2 2026.2.2 patch 3
- Android mínimo: API 24 (Android 7.0)
- Dispositivos de prueba: Pixel 9 pro xl y Pixel 10 pro xl

## Compilación e instalación

1. Descargar o clonar el proyecto.
2. Abrir el proyecto en Android Studio.
3. Sincronizar Gradle.
4. Ejecutar la aplicación en un dispositivo Android o emulador.

## Clases principales

- MainActivity
- AddActivity
- DatailsActivity
- Myth
- Mythology
- MythAdapter

## Pruebas realizadas

## Caso 1: Apertura de la aplicación

### Pasos

1. Ejecutar la aplicación.

### Resultado esperado

Se muestra la pantalla principal con los tres mitos iniciales.

### Resultado obtenido

La aplicación se inicia correctamente y muestra los tres mitos iniciales.

### Estado

- Correcto.
### Evidencia
![Pantalla principal](img/prueba_1.png)

## Caso 2: Pulsar +

### Pasos

1. Pulsar el botor +.

### Resultado esperado

Se muestra la pantalla del formulario con los campos para rellenar 

### Resultado obtenido

Se muestra el formulario de creación de mitos con todos sus campos y opciones disponibles.

### Estado

- Correcto.
### Evidencia
![Pantalla principal](img/prueba_2.png)
## Caso 3: Guardar con el formulario vacio

### Pasos

1. Abri formualario 
2. Pulsar Guardar sin introducir nigun dato en los campos de texto

### Resultado esperado

No se guarda y avisa que esta vacio el formularo

### Resultado obtenido

No se guarda y avisa que esta vacio el formulario

### Estado

- Defectuoso: solo muestra un icono de  eror en el primer recuadro de texto

### Evidencia

![Captura](img/prueba_3-1.png)
## Caso 4: Rellenar solo el nombre

### Pasos

1. Abrir la aplicacion
2. Entrar en el formulario
3. Rellenar titulo del mito
4. Pulsar Guardar

### Resultado esperado

El mito no se guarda salta el aviso localicacion vacia

### Resultado obtenido
El mito no se guarda salta el aviso localicacion vacia

### Estado

- Correcto.

### Evidencia

![Captura](img/prueba_4.png)
## Caso 5: Rellenar solo la ubicacion

### Pasos

1. Abrir el formulario.
2. Introducir un nombre.
3.  Rellenar la ubiacion del mito
4. Pulsar Guardar.

### Resultado esperado

Se muestra un error en el campo Ubicación y el mito no se guarda.

### Resultado obtenido

Se muestra un error en el campo Ubicación y el mito no se guarda.

### Estado

- Correcto
### Evidencia

![Captura](img/prueba_5.png)
## Caso 6: Cancelar formulario

### Pasos

1. Abrir el formulario.
2. Introducir datos en los campos.
3. Pulsar Cancelar o Atrás.

### Resultado esperado

Se vuelve a la pantalla principal sin guardar el mito.

### Resultado obtenido

La aplicación vuelve a la pantalla principal y el mito no aparece en la lista.

### Estado

- Correcto.

### Evidencia

![Captura](img/prueba_6-1.png)
![Captura](img/prueba_6-2.png)
## Caso 7: Apertura del detalle

### Pasos

1. Abrir la aplicación.
2. Pulsar sobre uno de los mitos de la lista.

### Resultado esperado

Se abre la pantalla de detalle mostrando toda la información asociada al mito seleccionado.

### Resultado obtenido

La pantalla de detalle se abre correctamente y muestra los datos correspondientes al mito seleccionado.

### Estado

- Correcto.

### Evidencia

![Captura](img/prueba_7-1.png)
![Captura](img/prueba_7-2.png)
## Caso 8: Borrado de un mito

### Pasos

1. Abrir la aplicación.
2. Seleccionar un mito de la lista.
3. Pulsar el botón Borrar.
4. Confirmar la eliminación en el diálogo.

### Resultado esperado

El mito seleccionado se elimina de la colección y deja de aparecer en la lista principal.

### Resultado obtenido

El mito se elimina correctamente y ya no aparece en la lista.

### Estado

- Correcto.

### Evidencia
![Captura](img/prueba_8-1.png)
![Captura](img/prueba_8-2.png)
![Captura](img/prueba_8-3.png)
## Caso 9: Regreso desde el detalle

### Pasos

1. Abrir la aplicación.
2. Seleccionar un mito de la lista.
3. Pulsar el botón Volver.

### Resultado esperado

Se vuelve a la pantalla principal sin modificar los datos ni la lista de mitos.

### Resultado obtenido

La aplicación vuelve correctamente a la pantalla principal y los datos permanecen sin cambios.

### Estado

- Correcto.

### Evidencia

![Captura](img/prueba_9-1.png)
![Captura](img/prueba_9-2.png)
## Caso 10: Opción Acerca de

### Pasos

1. Abrir la aplicación.
2. Pulsar el botón del menú (⋮).
3. Seleccionar la opción "Acerca de".

### Resultado esperado

Se muestra un mensaje con la información de la aplicación.

### Resultado obtenido

La aplicación muestra correctamente la información mediante un mensaje emergente.

### Estado

- Correcto.

### Evidencia
![Captura](img/prueba_10-1.png)
![Captura](img/prueba_10-2.png)
## Caso 11: Borrado de todos los mitos

### Pasos

1. Abrir la aplicación.
2. Pulsar el botón de menú (⋮).
3. Seleccionar la opción "Borrar todos".
4. Confirmar la eliminación en el diálogo.

### Resultado esperado

Todos los mitos se eliminan de la lista y se muestra el mensaje de lista vacía.

### Resultado obtenido

Todos los mitos se eliminan correctamente y se muestra el mensaje de lista vacía.

### Estado

- Correcto.

### Evidencia

![Captura](img/prueba_11-1.png)
![Captura](img/prueba_11-2.png)


## Matriz de configuraciones

### 1 Telefono modo ocuro 
![Captura](img/dm-1.png)
![Captura](img/dm-2.png)
![Captura](img/dm-3.png)
![Captura](img/dm-4.png)
![Captura](img/dm-5.png)
### 2 Cambiar idioma del la apliacion 
![captura](img/cl-1.png)
![captura](img/cl-2.png)
![captura](img/cl-3.png)
### 3 Tamaño de la letras
![captura](img/cf-1.png)
![captura](img/cf-3.png)
![captura](img/cf-2.png)
### 4 Girar Disposirivo
![captura](img/tg-1.png)
![captura](img/tg-2.png)
![captura](img/tg-3.png)
### 5 Girar dispositivo mientras añades mito
![captura](img/pg-1.png)
![captura](img/pg-2.png)
### 6 cerrar proceso
![captura](img/cp-1.png)
![captura](img/cp-2.png)



## Problemas conocidos

### Defecto 1: Validación incorrecta de campos obligatorios

#### Problema detectado

Al intentar guardar un mito con los campos obligatorios vacíos, el mensaje de error no se mostraba correctamente.

#### Corrección aplicada

Se intentto  modificar la validación para asignar el foco al primer campo incorrecto y detener el proceso de guardado pero probocaba un erro inexplicable el cual consitia en no poder compliar la aplicacion que faltaba algo de red hat y algo  con visula estudio code cual no estoy usanod en la aplicacion por lo que tuve que desistalar android estudio y volver a instalarlo por lo que decidi que el error se queda sin solucionar 
jlink executable
C:\Users\migue\.vscode\extensions\redhat.java-1.58.0-win32-x64\jre\25.0.4.1-win32-x86_64\bin\jlink.exe
does not exist

#### Resultado

El erro sigue sin solucionarse
### Defecto 2: Al Usar borrar todo no se actualiza al momento 

#### Problema detectado

 Al usar la funcion borrar todo del menu solo se muestra que se ha borrado todo al meterse al formulaio y volver a mainActivity, tampoco lo corregi por que no saber por que pasa y por el error tan raro expuesto en el caso anterior que me paso dos veces una en la fase 7 y otra en la fase 9

#### Corrección aplicada

Sin correccion.

#### Resultado

El problema no se ha corregido.
### Defecto 3: Al girar el telefono dendro de la pantalla de detalle no se ve la parte superior de la pantalla

#### Problema detectado

Al girar el teleno a formato horizontal en la actividad details el contenido de la misma pasa a desaparecer y reaparecer al volver a modo vertial por el tamaño o el layaut no lo tengo claro

#### Corrección aplicada

Sin correccion. Por lo explicado en el punto 1 y 2.

#### Resultado

El problema no se ha corregido.

## Créditos

- Iconos obtenidos de Material Symbols.
- Imgane del panteon sacada de pagina de imagenes gratutitas 
- Licencia Apache 2.0.
- Codigo basado en el codigo  de la presentacion del RA2 proporcionado por el profesor

## Grupo
- Miguel Ángel Prieto