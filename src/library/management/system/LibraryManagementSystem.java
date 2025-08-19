package library.management.system;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class LibraryManagementSystem {
    static ArrayList<BorrowingSystem> borrows =new ArrayList();
    static  Queue<WaitSystem> waitList=new LinkedList();
    
    public static boolean logIn(int userId,String userName,ArrayList<user> library){
      for(user userr:library){
          if(userr.getId()==userId && userr.getName().equalsIgnoreCase(userName)){
            return true;  
          }
      }  
        return false;
    }
    
    public static void showdeteailsBook(int bookId,ArrayList<Book> library){
        for(Book book:library){
            if(book.getId()==bookId){
                System.out.println(book.dataOfBook());
            }
        }   
    }
    
    public static void showBorrowBook(int userId,ArrayList<BorrowingSystem> library){
        for(BorrowingSystem borrowBook:borrows){
           if(borrowBook.getUserId()==userId){
               System.out.println(borrowBook.toString());  
           } 
        }
    }
    
    public static void bookShow(ArrayList<Book> library){
       for(Book book:library){
           System.out.println(book.getTitle());
       }
    }
     
    
    public static void bookSearch(String title,ArrayList<Book> library){
     boolean flag=false;
     Book boook=null;
      for(Book book:library){
        if(book.getTitle().equalsIgnoreCase(title)){
          flag=true;  
          boook=book;
          break;
        }
    }
      if(flag == false){
          System.out.println("elktab mesh mowgod"); 
          return;
      }
        System.out.println(boook.dataOfBook());
    }
    
    
    public static void waiting(int idUser,int idBook){
      WaitSystem waitt=new WaitSystem(idUser,idBook); 
      waitList.add(waitt);
    }
     
    
    public static void returnBooks(int bookId,int userId,ArrayList<Book> library){
      boolean flag=false;
     Book boook=null;
     BorrowingSystem toReturn=null;
      for(BorrowingSystem transaction:borrows){
        if(transaction.getBookId()==bookId&& transaction.getUserId()==userId){
          flag=true;  
          toReturn=transaction;
          break;
        }
    }
      if(flag == false){
          System.out.println("yogad khat2"); 
          return;
      }
       for(Book book:library){
        if(book.getId()==bookId){  
          boook=book;
          break;
        }
    }
       borrows.remove(toReturn);
       boook.version++;
       if(waitList.isEmpty()){
           return;
       }
       WaitSystem matchUser=null;
       
           for(WaitSystem request:waitList){
            if(request.bookId==bookId){
              matchUser=request;
              break;
           }
           }
           if(matchUser!=null){
                waitList.remove(matchUser);
              borrow(bookId,matchUser.userId,library);
              return;
           }
         
       
    }
    
    
    public static void borrow(int bookId,int userId,ArrayList<Book> library){
     boolean flag=false;
     Book boook=null;
      for(Book book:library){
        if(book.getId()==bookId){
          flag=true;  
          boook=book;
          break;
        }
    }
      if(flag == false){
          System.out.println("elktab mesh mowgod"); 
          return;
      }
      if(boook.version <= 0){
          System.out.println("elktab mesh mtwafer delwakty");
          System.out.println("1: you want leave");
          System.out.println("2: you want wait");
          System.out.println("enter rakam elamliaa");
          Scanner in=new Scanner (System.in);
          int value=in.nextInt();
          if(value==1){
           return;
          }
          if(value==2){
            waiting(userId,bookId);
              System.out.println("tmet elamlia bnagah");
            return;
          }
          System.out.println("yougad khat2");
          return;
      }
      boook.version--;
      int borrowDay=LocalDateTime.now().getDayOfMonth();
      int returnDay=LocalDateTime.now().plusDays(5).getDayOfMonth();
      BorrowingSystem obj=new BorrowingSystem(userId,bookId,borrowDay,returnDay);
        borrows.add(obj);
        System.out.println("tmet elamlia bnagah");
    }
    
    
    public static void main(String[] args) {
    Book book1=new Book(3468,"echo","ahmed",true,75,"drama",450,3);
    Book book2=new Book(8625,"rise","mohammed",true,157,"poetry",375,2);
    Book book3=new Book(1183,"dust","amr",true,289,"comics",400,4);
    Book book4=new Book(8027,"flame","omar",true,179,"fantasy",550,7);
    Book book5=new Book(3257,"moon","hany",true,257,"horror",275,3);
    Book book6=new Book(8123,"wave","mostafa",true,294,"science",350,2);
    Book book7=new Book(3075,"ash","mohab",true,200,"romance",280,4);
    Book book8=new Book(9516,"glow","mourad",true,195,"romance",375,1);
    Book book9=new Book(8526,"hope","nagham",true,295,"fiction",500,1);
    Book book10=new Book(9626,"star","aya",true,322,"mystery",550,2);
    
    ArrayList<Book> library =new ArrayList();
    library.add(book1);
    library.add(book2);
    library.add(book3);
    library.add(book4);
    library.add(book5);
    library.add(book6);
    library.add(book7);
    library.add(book8);
    library.add(book9);
    library.add(book10);
    
    
     user user1=new user(83594,"mai","student");
     user user2=new user(85256,"jana","teather");
     user user3=new user(35826,"yara","student");
     user user4=new user(25815,"mayar","teather");
     user user5=new user(74158,"ramy","student");
     user user6=new user(91731,"mina","teather");
     user user7=new user(89842,"kaream","student");
     user user8=new user(62684,"eslam","teather");
     
     ArrayList<user> library1 =new ArrayList();
     library1.add(user1);
     library1.add(user2);
     library1.add(user3);
     library1.add(user4);
     library1.add(user5);
     library1.add(user6);
     library1.add(user7);
     library1.add(user8);
     
        Scanner input=new Scanner (System.in);
        System.out.println("hello dear");
        System.out.println("please enter youer id");
        int id=input.nextInt();
        input.nextLine();
        System.out.println("please enter youer name");
        String name=input.nextLine();
       boolean flag=logIn(id,name,library1);
       if(flag==false){
           System.out.println("youer not record");
           return;
       }
        System.out.println("hellow"+name);
        System.out.println("what do you want");
        System.out.println("1:show Books");
        System.out.println("2:Borrowing process");
        System.out.println("3:returning process");
        System.out.println("4:search of a book");
        System.out.println("5:view the books you borrowed");
        System.out.println("6:view the book deatils");
        System.out.println("7:exist");
        System.out.println("please enter num of process");
        int num=input.nextInt();
        switch(num){
            case 1: 
                bookShow(library);
                break;
            case 2:
                System.out.println("enter bookId");
                int bookId=input.nextInt();
                borrow(bookId,id,library);
                break;
            case 3:
                System.out.println("enter bookId");
                int bookId2=input.nextInt();
                returnBooks(bookId2,id,library);
                break;
            case 4:
                System.out.println("enter bookTitel");
                String titel=input.nextLine();
                bookSearch(titel,library);
                break;
            case 5:
                showBorrowBook(id,borrows);
                break; 
            case 6:
                System.out.println("enter bookId");
                int bookId3=input.nextInt();
                showdeteailsBook(bookId3,library);
            case 7:
                return;
            default:
                System.out.println("try again");
                
        }
    }
}