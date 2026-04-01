import java.util.List;

public class Kit implements ItemLoja{
    private String nome;
    private final List<ItemLoja> itens;

    public Kit(List<ItemLoja> itens, String nome) {
        this.itens = itens;
        this.nome = nome;
    }

    public void adicionar (ItemLoja item) {
        itens.add(item);
    }
    public void remover (ItemLoja item) {
        itens.remove(item);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public double getPreco() {
        double precoTotal = 0;
        for (int i = 0 ; i < itens.toArray().length ; i++) {
            precoTotal += itens.get(i).getPreco();
        }
        return precoTotal;
    }

    @Override
    public void exibir(String prefixo) {
        System.out.println(prefixo + " + Kit: " + nome + " | Total: R$ " + this.getPreco());
        for (int i = 0 ; i < itens.toArray().length ; i++) {
            itens.get(i).exibir(prefixo);
        }
    }
}
