package Classes;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TransferQueue;

public class DatabaseManager {
    
    private final String DB_URL = "jdbc:sqlite:./libraryManagement/librarydb.db";
    private Connection connection;
    private Statement statement;

    // handles the connection with the database and creates statement
    private void connect(){
        try{
             connection = DriverManager.getConnection(DB_URL);
             statement = connection.createStatement();
        }catch(SQLException e){
            System.out.println("An error occured");
            e.printStackTrace();
        }
    }

    // creates the data base tables for books, members, loans
    private void createTables() throws SQLException{
        String createBooksTable = "CREATE TABLE IF NOT EXISTS books (ID INTEGER PRIMARY KEY AUTOINCREMENT, BOOK_ID INTEGER, TITLE TEXT, AUTHOR TEXT, PUBLICATION_YEAR INTEGER, IS_AVAILABLE BOOLEAN)";
        String createMembersTable = "CREATE TABLE IF NOT EXISTS members (ID INTEGER PRIMARY KEY AUTOINCREMENT, MEMBER_ID INTEGER, FIRST_NAME TEXT, LAST_NAME TEXT, REGISTRATION_DATE TEXT)";
        String createLoansTable = "CREATE TABLE IF NOT EXISTS loans (ID INTEGER PRIMARY KEY AUTOINCREMENT, LOAN_ID INTEGER, BOOK_ID INTEGER, MEMBER_ID INTEGER, LOAN_DATE TEXT, RETURN_DATE TEXT)";
      
        statement.executeUpdate(createBooksTable);
        statement.executeUpdate(createMembersTable);
        statement.executeUpdate(createLoansTable);

        System.out.println("Create tables if not exists");
    }

        // receives a Book and adds it to the database
    private void insertBook(Book book) throws SQLException{
        String query = "INSERT INTO books (BOOK_ID, TITLE, AUTHOR, PUBLICATION_YEAR, IS_AVAILABLE) VALUES(?,?,?,?,?)";
        try(PreparedStatement preparedStatement = connection.prepareStatement(query)){
            preparedStatement.setInt(1, book.getId());
            preparedStatement.setString(2, book.getTitle());
            preparedStatement.setString(3, book.getAuthor());
            preparedStatement.setInt(4, book.getPublicationYear());
            preparedStatement.setInt(5, book.isAvailable() ? 1:0);
            preparedStatement.executeUpdate();
            System.out.println("Book added to the database");
        }
    }

        // receives a Member and adds it to the database
    private void insertMember(Member member) throws SQLException{
         String query = "INSERT INTO members (MEMBER_ID, FIRST_NAME, LAST_NAME, REGISTRATION_DATE) VALUES(?,?,?,?)";
        try(PreparedStatement preparedStatement = connection.prepareStatement(query)){
            preparedStatement.setInt(1, member.getId());
            preparedStatement.setString(2, member.getFirstName());
            preparedStatement.setString(3, member.getLastName());
            preparedStatement.setString(4, member.getRegistrationDate().toString());
            preparedStatement.executeUpdate();
            System.out.println("Member added to the database");
        }
    }

    // receives a Loan and adds it to the database
    public void insertLoan(Loan loan) throws SQLException{
         String query = "INSERT INTO loans (LOAN_ID, BOOK_ID, MEMBER_ID, LOAN_DATE, RETURN_DATE) VALUES(?,?,?,?,?)";
        try(PreparedStatement preparedStatement = connection.prepareStatement(query)){
            preparedStatement.setInt(1, loan.getId());
            preparedStatement.setInt(2, loan.getBookId());
            preparedStatement.setInt(3, loan.getMemberId());
            preparedStatement.setString(4, loan.getLoanDate().toString());
            preparedStatement.setString(5, loan.getRetuDate().toString());
            preparedStatement.executeUpdate();
            System.out.println("Loan added to the database");
        }
    }

    public void updateBook(Book book) throws SQLException{
        String query = "UPDATE books SET TITLE = ?, AUTHOR = ?, PUBLICATION_YEAR = ?, IS_AVAILABLE = ? WHERE BOOK_ID = ?";
        try(PreparedStatement preparedStatement = connection.prepareStatement(query)){
            preparedStatement.setString(1, book.getTitle());
            preparedStatement.setString(2, book.getAuthor());
            preparedStatement.setInt(3, book.getPublicationYear());
            preparedStatement.setInt(4, book.isAvailable() ? 1 : 0);
            preparedStatement.setInt(5, book.getId());
            System.out.println("Book updated in the database");
        }
    }

    // returns all the books from the database
    public List<Book> getAllBooks() throws SQLException{
        List<Book> booksList = new ArrayList<Book>();
        // get the result that matches these rows for the books table
        String query = "TITLE, AUTHOR, PUBLICATION_YEAR, IS_AVAILABLE from books";
        try(ResultSet resultSet = statement.executeQuery(query)){
          
            // iterating through the results
            while (resultSet.next()) {
                // adding the books to the list using anonymus objects
                 booksList.add(new Book(0, resultSet.getString("TITLE"), resultSet.getString("AUTHOR"), resultSet.getInt("PUBLICATION_YEAR"), resultSet.getInt("IS_AVAILABLE") == 0 ? false:true)); 
            }
        }
        return booksList;
    } 
}
