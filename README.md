# ClinPlates

- **Alumno/a:** Jaime González Peregrín
- **Temática:** gestión de una clinica de fisioterapia
- **IDE:** NetBeans
- **Inicio de sesión:** usuario `admin`, contraseña `1234`

## Estado

### Hito 0
- Hecho: ficha en `FICHA.md` y bocetos en `Boceto/`.

### Hito 1
- Hecho.
- Reto 1: inicio de sesión (`VentanaInicioSesion`) que abre la ventana principal.
- Reto 2: inicio de sesión con BorderLayout, GridLayout y FlowLayout; ventana principal con BorderLayout, Cerrar sesión y Salir.

### Hito 2
- Hecho.
- Reto 3: barra de menú (Archivo, Citas, Ayuda) con mnemónicos y atajos, Ayuda › Acerca de, salir con confirmación por el botón, el menú, Ctrl+Q y la X, y la clase de datos `Cita` (con `PruebaCita`).
- Reto 4: formulario de alta `FormularioCita` (JDialog modal) con todos los campos de la ficha, validación con mensajes claros, Intro = Guardar, Escape y la X = Cancelar.
- Reto 5: tabla de citas con las columnas de la ficha (Hora, Paciente, Tratamiento, Duración, Precio, Modalidad, Confirmada), ordenable, Nueva / Editar / Borrar desde botones y menú, y buscador por paciente.
- Extras: mostrar contraseña, panel lateral de módulos («Disponible próximamente»), sesión iniciada en la barra inferior, Ayuda › Atajos de teclado, doble clic = editar, Supr = borrar, Editar y Borrar desactivados sin fila elegida, contador «Mostrando x de n citas» al buscar.

## Diario del proyecto

### Hito 0 · Ficha y bocetos (23–24/11/2026)
- Se crea el proyecto Maven de NetBeans (`dam.di.Aplicacion`) y se mueve a este repositorio desde una carpeta equivocada.
- Se rellena `FICHA.md`: ClinPlates gestiona **citas** de una clínica de fisioterapia, con 9 campos (paciente, motivo, fecha, hora, duración, precio, tratamiento, modalidad y confirmada), los menús, las columnas de la tabla y los mensajes.
- Se dibuja el flujo de pantallas en Excalidraw (`Boceto/`): Login → Agenda → Nueva cita → Cita guardada.

### Hito 1 · Inicio de sesión y layouts (entregado junto con el Hito 2, 10/12/2026)
- `VentanaInicioSesion`: título ClinPlates, usuario, contraseña y Entrar / Salir. Avisa si faltan datos; si son incorrectos, borra la contraseña y deja el cursor en ella. Intro = Entrar.
- Ordenada con layouts: BorderLayout en la ventana, GridLayout para los datos y FlowLayout para los botones.
- `VentanaPrincipal` con BorderLayout: el nombre arriba, la zona de contenido en el centro y Cerrar sesión / Salir abajo.
- `Aplicacion` arranca en el inicio de sesión, con el aspecto Nimbus.

### Hito 2 · Menú, formulario y tabla (10/12/2026)
- **Menú y salida (Reto 3):** barra con Archivo, Citas y Ayuda. Atajos: Ctrl+N, Ctrl+E, Supr, Ctrl+L y Ctrl+Q. Ayuda › Acerca de con la versión 0.2. Salir pregunta siempre, sea por el botón, el menú o la X.
- **Clase de datos (Reto 3):** `Cita` con los 9 campos de la ficha y `PruebaCita` para probarla.
- **Formulario (Reto 4):** `FormularioCita`, con dos grupos («Paciente y cita» y «Tratamiento y precio») y un componente para cada tipo de dato: campo de texto, spinner, lista desplegable, botones de opción y casilla.
  - Comprueba que estén los obligatorios, que la fecha exista, que la hora sea hh:mm y que el precio sea un número no negativo (acepta coma decimal).
- **Tabla (Reto 5):** la tabla de la agenda se llena siempre desde la lista con `refrescarTabla()`.
  - Se puede ordenar por cualquier columna.
  - Editar usa el mismo formulario ya relleno; Borrar pide confirmación nombrando la cita.
  - El buscador por paciente filtra mientras escribes, sin distinguir mayúsculas.
- **Del boceto:** panel lateral con los módulos de ClinPlates (Pacientes, Agenda, Plantillas, Facturación, Stock, Informes) y el aviso «✓ Cita guardada» en el contador.
