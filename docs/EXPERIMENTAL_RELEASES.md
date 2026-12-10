# Hilo de Releases Experimentales (Testers) — Flujo GitHub / GitLab

Este proyecto incluye un **Canal Experimental** opcional dentro de la app (`Ajustes › App › Canal experimental` y en `Ajustes › About › Comunidad y Apoyo`) para que testers voluntarios prueben correcciones puntuales antes de publicar una versión estable.

## 1. Convención de tags y builds
- **Estable:** `v0.1.10-mali-vXX` (ej. `v0.1.10-mali-v22`)
- **Experimental (tester pre-release):** `v0.1.10-mali-vXX-expN` (ej. `v0.1.10-mali-v22-exp1`, `v0.1.10-mali-v22-exp2`)
  - Solo los dispositivos que activaron **Canal experimental** mediante clave ven y descargan los tags `-expN`.
  - Cuando se publica la versión estable (`v0.1.10-mali-vXX`), supera automáticamente a cualquier `-expN` de esa misma revisión.
  - Compila y firma siempre con el mismo `applicationId` y certificado de release (`peanuts-mali-release.jks`) para que `PackageInstaller` permita instalar encima sin perder partidas ni caché de shaders.

## 2. Publicar un pre-release experimental en GitHub (`gh`)
```bash
gh release create v0.1.10-mali-v22-exp1 \
  "peanuts-mali-0.1.10-v22-exp1.apk" \
  --prerelease \
  --title "Experimental v22-exp1 — Fix puntual <tema>" \
  --notes-file notas_exp.md
```
En **GitLab**, crea el release desde la API o UI marcándolo como pre-release con el mismo tag `v0.1.10-mali-v22-exp1`.

## 3. Claves de acceso para testers (`ExperimentalChannel.java`)
La app valida la clave introducida comparando su digest **SHA-256** (en mayúsculas, sin espacios) contra `VALID_HASHES` en `android/app/src/main/java/dev/nxnative/android/ExperimentalChannel.java`. Nunca se guarda la clave en texto plano.

- Clave inicial configurada: **`MALI-TEST-2026`**
- Para generar o rotar una nueva clave:
```bash
printf '%s' 'TU-NUEVA-CLAVE-TESTER' | sha256sum
```
Pega el hash de 64 caracteres hexadecimales en `VALID_HASHES`.

## 4. Plantilla para el hilo de testers (para copiar en GitHub Discussions / Telegram / Discord)

```markdown
### 🧪 Build Experimental: v0.1.10-mali-vXX-expN
**Objetivo de prueba:** <ej. Fix de audio en CTR / estabilidad en Bayonetta>
**Chip / GPU foco:** Mali / Immortalis (Android 13+)

**Cómo activar el canal experimental en la app:**
1. Abre **Ajustes › App › Canal experimental** (o desde **About › Comunidad y Apoyo**).
2. Ingresa la clave: `MALI-TEST-2026` y pulsa **Activar**.
3. Instala la actualización cuando aparezca el aviso **Canal experimental para testers**.

**Cómo reportar resultado (adjuntar log `orca_*.txt` o de la app):**
- Dispositivo y SoC:
- Juego y Title ID:
- Resultado (¿se resolvió el fallo? ¿hubo regresión o artefactos?):
- Log completo y captura/video corto si aplica:
```
