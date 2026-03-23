# Demo Shirt Stock – Product Ranking Service

Servicio Back-End desarrollado como caso práctico para ordenar productos de una categoría de camisetas en base a **criterios ponderados**, siguiendo **Arquitectura Hexagonal** y principios **DDD**.

---

## Funcionalidad

El servicio permite ordenar un listado de productos calculando una **puntuación final** basada en la suma ponderada de distintos criterios de ranking.

## Criterios soportados actualmente
- **SALES_UNITS**: número de unidades vendidas (normalizado).
- **STOCK_RATIO**: ratio de tallas con stock disponible.

> El diseño es **extensible**, permitiendo añadir nuevos criterios sin modificar el caso de uso principal.

---

## Cálculo de puntuaciones

- **Sales Units** se normaliza dividiendo por el máximo número de ventas del conjunto.
- **Stock Ratio** se calcula como:
  ```
  tallas con stock / tallas totales
  ```
- **Score final**:
  ```
  score = Σ (peso_criterio × score_criterio)
  ```

---

## Arquitectura

- **Arquitectura Hexagonal (Ports & Adapters)**
- **DDD táctico**
  - Entidades ricas en comportamiento (sin anemia)
  - Value Objects para conceptos de dominio (`Stock`, `RankingWeights`, etc.)
- Separación clara entre:
  - Dominio
  - Aplicación (use cases)
  - Infraestructura (REST, MongoDB)

---

## Stack tecnológico

- **Java 21**
- **Spring Boot 3**
- **MongoDB**
- **Maven**
- **Rest Assured** (tests E2E)
- **Testcontainers** (MongoDB en integración)

---

## Ejecución en local

### Requisitos
- Java 21
- Maven
- Docker (solo para MongoDB)

Nota: este proyecto usa Maven Toolchains. Si no lo tienes configurado, elimina el plugin de toolchains en pom.xml o crea tu ~/.m2/toolchains.xml.

---

### Levantar MongoDB

Desde la raíz del proyecto:

```bash
docker compose up -d
```

MongoDB quedará disponible en:
```
mongodb://localhost:27017/shirt_stock
```

---

### Arrancar la aplicación

```bash
mvn spring-boot:run
```

La aplicación expone el API en:
```
http://localhost:8080
```

Los datos de productos se cargan automáticamente al arrancar si la base de datos está vacía.

---

## API REST

### Ejemplo de curl
```bash
curl -X POST "http://localhost:8080/api/products/ranking" \
  -H "Content-Type: application/json" \
  -d "{\"weights\":[{\"criterion\":\"sales_units\",\"weight\":0.7},{\"criterion\":\"stock_ratio\",\"weight\":0.3}]}"
```

## Testing

- **Unit tests**
  - Dominio (Stock, Product)
  - Scoring y normalización
  - Casos de uso y validaciones
- **Tests de integración / E2E**
  - `@SpringBootTest`
  - MongoDB real mediante Testcontainers
  - Validación completa del endpoint REST

Ejecutar tests:
```bash
mvn test
```

---

## Extensibilidad

Para añadir un nuevo criterio de ranking:
1. Implementar la interfaz `RankingCriterion`
2. Registrar el criterio como bean
3. Enviarlo como peso en la request

No es necesario modificar el caso de uso existente.

---

## Notas finales

El foco del ejercicio está en:
- Calidad de código
- Diseño extensible
- Testabilidad
- Claridad arquitectónica

No se ha priorizado el rendimiento extremo, sino la **legibilidad, mantenibilidad y evolución del sistema**.

