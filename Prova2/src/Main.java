public class Main {
    public static void main(String[] args) {

        EsquemaSegurancaGenerico e1 = new EsquemaCritico("Pç", "Manhattan", "",
                150, "Militares");

        EsquemaSegurancaGenerico e2 = new EsquemaModerado("Aer", "Australia", "",
            50, "Policia Militar");

        EsquemaSegurancaGenerico e3 = new EsquemaModerado("Aer", "Fortaleza", "Amapa",
                50, "Policia Militar");

        EsquemaSegurancaGenerico e4 = new EsquemaModerado("Aer", "Bosnia", "Amapa",
                50, "Policia Militar");
//        System.out.println(e2.getTipoLocal());

        GerenciadorDeSeguranca ger = new GerenciadorDeSeguranca();

        ger.adicionarEsquema(e1);
        ger.adicionarEsquema(e2);
        ger.adicionarEsquema(e3);
        ger.adicionarEsquema(e4);

        ger.relatorioGeral();
        System.out.println("------------------");
        ger.relatorioPorBairro("Amapa");

        System.out.println("------------------");
        System.out.println(ger);//ficou muito feio perdao kkkkkkk




    }
}