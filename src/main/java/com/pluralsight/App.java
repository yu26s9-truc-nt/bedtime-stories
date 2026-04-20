package com.pluralsight;

import java.io.*;
import java.util.Scanner;

public class App 
{
    public static void displayStory(String resourceName) {
        try {
            InputStream in = App.class.getResourceAsStream("/" + resourceName);
            BufferedReader br = new BufferedReader(new InputStreamReader(in));
            
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Error reading story: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        System.out.println("There are 3 stories to choose from:");
        System.out.println("1. goldilocks.txt");
        System.out.println("2. hansel_and_gretel.txt");
        System.out.println("3. mary_had_a_little_lamb.txt");
        System.out.print("Enter the name of a story: ");

        
        Scanner scanner = new Scanner(System.in);
        String storyName = scanner.nextLine();
        displayStory(storyName);
        scanner.close();
    }
}
