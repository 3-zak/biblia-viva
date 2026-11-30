Bíblia Viva — projeto Android nativo

1. Extraia o ZIP e mescle o conteúdo de app/ com a pasta app/ já existente.
2. Coloque settings.gradle.kts, build.gradle.kts e gradle.properties na raiz do repositório.
3. Preserve textos/, tempos/, plano/ e imagem/. Os capítulos permanecem em textos/Antigo Testamento/Livro/1.json e textos/Novo Testamento/Livro/1.json.
4. Abra no Android Studio a pasta raiz onde está settings.gradle.kts e sincronize o Gradle. É necessário internet na primeira sincronização das dependências.
5. Importe os MP3 pelo aplicativo. Eles são copiados para o armazenamento interno privado do Bíblia Viva.
6. O ZIP já inclui tempos/indice-biblia.json, convertido do seu tempos.txt. Os horários de Salmos 96, 97 e 98 foram acrescentados; confira tempos/LEIA-ME.md. Para atualizar o índice depois, use Importar tempos no app.
7. O plano Crono-P original deve estar em plano/plano-cronologico-365.json. O ZIP inclui o formato de exemplo, não a tabela original.

O reprodutor usa Media3 em serviço de sessão para reprodução em segundo plano e controles de mídia do Android.
