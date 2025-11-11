package SpringORM.SpringORM;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import SpringORM.SpringORM.dao.BookDao;
import SpringORM.SpringORM.entity.Book;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext apc = new ClassPathXmlApplicationContext("config.xml");
       BookDao bookDao=(BookDao)apc.getBean("bookDao");
       
//       Book book = new Book(102, "Do epic shift", "Ankur");
//       
//       bookDao.saveNewBook(book);
//       System.out.println("data inserted");
//       
       
       //get
      // Book book = bookDao.getBookDetailsById(101);
       //System.out.println(book.getBookId()+" "+book.getBookName()+" "+book.getAuther());//get actual value
       
       //get all
//       List<Book> listofbook = bookDao.getAllBooks();
//      for(Book b : listofbook){
//    	  System.out.println(b.getBookId()+"--"+b.getBookName()+"--"+b.getAuther());
//      }
       
       //--------------------------------------
       //update
       //first get the object
//        Book b= bookDao.getBookDetailsById(101);
//        b.setBookName("Agnipanth");
//         bookDao.updataBookDetails(b);
       
       //-------------------------------------------
       //delete
       //get
     Book b= bookDao.getBookDetailsById(102);
      bookDao.deletBook(b);
    }
}
