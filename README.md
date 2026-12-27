# Assistente IA — Protocolo Ultron (v0.1)

Base limpa em Kotlin 2.0.21 + Jetpack Compose (BOM 2024.12.01) + Gradle 8.7.3.

## Estrutura
- `settings.gradle.kts` / `build.gradle.kts`: configuração raiz sem version catalog
- `app/build.gradle.kts`: módulo principal com Compose
- `app/src/main/AndroidManifest.xml`: permissões e `MainActivity`
- `app/src/main/java/com/seuprojeto/assistente/core/AssistantState.kt`: estados de emergência (`NORMAL`, `ARMED`, `LOCKED_DOWN`)
- `app/src/main/java/com/seuprojeto/assistente/security/EmergencyPhraseGuard.kt`: detecção da frase `autodestruicao codigo pao de queijo`
- `app/src/main/java/com/seuprojeto/assistente/ui/AssistantScreen.kt`: interface e fluxo de confirmação
- `app/src/main/java/com/seuprojeto/assistente/MainActivity.kt`: limpeza local e atalho para remoção do app
