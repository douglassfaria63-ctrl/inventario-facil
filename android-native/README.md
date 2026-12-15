# Inventário Native — Scanner Engine
Android scaffold: WebView da aplicação atual integrado a scanner nativo CameraX + ML Kit.

## Abrir/compilar
1. Instale Android Studio atual e JDK 17.
2. Android Studio > Open > selecione esta pasta android-native.
3. Aguarde sincronização Gradle e SDK Android 35.
4. Execute em aparelho Android físico ou Build > Build APK(s).

## Integração
O botão do scanner detecta AndroidInventory.scanBarcode() no WebView. ScannerActivity retorna código/formato e chama window.onNativeBarcode(code,format), que preenche a modal de quantidade existente.

## Limitações
É uma base inicial, não APK compilado/testado em dispositivo. Não inclui Gradle Wrapper. O site remoto precisa estar online; os dados seguem no armazenamento local do WebView. Validar permissões, foco, performance e compatibilidade em aparelho real. Ainda não inclui GS1 parsing, sincronização multiusuário ou controles torch/zoom.


A versão 1.3 implementa o seletor de arquivos do WebView para importar CSV no Android. Para usar essa correção no APK, compile e instale a nova versão.

