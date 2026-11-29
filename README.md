# Tarefas da Diária

Aplicativo acadêmico Android para organizar tarefas do dia a dia, desenvolvido em Kotlin e Jetpack Compose, com Material 3, Navigation Compose e persistência local usando Room/SQLite.

## Funcionalidades

- Cadastrar tarefas com título obrigatório e descrição opcional.
- Exibir tarefas pendentes, concluir e reabrir pelo identificador.
- Mostrar a quantidade de tarefas concluídas.
- Conservar as tarefas no banco local do dispositivo.
- Listas com rolagem e temas claro e escuro.
- Confirmar o descarte de um formulário preenchido ao voltar.

## Instalação no celular

Na área Releases do repositório, baixe o arquivo **TarefasdaDiaria-1.0-debug.apk** e abra-o em um celular Android. O requisito mínimo é Android 7.0 (API 24).

O APK é uma versão de demonstração, assinada com chave de depuração, e inclui as arquiteturas arm64-v8a, armeabi-v7a, x86 e x86\_64. As tarefas ficam salvas no próprio dispositivo, em um banco Room/SQLite chamado `tarefas.db`.

## Como abrir o projeto

1. Clone ou baixe o código do repositório.
2. No Android Studio, abra a pasta que contém `settings.gradle.kts`.
3. Instale o Android SDK 37, se solicitado, e aguarde a sincronização do Gradle.
4. Selecione a configuração **app** e um celular ou emulador, e clique em Run.

**Ambiente de desenvolvimento:** Android Studio 2026.2.1, JDK 25 para o Gradle, Gradle Wrapper 9.6.0 e Android Gradle Plugin 9.4.1. Compatibilidade Java 11, minSdk 24 e targetSdk 37. As dependências estão em `gradle/libs.versions.toml`.

Para gerar um APK no PowerShell, na raiz do projeto:

`.\gradlew.bat :app:assembleDebug`

O APK fica em `app/build/outputs/apk/debug/app-debug.apk`.

## Testes

Para executar os testes no PowerShell:

- `.\gradlew.bat :app:testDebugUnitTest` (testes unitários)
- `.\gradlew.bat :app:connectedDebugAndroidTest` (testes de interface; precisa de emulador ou aparelho com depuração USB autorizada)

### Verificações registradas

- **29/10/2026:** persistência dos dados após encerrar o processo do app, verificada manualmente no emulador.
- **02/11/2026:** três testes unitários de validação do título e um teste do banco (gravação, conclusão, reabertura e conservação dos dados) aprovados.
- **09/11/2026:** conferência visual dos temas claro e escuro nas três telas.
- **11/11/2026:** quatro testes de interface aprovados no Medium Phone API 37.0 (cadastro e limpeza dos campos, conclusão e reabertura, rolagem de listas longas e proteção do rascunho ao voltar).
- **11/11/2026:** verificação manual do formulário com teclado na horizontal e confirmação de descarte pelos botões do app e do Android.
- **11/11/2026:** instalação do APK em um celular real, com cadastro de tarefa com título e descrição confirmado.

Os testes de interface usam um banco isolado em memória. As evidências acima correspondem a cenários e datas diferentes.

## Organização do código

- `MainActivity.kt`: telas, navegação, formulário, itens e validação do título.
- `Tarefa.kt`: entidade com identificador, título, descrição e estado.
- `TarefaDao.kt`: consultas, inserção e atualização de conclusão por ID.
- `BancoTarefas.kt`: configuração e instância do banco Room.
- `TarefasViewModel.kt`: estado observado pelas telas e operações no banco.
- `ui/theme/`: cores, tema e tipografia.

## Fluxo de dados

Ao salvar, o formulário chama o ViewModel, que insere a tarefa pelo DAO. O Room emite a lista atualizada, e a interface deriva dela os grupos e o contador. A mudança de conclusão também passa pelo DAO e identifica a tarefa pelo ID.
