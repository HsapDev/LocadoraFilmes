public class ClienteComum extends Cliente{
    public ClienteComum (String nome,int id){
        super(nome,id);
    }
    @Override
    public int getLimiteLocacao(){
        return 2;
    }
}
