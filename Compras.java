import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
public class Compras{
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        ArrayList<listadecompras> listas = new ArrayList<>();

        int opcao;
        do {

            System.out.println(".-------------------.");
            System.out.println("| Gestão de compras |");
            System.out.println("'-------------------'");
            System.out.println("1. Nova lista");
            System.out.println("2. Fazer compras");
            System.out.println("3. Relatório");
            System.out.println("0. Sair");
            System.out.print(">> Opção: ");

            opcao = Integer.parseInt(ler.nextLine());

            switch (opcao) {

                case 1:

                    listadecompras lista = new listadecompras();

                    String nome =
                            "lista_" +
                            LocalDate.now().getYear() +
                            LocalDate.now().getMonthValue() +
                            LocalDate.now().getDayOfMonth();

                    System.out.print(
                            ">> Nova lista, informe o nome [" +
                            nome + "]: ");

                    String nomePadrao = ler.nextLine();

                    if(nome.isEmpty()){
                        lista.nome = nomePadrao;
                    }else{
                        lista.nome = nome;
                    }

                    while(true){

                        System.out.println(">> ---Informe o item---------");
                        System.out.print("Descrição: ");
                        String descricao = ler.nextLine();
                        if(descricao.isEmpty()){
                            break;
                        }
                        item item = new item();
                        item.descricao = descricao;
                        System.out.print("Unidade (UN, KG, LT): ");
                        item.unidade = ler.nextLine();

                        System.out.print("Quantidade: ");
                        item.quantidade =
                                Double.parseDouble(ler.nextLine());
                        lista.itens.add(item);
                    }
                    listas.add(lista);
                    System.out.println(">> ---Lista salva!---------");
                    break;
                case 2:
                    if(listas.size() == 0){
                        System.out.println("Nenhuma lista cadastrada.");
                        break;
                    }
                    System.out.println("Listas:");
                    for(int i = 0; i < listas.size(); i++){
                        System.out.println(
                                (i + 1) + " - " +
                                listas.get(i).nome);
                    }
                    System.out.print("Escolha: ");
                    int escolha =
                            Integer.parseInt(ler.nextLine());
                    listadecompras compra =
                            listas.get(escolha - 1);
                    double totalCompra = 0;
                    System.out.println(
                            ">> ---Fazer compras [" +
                            compra.nome + "]---");
                    for(int i = 0;
                        i < compra.itens.size();
                        i++){
                        item item =
                                compra.itens.get(i);
                        System.out.println(
                                "(" + (i + 1) +
                                "/" +
                                compra.itens.size() +
                                ") Produto " +
                                item.descricao +
                                " " +
                                item.quantidade +
                                " " +
                                item.unidade);
                        System.out.print(
                                "Quantidade [" +
                                item.quantidade +
                                "]: ");
                        String qtd =
                                ler.nextLine();
                        if(qtd.isEmpty()){
                            item.Compras =
                                    item.quantidade;
                        }else{
                            item.Compras =
                                    Double.parseDouble(qtd);
                        }
                        System.out.print("Preço: ");
                        item.preco =
                                Double.parseDouble(
                                        ler.nextLine());
                        if(item.preco == 0){
                            continue;
                        }
                        double totalItem =
                                item.preco *
                                item.Compras;

                        totalCompra += totalItem;
                        System.out.println(
                                "Total Item: R$ " +
                                totalItem);
                    }
                    System.out.println(
                            ">> ---Total------------------");
                    System.out.println(
                            "R$: " + totalCompra);
                    break;
                case 3:
                    if(listas.size() == 0){
                        System.out.println(
                                "Nenhuma lista cadastrada.");
                        break;
                    }
                    System.out.println("Listas:");
                    for(int i = 0; i < listas.size(); i++){
                        System.out.println(
                                (i + 1) + " - " +
                                listas.get(i).nome);
                    }
                    System.out.print("Escolha: ");
                    int relatorio =
                            Integer.parseInt(
                                    ler.nextLine());
                    listadecompras rel =
                            listas.get(relatorio - 1);
                    double total = 0;
                    System.out.println(
                            ">> ---Relatório [" +
                            rel.nome + "]---");
                    System.out.println(
                            "Item, Descrição, Qtd, UN, Preço");
                    for(int i = 0;
                        i < rel.itens.size();
                        i++){
                        item item =
                                rel.itens.get(i);
                        double totalItem =
                                item.preco *
                                item.Compras;
                        total += totalItem;
                        System.out.println(
                                (i + 1) + ", " +
                                item.descricao + ", " +
                                item.Compras + ", " +
                                item.unidade + ", " +
                                item.preco);
                    }
                    System.out.println(
                            "0, TOTAL, -, -, " +
                            total);
                    break;
            }
        }while(opcao != 0);
    }
}