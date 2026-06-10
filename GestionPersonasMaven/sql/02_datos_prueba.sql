-- ============================================================
-- PROYECTO: GestionPersonas
-- ARCHIVO : 02_datos_prueba.sql
-- DESCRIPCION: Datos de ejemplo para pruebas
-- EJECUTAR con: @02_datos_prueba.sql
-- ============================================================

INSERT INTO personas (cedula, nombre, apellido, edad, fecha_nac, genero, telefono, correo, direccion)
VALUES ('1098765432', 'Carlos', 'Perez', 28, TO_DATE('15/03/1997','DD/MM/YYYY'), 'Masculino', '3001234567', 'carlos@gmail.com', 'Calle 10 # 5-20, Bucaramanga');

INSERT INTO personas (cedula, nombre, apellido, edad, fecha_nac, genero, telefono, correo, direccion)
VALUES ('1087654321', 'Maria', 'Lopez', 35, TO_DATE('22/07/1989','DD/MM/YYYY'), 'Femenino', '3112345678', 'maria@hotmail.com', 'Carrera 15 # 8-30, Bucaramanga');

INSERT INTO personas (cedula, nombre, apellido, edad, fecha_nac, genero, telefono, correo, direccion)
VALUES ('1076543210', 'Juan', 'Martinez', 22, TO_DATE('10/11/2002','DD/MM/YYYY'), 'Masculino', '3201234567', 'juan@gmail.com', 'Av. Quebradaseca # 3-45, Bucaramanga');

INSERT INTO personas (cedula, nombre, apellido, edad, fecha_nac, genero, telefono, correo, direccion)
VALUES ('1065432109', 'Laura', 'Gomez', 30, TO_DATE('05/01/1995','DD/MM/YYYY'), 'Femenino', '3154567890', 'laura@yahoo.com', 'Calle 56 # 22-10, Bucaramanga');

INSERT INTO personas (cedula, nombre, apellido, edad, fecha_nac, genero, telefono, correo, direccion)
VALUES ('1054321098', 'Andres', 'Ramos', 45, TO_DATE('18/06/1980','DD/MM/YYYY'), 'Masculino', '3009876543', 'andres@empresa.com', 'Cra 27 # 50-60, Bucaramanga');

COMMIT;
PROMPT >> Datos de prueba insertados correctamente.

-- Consultar vista de reporte
SELECT * FROM VW_REPORTE_PERSONAS;
