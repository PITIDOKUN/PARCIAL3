# GestionPersonas — Maven + Oracle 10g + NetBeans

## Estructura del proyecto (Maven estándar)

```
GestionPersonasMaven/
├── pom.xml                                  ← Maven descarga ojdbc automaticamente
├── sql/
│   ├── 01_crear_tablas.sql
│   ├── 02_datos_prueba.sql
│   └── 03_consultas_reporte.sql
└── src/main/java/gestionpersonas/
    ├── Main.java                            ← Punto de entrada
    ├── conexion/Conexion.java               ← Singleton JDBC
    ├── modelo/Persona.java                  ← Entidad
    ├── dao/PersonaDAO.java                  ← CRUD + VIEW
    └── vista/FormPersona.java               ← GUI Swing
```

---

## Pasos en NetBeans

### 1. Abrir el proyecto
```
File → Open Project → selecciona la carpeta GestionPersonasMaven
NetBeans detecta el pom.xml y lo abre como proyecto Maven
```

### 2. Descargar dependencias
```
Clic derecho en el proyecto
→ "Download declared dependencies"
  (NetBeans descarga ojdbc8 automaticamente desde Maven Central)
```

### 3. Configurar conexion
Edita src/main/java/gestionpersonas/conexion/Conexion.java:
```java
private static final String URL      = "jdbc:oracle:thin:@localhost:1521:XE";
private static final String USUARIO  = "system";
private static final String PASSWORD = "tu_password";
```

### 4. Ejecutar SQL en SQL*Plus
```sql
@ruta\sql\01_crear_tablas.sql
@ruta\sql\02_datos_prueba.sql
```

### 5. Ejecutar la aplicacion
```
Clic derecho → Run  (F6)
```

---

## Ventaja de Maven vs JAR manual

| Sin Maven                        | Con Maven                          |
|----------------------------------|------------------------------------|
| Descargar ojdbc14.jar manualmente| pom.xml lo descarga solo           |
| Agregar JAR en Libraries         | NetBeans lo gestiona automatico    |
| JAR no esta en repos publicos    | ojdbc8 esta en Maven Central       |
| Problemas de version/classpath   | Maven resuelve todo                |

---

## Dependencia clave en pom.xml

```xml
<dependency>
    <groupId>com.oracle.database.jdbc</groupId>
    <artifactId>ojdbc8</artifactId>
    <version>21.9.0.0</version>
</dependency>
```

Este driver es retrocompatible con Oracle 10g y esta disponible
en Maven Central sin necesidad de cuenta Oracle.
