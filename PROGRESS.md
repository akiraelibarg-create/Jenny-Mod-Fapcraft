# Estado da sessão — reskin Fapcraft 1.12.2 (branch dev-reskin)

## Ambiente
- Repo: `C:\WINDOWS\system32\dev\Jenny-Mod-Fapcraft\dev\Jenny-Mod-Fapcraft`
- Build: `mvn clean package 2>&1 | Tee-Object build.log`
- Instância de teste: PrismLauncher `1.12.2 Forge` → `C:\Users\calag\AppData\Roaming\PrismLauncher\instances\1.12.2 Forge\minecraft\mods`
- Só um `sexmod*.jar` (na prática `fapcraft-1.12.2-1.1.3.jar`) pode ficar em `mods`; `original-*.jar` deve ser removido
- Usuário fala pt-BR e cola saída bruta do PowerShell

## Decisões de design já fechadas
- Acessórios: **flor em 3D**, caveira e laço em 2D (decidido pelo usuário)
- Caveira: **voltar à arte da grade de caracteres** (a que o usuário chamou de "caveira da Ellie" e quer como padrão). O caminho Chroma foi abandonado por ficar borrado na redução
- Fundo dos acessórios sempre transparente, nunca placa preta
- Jenny tem franja 3D, então a caveira precisa assentar na massa de cabelo, não na franja

## O que já está implementado e funcionando
- `GirlRenderer.getEntityTexture` monta o sufixo (`_bare`/`_ribbon`/`_flower`/`_skull`) a partir de `super.getEntityTexture(entity)`, sem hardcode de NpcType
- Cache `ACCESSORY_TEXTURE_EXISTS` por `ResourceLocation`: arquivo ausente cai na textura base em vez do padrão rosa/preto
- `HairAccessory` reescrito: guarda por item equipado (não por `HAS_FLOWER`) e `createAccessoryDrop()` antes de sobrescrever, sem vazar item
- `RibbonItem` devolve o acessório ao remover o laço
- Receitas `ribbon.json`, `hair_flower.json`, `skull.json` escritas
- `GirlRibbonLayer` removida (desenhava quad em espaço de entidade e duplicava o laço)
- Caveira redesenhada como grade 41x41, com contorno, sombra de aro, órbitas, cavidade nasal e 5 dentes; aceita pelo usuário
- `jenny_bare.png` tem a janela da flor limpa por completo (design: bare = janela transparente)
- Cat e Bia: janela da flor limpa nas bases (`cat.png`, `cat_base.png`, `bia.png`, `bia_base.png`), flores e laços desenhados com margem transparente

## Estado atual dos acessórios da Luna e da Bia
- Bone `flower` (cat e bia): **2 cubos** — chapa 1.8x1.8x0.05 mapeada na janela inteira + bloco de osso 0.9x1.0x0.2 atrás, para dar volume à caveira
- Bones `leaf`/`leaf2..6`: **1 cubo de pétala cada**, 0.5x0.28x0.03, nascendo a 0.32 do centro, faixa própria de textura em uv `[2,0]` (cat) e `[1,0]` (bia)
- `flower2` da cat e `leaf7..12` dela: **vazios** (pivô idêntico ao `flower`, brigavam por profundidade)
- `cat_flower.png` / `bia_flower.png`: miolo de 20 px na janela + pétala em folha na faixa; `_ribbon` com laço rosa; `_skull` com a caveira estampada
- `jenny_skull.png`: hoje contém a caveira do Chroma (143x200), a ser substituída pela da grade

## Dados novos trazidos pelos geos originais
Os arquivos originais mostram que a arte de acessório original **não fica onde estamos desenhando**:
- `flower` (bia): cubo único 0.3x0.3x0.2 com uv `[61,0]` (norte/leste/oeste) e `[62,1]` (cima/baixo) → px **3904,0**
- Pétalas (todos os 6 `leaf`): dois cubos, ambos com uv `[59, 50.25]` → px **3776, 3216**
- Ou seja: a janela real do miolo é `3904,0` e a das pétalas é `3776,3216`, e não `0,0`/`64,0`/`128,0` como assumimos
- O miolo original tem só 0.3 unidade, e as 6 pétalas compartilham o mesmo uv (viram 6 cópias do mesmo desenho)
- `texture_width`/`texture_height` do geo é 64, com PNG de 4096 — 1 unidade de uv = 64 px

## Pendências, em ordem
1. Decidir se a arte vai para as janelas originais (`3904,0` e `3776,3216`) ou se o geo passa a apontar para as janelas atuais — hoje cat e bia desenham em `64,0` e `0,0`
2. Restaurar a caveira da grade em `jenny_skull.png` (script da grade 41x41) e reestampá-la em `cat_skull`/`bia_skull`
3. Estampar a caveira em `ellie_skull.png` (hoje hash igual a `ellie.png`, então a Ellie mostra a flor com a caveira na mão)
4. Redesenhar laço e flor da Ellie, que continuam quadrado rosa chapado e florzinha com bolinha
5. Corrigir o bug da Jenny em rosa/preto com flor e caveira (hash de `jenny_flower` = `jenny.png`; falta print do estado base)
6. Laço em 3D só se o usuário pedir; hoje a chapa compartilha a janela da flor, então o laço aparece dobrado
7. Luna e Bia droparem a própria flor (`hair_flower_luna`, `hair_flower_bia`) + 15 arquivos de lang
8. Roteiro de teste em jogo na Ellie e na Bia: laço, tirar laço, caveira, flor, caveira de novo, caveira sobre caveira, laço na Allie

## Armadilhas já pagas (não repetir)
- `Set-Content -Encoding UTF8` grava BOM e o Gson do GeckoLib não lê: usar `[System.IO.File]::WriteAllText` com `UTF8Encoding($false)`
- `ConvertTo-Json` reformata o arquivo inteiro; `$b.cubes[0]` estoura `NullArray` se o bone não tem `cubes` — criar o cubo e usar `Add-Member -Force` quando a propriedade não existe
- Dentro de colchete, `$m[$x - 1, $y]` é lido como `$x - (1, $y)`: sempre `$m[($x - 1), ($y)]`
- `New-Object System.Drawing.Color (...)` não acha construtor: usar `[System.Drawing.Color]::FromArgb(...)`
- `New-Object System.Drawing.Bitmap -ArgumentList W, H` funciona, mas `[System.Drawing.Bitmap]::new(W, H)` é mais seguro
- `Resolve-Path` falha para destino inexistente: `Copy-Item` com caminho relativo
- Chave de cor global come sombreado interno; fundo de IA se remove por inundação a partir dos cantos, nunca por cor
- Fotos de teste têm que ser de terceira pessoa a 3-4 blocos; closes de meio palmo não permitem julgar forma
