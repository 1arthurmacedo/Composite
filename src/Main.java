import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ItemLoja mouse = new Produto("Mouse", 80);
        ItemLoja teclado = new Produto("Teclado", 150);
        ItemLoja monitor = new Produto("Monitor", 900);
        ItemLoja mousepad = new Produto("Mousepad", 40);

        List<ItemLoja> lista1 = new ArrayList<>();
        lista1.add(mouse);
        lista1.add(teclado);
        lista1.add(mousepad);

        ItemLoja kit1 = new Kit(lista1, "Kit Periféricos");

        List<ItemLoja> lista2 = new ArrayList<>();
        lista2.add(monitor);
        lista2.add(kit1);

        ItemLoja kit2 = new Kit(lista2, "Kit Setup");

        kit1.exibir("KIT 1");
        System.out.println();
        kit2.exibir("KIT 2");
    }
}