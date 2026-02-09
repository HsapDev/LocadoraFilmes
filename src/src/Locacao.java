public class Locacao {
    private Filme filme;
    private Cliente cliente;

    public Locacao (Filme filme, Cliente cliente){
        this.cliente = cliente;
        this.filme = filme;
    }

    public Filme getFilme(){
        return filme;
    }

    public Cliente getCliente(){
        return cliente;
    }
}
