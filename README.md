# App para gestión de Hotel - Manuel Camacho Font 

He desarrollado esta aplicación para la asignatura de acceso a datos del grado de DAM, para que sirva como práctica y asentar las bases de la programación y persistencia de datos en Java con bases de datos relacionales.

## Estructura del proyecto

La aplicación está desarrollada en el IDE de **Eclipse** con **Java 25** y la gestión de las dependencias son manejadas por **Maven**. Base de datos como hemos dicho que vamos a trabajar con relacionales he usado **MySQL**. Para darle más personalidad he usado la librería gráfica de **Look And Feel** de JSwing. Se ha seguido el modelo vista controlador y la filosofía de Data Access Object para aislar, tener controlado y darle escalabilidad a la aplicación, en este caso hemos trabajado con la clase objeto **Cliente** pero se podría añadir cualquier otra en el futuro sin modificar la estructura.

## Ejecutar la aplicación

1. Lo primero que hay que hacer es ejecutar el script **hotelMCF.sql** adjunto a la raíz del proyecto
2. Luego tenemos que pasarle el siguiente argumento a la máquina virtual de Java (igualmente compila, sólo es un aviso):
```
--enable-native-access=ALL-UNNAMED
```
<img width="556" height="272" alt="image" src="https://github.com/user-attachments/assets/bf09dbc2-62cf-4324-ad07-8535f2cc9625" />

Esto ocurre porque la librería de FlatLaf tiene conflictos con la versión 25 de Java
Desde Eclipse Run->Run Configuration->Seleccionamos el Principal->Pegamos el comando en VM Arguments

Ya con el programa iniciado podemos llevar a cabo cualquier acción del CRUD (Create, Read, Update, Delete), el usuario dispone de dos botones, uno para las insercciones, y otro para las consultas, desde las consultas seleccionando cualquier registro se puede modificar o eliminar. Todas las acciones quedan registradas en una carpeta de "Logs".

<img width="884" height="539" alt="image" src="https://github.com/user-attachments/assets/126c8c47-3856-4147-be7a-899fcf61fc3f" />

<img width="887" height="546" alt="image" src="https://github.com/user-attachments/assets/22492da5-a441-4ae4-81ea-e32368ee7a7a" />

