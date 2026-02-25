import java.util.*;

public class Main {
    public static void main(String[] args) {
        int status = 0;
        String menuInput;
        while(status != 4) {    // Program runs in console while quit flag not raised.
            ///////////////////////////////
            ////// MAIN MENU OPTIONS //////
            ///////////////////////////////
            System.out.println("\t\t  --- Minesweeper Clone ---\t\t");
            System.out.print("\n\n>Play ('p') \n\n>Load Game ('l') \n\n>High Scores ('h'/'s') \n\n>Options ('o') \n\n>Credits ('c') \n\n>Quit ('q')\n\n>");
            status = 4;

            Scanner scnr = new Scanner(System.in);
            menuInput = scnr.next();
            // std::cin.ignore();
            // std::transform(menuInput.begin(), menuInput.end(), menuInput.begin(), [](unsigned char c) { return std::toupper(c); });
            if (menuInput.equals("QUIT") || menuInput.equals("Q")) { //Sets state to "Quit" and breaks the while loop.
                //status = GameState::Quit;
                break;

            }
        }
        System.out.println("\nGoodbye");
    }






}