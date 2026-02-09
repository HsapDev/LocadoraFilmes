public class ClientePremium extends Cliente{
    public ClientePremium (String nome,int id){
        super(nome, id);
    }
    @Override
    public int getLimiteLocacao(){
        return 5;
    }
}
