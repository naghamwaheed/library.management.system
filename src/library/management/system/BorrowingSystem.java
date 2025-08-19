package library.management.system;

public class BorrowingSystem {
 private final int userId;   
 private final int bookId; 
 private int borrowData;
 private int returnData;

    public BorrowingSystem(int userId, int bookId, int borrowData, int returnData) {
        this.userId = userId;
        this.bookId = bookId;
        this.borrowData = borrowData;
        this.returnData = returnData;
    }

    public int getBorrowData() {
        return borrowData;
    }

    public void setBorrowData(int borrowData) {
        this.borrowData = borrowData;
    }

    public int getReturnData() {
        return returnData;
    }

    public void setReturnData(int returnData) {
        if(returnData>borrowData){
        this.returnData = returnData;
        }
    }

    public int getUserId() {
        return userId;
    }

    public int getBookId() {
        return bookId;
    }

    
    public String toString() {
        return "BorrowingSystem{" + "userId=" + userId + ", bookId=" + bookId + ", borrowData=" + borrowData + ", returnData=" + returnData + '}';
    }

   
  
}