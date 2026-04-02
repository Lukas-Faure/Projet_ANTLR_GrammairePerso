package app;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class TestRunner {
    private static final Map<String, String> expectedResults = new HashMap<>();

    public static void main(String[] args) {
        // Chargement des traces attendues
        loadExpectedTraces("expected_traces");

        File testDir = new File("tests");

        if (testDir.exists() && testDir.isDirectory()) {
            File[] files = testDir.listFiles();

            if (files != null && files.length > 0) {
                Arrays.sort(files);
                runInteractiveMenu(files);
            } else {
                System.out.println("Erreur : Le dossier 'tests' est vide.");
            }
        } else {
            System.out.println("Erreur : Dossier 'tests' introuvable.");
        }

        System.out.println("Fermeture du Test Runner...");
    }

    private static void runInteractiveMenu(File[] files) {
        Scanner scanner = new Scanner(System.in);
        printMenu(files);

        boolean isRunning = true;

        while (isRunning) {
            System.out.print("\n--> N° du test ('m'=menu, 'q'=quitter) : ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                isRunning = false;
            } else if (input.equalsIgnoreCase("m")) {
                printMenu(files);
            } else {
                try {
                    int choice = Integer.parseInt(input);
                    if (choice > 0 && choice <= files.length) {
                        String fileName = files[choice - 1].getName();
                        runTest(files[choice - 1].getPath(), fileName);
                    } else {
                        System.out.println("Erreur : Numéro invalide...");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Veuillez entrer un numéro valide.");
                }
            }
        }
        scanner.close();
    }

    private static void loadExpectedTraces(String filename) {
        try {
            List<String> lines = Files.readAllLines(Paths.get(filename));
            String currentTest = null;
            StringBuilder currentTrace = new StringBuilder();

            for (String line : lines) {
                if (line.startsWith("=== ") && line.endsWith(" ===")) {
                    if (currentTest != null) {
                        expectedResults.put(currentTest, currentTrace.toString().trim());
                    }
                    currentTest = line.replace("=== ", "").replace(" ===", "").trim();
                    currentTrace = new StringBuilder();
                } else {
                    currentTrace.append(line).append("\n");
                }
            }
            if (currentTest != null) {
                expectedResults.put(currentTest, currentTrace.toString().trim());
            }
        } catch (IOException e) {
            System.out.println("Fichier " + filename + " non trouvé...");
        }
    }

    private static void printMenu(File[] files) {
        System.out.println("\n--- LISTE DES TESTS ---");
        for (int i = 0; i < files.length; i++) {
            System.out.println(String.format("%2d. %s", (i + 1), files[i].getName()));
        }
        System.out.println("-----------------------");
    }

    private static void runTest(String filePath, String fileName) {
        System.out.println("\n========================================================");
        System.out.println("EXÉCUTION : " + fileName);
        System.out.println("========================================================");

        try {
            SimpleOpApp.main(new String[]{filePath});
        } catch (Exception e) {
            System.out.println("Erreur durant l'exécution : " + e.getMessage());
        }

        System.out.println("\n======================================================");
        System.out.println("TRACE ATTENDUE POUR : " + fileName);
        System.out.println("======================================================");

        String expected = expectedResults.getOrDefault(fileName, "(Aucune trace attendue renseignée pour ce fichier)");
        System.out.println(expected);
        System.out.println("========================================================\n");
    }
}