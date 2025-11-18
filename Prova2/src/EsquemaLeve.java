public class EsquemaLeve extends EsquemaSegurancaGenerico{

    public EsquemaLeve(String tipoLocal, String nomeLocal, String bairro, int qtdEfetivo, String tipoEfetivo) {
        super(tipoLocal, nomeLocal, bairro, qtdEfetivo, tipoEfetivo);
    }

    @Override
    public void setQtdEfetivo(int qtdEfetivo) {
        if (qtdEfetivo >= 10 && qtdEfetivo <= 150)
            this.qtdEfetivo = qtdEfetivo;
        else
            System.out.println("Qtd invalida para esse tipo de efetivo");
    }
}
