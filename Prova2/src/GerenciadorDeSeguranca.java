import java.util.ArrayList;
import java.util.Collections;

public class GerenciadorDeSeguranca{

    protected ArrayList<EsquemaSegurancaGenerico> lista = new ArrayList<>();

    public boolean adicionarEsquema(EsquemaSegurancaGenerico esquema){

        for (EsquemaSegurancaGenerico esq : lista){

            if (esquema.equals(esq))
                return false;
        }

        lista.add(esquema);
        return true;
    }

    public void relatorioGeral(){
        Collections.sort(this.lista);

        System.out.println("Nomes dos locais: ");

        for (EsquemaSegurancaGenerico e:lista){
            System.out.println( e.getNomeLocal());
        }
    }

    public void relatorioPorBairro(String bairro){

        ArrayList<EsquemaSegurancaGenerico> listaBairro = new ArrayList<>();
        for (EsquemaSegurancaGenerico e: lista) {
            if (e.getBairro().equalsIgnoreCase(bairro))
                listaBairro.add(e);

        }
         Collections.sort(listaBairro);//ordem alfabetica

        for (EsquemaSegurancaGenerico e:listaBairro){
            System.out.println( e.getNomeLocal());
        }

    }

    @Override
    public String toString() {
        return "\nGerenciadorDeSeguranca \n{" +
                "\nLista: " + this.lista +
                "\n}";
    }
}

