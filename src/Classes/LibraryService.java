package Classes;
import java.security.Key;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javax.xml.crypto.dsig.keyinfo.KeyValue;

import Interfaces.DataProcessor;
import Interfaces.Searchable;

public class LibraryService<T> implements DataProcessor, Searchable<Loan> {
        
    DatabaseManager databaseManager;
    List<Loan> loans = new ArrayList<>();
    List<Member> members = new ArrayList<>();

    // check if the book is available and if so
    // make a new loan and update the database and change 
    // the book's availability
    private void borrowBook(int bookId, int memberId){
         findAllAvailableBooks().stream().filter(book -> book.getId() == bookId).findFirst().ifPresent(book ->{
                Loan loan = new Loan(loans.size() + 1, book.getId(), memberId, LocalDate.now(), null);
                loans.add(loan);
                book.setAvailable(false);
                try{
                    databaseManager.updateBook(book);
                    databaseManager.insertLoan(loan);
                } catch(Exception e){
                    System.out.println(e);
                }
            });
    }

    private void ReturnBook(int loanId){
        Optional<Loan> optionalLoan = searchById(loanId);
        if(optionalLoan.isPresent()){
            Loan loan = optionalLoan.get();
            loan.setRetuDate(LocalDate.now());
            try{
               Book loanedBook = databaseManager.getAllBooks().stream().filter(book -> book.getId() == loan.getBookId()).findFirst().get();
               loanedBook.setAvailable(true);
                databaseManager.updateBook(loanedBook);
            } catch(Exception e){
                System.out.println(e);
            }
        }
    }

    private List<Book> findBooksByAuthor(String author){
        try{
            return databaseManager.getAllBooks().stream().filter(book -> book.getAuthor() == author).toList();
        } catch(Exception e){
            System.out.println(e);
            return null;
        }
    }

    private double calculateAveragePublicationYear(){
        try{
            return databaseManager.getAllBooks().stream().mapToInt(book -> book.getPublicationYear()).average().getAsDouble();
        } catch(Exception e){
            System.out.println(e);
            return 0;
        }
    }

    private List<Book> sortAvailableBooksByTitle(){
        try{
            return databaseManager.getAllBooks().stream().filter(book -> book.isAvailable()).sorted().toList();
        }catch(Exception e){
            System.out.println(e);
            return null;
        }
    }

    private Set<String> findAuthorsWithMoreThan(int minBooks){
        try{
            return databaseManager.getAllBooks().stream().collect(Collectors.groupingBy(book -> book.getAuthor(), Collectors.counting())).entrySet().stream().filter(entry -> entry.getValue() > minBooks).map(entry -> entry.getKey()).collect(Collectors.toSet());
        }catch(Exception e){
            System.out.println(e);
            return null;
        }
    }

    @Override
    public List<Book> findAllAvailableBooks() {
        try{
               return databaseManager.getAllBooks().stream().filter(book -> book.isAvailable()).toList();
        }catch(Exception e){
            System.out.println(e);
            return null;
        }
       
    }

    @Override
    public List<Member> findMembersWithManyLoans(int minLoans) {
        Map<Integer, Long> memberCountLoan = loans.stream().filter(loan -> loan.getRetuDate() == null).collect(Collectors.groupingBy(loan -> loan.getMemberId(), Collectors.counting()));
        
        List<Member> membersResult = new ArrayList<>();
        for (Member member : members) {
            if(memberCountLoan.getOrDefault(member, (long)0) >= minLoans){
                membersResult.add(member);
            }
        }

        return membersResult;
    }

    @Override
    public Optional<Loan> searchById(int id) {
       return loans.stream().filter(loan -> loan.getId() == id).findFirst();
    }
}

