package tallerEvaluativo;

import java.util.Scanner;

public class tallerEvaluativo {
    Scanner scanner = new Scanner(System.in);

    public static void main(String[] args)

    {
        Salarios();
    }

    public static void Salarios() {
        Scanner leer = new Scanner(System.in);
        int n = 0;
        do {
            System.out.println("De cuantos trabajadores va a hacer el ingreso: ");
            n = Integer.parseInt(leer.nextLine());

        } while (n <= 1 || n >= 300);

        String[] nombres = new String[n];
        int[] codigos = new int[n];
        String[] estadosCiviles = new String[n];
        String[] sexos = new String[n];
        double[] horasTrabajadas = new double[n];
        int[] horasMeses = new int[n];
        double[] salariosBasicos = new double[n];
        double[] impuestos = new double[n];
        double[] seguridadesSociales = new double[n];
        double[] retencionesSS = new double[n];
        double[] retencionesIMP = new double[n];
        double[] salariosNetos = new double[n];
        int mujeres = 0;

        int i;
        int posMayor = 0, posMenor = 0;

        for (i = 0; i < n; i++) {
            System.out.print("Cual es su nombre : ");
            nombres[i] = leer.nextLine();

            System.out.print("digite su codigo de trabajador : ");
            codigos[i] = Integer.parseInt(leer.nextLine());

            System.out.println("cual es su estado civil ( S / C / U / D / V ): ");
            estadosCiviles[i] = leer.nextLine().toUpperCase();

            System.out.println("digite su sexo (F / M) : ");
            sexos[i] = leer.nextLine().toUpperCase();
            if ("F".equals(sexos[i])) {
                mujeres++;
            }

            System.out.println("Cuanto vale su hora de trabajo: ");
            horasTrabajadas[i] = Integer.parseInt(leer.nextLine());

            System.out.println("Cuantas horas trabajo en el mes: ");
            horasMeses[i] = Integer.parseInt(leer.nextLine());

            salariosBasicos[i] = horasTrabajadas[i] * horasMeses[i];

            if (salariosBasicos[i] >= 750000) {

                impuestos[i] = salariosBasicos[i] * 0.5;

                seguridadesSociales[i] = salariosBasicos[i] * 0.3;

            } else {
                impuestos[i] = 0;

                seguridadesSociales[i] = salariosBasicos[i] * 0.2;
            }

            retencionesSS[i] = seguridadesSociales[i];
            retencionesIMP[i] = impuestos[i];
            salariosNetos[i] = salariosBasicos[i] - (retencionesSS[i] + retencionesIMP[i]);

            if (i == 0 || salariosNetos[i] > salariosNetos[posMayor])
                posMayor = i;
            if (i == 0 || salariosNetos[i] < salariosNetos[posMayor])
                posMenor = i;
        }
        System.out.println("************************************************************************************");
        System.out.println("mayor neto " + codigos[posMayor] + " - " + nombres[posMayor] + " - " + salariosNetos[posMayor]);
        System.out.println("menor neto " + codigos[posMenor] + " - " + nombres[posMenor] + " - " + salariosNetos[posMenor]);

        double porcentajeMujeres = (mujeres * 100.0) / n;

        double promedio = 0;
        double suma = 0;
        for (i = 0; i < salariosBasicos.length; i++) {
            suma += salariosBasicos[i];
        }
        promedio = suma / salariosBasicos.length;
        String mensajeP = ("el promedio de salarios basicos es de " + promedio);

        double totalSeguridadSocial = 0;
        for (i = 0; i < seguridadesSociales.length; i++) {
            totalSeguridadSocial += seguridadesSociales[i];
        }
        String mensajeTotalSS = ("el total recaudado de la seguridad social es de " + totalSeguridadSocial);

        int salariosMenores = 0;
        for (i = 0; i < salariosNetos.length; i++) {
            if (salariosNetos[i] < 2000000) {
                salariosMenores++;
            }
        }
        String mensajeSueldominimo = ("los trabajadores con salarios menores al minimo son " + salariosMenores);

        System.out.println(mensajeP);
        System.out.println(mensajeTotalSS);
        System.out.println(mensajeSueldominimo);

    }
}