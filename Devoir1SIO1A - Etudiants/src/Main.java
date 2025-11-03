import java.text.DecimalFormat;
import java.util.Scanner;
import java.util.Random;

public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.###");
        int choix = 0;

        do
        {
            do
            {
                System.out.println("1 : Exercice 1");
                System.out.println("2 : Exercice 2");
                System.out.println("3 : Exercice 3");
                System.out.println("4 : Exercice 4");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();
            }while(choix < 0 || choix > 4);

            switch(choix)
            {
                case 1 :
                    System.out.println("\n=== EXERCICE 1 : Calcul des frais de port ===");
                    double frais = 50;

                    System.out.print("Donner le poids du colis (Kg) : ");
                    double poids = input.nextDouble();

                    System.out.print("Donner le volume du colis (m3) : ");
                    double volume = input.nextDouble();

                    System.out.print("Donner la distance (Km) : ");
                    double distance = input.nextDouble();

                    if (poids > 60)
                    {
                        frais = frais + (poids - 60);
                    }
                    if (volume >= 1)
                    {
                        frais = frais + 20;
                    }
                    if (distance > 100)
                    {
                        frais = frais + (distance - 100) * 0.5;
                    }

                    System.out.println("Les frais sont de " + frais + "euros");

                    break;


                case 2 :
                    System.out.println("\n=== EXERCICE 2 : Stade bénéficiaire ===");

                    double cout = 150;
                    double recette = 31;
                    double totalRecette = 0;
                    int annee = 0;


                    while (totalRecette < cout)
                    {
                        totalRecette = totalRecette + recette;
                        recette = recette * 0.8;
                        annee = annee + 1;
                    }

                    System.out.println("Le stade est bénéficiaire au bout de " + annee + " ans");
                    break;



                case 3 :
                    System.out.println("\n=== EXERCICE 3 : Machine a sous ===");
                    Random hasard = new Random();
                    double gain = 50;

                    while (gain > 0)
                    {
                        System.out.println("Vous avez " + df.format(gain) + " euros");
                        System.out.print("Votre mise : ");
                        double mise = input.nextDouble();

                        if (mise > gain)
                        {
                            System.out.println("Vous misez trop !");
                            continue;
                        }

                        int a = hasard.nextInt(5) + 1;
                        int b = hasard.nextInt(5) + 1;
                        int c = hasard.nextInt(5) + 1;

                        System.out.println("Resultat : " + a + " " + b + " " + c);

                        if (a == b && b == c)
                        {
                            gain = gain + mise * 3;
                        }
                        else if (a == b || b == c || a == c)
                        {
                            gain = gain + mise * 2;
                        }
                        else
                        {
                            gain = gain - mise;
                        }
                    }

                    System.out.println("Perdu, vous avez tout misé !");
                    break;



                case 4 :
                    System.out.println("\n=== Exercice 4 : Triangle etoiles ===");
                    System.out.print("Combien de lignes ? ");
                    int lignes = input.nextInt();

                    for (int i = 1; i <= lignes; i++)
                    {
                        for (int j = 1; j <= i; j++)
                        {
                            System.out.print("*");
                        }
                        System.out.println();
                    }

                    break;


                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix != 0);

        input.close();
    }
}

