# Sistema de Gestión - Restaurante El Buen Sabor

Este es un simulador básico de un sistema de gestión para un restaurante desarrollado en Java. El programa crea datos de prueba (clientes, chefs, meseros, gerentes, cajeros, platos, mesas y reservas) y los imprime en la consola.

## ¿Cómo ejecutar el proyecto?

Si estás utilizando un editor de código como VS Code, normalmente puedes ejecutar el proyecto haciendo clic en el botón de **Play** (Run/Debug) ubicado en la parte superior derecha de tu pantalla o sobre la declaración de la clase `Main`.

### Ejecución manual desde la Terminal

Si no tienes el botón de Play o prefieres usar la terminal (Símbolo del sistema, PowerShell o Bash), sigue estos pasos:

1. **Abre tu terminal** y navega hasta la carpeta del proyecto:

   ```bash
   cd ruta/a/la/carpeta/RestauranteApp
   ```

2. **Compilar el código fuente:**
   Antes de ejecutar un programa en Java, necesitas compilar los archivos `.java` (texto) a archivos `.class` (bytecode que la máquina virtual de Java entiende).
   Ejecuta el siguiente comando para compilar todos los archivos del proyecto a la vez:

   ```bash
   javac *.java
   ```

3. **Ejecutar la aplicación:**
   Una vez compilados, debes ejecutar la clase que contiene el método principal (`Main`).
   ```bash
   java Main
   ```

¡Y listo! Podras ver la lista de todos los objetos en tu consola.
