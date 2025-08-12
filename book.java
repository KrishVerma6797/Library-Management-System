import java.util.*;
class book{
    private String title;
    private int id;
    private boolean isIssued;
    private String author;

    public book(String title,String author,int id){
        this.title=title;
        this.author=author;
        
        this.id=id;
    }
    public String gettitle(){
        return title;
    }
    public String getauthor(){
        return author;
    }
    public boolean isissued(){
        return isIssued;
    }
    public void issuebook(){
        this.isIssued=true;
    }
    public void returnbook(){
        this.isIssued=false;
    }
    public int getid(){
        return id;
    }
    public String getDetails(){
        return String.format("ID: %d | Title: %s | Author: %s | Status: %s",id, title, author, isIssued ? "Issued" : "Available");
    }
    @Override
    public String toString(){
        return String.format("%s by %s [%s]", title, author, isIssued ? "Issued" : "Available");


    }
}