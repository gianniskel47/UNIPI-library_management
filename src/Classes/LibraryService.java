package Classes;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import Interfaces.DataProcessor;
import Interfaces.Searchable;

public class LibraryService implements DataProcessor, Searchable<Loan> {
        
    DatabaseManager databaseManager;

    private void borrowBook(int bookId, int memberId){

        try{
             List<Book> books = databaseManager.getAllBooks();
            for (Book book : books) {
                if(book.getId() == bookId){
                    if(book.isAvailable()){
                        book.setAvailable(false);
                        Loan loan = new Loan(0,memberId, bookId, LocalDate.now(), null);
                        databaseManager.insertLoan(loan);
                    }
                }
            }
        } catch(Exception e){
            System.out.println(e);
        }
    }

    private void ReturnBook(int loanId){
        Optional optional = searchById(loanId);
        System.out.println(optional);
    }

    @Override
    public List<Book> findAllAvailableBooks() {
        try{
             List<Book> books = databaseManager.getAllBooks();
             books.stream().filter(book -> book.isAvailable()).toList();

               return databaseManager.getAllBooks().stream().filter(book -> book.isAvailable()).toList();
        }catch(Exception e){
            System.out.println(e);
            return null;
        }
       
    }

    @Override
    public List<Member> findMembersWithManyLoans(int minLoans) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findMembersWithManyLoans'");
    }

    @Override
    public Optional<Loan> searchById(int id) {
       return null;
    }
}

