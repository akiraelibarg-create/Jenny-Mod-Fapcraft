# PROGRESSO

Fork GPLv3 do Fapcraft 1.12.2. Build: `mvn clean package` (nao use build.bat, tem bug de parenteses).
Saida util: `target\fapcraft-1.12.2-1.1.3.jar` -> `dist\`. Testar sempre em instancia 1.12.2 / Forge 14.23.5.2860 / Java 8.

## Feito
- Removida animacao orfa `animation.ellie.new` (JSON reformatado)
- Adicionado keyframe faltante `summonMSG7` (o case ja existia)
- Corrigido bounds de array de som: Ellie heavybreathing 8->9 (arquivo e chave ja existiam), Jenny hmph 5->4 (arquivo e chave nao existiam)
- Lipsound do carry da Ellie passou a usar o array dela (era o da Allie)
- Alias `luna` canonicalizado para `cat` no plano de reskin (pasta e nome de arquivo)
- Falas de followme/stopfollowme/gohome da kobold ligadas em `doAction` (`sendChatMessage`)
- Kobold: `go home` no menu teleporta para a cama marcada mais proxima (cama atribuida -> cama da tribo -> casa), zera a acao e libera o latch de interacao; seguir/parar ficam so no cajado
- Kobold: `handleMasterPresence` voltou a exigir o flag da tribo, tira a kobold da cama ao seguir e respeita ancoragem
- Ellie: falas de busy/followme/stopfollowme/gohome ligadas; `goHome` deixou de ter o texto fixo e usa a chave
- Luna: `busy` passou a usar `luna.dialogue.busy` (apontava para a chave da Bia)
- Chaves novas replicadas nas 13 linguas (texto em ingles por enquanto)
- Corrigido o latch de interacao da kobold: `releaseInteraction` (parceiro nulo + desancorar) em vez de deixar a IA pulada pelo `interactionPlayerUUID`

## Escopo (ordem: facil -> dificil)
A. CONCLUIDO: heavybreathing8, hmph da Jenny, lipsound da Ellie, alias luna
B. CONCLUIDO: falas orfas (Jenny busy; Ellie busy/followme/stopfollowme/gohome; Bia letsgo/stopfollowme/gohome; Luna e kobold followme/stopfollowme/gohome)
C. Itens simples (Fita de laco, Toalha, Peninha, Coleira com sino, Catnip, Mel, Botao, Remendos, Avental, Lanterna, Leite morno, Camisinha)
D. Codigo isolado (mood felino, panico de trovao, colo, imprint, spawn natural da Luna, goblin scan, kobold camas)
E. Codigo multi-arquivo (costura, ciume, contratos da Allie, sono da Manglelie)
F. Estruturas (colmeia, poco, caverna goblin, lair)
G. Sistemas (enum de relacao, grafo de parentesco, outfit em camadas, teto de entidades, drogas, roupas, slave, casamento, rape, gravidez)
H. Incesto, personagens novos

## Decisoes
- Bestiality removida do escopo
- Jenny = economia; Allie = desejo; Bia = conforto
- Sono da Manglelie por fadiga, nao relogio (Nether nao tem dia/noite)
- Rainha Bee/Slime/Goblin: matar deixa acefala, jogador assume

## Proximo
Item A: `heavybreathing8` orfao da Ellie
