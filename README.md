# Inventário Fácil — Controle de Estoque

Aplicação web instalável (PWA) para apoiar inventários físicos de supermercado e varejo.

## Recursos
- Leitura das barras por meio da biblioteca ZXing Browser, usando decodificação contínua de quadros da câmera
- Seleção manual entre as câmeras físicas que o navegador disponibiliza, com preferência inicial por câmera traseira principal
- Solicitação de resolução de até 3840 × 2160 (4K) quando suportada, foco contínuo, zoom e lanterna quando disponíveis
- Exige duas leituras válidas iguais antes de abrir a contagem
- Campo de quantidade começa vazio; o usuário precisa informar a contagem antes de salvar
- Ao reler um produto já contado, mostra a quantidade anterior como referência e permite somar ou substituir
- Validação do dígito verificador e exigência de três leituras idênticas antes de aceitar um código
- Conferência e correção manual do código lido antes de salvar a quantidade
- Aceita EAN-13, EAN-8 e UPC-A; valida o dígito verificador nos formatos GTIN correspondentes
- Solicitação preferencial de câmera traseira e resolução de até 1920 × 1080, quando o aparelho permite
- Uso de foco contínuo, zoom e lanterna quando disponíveis no navegador e na câmera
- Validação do dígito verificador do EAN-13 para rejeitar leituras incompletas
- Leitura alternativa por ZXing com tentativa reforçada, além de digitação manual
- Lançamento de quantidade, soma ou substituição em releituras
- Edição de quantidades já registradas
- Cadastro opcional de produtos por CSV (código;descrição)
- Exportação CSV compatível com Excel
- Backup e restauração em JSON
- Armazenamento local no navegador e funcionamento offline após o primeiro carregamento

## Publicação
O aplicativo é hospedado pelo GitHub Pages. Para publicar uma atualização, basta enviar os arquivos atualizados para a branch `main`.

## Dicas para leitura
Limpe a lente do celular, use boa iluminação, mantenha o código inteiro na faixa guia e aproxime ou afaste lentamente até a câmera focar. Evite reflexos e movimento durante a leitura. Os controles de zoom e lanterna só aparecem como disponíveis quando o aparelho/navegador oferece suporte.

## Atenção
Os recursos de foco, zoom e lanterna dependem do aparelho e do navegador; a aplicação solicita as melhores configurações possíveis, mas não consegue substituir o foco óptico de uma câmera. Os dados ficam no navegador/dispositivo em que foram lançados. Não existe sincronização automática entre celulares. Faça backups frequentes e valide o funcionamento com os códigos reais antes do inventário oficial. O leitor alternativo ZXing é carregado por CDN quando o navegador não oferece BarcodeDetector; nesse primeiro uso, é necessária conexão com a internet.
