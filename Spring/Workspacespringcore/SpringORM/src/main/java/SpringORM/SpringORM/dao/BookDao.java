package SpringORM.SpringORM.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;

import SpringORM.SpringORM.entity.Book;

public class BookDao {
	@Autowired
	HibernateTemplate hibernateTemplate;

	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}
	
	//-----------------------------------------------------------------------------
	//save operation
	@Transactional
	public void saveNewBook(Book book){
		this.hibernateTemplate.save(book);
			
	}
//--------------------------
	//get single data by id
	public Book getBookDetailsById(int id){
		Book book = this.hibernateTemplate.get(Book.class, id);
		return book;
		
	}
	//-----------------------------------------------------------------
	//get all data
	public List<Book> getAllBooks(){
		List<Book> listofbook = this.hibernateTemplate.loadAll(Book.class);
		return listofbook;
	}
	//-------------------------------------------------
	//update
	@Transactional
	public void  updataBookDetails(Book book){
	 this.hibernateTemplate.update(book);
	}
	//----------------------------
	//delete
	@Transactional
	public void deletBook(Book book){
		this.hibernateTemplate.delete(book);
	}
	
	
	
	
	
}
