# Inventário — Controle de Estoque

Aplicação web instalável (PWA) para apoiar inventários físicos de supermercado e varejo.

## Leitura de códigos de barras
- Usa a biblioteca ZXing JS 0.21.3, decodificando continuamente quadros da câmera.
- Analisa barras e espaços dos códigos; não utiliza OCR dos números impressos.
- Prioriza a câmera traseira principal por meio de `facingMode: environment` e permite selecionar outras câmeras que o navegador disponibilizar.
- Solicita 1920 × 1080 e 30 FPS quando disponíveis, com retorno automático às configurações nativas se o aparelho não aceitar a resolução.
- Solicita foco contínuo e oferece zoom e lanterna quando suportados.
- Aceita EAN-13, EAN-8, UPC-A e UPC-E, validando o dígito verificador.
- Usa a opção TRY_HARDER e exige duas leituras válidas iguais antes de abrir o formulário.

## Inventário
- Campo de quantidade começa vazio; é obrigatório informar a quantidade antes de salvar.
- O cadastro de produtos aceita CSV (`codigo;descricao;unidade`) e TXT do sistema (`codigo|descricao|preco|`); no TXT, o preço é ignorado e a codificação Windows-1252 é detectada. Tocar em Importar produtos abre o seletor de arquivos, e a importação começa após escolher o arquivo. A consulta vale para código digitado e leitura pela câmera.
- Quantidades são armazenadas em un (unidade) ou kg. Ao alterar a unidade de um produto existente, o app exige salvar um novo total em vez de somar medidas diferentes.
- Para unir celulares sem sincronização online, salve o mesmo nome de inventário em todos e defina uma área por celular. Em cada um, use **Pacote para consolidar (JSON)**; no computador, importe os arquivos em [Consolidar inventários](https://douglassfaria63-ctrl.github.io/inventario-facil/consolidar.html) e baixe um único Excel. A consolidação acontece no navegador do computador; os arquivos não são enviados ao servidor.
- Ao reler um produto já contado, identifica a duplicidade e prioriza somar a nova quantidade ao total anterior. A substituição fica disponível ao editar o registro.
- Permite editar registros, apagar um item individual sem limpar os demais e informar códigos manualmente.
- Cadastro opcional de produtos por CSV (código;descrição).
- Exportação Excel (.xls compatível) com setor, código de barras preservado como texto e quantidade inventariada em coluna numérica. No APK Android, o sistema pergunta onde salvar; no navegador, o download segue o comportamento da plataforma.
- Backup e restauração em JSON. O backup restaura os dados em um aparelho; pacotes de consolidação são arquivos separados que o utilitário do computador combina.

## Publicação
O aplicativo é hospedado pelo GitHub Pages. Para publicar uma atualização, envie os arquivos atualizados para a branch `main`.

## Dicas de leitura
Limpe a lente, mantenha o código inteiro dentro da faixa, aproxime lentamente até as barras ficarem nítidas e evite reflexos. Se a leitura não começar, experimente a opção “Câmera traseira principal (recomendada)” e depois teste as outras câmeras listadas.

## Atenção
O navegador pode expor uma única câmera lógica mesmo quando o celular tem várias lentes físicas. A resolução real depende do aparelho e é exibida na tela. Foco contínuo, zoom e lanterna também dependem do suporte do navegador e do hardware.

A biblioteca ZXing é carregada por CDN; é necessária conexão com a internet na primeira carga do leitor. Os dados do inventário ficam no navegador/dispositivo em que foram lançados; não há sincronização automática entre celulares. Faça backups frequentes e valide a leitura com produtos reais antes do inventário oficial.

