-- ============================================================
-- PROYECTO: GestionPersonas
-- ARCHIVO : 03_consultas_reporte.sql
-- DESCRIPCION: Consultas utiles invocando la VIEW
-- EJECUTAR con: @03_consultas_reporte.sql
-- ============================================================

PROMPT ==================================================
PROMPT  REPORTE COMPLETO DE PERSONAS
PROMPT ==================================================
SELECT * FROM VW_REPORTE_PERSONAS;

PROMPT ==================================================
PROMPT  PERSONAS POR GENERO (CONTEO)
PROMPT ==================================================
SELECT genero, COUNT(*) AS total
FROM VW_REPORTE_PERSONAS
GROUP BY genero
ORDER BY genero;

PROMPT ==================================================
PROMPT  BUSCAR POR CEDULA (reemplaza el valor)
PROMPT ==================================================
-- SELECT * FROM VW_REPORTE_PERSONAS WHERE cedula = '1098765432';

PROMPT ==================================================
PROMPT  PERSONAS MAYORES DE 30 ANIOS
PROMPT ==================================================
SELECT nombre_completo, edad_calculada, genero
FROM VW_REPORTE_PERSONAS
WHERE edad_calculada > 30
ORDER BY edad_calculada DESC;
