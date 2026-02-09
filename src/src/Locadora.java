import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Locadora {
    private Map<Integer,Cliente>clientes = new HashMap<>();
    private List<Filme> filmes = new ArrayList<>();
    private List<Locacao> locacoes = new ArrayList<>();


    public void adiconarCliente (Cliente c){
        clientes.put(c.getId(),c);
    }


    public void adicionarFilme (Filme f){
        filmes.add(f);
    }

    public void alugarFilme (int idCliente, Filme filme){
        Cliente cliente = clientes.get(idCliente);

        if (cliente == null){
            System.out.println("Ususario nao encontrado");
        }

        if (!filme.isDisponivel()){
            System.out.println("Nao esta disponivel");
        }
        if (!filme.emprestar()){
            System.out.println("Usuario ta chei de livro");
            return;
        }
        Locacao e = new Locacao(filme,cliente);

        filme.emprestar();
        cliente.podeAlugar();
        locacoes.add(e);

        System.out.println("EMprestimo realizado com sucesso");
    }

    public void devolverFilme (Locacao l){

        if (l ==null){
            System.out.println("Emprestimo invalido");
            return;
        }
        Filme filme =l.getFilme ();
        Cliente cliente = l.getCliente();

        filme.devolver();
        cliente.removerLocacao(l);
        locacoes.remove(l);
        System.out.println("Livro devolvido com sucesso!");
    }
}
