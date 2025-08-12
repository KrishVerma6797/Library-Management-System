import java.util.*;
public class library {
    private List<book> books = new ArrayList<>();

    public void addbook(book b){
        books.add(b);
        System.out.println("Book added:" + b.gettitle());
    }
    public void showallbooks(){
        if(books.isEmpty()){
            System.out.println("No Books in Library");
            return;
        }for(int i=0;i<books.size();i++){
            System.out.println((i+1)+". "+books.get(i).getDetails());
        }
    }
    public void issuebook(String title){
        for(book b: books){
            if(b.gettitle().equalsIgnoreCase(title)){
                if(!b.isissued()){
                    b.issuebook();
                    System.out.println("BOOK ISSUED SUCCESSFULLY!");
                }else{
                    System.out.println("BOOK IS ALREADY ISSUED!");

                }return;
            }
        }System.out.println("BOOK NOT FOUND");

    } 

    public void returnbook(String title){
        for(book b:books){
            if(b.gettitle().equalsIgnoreCase(title)){
                if(b.isissued()){
                    b.returnbook();
                    System.out.println("BOOK RETURNED");
                }else{
                    System.out.println("This book was not issued.");

                }
                return;
            }
        }
        System.out.println("Book not found");
        
    }
}
