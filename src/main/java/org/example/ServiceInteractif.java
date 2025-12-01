package org.example;

import java.util.Scanner;

public class ServiceInteractif {
    public void menu() {
        Scanner sc = new Scanner(System.in);
        Service service = new Service();
        int choix;
        do {
            System.out.println("1 - Addition");
            System.out.println("2 - Soustraction");
            System.out.println("3 - Division");
            System.out.println("4 - Multiplication");
            System.out.println("5 - Module");
            System.out.println("6 - Inverse");
            System.out.println("7 - Conjugue");
            System.out.println("0 - Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            switch (choix) {
                case 1:
                    System.out.println("=== Addition ===");
                    Nombre a1 = lireNombre(sc);
                    Nombre b1 = lireNombre(sc);
                    System.out.println("Résultat : " + service.Addition(a1, b1));
                    break;
                case 2:
                    System.out.println("=== Soustraction ===");
                    Nombre a2 = lireNombre(sc);
                    Nombre b2 = lireNombre(sc);
                    System.out.println("Résultat : " + service.Subtraction(a2, b2));
                    break;
                case 3:
                    System.out.println("=== Division ===");
                    Nombre a3 = lireNombre(sc);
                    Nombre b3 = lireNombre(sc);
                    System.out.println("Résultat : " + service.Division(a3, b3));
                    break;

                case 4:
                    System.out.println("=== Multiplication ===");
                    Nombre a4 = lireNombre(sc);
                    Nombre b4 = lireNombre(sc);
                    System.out.println("Résultat : " + service.Multiplication(a4, b4));
                    break;

                case 5:
                    System.out.println("=== Module ===");
                    Nombre a5 = lireNombre(sc);
                    System.out.println("Module = " + service.Modulo(a5));
                    break;

                case 6:
                    System.out.println("=== Inverse ===");
                    Nombre a6 = lireNombre(sc);
                    System.out.println("Inverse = " + service.Inverse(a6));
                    break;

                case 7:
                    System.out.println("=== Conjugue ===");
                    Nombre a7 = lireNombre(sc);
                    System.out.println("Conjugue = " + service.Conjugate(a7));
                    break;

                case 0:
                    System.out.println("Fin.");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }

    private Nombre lireNombre(Scanner sc) {

        System.out.println("\nType du nombre : ");
        System.out.println("1 - Entier");
        System.out.println("2 - Réel");
        System.out.println("3 - Complexe");
        System.out.print("Choix : ");

        int type = sc.nextInt();

        switch (type) {

            case 1:
                System.out.print("Entier : ");
                return new Entier(sc.nextInt(), "Entier");

            case 2:
                System.out.print("Réel : ");
                return new Reel(sc.nextDouble(), "Reel");

            case 3:
                System.out.print("Partie réelle : ");
                double re = sc.nextDouble();
                System.out.print("Partie imaginaire : ");
                double im = sc.nextDouble();
                return new Complexe(re, im, "Complexe");

            default:
                System.out.println("Type inconnu ! On crée un Entier = 0");
                return new Entier(0, "Entier");
        }
    }
}
