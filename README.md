# Reto Técnico - Automatización (Java + Gradle + Screenplay)

Proyecto inicial para el reto de automatización indicado. Implementación ligera del patrón Screenplay usando Selenium WebDriver y WebDriverManager para manejar drivers.

Requisitos locales:
- Java 11+ (JDK instalado)
- Gradle (o usar el wrapper si se añade)
- Navegador Chrome instalado (o ajustar para otro navegador)

Instrucciones rápidas
1. Crea una rama para trabajar (local):

```cmd
git checkout -b feature/reto
```

2. Ejecuta las pruebas:

```cmd
gradle test
```

Notas:
- El proyecto usa WebDriverManager para descargar automáticamente chromedriver.
- Si quieres que cree una branch remota o configure CI, dímelo y lo agrego.
