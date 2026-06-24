package Banco_de_dados;

import java.io.*;
import java.util.*;
import java.text.DecimalFormat;

class Item{
    //soma acumulada dos pagamentos do estado
    public Double valor;
    //quantidade de benefícios do estado
    public Long total;

    public Item(Double valor, Long total){
        this.valor = valor;
        this.total = total;
    }
}

public class Bolsa {
    public void executar(){
        try{
            //sera usado para dividir cada linha CSV
            StringTokenizer tk;
            //buffer de memoria, le blocos cada vez meiores de uma vez, muito eficiente para ler arquivos grandes
            //fileReader -> abre o arquivo fisico e le caractere por caractere, simples mas lento
            BufferedReader br = new BufferedReader(
                    new FileReader("C:/Users/Home/Documents/java/Aula11/Bolsa-pagamentos.csv")
            );
            //armazena a linha atual sendo processada
            String linha = "";
            //sigla do estado
            String uf;
            //valor numerico do pagamento
            Double val;
            //valor como String antes de converter
            String valStr;

            Map<String, Item> mapUF = new HashMap<>();

            //despreza o cabeçalho
            br.readLine();
            //conta o total geral de beneficiados no Brasil
            long ct = 0;
            //referencia reutilizada para manipular itens do mapa
            Item it;
            //br.readLine() -> le uma linha completa do arquivo e retorna como String
            while((linha = br.readLine()) != null){
                //pega cada dado separado com ";"
                tk = new StringTokenizer(linha, ";");
                //ver na hora quais informacoes em quais possicoes vc quer
                //se nao as descarta
                tk.nextToken();        //descarta
                tk.nextToken();
                uf = tk.nextToken();    //UF
                tk.nextToken();
                tk.nextToken();
                tk.nextToken();
                tk.nextToken();
                tk.nextToken();
                valStr = tk.nextToken();//valor

                //extrai das posicoese 1 e 3 (remove as aspas )
                uf = uf.substring(1, 3);
                //remove o primeiro e o ultimo caractere(as aspas)
                valStr = valStr.substring(1, valStr.length()-1);
                //troca virgula por ponto (java usa . como separador decimal)
                //necessario antes de converter para Double
                valStr = valStr.replace(",", ".");
                //val = new Double(valStr);
                //val =new Double(valStr); -> removido no java17+
                val = Double.parseDouble(valStr);

                //busca o Item correspondente ao estado uf
                //se null -> estado ainda nao foi visto -> cria novo Item
                //se retornar um Item -> estado ja existe-> acumula
                if(mapUF.get(uf) != null){
                    it = mapUF.get(uf);     //recupera oItem atual
                    //doubleValue() -> extrai o valor primitivo double do objeto Double
                    it.valor = it.valor + val; //soma o novo valor
                    it.total++;     //incrementa o contador
                    mapUF.put(uf, it);      //atualiza o mapa
                } else{         //se o estado NAO existe ainda
                    //cria um novo Item com o primeiro valor e contador 1
                    mapUF.put(uf, new Item(val, 1L));
                }
                //incrementa o total geral de beneficiados no Brasil a cada linha processada
                ct += 1L;
            }
            System.out.println("Total de beneficios: " + ct);
            //separador de milhares ccom virgula, 2 casas decimais
            DecimalFormat formata = new DecimalFormat("R$ #,##0.00");
            Double media;
            //Map.Entry<String, Item> -> representa cada par individualmente
            //mapUF.entrySet() -> retorna o conjunto de pares chave-valor do mapa
            for(Map.Entry<String, Item> estado : mapUF.entrySet()){
                media = estado.getValue().valor / estado.getValue().total;
                System.out.println(estado.getKey() + " gastou "+
                        formata.format(estado.getValue().valor) +
                        " distribuido para " +
                        estado.getValue().total + " media: " +
                        formata.format(media)
                );
            }

            br.close();     //fecha o arquivo
            //imprime o mapa bruto para debug
            System.out.println(mapUF);
        }catch(IOException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void main(String[] args){
        new Bolsa().executar();
    }



}
