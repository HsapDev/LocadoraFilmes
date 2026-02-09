public class Filme {
    private String titulo;
    private String genero;
    private  boolean disponivel;

    public Filme (String titulo,String genero){
        this.genero = genero;
        this.titulo = titulo;
        this.disponivel = true;
    }

    public boolean isDisponivel(){
        return disponivel;
    }
    public boolean emprestar (){
        disponivel = false;
        return false;
    }
    public void devolver (){
        disponivel = true;
    }
}
