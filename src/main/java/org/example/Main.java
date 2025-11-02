package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // greeting msg
        System.out.println("Welcome to the Candidate Key Finder!");
        // would you like me to find your candidate keys? y/n
        System.out.print("Would you like me to find your candidate keys? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();
        // if n then bye - terminate
        // if yes then call makeAttributeSet method
        // then ask for Fds and call makeFDSet
        if (response.equals("n")) {
            System.out.println("Goodbye!");
            scanner.close();
            return;
        } else if (response.equals("y")) {
            Set<String> attributes = makeAttributeSet(scanner);
            Map<Set<String>, Set<String>> fds = makeFDSet(scanner);
            //System.out.println(fds);
        } else {
            System.out.println("Invalid input. Please restart and enter 'y' or 'n'.");
            scanner.close();
            return;
        }
        scanner.close();

    }

    private static Set<String> makeAttributeSet(Scanner scanner){
        // tell user to give attribute set(in a loop) termination input-> !terminate
        // assign it to a set
        System.out.println("\nEnter attributes. Type '!' to finish: ");
        Set<String> attributes = new HashSet<>();

        while (true) {
            System.out.println("Attribute: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("!")) break;
            if (!input.isEmpty()) attributes.add(input);
        }
        return attributes;
    }

    private static  Map<Set<String>, Set<String>> makeFDSet(Scanner scanner){
        // tell user to give a valid attribute(s),! then give its fds
        // use map to store them as list corresponding to list
        // ! to terminate
        Map<Set<String>, Set<String>> fdMap = new HashMap<>();

        System.out.println("\nEnter Functional Dependencies (FDs).");
        System.out.println("Enter attributes on the left side of FD(comma separated).");
        System.out.println("Then enter the right side attributes for that FD.");
        System.out.println("Use '!' to move to terminate");

        while (true) {
            System.out.print("\nEnter left side attribute(s) (comma-separated): ");
            String leftInput = scanner.nextLine().trim();

            if (leftInput.equals("!")) break;
            if (leftInput.isEmpty()) continue;

            Set<String> leftSet = new LinkedHashSet<>(Arrays.asList(leftInput.split(",")));

            System.out.print("Enter right side attribute(s) (comma-separated): ");
            String rightInput = scanner.nextLine().trim();

            if (rightInput.equals("!")) break;
            if (rightInput.isEmpty()) continue;

            Set<String> rightSet = new LinkedHashSet<>(Arrays.asList(rightInput.split(",")));
            fdMap.put(leftSet, rightSet);
        }
        return fdMap;
    }

    private List<List<String>> getCKs() {
        // algo
        return new ArrayList<>();
    }
}