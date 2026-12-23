# IUDI SENSIX

Aplicativo de ajustes recomendados para Free Fire, empacotado para Android a partir do projeto HTML incluído em `IUDI_SENSIX_MASSINHA_FPS.zip`.

## Baixar o APK

No GitHub, abra **Actions → Construir APK Android → Run workflow**. Ao concluir, baixe o artefato `iudi-sensix-debug-apk`. O APK de depuração pode ser instalado diretamente em dispositivos Android; ele não é assinado para publicação na Play Store.

## Gerar localmente

Com Java 17, Android SDK (API 35) e Gradle 8.9 instalados:

```sh
cd android
gradle :app:assembleDebug
```

O arquivo gerado fica em `android/app/build/outputs/apk/debug/app-debug.apk`. O HTML do ZIP é incluído automaticamente durante a compilação.

O chat de IA continua dependendo do backend configurado separadamente; não coloque chaves de API no APK.
