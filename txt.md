Como rodar

O i5-1235U tem 2 núcleos de desempenho e 8 de eficiência, com velocidades e caches diferentes. Se o Linux trocar o programa de núcleo no meio, o resultado varia, então vamos fixar:

java -version          # anote para a documentação
lscpu --extended       # as CPUs com MAXMHZ maior são os núcleos de desempenho
javac LabMatriz.java
taskset -c 0,1 java -Xms1g -Xmx1g LabMatriz

Se as CPUs 0 e 1 não forem as de MAXMHZ maior, troque os números. Deixe o notebook na tomada, feche navegador e IDE, e rode 3 vezes.

Um segundo teste, para a conclusão ser honesta

taskset -c 0,1 java -XX:-UseSuperWord -Xms1g -Xmx1g LabMatriz

Isso desliga a vetorização, em que a JVM soma vários int de uma vez. No servidor em que testei, ela deixou a versão por linha cerca de 2 vezes mais rápida e quase não mudou a por coluna. Ou seja, nem toda a diferença vem do cache. Documente os dois resultados.

Antes de rodar, anote seu palpite: quantas vezes mais lento será por coluna, e por quê? Ele entra bem no DevDiary. Depois me mande a saída dos dois testes, que a gente interpreta junto.


-------------------------------------------------
WsDev/laboratorio/Registrador via  v25.0.5.1 
❯ java -version
openjdk version "25.0.5.1" 2026-11-17
OpenJDK Runtime Environment (build 25.0.5.1)
OpenJDK 64-Bit Server VM (build 25.0.5.1, mixed mode, sharing)

WsDev/laboratorio/Registrador via  v25.0.5.1 
❯ lscpu --extended
CPU NODE SOCKET CORE L1d:L1i:L2:L3 ONLINE    MAXMHZ   MINMHZ       MHZ
  0    0      0    0 0:0:0:0          sim 4400,0000 400,0000  900,0000
  1    0      0    0 0:0:0:0          sim 4400,0000 400,0000  900,0180
  2    0      0    1 4:4:1:0          sim 4400,0000 400,0000  899,3160
  3    0      0    1 4:4:1:0          sim 4400,0000 400,0000  999,9790
  4    0      0    2 8:8:2:0          sim 3300,0000 400,0000 1000,0000
  5    0      0    3 9:9:2:0          sim 3300,0000 400,0000  948,7860
  6    0      0    4 10:10:2:0        sim 3300,0000 400,0000 1000,0180
  7    0      0    5 11:11:2:0        sim 3300,0000 400,0000  999,9940
  8    0      0    6 12:12:3:0        sim 3300,0000 400,0000 1000,0070
  9    0      0    7 13:13:3:0        sim 3300,0000 400,0000  998,5880
 10    0      0    8 14:14:3:0        sim 3300,0000 400,0000 1088,7290
 11    0      0    9 15:15:3:0        sim 3300,0000 400,0000 1049,0400


WsDev/laboratorio/Registrador via  v25.0.5.1 
❯ taskset -c 0,1 java -Xms1g -Xmx1g LabMatriz
rodada  1 | linha     44,6 ms | coluna   2802,5 ms
rodada  2 | linha     43,7 ms | coluna   2836,8 ms
rodada  3 | linha     53,1 ms | coluna   2836,9 ms
rodada  4 | linha     52,8 ms | coluna   2851,4 ms
rodada  5 | linha     52,6 ms | coluna   2844,9 ms
rodada  6 | linha     52,2 ms | coluna   2825,0 ms
rodada  7 | linha     54,2 ms | coluna   2828,0 ms
rodada  8 | linha     53,4 ms | coluna   2829,6 ms
rodada  9 | linha     55,4 ms | coluna   2849,5 ms
rodada 10 | linha     53,2 ms | coluna   2825,3 ms
rodada 11 | linha     52,9 ms | coluna   2837,8 ms
rodada 12 | linha     51,2 ms | coluna   2839,0 ms
rodada 13 | linha     50,6 ms | coluna   2862,0 ms
rodada 14 | linha     52,6 ms | coluna   2797,6 ms
rodada 15 | linha     51,7 ms | coluna   2843,8 ms

mediana linha:  52,6 ms
mediana coluna: 2836,9 ms
coluna / linha: 54,0x

WsDev/laboratorio/Registrador via  v25.0.5.1 took 1m27s 
❯ 