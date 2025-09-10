package frutasjava;
import java.util.ArrayList;
public class FrutasJava {

    public static void main(String[] args) {

        ArrayList<String> frutas = new ArrayList<>();


        frutas.add("Maçã");
        frutas.add("Banana");
        frutas.add("Laranja");
        frutas.add("Manga");
        frutas.add("Abacaxi");


        frutas.add("Uva");
        frutas.add("Pêssego");
        frutas.add("Melancia");


        frutas.remove(1);


        System.out.println("Lista de frutas atualizada:");
        for (String fruta : frutas) {
            System.out.println(fruta);
        }
    }
}

    
    

