public class SistemaEscolar {
    public static void main(String[] args) {

        // Notas dos bimestres
        int nota1 = 6;
        int nota2 = 7;
        int nota3 = 8;
        int nota4 = 9;
        int nota5 = 5;
        int nota6 = 6;
        int nota7 = 7;
        int nota8 = 8;

        // Cálculo das médias bimestrais (média inteira)
        int media1Bimestre = (nota1 + nota2) / 2;
        int media2Bimestre = (nota3 + nota4) / 2;
        int media3Bimestre = (nota5 + nota6) / 2;
        int media4Bimestre = (nota7 + nota8) / 2;

        // Cálculo das médias semestrais (média inteira)
        int media1Semestre = (media1Bimestre + media2Bimestre) / 2;
        int media2Semestre = (media3Bimestre + media4Bimestre) / 2;

        // Cálculo da média final (média inteira)
        int mediaFinal = (media1Semestre + media2Semestre) / 2;

        // Exibição dos resultados
        System.out.println("1º Bimestre: " + media1Bimestre);
        System.out.println("2º Bimestre: " + media2Bimestre);
        System.out.println("1º Semestre: " + media1Semestre);
        System.out.println("----------------------");
        System.out.println("3º Bimestre: " + media3Bimestre);
        System.out.println("4º Bimestre: " + media4Bimestre);
        System.out.println("2º Semestre: " + media2Semestre);
        System.out.println("----------------------");
        System.out.println("Média Final: " + mediaFinal);
    }
}