public class RaicesEcuacionCuadratica {
    //agregando variables
    private static double a = 5.0;
    private static double b = 8.0;
    private static double c = -5.0;

    public static void main(String[] args){
        resolverEcuacion(a, b, c);
        //Se separado las responsabilidade en métodos separados
    }
    public static double calcularDiscriminante(double a, double b, double c){
        return Math.pow(b,2) - (4*a*c);
    }

    public static void resolverEcuacion(double a, double b, double c){
        System.out.printf("Ecuación: %.1fx² + %.1fx + %.1f = 0%n", a, b, c);

        if (a == 0) {
            System.out.println("No es una ecuación cuadrática (a no puede ser 0).");
            return;
        }
        double discriminante = calcularDiscriminante(a, b, c);
        System.out.printf("Discriminante: %.2f%n", discriminante);
        if (discriminante > 0) {
            double x1 = (-b + Math.sqrt(discriminante)) / (2 * a);
            double x2 = (-b - Math.sqrt(discriminante)) / (2 * a);
            System.out.printf("Dos raíces reales:%n  x1 = %.4f%n  x2 = %.4f%n", x1, x2);

        } else if (discriminante == 0) {
            double x = -b / (2 * a);
            System.out.printf("Una raíz real doble:%n  x = %.4f%n", x);

        }else {
            double parteReal      =  -b / (2 * a);
            double parteImaginaria = Math.sqrt(-discriminante) / (2 * a);
            System.out.printf("Raíces complejas:%n  x1 = %.4f + %.4fi%n  x2 = %.4f - %.4fi%n",
                    parteReal, parteImaginaria, parteReal, parteImaginaria);
        }
    }
}
