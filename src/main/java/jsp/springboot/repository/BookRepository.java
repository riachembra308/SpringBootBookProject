package jsp.springboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.springboot.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {
	
//	List<Book> findByAuthor(String author);
//	
//	@Query("select b from Book b where b.availablity=true")
//	List<Book> getByAvailablity();
	List<Book> findByAuthor(String author);
	Optional<Book>findByTitleAndAuthor(String title,String author);
	List<Book> findByTitleOrAuthor(String title,String author);
	List<Book> findByPriceGreaterThan(double price);
	List<Book> findByPriceBetween(double start,double end);
	@Query("select b from Book b where b.availability=:availability")
	List<Book> findByAvailability(boolean availability);
	@Query("select b from Book b where b.publishedYear=?1")
	List<Book> findByYear(int publishedYear);
	@Query("select b from Book b where b.genre=:genre")
	List<Book> findByGenre(String genre);

}
