# test-api-qa

Testes de API com **JUnit 5**, **RestAssured** e relatório **Allure** (Dog API: `https://dog.ceo/api`).

## Requisitos

- **JDK 17** (o Gradle usa toolchain e baixa o JDK se necessário).
- **`JAVA_HOME`** apontando para o JDK, **ou** `java` no `PATH`.

No Windows, se `JAVA_HOME` estiver definido nas variáveis do usuário mas o terminal do IDE ainda falhar, **feche e abra o terminal** (ou reinicie o Cursor). O `gradlew.bat` também tenta ler `JAVA_HOME` do registro (HKCU/HKLM) quando a variável não chegou ao processo.

## Comandos

| Comando | O que faz |
|--------|-----------|
| `.\gradlew test` | Compila testes e executa a suíte. |
| `.\gradlew allureReport` | Roda os testes (por configuração) e gera o HTML do Allure. |
| `.\gradlew allureServe` | Sobe o relatório no navegador (útil no desenvolvimento). |

**Relatório Allure (HTML):** `build\reports\allure-report\allureReport\index.html`

O Allure lista cada caso (passou/falhou), tempo, falhas com stack trace e, via **AllureRestAssured**, anexos com request/response HTTP.

## URL base da API

Ordem de precedência em `ApiTestBase`:

1. Variável de ambiente `BASE_URL`
2. Propriedade JVM `baseUrl` (Gradle já repassa `-DbaseUrl=...` se definido)
3. Padrão `https://dog.ceo/api`

Exemplo:

```powershell
$env:BASE_URL = "https://dog.ceo/api"; .\gradlew test
```

## Gradle: “2 actionable tasks”

Isso são **tarefas do Gradle** (ex.: compilar testes + rodar `test`), **não** a quantidade de métodos `@Test`. A contagem real de testes aparece no relatório do Allure ou em `build\test-results\test\`.

## Estrutura útil

- `src/test/java/.../ApiTestBase.java` — `baseURI` + filtro Allure para RestAssured.
- `src/test/java/.../exemplo/DogApiGetTest.java` — exemplos de testes.
