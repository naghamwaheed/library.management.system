package library.management.system;


public class WaitSystem {
  final int userId; 
   final int bookId;

    public WaitSystem(int userId, int bookId) {
        this.userId = userId;
        this.bookId = bookId;
    }

    public int getUserId() {
        return userId;
    }

    public int getBookId() {
        return bookId;
    }

    @Override
    public String toString() {
        return "WaitSystem{" + "userId=" + userId + ", bookId=" + bookId + '}';
    }
   
}
