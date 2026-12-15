# Inventário Fácil — Controle de Estoque

Aplicação web instalável (PWA) para apoiar inventários físicos de loja.

## Recursos
- Leitura de códigos de barras pela câmera (HTTPS necessário) e digitação manual
- Lançamento de quantidade, soma ou substituição em releituras
- Edição de quantidades já registradas
- Cadastro opcional de produtos por CSV (código;descrição)
- Exportação CSV compatível com Excel
- Backup e restauração em JSON
- Armazenamento local no navegador e funcionamento offline após o primeiro carregamento

## Publicação
O aplicativo pode ser hospedado gratuitamente pelo GitHub Pages. No repositório, acesse **Settings → Pages**, selecione **Deploy from a branch**, escolha **main** e a pasta **/(root)** e salve.

## Atenção
Os dados ficam no navegador/dispositivo em que foram lançados. Não existe sincronização automática entre celulares. Faça backups frequentes e valide o funcionamento com os códigos reais antes do inventário oficial. O leitor alternativo ZXing é carregado por CDN quando o navegador não oferece BarcodeDetector; nesse primeiro uso, é necessária conexão com a internet.
