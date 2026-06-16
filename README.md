# Implementación de un sistema de notificaciones push con deeplinks

Necesitamos implementar un sistema de notificaciones push que incluya deeplinks para una aplicación móvil de finanzas personales. El objetivo es mejorar la experiencia del usuario al permitirle acceder directamente a la información relevante a través de notificaciones. El sistema debe manejar diferentes tipos de notificaciones y asegurar que los deeplinks funcionen correctamente.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Notificaciones push y deeplinks |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: JDK 17+, Maven 3.9+, IDE con soporte Java.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Ejecuta `mvn compile` en la raíz. Si no hay errores, estás listo.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Diseño del sistema de notificaciones

**Objetivo:** Definir la estructura y los componentes necesarios para el sistema de notificaciones push con deeplinks.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Identifica los tipos de notificaciones que se enviarán (ej. recordatorios de pagos, alertas de movimientos bancarios).
- Determina cómo se generará y gestionará el contenido de las notificaciones.
- Establece los deeplinks que se utilizarán para dirigir al usuario a las secciones correspondientes de la aplicación.

**Entregable:** Diagrama de flujo que muestra la estructura del sistema de notificaciones y los deeplinks.

<details>
<summary>Pistas de conocimiento</summary>

- Considera la usabilidad y la experiencia del usuario al diseñar los deeplinks.
- Piensa en cómo manejarás las notificaciones que no se pueden mostrar en ciertos estados de la aplicación.

</details>

### Fase 2: Implementación de las notificaciones push

**Objetivo:** Implementar el envío de notificaciones push y asegurar que los deeplinks funcionen correctamente.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Crea la lógica para enviar notificaciones push al usuario.
- Implementa los deeplinks para que el usuario pueda acceder directamente a la información relevante.
- Maneja posibles errores y situaciones de edge cases, como notificaciones que no se pueden mostrar.

**Entregable:** Código funcional que envía notificaciones push y gestiona los deeplinks.

<details>
<summary>Pistas de conocimiento</summary>

- Considera la seguridad y privacidad del usuario al enviar notificaciones.
- Piensa en cómo manejarás las notificaciones que no se pueden mostrar debido a restricciones del sistema operativo.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es una notificación push y cómo se diferencia de otros tipos de notificaciones?
- **paraQueSirve**: ¿Para qué sirven los deeplinks en el contexto de las notificaciones push?
- **comoSeUsa**: ¿Cómo implementaste el envío de notificaciones push y la gestión de deeplinks?
- **erroresComunes**: ¿Qué errores comunes pueden ocurrir al enviar notificaciones push y cómo los manejaste?

## Criterios de Evaluacion

- Definir la estructura y los componentes del sistema de notificaciones.
- Implementar el envío de notificaciones push.
- Gestionar los deeplinks para dirigir al usuario a la información relevante.
- Manejar errores y situaciones de edge cases.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
