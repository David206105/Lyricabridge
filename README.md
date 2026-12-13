# Lyrica Bridge - projeto Android inicial

Este pacote é um projeto-fonte Android. Ele ainda NÃO é um APK pronto e ainda NÃO exibe letras.
A primeira compilação serve para validar a instalação, a autorização de notificações e a base Android.

## Compilar sem computador (pelo celular)
1. Extraia este ZIP.
2. No navegador, entre em https://github.com e crie um repositório novo chamado `LyricaBridge`.
3. Use a opção de enviar arquivos (Add file > Upload files) e envie o conteúdo desta pasta.
4. Inclua também a pasta `.github/workflows` (se o app/site do GitHub não permitir enviar pastas ocultas, crie o arquivo `android.yml` pelo editor web no caminho `.github/workflows/android.yml`).
5. Abra a aba Actions do repositório e execute o workflow `Build Android APK`.
6. Quando terminar, abra a execução concluída e baixe o artefato `lyrica-debug-apk`.
7. Instale o APK no Android e conceda as permissões solicitadas.

## O que esta versão faz
- Solicita acesso às notificações para detectar título/artista publicados pelo player de música.
- Solicita permissão de sobreposição para a futura janela flutuante.
- Registra os metadados detectados no Logcat.

## O que ainda não faz
- Não busca nem mostra letras.
- Não garante detecção em todos os players.
- Não controla o Spotify nem captura áudio.
- A janela flutuante será implementada numa próxima versão.

## Requisitos
GitHub para compilar na nuvem. Não é necessário Termux nem Android Studio no celular.
