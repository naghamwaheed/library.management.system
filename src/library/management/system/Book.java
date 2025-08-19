package library.management.system;

public class Book {
 private final int id;
 private String title;
 private String author;
 private boolean avalibal;
 private int pages;
 private String category;
 private int price;
 int version;
 
   Book(int id,String title,String author,boolean avalibal,int pages,String category,int price,int version){
     this.id=id;
     this.title=title;
     this.author=author;
     this.avalibal=avalibal;
     this.pages=pages;
     this.category=category;
     this.price=price;
     this.version=version;
   }

    public String dataOfBook() {
        return "Book{" + "id=" + id + ", title=" + title + ", author=" + author + ", avalibal=" + avalibal + ", pages=" + pages + ", category=" + category + ", price=" + price + '}';
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
      if (title != null && ! title.trim().isEmpty()){
        this.title = title;
        }
      else {
          System.out.println("try again");
      }  
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
      if (author != null && ! author.trim().isEmpty()){
        this.author = author;
        }
      else {
          System.out.println("try again");
      }    
    }

    public boolean isAvalibal() {
        return avalibal;
    }

    public void setAvalibal(boolean avalibal) {
        this.avalibal = avalibal;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
      if(pages>=1){
        this.pages = pages;
        }
      else {
          System.out.println("try again");
      } 
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
      if(category!=null && ! category.trim().isEmpty()){
        this.category = category;
        }
      else {
          System.out.println("try again");
      }  
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
      if(price>=1){
        this.price = price;
      }
      else {
          System.out.println("try again");
      }  
    }

    public int getId() {
        return id;
    }
    
 
}
