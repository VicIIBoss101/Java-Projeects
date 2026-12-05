package My_Project.controller.view;

public class ViewerController {

    public static void mainSystemMenu() {
        String[] menu = {"Student mode", "Teacher mode", "Manager mode"};
        printMenu(menu, "Main System menu");
    }

    public static void studentSearchMenu(){
        String [] menu = {"search by name" , "search by id" , "Apply in the system"};
    }
    public static void studentMainMenu(){
        String [] menu = {"Show your grades" , "Show Your information" , "check if you pass"};
    }

    public static void printMenu(String[] menu, String menuName) {
        for (int i = 0; i < menu.length; i++) {
            System.out.println("=".repeat(menuName.length()) + " " + menuName + " " + "=".repeat(menuName.length()));
            System.out.println(i + ". " + menu[i]);
            System.out.println("=".repeat(menuName.length()) + "=".repeat(menuName.length()));
        }
    }
}
