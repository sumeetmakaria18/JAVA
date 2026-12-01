public class revisionproject {
    public static void main(String[] args) {
        Book b1 = new Book(101,"Java Complete Reference","Herbert Schildt","Programming");
        b1.setIsIssued(true);
        b1.IssueBook();
        b1.returnBook();
        b1.displayBookDetails();
    }   
}
class Book{
    private int bookId;
    private String title;
    private String author;
    private String category;
    private boolean isIssued = false;
    
    Book(){}

    public boolean setIsIssued(boolean isIssued){
        return isIssued;
    }

    Book(int bookId,String title,String author,String category){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category; 
    }

    public int getBookId(){
        return bookId;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public String getCategory(){
        return category;
    }
    public boolean getIsIssues(){
        return isIssued;
    }

    public void displayBookDetails(){
        System.out.println("Book Id : "+getBookId());
        System.out.println("Title : "+getTitle());
        System.out.println("Author : "+getAuthor());
        System.out.println("Category : "+getCategory());
        System.out.println("Is Issues : "+getIsIssues());
    }

    public void IssueBook(){
        if(isIssued){
            System.out.println("Book is Issued");
        }else {
            System.out.println("Book is not Issued");
        }
    }

    public void returnBook(){
        if(isIssued){
            System.out.println("Book is not Returned");
        }else {
            System.out.println("Book is Returned");
        }
    }
}