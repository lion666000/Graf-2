import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Graf g = new Graf();

        List<String> vrcholy = new ArrayList<>(Arrays.asList("Podmokly", "Plzeň", "Hrádek", "Břasy", "Rokycany", "Mýto"));
        List<String> hrany = new ArrayList<>(Arrays.asList(
                "Podmokly-Plzeň",
                "Plzeň-Hrádek",
                "Hrádek-Břasy",
                "Podmokly-Břasy",
                "Rokycany-Mýto"
        ));

        for (String v : vrcholy) {
            g.pridejVrchol(v);
        }

        for (String e : hrany) {
            String[] parts = e.split("-");
            if (parts.length == 2) {
                g.pridejHranuPodleNazvu(parts[0].trim(), parts[1].trim());
            }
        }

        while (true) {
            System.out.println("\n1 - Přidat vrchol");
            System.out.println("2 - Přidat hranu");
            System.out.println("3 - Souvislost grafu");
            System.out.println("4 - Vypsat vrcholy a hrany");
            System.out.println("0 - Konec");

            if (!sc.hasNextInt()) {
                System.out.println("Zadejte prosím číslo volby.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Název vrcholu:");
                    String newV = sc.nextLine().trim();
                    if (!newV.isEmpty()) {
                        g.pridejVrchol(newV);
                        System.out.println("Vrchol přidán.");
                    } else {
                        System.out.println("Název vrcholu nesmí být prázdný.");
                    }
                    break;
                case 2:
                    System.out.println("Vazba hrany (např. Plzeň-Rokycany):");
                    String newE = sc.nextLine().trim();
                    String[] parts = newE.split("-");
                    if (parts.length == 2 && !parts[0].trim().isEmpty() && !parts[1].trim().isEmpty()) {
                        g.pridejHranuPodleNazvu(parts[0].trim(), parts[1].trim());
                        System.out.println("Hrana přidána.");
                    } else {
                        System.out.println("Neplatný formát. Použijte formát Vrchol1-Vrchol2.");
                    }
                    break;
                case 3:
                    if (g.jeSouvisly()) {
                        System.out.println("Graf je souvislý.");
                    } else {
                        System.out.println("Graf není souvislý.");
                    }
                    break;
                case 4:
                    System.out.print("Vrcholy: ");
                    g.vypisVrcholy();
                    System.out.print("Hrany: ");
                    g.vypisHrany();
                    break;
                case 0:
                    System.out.println("Program ukončen.");
                    sc.close();
                    return;
                default:
                    System.out.println("Neznámá volba.");
                    break;
            }
        }
    }
}