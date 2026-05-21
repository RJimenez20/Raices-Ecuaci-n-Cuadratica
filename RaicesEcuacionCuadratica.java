public class RaicesEcuacionCuadratica {
    private static double aCoeficienteX2 = 2.0;
    private static double bCoeficienteX = 3.0;
    private static double cTerminoIndependiente = -2.0;

    public static void main(String[] args){
        double raizX1 = calcularRaizX1(aCoeficienteX2, bCoeficienteX, cTerminoIndependiente);
        System.out.println(raizX1);
        double raizX2 = calcularRaizX2(aCoeficienteX2, bCoeficienteX, cTerminoIndependiente);
        System.out.println(raizX2);

    }

    public static double calcularRaizX1(double aCoeficienteX2, double bCoeficienteX, double cTerminoIndependiente){
        return (-(bCoeficienteX)+Math.sqrt((Math.pow(bCoeficienteX,2))-(4*aCoeficienteX2*cTerminoIndependiente)))/(2*aCoeficienteX2);

    }

    public static double calcularRaizX2(double aCoeficienteX2, double bCoeficienteX, double cTerminoIndependiente){
        return (-(bCoeficienteX)-Math.sqrt((Math.pow(bCoeficienteX,2))-(4*aCoeficienteX2*cTerminoIndependiente)))/(2*aCoeficienteX2);
    }
}
