import java.util.HashMap;
import java.util.Locale;

public abstract class EsquemaSegurancaGenerico implements Comparable<EsquemaSegurancaGenerico>{

    protected String tipoLocal;
    protected String nomeLocal;
    protected String bairro;
    protected int qtdEfetivo;
    protected String tipoEfetivo;

    public EsquemaSegurancaGenerico(){

    }

    public EsquemaSegurancaGenerico(String tipoLocal, String nomeLocal,
    String bairro, int qtdEfetivo, String tipoEfetivo){

        setTipoLocal(tipoLocal);
        setNomeLocal(nomeLocal);
        setBairro(bairro);
        setQtdEfetivo(qtdEfetivo);
        setTipoEfetivo(tipoEfetivo);

    }

    public boolean setTipoLocal(String tipoLocal) {

        HashMap<String, String> traduzLocal = new HashMap<>();
        traduzLocal.put("R", "Rua");
        traduzLocal.put("AV", "Avenida");
        traduzLocal.put("PÇ", "Praça");
        traduzLocal.put("VD", "Viaduto");
        traduzLocal.put("AER", "Aeroporto");


        if (!(tipoLocal.trim().toUpperCase(Locale.ROOT).equals("R") || tipoLocal.trim().toUpperCase(Locale.ROOT).equals("AV")
        || tipoLocal.trim().toUpperCase(Locale.ROOT).equals("PÇ") || tipoLocal.trim().toUpperCase(Locale.ROOT).equals("VD") ||
        tipoLocal.trim().toUpperCase(Locale.ROOT).equals("AER"))){

            System.out.println("Local invalido.");
            return false;
        }
        else {
            this.tipoLocal = traduzLocal.get(tipoLocal.toUpperCase(Locale.ROOT));
            return true;
        }
    }

    public boolean setTipoEfetivo(String tipoEfetivo) {

        if (!(tipoEfetivo.toUpperCase(Locale.ROOT).equals("POLICIA MILITAR")
        || tipoEfetivo.toUpperCase(Locale.ROOT).equals("POLICIA FEDERAL")
        || tipoEfetivo.toUpperCase(Locale.ROOT).equals("MILITARES"))) {
            System.out.println("Tipo de efetivo invalido");
            return false;
        }
        else {
            this.tipoEfetivo = tipoEfetivo;
            return true;
        }
    }

    public abstract void setQtdEfetivo(int qtdEfetivo);

    public void setNomeLocal(String nomeLocal) {
        this.nomeLocal = nomeLocal;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }
    @Override
    public boolean equals(Object obj) {
        //SE TIVEREM O MESMO NOME DE LOCAL OS OBJETOS SERÃO CONSIDERADOS IGUAIS
        return this.getNomeLocal().equalsIgnoreCase(((EsquemaSegurancaGenerico) obj).getNomeLocal());

    }
    @Override
    public String toString() {
        return "\nEsquemaSeguranca \n{" +
                "\ntipoLocal='" + tipoLocal + '\'' +
                "\nnomeLocal='" + nomeLocal + '\'' +
                "\nbairro='" + bairro + '\'' +
                "\nqtdEfetivo=" + qtdEfetivo +
                "\ntipoEfetivo='" + tipoEfetivo + '\'' +
                "\n}" +
                "\n---------------------------";
    }

    public int getQtdEfetivo() {
        return qtdEfetivo;
    }

    public String getBairro() {
        return bairro;
    }

    public String getNomeLocal() {
        return nomeLocal;
    }

    public String getTipoEfetivo() {
        return tipoEfetivo;
    }

    public String getTipoLocal() {
        return tipoLocal;
    }
    @Override
    public int compareTo(EsquemaSegurancaGenerico o) {
        return (this.getNomeLocal().compareTo(o.getNomeLocal()));
    }

}
