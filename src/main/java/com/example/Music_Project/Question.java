package com.example.Music_Project;

public class Question {
    private String root;
    private boolean major;
    private int scaleDegree;
    private String answer;


    public Question(String root, boolean major){
        this.root = root;
        this.major = major;

        this.scaleDegree = (int)(Math.random() * 7) + 1;

        ScaleBuilder scale = new ScaleBuilder(root, major);

        this.answer = scale.getScale()[scaleDegree - 1];

    }

    public String getRoot() {
        return root;
    }

    public boolean getMajor(){
        return major;
    }

    public int getScaleDegree(){
        return scaleDegree;
    }

    public String getAnswer(){
        return answer;
    }
}
/*
import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {

        Scanner scan = new Scanner(System.in);
        while(true)
        {
            System.out.println("Build scale or test scale? answer \"build\" \"test\"");
            String userAnswer = scan.nextLine();
            // Build scale logic
            if (userAnswer.substring(0, 1).equalsIgnoreCase("b")) {
                try {
                    System.out.println("Pick a root note");
                    String note = scan.nextLine();
                    System.out.println("Major or Minor?");
                    String key = scan.nextLine();
                    Boolean major = false;
                    if (key.equalsIgnoreCase("Major"))
                        major = true;
                    ScaleBuilder newScale = new ScaleBuilder(note, major);
                    System.out.println(newScale);
                    System.out.println("Continue? y/n");
                    String ans = scan.nextLine();
                    if (ans.substring(0, 1).equalsIgnoreCase("n"))
                        break;
                } catch (Exception e) {
                    System.out.println("Unexpected input\nPlease try again");
                }
            }
            else { // Test scale logic
                try {
                    System.out.println("Pick a root note");
                    String note = scan.nextLine();
                    System.out.println("Major or Minor?");
                    String key = scan.nextLine();
                    Boolean major = false;
                    if (key.equalsIgnoreCase("Major"))
                        major = true;
                    ScaleBuilder newScale = new ScaleBuilder(note, major);

                    System.out.println(newScale);

                while(true) {
                    int scaleDegree = (int) ((Math.random() * 6) + 2);
                    System.out.println("What is scale degree " + scaleDegree + " of the " + newScale.getRoot() + " " + newScale.majorOrMinor() + " scale?");
                    String answer = scan.nextLine();
                    //scan.nextLine();
                    if (answer.equals(newScale.getScale()[scaleDegree - 1]))
                        System.out.println("Correct!");
                    else
                        System.out.println("Wrong, the correct answer was " + newScale.getScale()[scaleDegree - 1]);
                    System.out.println("Next question? y/n");
                    String ans = scan.nextLine();
                    if (ans.substring(0, 1).equalsIgnoreCase("n"))
                        break;
                }


                    System.out.println("Continue? y/n");
                    String ans = scan.nextLine();
                    if (ans.substring(0, 1).equalsIgnoreCase("n"))
                        break;
                } catch (Exception e) {
                    System.out.println("Unexpected input\nPlease try again");
                }
            }

        }

    }
}
 */