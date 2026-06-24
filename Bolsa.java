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
            StringTokenizer tk;
            BufferedReader br = new BufferedReader(
                    new FileReader("C:/Users/Home/Documents/java/Aula11/Bolsa-pagamentos.csv")
            );
            String linha = "";
            //sigla do estado
            String uf;
            //valor numerico do pagamento
            Double val;
            //valor antes de converter
            String valStr;

            Map<String, Item> mapUF = new HashMap<>();

            br.readLine();
            //total de beneficiados no Brasil
            long ct = 0;
            //manipular itens do mapa
            Item it;

            while((linha = br.readLine()) != null){
                tk = new StringTokenizer(linha, ";");
                tk.nextToken();
                tk.nextToken();
                uf = tk.nextToken();
                tk.nextToken();
                tk.nextToken();
                tk.nextToken();
                tk.nextToken();
                tk.nextToken();
                valStr = tk.nextToken();

                uf = uf.substring(1, 3);
                valStr = valStr.substring(1, valStr.length()-1);
                valStr = valStr.replace(",", ".");
                val = Double.parseDouble(valStr);

                if(mapUF.get(uf) != null){
                    it = mapUF.get(uf);     //recupera o Item atual
                    it.valor = it.valor + val; //soma o novo valor
                    it.total++;
                    mapUF.put(uf, it);      //atualiza o mapa
                } else{
                    mapUF.put(uf, new Item(val, 1L));
                }
                ct += 1L;
            }
            System.out.println("Total de beneficios: " + ct);

            DecimalFormat formata = new DecimalFormat("R$ #,##0.00");
            Double media;
            for(Map.Entry<String, Item> estado : mapUF.entrySet()){
                media = estado.getValue().valor / estado.getValue().total;
                System.out.println(estado.getKey() + " gastou "+
                        formata.format(estado.getValue().valor) +
                        " distribuido para " +
                        estado.getValue().total + " media: " +
                        formata.format(media)
                );
            }

            br.close();
        }catch(IOException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void main(String[] args){
        new Bolsa().executar();
    }
}
