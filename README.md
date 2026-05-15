# Reto Healenium - Self-Healing Automation

## Descripción
Proyecto de automatización web con Healenium Self-Healing sobre https://www.saucedemo.com/

## Tecnologías
- Java 17
- Serenity BDD + Cucumber + Screenplay
- Healenium-web 3.5.4
- Selenium WebDriver
- Docker

## Requisitos previos
- Java 17
- Docker Desktop
- Gradle

## Infraestructura Docker
```bash
docker-compose up -d
```

## Ejecución de pruebas

### Prueba base (aprende selectores)
```bash
./gradlew clean test --tests "com.reto.healenium.runners.LoginRunner"
```

## Escenarios
1. **Login exitoso** - Flujo normal de login
2. **Login con self-healing** - Healenium cura automáticamente el locator cuando el HTML cambia

## Evidencia Self-Healing
Ver archivo `evidencia-healing.txt`

```
Trying to heal...
Using healed locator: Scored(score=0.9642857142857143, value=By.cssSelector: input#user-name-v2)
[Save Healed Elements] Locator(value=input#user-name-v2, type=By.cssSelector)
```