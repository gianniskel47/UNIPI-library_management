package Interfaces;


import Classes.Member;
import java.util.List;
import Classes.Book;

public interface DataProcessor {

    List<Book> findAllAvailableBooks();

    List<Member> findMembersWithManyLoans(int minLoans);
}