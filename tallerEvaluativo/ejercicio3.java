package tallerEvaluativo;
import java.util.Scanner;

public class ejercicio3 {

    // ================= BUSQUEDA SECUENCIAL =================
    // Busca un código recorriendo todo el vector
    public static int busquedaSecuencial(int[] codigo, int N, int buscado) {

        for (int i = 0; i < N; i++) {
            if (codigo[i] == buscado) {
                return i; // devuelve la posición si lo encuentra
            }
        }

        return -1; // no encontrado
    }

    // ================= ORDENAMIENTO POR CODIGO =================
    // Ordeno todos los vectores según el código usando burbuja
    public static void ordenarPorCodigo(int[] codigo, String[] nombre,
            int[] lun, int[] mar, int[] mie, int[] jue, int[] vie,
            int[] sab, int[] dom,
            int N) {

        for (int i = 0; i < N - 1; i++) {

            for (int j = 0; j < N - 1 - i; j++) {

                if (codigo[j] > codigo[j + 1]) {

                    // Intercambio código
                    int aux = codigo[j];
                    codigo[j] = codigo[j + 1];
                    codigo[j + 1] = aux;

                    // Intercambio nombre
                    String auxNom = nombre[j];
                    nombre[j] = nombre[j + 1];
                    nombre[j + 1] = auxNom;

                    // Intercambio horas del lunes
                    aux = lun[j];
                    lun[j] = lun[j + 1];
                    lun[j + 1] = aux;

                    // martes
                    aux = mar[j];
                    mar[j] = mar[j + 1];
                    mar[j + 1] = aux;

                    // miércoles
                    aux = mie[j];
                    mie[j] = mie[j + 1];
                    mie[j + 1] = aux;

                    // jueves
                    aux = jue[j];
                    jue[j] = jue[j + 1];
                    jue[j + 1] = aux;

                    // viernes
                    aux = vie[j];
                    vie[j] = vie[j + 1];
                    vie[j + 1] = aux;

                    // sábado
                    aux = sab[j];
                    sab[j] = sab[j + 1];
                    sab[j + 1] = aux;

                    // domingo
                    aux = dom[j];
                    dom[j] = dom[j + 1];
                    dom[j + 1] = aux;
                }
            }
        }
    }

    // ================= BUSQUEDA BINARIA =================
    public static int busquedaBinaria(int[] codigo, int N, int buscado) {

        int inicio = 0;
        int fin = N - 1;

        while (inicio <= fin) {

            int medio = (inicio + fin) / 2;

            if (codigo[medio] == buscado) {
                return medio;
            }

            if (buscado < codigo[medio]) {
                fin = medio - 1;
            } else {
                inicio = medio + 1;
            }
        }

        return -1;
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de obreros (50-200): ");
        int N = sc.nextInt();

        // vectores principales
        String[] nombre = new String[N];
        int[] codigo = new int[N];

        // horas por día
        int[] lun = new int[N];
        int[] mar = new int[N];
        int[] mie = new int[N];
        int[] jue = new int[N];
        int[] vie = new int[N];
        int[] sab = new int[N];
        int[] dom = new int[N];

        // totales
        int[] totalHoras = new int[N];
        int[] horasExtra = new int[N];
        double[] pago = new double[N];

        // ================= CARGA DE DATOS =================
        for (int i = 0; i < N; i++) {

            System.out.println("\nObrero " + (i + 1));

            System.out.print("Codigo: ");
            codigo[i] = sc.nextInt();

            // validar código único
            for (int j = 0; j < i; j++) {
                if (codigo[i] == codigo[j]) {
                    System.out.println("Codigo repetido, ingrese otro:");
                    codigo[i] = sc.nextInt();
                    j = -1; // vuelve a validar desde el inicio
                }
            }

            System.out.print("Nombre: ");
            nombre[i] = sc.next();

            System.out.println("Horas trabajadas Lunes:");
            lun[i] = sc.nextInt();
            System.out.println("Horas trabajadas Martes:");
            mar[i] = sc.nextInt();
            System.out.println("Horas trabajadas Miercoles:");
            mie[i] = sc.nextInt();
            System.out.println("Horas trabajadas Jueves:");
            jue[i] = sc.nextInt();
            System.out.println("Horas trabajadas Viernes:");
            vie[i] = sc.nextInt();
            System.out.println("Horas trabajadas Sabado:");
            sab[i] = sc.nextInt();
            System.out.println("Horas trabajadas Domingo:");
            dom[i] = sc.nextInt();

            // total horas de la semana
            totalHoras[i] = lun[i] + mar[i] + mie[i] + jue[i] +
                            vie[i] + sab[i] + dom[i];

            // cálculo del pago
            if (totalHoras[i] <= 40) {
                pago[i] = totalHoras[i] * 500;
                horasExtra[i] = 0;
            } else {
                horasExtra[i] = totalHoras[i] - 40;
                pago[i] = (40 * 500) + (horasExtra[i] * 700);
            }
        }

        // ================= REPORTES =================

        double totalEmpresa = 0;
        int sumaExtras = 0;

        int maxExtras = horasExtra[0];
        int posMax = 0;

        // vector para acumular horas por cada día
        int[] totalDia = new int[7];

        for (int i = 0; i < N; i++) {

            totalEmpresa += pago[i];
            sumaExtras += horasExtra[i];

            if (horasExtra[i] > maxExtras) {
                maxExtras = horasExtra[i];
                posMax = i;
            }

            // acumular horas por día
            totalDia[0] += lun[i];
            totalDia[1] += mar[i];
            totalDia[2] += mie[i];
            totalDia[3] += jue[i];
            totalDia[4] += vie[i];
            totalDia[5] += sab[i];
            totalDia[6] += dom[i];
        }

        System.out.println("\n====== REPORTES ======");
        System.out.println("Total pagado por la empresa: " + totalEmpresa);
        System.out.println("Promedio horas extra: " + (double) sumaExtras / N);
        System.out.println("Obrero con mas horas extra: " + nombre[posMax]);

        // día con más horas acumuladas
        int maxDia = totalDia[0];
        int posDia = 0;

        for (int i = 1; i < 7; i++) {
            if (totalDia[i] > maxDia) {
                maxDia = totalDia[i];
                posDia = i;
            }
        }

        String[] dias = {
            "Lunes", "Martes", "Miercoles", "Jueves",
            "Viernes", "Sabado", "Domingo"
        };

        System.out.println("Dia con mas horas acumuladas: " + dias[posDia]);

        // ================= BUSQUEDAS =================
        System.out.print("\nBuscar obrero por codigo (secuencial): ");
        int buscar = sc.nextInt();

        int pos = busquedaSecuencial(codigo, N, buscar);

        if (pos != -1)
            System.out.println("Encontrado: " + nombre[pos]);
        else
            System.out.println("No encontrado.");

        // ordenar antes de búsqueda binaria
        ordenarPorCodigo(codigo, nombre, lun, mar, mie, jue, vie, sab, dom, N);

        System.out.print("Buscar obrero por codigo (binaria): ");
        buscar = sc.nextInt();

        pos = busquedaBinaria(codigo, N, buscar);

        if (pos != -1)
            System.out.println("Encontrado: " + nombre[pos]);
        else
            System.out.println("No encontrado.");

        sc.close();
    }
}