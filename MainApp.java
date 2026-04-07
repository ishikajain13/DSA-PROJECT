import java.util.*;

public class MainApp {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        ComplaintRoutingService service = new ComplaintRoutingService();

        while (true) {

            System.out.println("\n1. Submit");
            System.out.println("2. Resolve");
            System.out.println("3. Status");
            System.out.println("0. Exit");

            String ch = sc.nextLine();

            switch (ch) {

                case "1":
                    System.out.print("Text: ");
                    String text = sc.nextLine();

                    System.out.println("Available Categories:");
                    for (String catKey : service.categoryMap.keySet()) {
                        System.out.println("- " + catKey);
                    }

                    System.out.print("Enter Category: ");
                    String cat = sc.nextLine();

//                    System.out.print("Priority: ");
//                    int p = Integer.parseInt(sc.nextLine());

                    service.submit(text, cat);
                    break;

                case "2":
                    System.out.print("Agent ID: ");
                    service.resolve(sc.nextLine());
                    break;

                case "3":
                    service.showStatus();
                    break;

                case "0":
                    return;
            }
        }
    }
}
