import java.util.Scanner;

public class MyProgram
{
    public static void main(String[] args)
    {
        Scanner Input = new Scanner(System.in);
        
        String str1, str2;
        char letter;
        int position;
        String choice = "";
        do 
        {
            // Display menu
            
            System.out.println("Welcome to Superstring Software");
            
            //changed from Length to Find String Length
            System.out.println("a) Find String Length");
            
            //changed from All Caps to Convert to All Caps
            System.out.println("b) Convert to All Caps");
            
            //changed from 4th Spot to Get the 4th Spot
            System.out.println("c) Get the 4th Spot");
            
            //changed from Identical? to Compare Two Strings?
            System.out.println("d) Compare Two Strings?");
            
            //changed from Letter Found? to Find a Letter's position?
            System.out.println("e) Find a Letter's position?");
            
            //changed from Character 4 to 6 to Extract a Substring Characters 4 to 6
            System.out.println("f) Extract a Substring Characters 4 to 6");
            
            //changed from Replaces 'a' to Replaces a Character
            System.out.println("g) Replaces a Character");
            
            System.out.println("h) Convert to Lowercase");
            
            System.out.println("i) EXIT");
            System.out.println("Select one of the string operations");
            String menuchoice = Input.nextLine().toLowerCase();
            
            // Lowercase 
            switch (menuchoice)
            {
                //a) Length
                case "a":
                    System.out.print("Enter a string: ");
                    str1 = Input.nextLine();
                    System.out.println("The length of the string is: " + str1.length());
                    // length()
                    break;
                    
                //b) All Caps
                case "b":
                    System.out.print("Enter a string: ");
                    str1 = Input.nextLine();
                    System.out.print("In All Caps: " + str1.toUpperCase());
                    // to UpperCase()
                    break;
                    
                //c) 4th Spot (characters at index 3)
                case "c":
                    System.out.print("Enter a string: ");
                    str1 = Input.nextLine();
                    if (str1.length() >= 4)
                    {
                        System.out.println("The fourth character is: " + str1.charAt(3));
                    }
                    else
                    {
                        System.out.println("That string is too short!");
                    }
                    break;
                
                //d) Identical?
                case "d":
                    System.out.print("Enter first string: ");
                    str1 = Input.nextLine();
                    System.out.print("Enter second string");
                    str2 = Input.nextLine();
                    if (str1.equals(str2))
                    {
                        System.out.print("The strings are identical!");
                    }
                    else
                    {
                        System.out.print("The strings are different.");
                    }
                    break;
                
                //e) Letter found
                case "e":
                    System.out.print("Enter a string: ");
                    str1 = Input.nextLine();
                    System.out.print("Enetr a letter to find: ");
                    letter = Input.nextLine().charAt(0);
                    position = str1.indexOf(letter);
                    if (position != -1) 
                    {
                        System.out.println("Letter found at position: " + position);
                    }
                    else
                    {
                        System.out.println("Letter not found.");
                    }
                    break;
                    
                //f) Characters 4 to 6
                case "f":
                    System.out.print("Enter a string must have at least 6 characters");
                    str1 = Input.nextLine();
                    if (str1.length() >= 6)
                    {
                        System.out.println("Characters 4 to 6: " + str1.substring(3, 6));
                    }
                    else
                    {
                        System.out.println("That string is too short!");
                    }
                    break;
                    
                //g) Replace 'a'
                case "g":
                    System.out.print("Enetr a string");
                    str1 = Input.nextLine();
                    System.out.println("After replaceing 'a' with '@': " + str1.replace('a', '@'));
                    break;
                    
                //h) Lowercase
                case "h":
                    System.out.print("Enter a string: ");
                    str1 = Input.nextLine();
                    System.out.println("Lowercase: " + str1.toLowerCase());
                    break;
                
                // Exit
                case "i":
                    System.out.println("Thanks for useing super string software!!!");
                    break;
                
                default:
                    System.out.println("Invadlid choice, try again.");
            }
            System.out.println();
        }
        
        while (!choice.equals("i"));
        
    }
}