package Classes;
import java.time.LocalDate;

public class Loan {
    
    private int id;
    private int bookId;
    private int memberId;
    private LocalDate loanDate;
    private LocalDate returnDate;
  
  
    public Loan(int id, int bookId, int memberId, LocalDate loanDate, LocalDate retuDate) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.loanDate = loanDate;
        this.returnDate = retuDate;
    }

    @Override
    public String toString(){
        return "this is a loan";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDate getRetuDate() {
        return returnDate;
    }

    public void setRetuDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    
}
