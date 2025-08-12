import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        library lib=new library();

        while(true){
           System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Show All Books Details");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice){
                case 1:
                    System.out.println("Enter book title:");
                    String title =sc.nextLine();
                    System.out.println("Enter author name:");
                    String author=sc.nextLine();
                    System.out.println("Enter its id");
                    int id=sc.nextInt();
                    lib.addbook(new book (title,author,id));
                    break;
                case 2:
                    lib.showallbooks();
                    break;
                case 3:
                    System.out.println("Enter book title to issue" );
                    String issuetitle = sc.nextLine();
                    lib.issuebook(issuetitle);
                    break;
                case 4:
                    System.out.println("Enter book title to return");
                    String returntitle= sc.nextLine();
                    lib.returnbook(returntitle);
                    break;
                case 5:
                    System.out.println("EXITING.......");
                    sc.close();
                    return ;
                default:
                    System.out.println("INVALID CHOICE. TRY AGAIN");
            }
        }
    }
}
