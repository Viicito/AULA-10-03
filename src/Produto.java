public class Produto {
    public String Nome;
    public double Preço;
    public int QuantidadeEstoque;


    public void vender(int quantidade){
        QuantidadeEstoque -= quantidade;
        if(QuantidadeEstoque < quantidade){
            System.out.println("Estoque insuficiente");
            return;
        }
        if (quantidade <= 0) {
            System.out.println("A quantidade para venda tem que ser maior que zero");
            return;
        }
    }

    public void repor(int quantidade){
        QuantidadeEstoque += quantidade;
    }

    public double calcularValorTotal(double preço, int QuantidadeEstoque){
        return Preço * QuantidadeEstoque;
    }

    public String exibirInformaçoes(){
        return "Produto: "  + Nome + "| Preço: R$ " + Preço + "| Estoque: " + QuantidadeEstoque + "\n Valor total em estoque: R$ " + calcularValorTotal(Preço, QuantidadeEstoque);
    }
}