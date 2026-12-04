# Configurar otro ordenador para Trebol

Lista para dejar el PC de casa igual que el de clase. Nada de esto guarda claves en el proyecto.

## 1. Llevar el proyecto
- Repositorio privado del proyecto: https://github.com/Tete6307/Trebol (cuenta Tete6307).
- En casa: `gh auth login` y después `git clone https://github.com/Tete6307/Trebol.git`.
- Al terminar en un PC: `git add -A`, `git commit` y `git push`. Al empezar en el otro: `git pull`.
- Jira y Figma están en la nube: solo hay que iniciar sesión.

## 2. Programas
| Programa | Para qué |
|---|---|
| Git | Control de versiones |
| JDK 21 (o 17) | Spring Boot |
| IntelliJ IDEA | Backend |
| Docker Desktop | PostgreSQL en contenedor |
| Node.js LTS | React (más adelante) y el conector de Obsidian |
| VS Code | Frontend (más adelante) |
| Postman | Probar la API |
| Obsidian | Bóveda `BovedaObsidian/Trebol` |
| App de Claude (pestaña Code) | Trabajar con Claude |

Comprobar en una terminal: `git --version`, `java -version`, `docker --version`, `node --version`.

## 3. Obsidian
1. "Abrir carpeta como bóveda" → `BovedaObsidian\Trebol`.
2. Activar complementos de la comunidad. El plugin *Local REST API* viene en la bóveda, pero su configuración no se sube a GitHub (contiene la clave): se genera una clave nueva en casa.
3. En el plugin, activar **Enable Non-encrypted (HTTP) Server** (puerto 27123) y copiar la **API Key**.

## 4. Conectores de Claude
- **Obsidian**: en la app de Claude, *Developer → Edit Config*, añadir dentro de `mcpServers`:
  ```json
  "obsidian": {
    "command": "npx",
    "args": ["-y", "mcp-remote@latest", "http://127.0.0.1:27123/mcp/",
             "--header", "Authorization: Bearer PEGAR_AQUI_LA_API_KEY"]
  }
  ```
  Reiniciar Claude con Obsidian abierto.
- **Jira (Atlassian)** y **GitHub**: conectar desde los conectores de la app de Claude con tu cuenta.

## 5. Empezar a trabajar
Abrir una sesión de Claude Code en la carpeta `Trebol`. `CLAUDE.md` carga la memoria sola; basta decir qué tarea toca (p. ej. "seguimos con el Sprint 1: SCRUM-18").
