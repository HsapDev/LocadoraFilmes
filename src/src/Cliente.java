import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {

    private String nome;
    private int id;
    List <Locacao> locacoes = new ArrayList<>();

    public Cliente(String nome, int id) {
        this.id = id;
        this.nome = nome;
        this.locacoes = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public abstract int getLimiteLocacao();

    public boolean podeAlugar(){
        return locacoes.size()<getLimiteLocacao();
    }
    public void adicionarLocacao (Locacao e){
        locacoes.add(e);
    }

    public void removerLocacao (Locacao e){
        locacoes.remove(e);
    }
}
