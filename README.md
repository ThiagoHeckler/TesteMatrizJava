# TesteMatrizJava

Benchmark em Java que soma os 100 milhões de elementos de uma matriz `int[10000][10000]` de duas formas: percorrendo por linha e percorrendo por coluna. As duas fazem a mesma quantidade de somas e chegam ao mesmo total; só muda a ordem de acesso à memória.

**Resultado:** com a configuração padrão da JVM, percorrer por coluna foi cerca de **54 vezes mais lento** (2836,9 ms contra 52,6 ms).

## Como o teste funciona

O código está em [`LabMatriz.java`](LabMatriz.java).

| Método | Laço externo | Laço interno | Acesso à memória |
|---|---|---|---|
| `porLinha` | linha | coluna | sequencial dentro de cada linha |
| `porColuna` | coluna | linha | troca de linha a cada elemento |

1. A matriz é preenchida com `(l + c) % 10` e ocupa cerca de 400 MB.
2. As 15 primeiras rodadas são descartadas, para dar tempo de o JIT compilar os métodos.
3. As 15 rodadas seguintes são medidas com `System.nanoTime()`.
4. Em toda rodada os dois totais são comparados, e o programa falha se forem diferentes.
5. O resultado final é a mediana, menos sensível a rodadas atípicas que a média.

## Como executar

```bash
javac LabMatriz.java

# Configuração padrão
taskset -c 0,1 java -Xms1g -Xmx1g LabMatriz

# Sem vetorização automática
taskset -c 0,1 java -XX:-UseSuperWord -Xms1g -Xmx1g LabMatriz
```

| Opção | Motivo |
|---|---|
| `taskset -c 0,1` | Prende o processo às CPUs lógicas 0 e 1, que são o mesmo núcleo físico (até 4,4 GHz). Evita a migração para os núcleos de 3,3 GHz. |
| `-Xms1g -Xmx1g` | Fixa o heap em 1 GB, sem redimensionamento durante o teste. |
| `-XX:-UseSuperWord` | Desliga a vetorização automática de laços (SIMD) do compilador C2. |

## Ambiente

| Item | Valor |
|---|---|
| CPU | 12th Gen Intel Core i5-1235U |
| Memória | 11,38 GiB (8,32 GiB em uso no momento do registro) |
| Kernel | Linux 7.3.7-arch1-1 |
| Java | OpenJDK 25.0.5.1 (64-Bit Server VM) |

## Resultados

Foram quatro execuções, alternando as duas configurações. A saída completa está em [`txt.md`](txt.md). Os tempos de cada rodada também estão em [`resultados.csv`](resultados.csv).

| Execução | SuperWord | Mediana linha | Mediana coluna | Coluna / linha |
|---|---|---:|---:|---:|
| 1 | ligado | 52,6 ms | 2836,9 ms | 54,0x |
| 2 | desligado | 78,5 ms | 2845,2 ms | 36,2x |
| 3 | ligado | 52,7 ms | 2836,5 ms | 53,8x |
| 4 | desligado | 61,6 ms | 1759,0 ms | 28,5x |

Menor e maior tempo entre as 15 rodadas medidas:

| Execução | Linha | Coluna |
|---|---:|---:|
| 1 | 43,7 a 55,4 ms | 2797,6 a 2862,0 ms |
| 2 | 67,8 a 91,6 ms | 2792,8 a 2874,1 ms |
| 3 | 41,7 a 58,3 ms | 2797,5 a 2854,2 ms |
| 4 | 58,8 a 71,6 ms | 1742,9 a 1773,7 ms |

## Análise

### Por que a coluna é mais lenta

Na execução 1, cada elemento custou em média 0,53 ns por linha e 28,4 ns por coluna.

Em Java, `int[][]` é um array de referências para outros arrays, e cada linha é um bloco contíguo. A CPU lê a memória em linhas de cache de 64 bytes, o que equivale a 16 valores `int`:

- **Por linha:** uma linha de cache atende 16 elementos seguidos, e o padrão sequencial permite que o hardware busque os próximos dados com antecedência.
- **Por coluna:** cada acesso cai em outro array, a cerca de 40 KB do anterior se as linhas estiverem lado a lado no heap. São 10.000 linhas de cache diferentes antes de reaproveitar a primeira, mais do que cabe no cache L1. O salto também troca de página de memória, o que pressiona o TLB.

Essa explicação vem de como a memória funciona. O teste mede só o tempo, não as falhas de cache ou de TLB.

### Efeito da vetorização

Sem SuperWord, a soma por linha ficou mais lenta nas duas execuções: 78,5 ms e 61,6 ms, contra cerca de 52,6 ms. Mesmo assim, a coluna continuou pelo menos 28 vezes mais lenta, então a vetorização explica só uma pequena parte da diferença. A ordem de acesso pesa muito mais.

### A execução 4 destoou

As execuções 2 e 4 usaram o mesmo comando, mas na 4 a coluna caiu de 2845,2 ms para 1759,0 ms (38% menos) e a linha, de 78,5 ms para 61,6 ms (22% menos). A opção da JVM não explica a mudança, e a causa não foi investigada. Como as 15 rodadas da execução 4 são estáveis entre si, algo parece ter mudado entre um processo e outro, como a disposição da matriz na memória ou o estado da máquina.

Por isso, o ganho exato da vetorização não pode ser tirado destes dados.

## Limitações

- São só duas execuções por configuração, em uma única máquina.
- A medição é manual, sem [JMH](https://github.com/openjdk/jmh).
- `porLinha` sempre roda antes de `porColuna` em cada rodada.
- Frequência da CPU, temperatura e outros processos não foram controlados.

## Conclusão

Ao percorrer uma matriz `int[][]` grande em Java, deixe a linha no laço externo e a coluna no interno. Neste teste, inverter os laços custou de 28 a 54 vezes mais tempo, sem mudar o resultado da soma.
