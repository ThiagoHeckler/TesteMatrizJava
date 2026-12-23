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
❯ ls
LabMatriz.class  LabMatriz.java  txt.md

WsDev/laboratorio/Registrador via  v25.0.5.1 
❯ nano txt.md 

WsDev/laboratorio/Registrador via  v25.0.5.1 took 12s 
❯ taskset -c 0,1 java -XX:-UseSuperWord -Xms1g -Xmx1g LabMatriz
rodada  1 | linha     69,4 ms | coluna   2838,5 ms
rodada  2 | linha     67,8 ms | coluna   2816,9 ms
rodada  3 | linha     76,2 ms | coluna   2851,2 ms
rodada  4 | linha     91,3 ms | coluna   2874,1 ms
rodada  5 | linha     78,0 ms | coluna   2798,9 ms
rodada  6 | linha     78,0 ms | coluna   2854,5 ms
rodada  7 | linha     80,9 ms | coluna   2841,2 ms
rodada  8 | linha     79,9 ms | coluna   2856,3 ms
rodada  9 | linha     91,6 ms | coluna   2845,2 ms
rodada 10 | linha     77,9 ms | coluna   2842,5 ms
rodada 11 | linha     79,0 ms | coluna   2855,0 ms
rodada 12 | linha     78,7 ms | coluna   2792,8 ms
rodada 13 | linha     78,2 ms | coluna   2862,8 ms
rodada 14 | linha     78,5 ms | coluna   2857,5 ms
rodada 15 | linha     78,6 ms | coluna   2835,0 ms

mediana linha:  78,5 ms
mediana coluna: 2845,2 ms
coluna / linha: 36,2x

WsDev/laboratorio/Registrador via  v25.0.5.1 took 1m28s 
❯ taskset -c 0,1 java -Xms1g -Xmx1g LabMatriz                  
rodada  1 | linha     41,7 ms | coluna   2837,2 ms
rodada  2 | linha     49,6 ms | coluna   2842,6 ms
rodada  3 | linha     55,9 ms | coluna   2846,4 ms
rodada  4 | linha     51,9 ms | coluna   2841,2 ms
rodada  5 | linha     53,2 ms | coluna   2822,6 ms
rodada  6 | linha     54,0 ms | coluna   2833,2 ms
rodada  7 | linha     58,3 ms | coluna   2797,5 ms
rodada  8 | linha     51,5 ms | coluna   2833,4 ms
rodada  9 | linha     53,7 ms | coluna   2837,2 ms
rodada 10 | linha     51,7 ms | coluna   2836,5 ms
rodada 11 | linha     49,0 ms | coluna   2814,4 ms
rodada 12 | linha     52,9 ms | coluna   2818,1 ms
rodada 13 | linha     52,7 ms | coluna   2854,2 ms
rodada 14 | linha     54,6 ms | coluna   2838,2 ms
rodada 15 | linha     51,1 ms | coluna   2830,4 ms

mediana linha:  52,7 ms
mediana coluna: 2836,5 ms
coluna / linha: 53,8x

WsDev/laboratorio/Registrador via  v25.0.5.1 took 1m27s 
❯ taskset -c 0,1 java -XX:-UseSuperWord -Xms1g -Xmx1g LabMatriz
rodada  1 | linha     65,0 ms | coluna   1760,8 ms
rodada  2 | linha     62,5 ms | coluna   1749,2 ms
rodada  3 | linha     61,6 ms | coluna   1749,2 ms
rodada  4 | linha     61,7 ms | coluna   1746,4 ms
rodada  5 | linha     60,1 ms | coluna   1761,4 ms
rodada  6 | linha     59,1 ms | coluna   1773,7 ms
rodada  7 | linha     71,6 ms | coluna   1742,9 ms
rodada  8 | linha     60,8 ms | coluna   1760,1 ms
rodada  9 | linha     61,7 ms | coluna   1747,0 ms
rodada 10 | linha     62,3 ms | coluna   1745,1 ms
rodada 11 | linha     59,0 ms | coluna   1762,3 ms
rodada 12 | linha     62,8 ms | coluna   1760,9 ms
rodada 13 | linha     59,9 ms | coluna   1759,6 ms
rodada 14 | linha     58,8 ms | coluna   1746,2 ms
rodada 15 | linha     61,5 ms | coluna   1759,0 ms

mediana linha:  61,6 ms
mediana coluna: 1759,0 ms
coluna / linha: 28,5x

WsDev/laboratorio/Registrador via  v25.0.5.1 took 54s 
❯ 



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




Kernel: Linux 7.3.7-arch1-1
CPU: 12th Gen Intel(R) Core(TM) i5-1235U
Memória: 8.32 GiB / 11.38 GiB (73%%)
