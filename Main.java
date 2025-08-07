/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main {
    static class Computador {
        String modelo;
        int ram;

        Computador(String modelo, int ram) {
            this.modelo = modelo;
            this.ram = ram;
        }
    }

    public static void main(String[] args) {
        Computador[] pcs = {
            new Computador("Dell", 16),
            new Computador("HP", 8),
            new Computador("Lenovo", 32),
            new Computador("Asus", 4),
            new Computador("Acer", 12)
        };

        int somaRam = 0;
        System.out.println("PCs com mais de 8GB RAM:");
        for (Computador pc : pcs) {
            if (pc.ram > 8) {
                System.out.println(pc.modelo + ": " + pc.ram + "GB");
            }
            somaRam += pc.ram;
        }
        System.out.printf("Média RAM: %.2fGB%n", (double) somaRam / pcs.length);
    }
}