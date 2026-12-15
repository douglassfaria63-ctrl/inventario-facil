# Inventário Fácil — Controle de Estoque

Aplicação web instalável (PWA) para apoiar inventários físicos de supermercado e varejo.

## Leitura de códigos de barras
- Decodifica as barras e os espaços da imagem da câmera usando ZXing Browser; não utiliza OCR dos números impressos.
- Permite selecionar entre as câmeras que o navegador disponibiliza, priorizando inicialmente uma câmera identificada como traseira/principal.
- Solicita resolução de até 3840 × 2160 (4K), quando suportada. A resolução real usada é exibida na tela.
- Solicita foco contínuo e oferece zoom e lanterna quando disponíveis no dispositivo.
- Aceita EAN-13, EAN-8 e UPC-A, com validação do dígito verificador.
- Exige duas leituras válidas iguais antes de abrir o formulário; os números impressos servem para conferência visual.

## Inventário
- Campo de quantidade começa vazio; é obrigatório informar a quantidade antes de salvar.
- Ao reler um produto já contado, mostra a quantidade anterior como referência e permite somar ou substituir.
- Permite editar registros e informar códigos manualmente.
- Cadastro opcional de produtos por CSV (código;descrição).
- Exportação CSV compatível com Excel.
- Backup e restauração em JSON.

## Publicação
O aplicativo é hospedado pelo GitHub Pages. Para publicar uma atualização, envie os arquivos atualizados para a branch `main`.

## Dicas de leitura
Limpe a lente, escolha a câmera traseira principal na lista, use boa iluminação e mantenha o código inteiro visível dentro da faixa. Aproxime lentamente até as barras ficarem nítidas; evite reflexos, sombras fortes e movimento. Teste as opções de câmera quando o celular disponibilizar mais de uma.

## Atenção
A lista mostra apenas as câmeras expostas pelo navegador. Alguns celulares não permitem que sites escolham entre todas as lentes físicas, mesmo quando o aparelho tem várias; nesse caso, o navegador pode expor apenas uma câmera lógica. A resolução solicitada também depende do que o navegador e a câmera aceitam.

Os controles de foco, zoom e lanterna dependem do aparelho e do navegador. A leitura ZXing é carregada por CDN e pode exigir internet ao abrir o scanner. Os dados do inventário ficam no navegador/dispositivo em que foram lançados; não há sincronização automática entre celulares. Faça backups frequentes e valide a leitura com produtos reais antes do inventário oficial.
