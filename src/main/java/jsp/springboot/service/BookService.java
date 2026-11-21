package jsp.springboot.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordAvailableException;
import jsp.springboot.repository.BookRepository;

@Service
public class BookService {
	
	@Autowired
	private BookRepository bookRepository;
	
	public ResponseStructure<Book> saveBook(Book book)
	{
		ResponseStructure<Book> res=new ResponseStructure<>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Book record saved");
		res.setData(bookRepository.save(book));
		return res;
		
	}
	
	public ResponseStructure<List<Book>> saveAllBooks(List<Book> books)
	{
		 ResponseStructure<List<Book>> res = new ResponseStructure<>();

	        res.setStatusCode(HttpStatus.CREATED.value());
	        res.setMessage("All records saved");
	        res.setData(bookRepository.saveAll(books));
	        return res;
	}
	
	
	public ResponseStructure<List<Book>> getAllBooks() {

        List<Book> books = bookRepository.findAll();

        ResponseStructure<List<Book>> res = new ResponseStructure<>();

        if (books.isEmpty()) {

            throw new NoRecordAvailableException("No book record available in the database");

        } 

            res.setStatusCode(HttpStatus.OK.value());
            res.setMessage("All records retrieved successfully");
            res.setData(books);

            return res;
        }
	
	
	
	
	 public ResponseStructure<Book> getById(@PathVariable Integer id) {

	        Optional<Book> opt = bookRepository.findById(id);

	        ResponseStructure<Book> res = new ResponseStructure<>();

	        if (opt.isEmpty()) {

	        throw new IdNotFoundException("Book with id:"+ id+"does not exist in the database");

	        } 

	            res.setStatusCode(HttpStatus.OK.value());
	            res.setMessage("Retrieved Successfully");
	            res.setData(opt.get());

	            return res;
	 }
	 
	  public ResponseStructure<Book> updateBook(@RequestBody Book book) {

	        ResponseStructure<Book> res = new ResponseStructure<>();

	        // IMPORTANT: { is required here
	        if (book.getId() == null) {

	            res.setStatusCode(HttpStatus.BAD_REQUEST.value());
	            res.setMessage("Id must be passed to update record");

	            return res;
	        }

	        Optional<Book> opt = bookRepository.findById(book.getId());

	        if (opt.isEmpty()) {

	           throw new IdNotFoundException("Book with id: "+book.getId()+"does not exist in the database");

	        } 
               
	            Book updateBook = bookRepository.save(book);
	            res.setData(updateBook);
	            res.setStatusCode(HttpStatus.OK.value());
	            res.setMessage("Book record updated");

	            return res;
	        }
	  
	  public ResponseStructure<Book> updateBook(@PathVariable Integer id,@RequestBody Map<String, Object> map) {

	        ResponseStructure<Book> res = new ResponseStructure<>();

	        Optional<Book> opt = bookRepository.findById(id);

	        if (opt.isEmpty()) {
	        	throw new IdNotFoundException("Book with id: "+ id+" doe not exist in the database");
	        }
	        

	            Book book = opt.get();

	            for (Map.Entry<String, Object> entry : map.entrySet()) {

	                String key = entry.getKey();
	                Object value = entry.getValue();

	                switch (key) {

	                    case "title":
	                        book.setTitle((String) value);
	                        break;

	                    case "author":
	                        book.setAuthor((String) value);
	                        break;

	                    case "genre":
	                        book.setGenre((String) value);
	                        break;

	                    case "price":
	                        book.setPrice(((Number) value).doubleValue());
	                        break;

	                    case "publishedYear":
	                        book.setPublishedYear(((Number) value).intValue());
	                        break;

	                    case "availability":
	                        book.setAvailability((Boolean) value);
	                        break;
	                }
	            }

	            res.setStatusCode(HttpStatus.OK.value());
	            res.setMessage("Record updated");
	            res.setData(bookRepository.save(book));

	            return res;
	  }
	  
	  public ResponseStructure<String> deleteBook(@PathVariable Integer id) {

	        ResponseStructure<String> res = new ResponseStructure<>();

	        Optional<Book> opt = bookRepository.findById(id);

	        if (opt.isEmpty()) {

	         throw new IdNotFoundException("Book with id: "+id +" does not exist in the database");
	         }
	        bookRepository.delete(opt.get());
	         
	            res.setStatusCode(HttpStatus.OK.value());
	            res.setMessage("Book record with Id " + id + " is deleted");
	            res.setData("Success");

	            return res;
	        }
	  
	  
	    public ResponseStructure<List<Book>> getByAuthor(@PathVariable String author) {

	        List<Book> books =
	                bookRepository.findByAuthor(author);

	        if (books.isEmpty()) {
	            throw new NoRecordAvailableException(
	                    "Book record with author " + author +
	                    " doesn't exist"
	            );
	        }

	        ResponseStructure<List<Book>> res = new ResponseStructure<>();

	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage(
	                "Book records with author: " + author +
	                " retrieved successfully"
	        );
	        res.setData(books);

	        return res;
	        
	    }

	   
	    public ResponseStructure<Book> getByTitleAndAuthor(@PathVariable String title, @PathVariable String author) {

	        Optional<Book> opt =bookRepository.findByTitleAndAuthor(title, author);

	        if (opt.isEmpty()) {
	            throw new NoRecordAvailableException(
	                    "Book with title " + title +
	                    " and author " + author +
	                    " doesn't exist"
	            );
	        }

	        ResponseStructure<Book> res =new ResponseStructure<>();

	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Book with title " + title +" and author " + author +" retrieved successfully");
	        res.setData(opt.get());

	        return res;
	    }

	    @GetMapping("/titleorauthor/{title}/{author}")
	    public ResponseStructure<List<Book>> getByTitleOrAuthor(@PathVariable String title, @PathVariable String author) {

	        List<Book> books = bookRepository.findByTitleOrAuthor(title, author);

	        if (books.isEmpty()) {
	            throw new NoRecordAvailableException("No book found with title " + title +" or author " + author);
	        }

	        ResponseStructure<List<Book>> res = new ResponseStructure<>();

	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Book with title " + title +" and author " + author +" retrieved successfully");
	        res.setData(books);

	        return res;
	    }

	    @GetMapping("/greater/{price}")
	    public ResponseStructure<List<Book>> getByPriceGreaterThan(@PathVariable double price) {

	        List<Book> books =bookRepository.findByPriceGreaterThan(price);

	        if (books.isEmpty()) {
	            throw new NoRecordAvailableException(
	                    "No book found with price greater than " + price
	            );
	        }

	        ResponseStructure<List<Book>> res = new ResponseStructure<>();


	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Book above "+price);
	        res.setData(books);

	        return res;
	    }

	    @GetMapping("/between/{start}/{end}")
	    public ResponseStructure<List<Book>> getByPriceBetween(@PathVariable double start, @PathVariable double end) {

	        List<Book> books = bookRepository.findByPriceBetween(start, end);

	        

	        if (books.isEmpty()) {
	            throw new NoRecordAvailableException("No book found ");
	        }

	        ResponseStructure<List<Book>> res = new ResponseStructure<>();

	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Book with price between "+ start+ " and "+end );
	        res.setData(books);

	        return res;
	    }
	    
	    @GetMapping("/availability/{availability}")
	    public ResponseStructure<List<Book>> getByAvailability(@PathVariable boolean availability) {

	        List<Book> books =bookRepository.findByAvailability(availability);

	        if (books.isEmpty()) {
	            throw new NoRecordAvailableException(
	                    "No book found with availability: " + availability
	            );
	        }

	        ResponseStructure<List<Book>> res = new ResponseStructure<>();

	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage(
	                "Books with availability: " + availability +
	                " retrieved successfully"
	        );
	        res.setData(books);

	        return res;
	    }
	    
	    
	    @GetMapping("/publishedYear/{publishedYear}")
	    public ResponseStructure<List<Book>> getByYear(@PathVariable int publishedYear) {

	        List<Book> books = bookRepository.findByYear(publishedYear);

	        if (books.isEmpty()) {
	            throw new NoRecordAvailableException("No book found with availability: " + publishedYear);
	        }

	        ResponseStructure<List<Book>> res =new ResponseStructure<>();

	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Books with availability: " + publishedYear +" retrieved successfully");
	        res.setData(books);

	        return res;
	    }
	    
	    @GetMapping("/genre/{genre}")
	    public ResponseStructure<List<Book>> getByGenre(
	            @PathVariable String  genre) {

	        List<Book> books = bookRepository.findByGenre(genre);

	        if (books.isEmpty()) {
	            throw new NoRecordAvailableException(
	                    "No book found with availability: " + genre
	            );
	        }

	        ResponseStructure<List<Book>> res =new ResponseStructure<>();

	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Books with availability: " + genre +" retrieved successfully");
	        res.setData(books);

	        return res;
	    }
	  
	  //Page Number
	  public ResponseStructure<Page<Book>> getByPagination(int pageNumber, int pageSize) {

	        Page<Book> page =bookRepository.findAll(PageRequest.of(pageNumber, pageSize));

	        ResponseStructure<Page<Book>> res = new ResponseStructure<>();

	        if (page.isEmpty()) {

	        	throw new NoRecordAvailableException("Page is empty");

	        } 
	        else {

	            res.setStatusCode(HttpStatus.OK.value());
	            res.setMessage("Records retrieved from page no : "+pageNumber);
	            res.setData(page);

	            return res;
	           }
	       }
	public ResponseStructure<Page<Book>> getBySorting(String fieldName) {

		        Page<Book> page =bookRepository.findAll(PageRequest.of(0, 100, Sort.by(fieldName).ascending()));
		        ResponseStructure<Page<Book>> res = new ResponseStructure<>();
		       

		        if (page.isEmpty()) {

		        	throw new NoRecordAvailableException("Page is empty");

		        } 
		        else {

		            res.setStatusCode(HttpStatus.OK.value());
		            res.setMessage("Records sorted ");
		            res.setData(page);

		            return res;
		          }
	         }
	
	public ResponseStructure<Page<Book>> getByPaginationAndSorting(int pN, int pS, String field) {

		  Page<Book> page =bookRepository.findAll(PageRequest.of(pN, pS,Sort.by(field).descending()));

	        ResponseStructure<Page<Book>> res = new ResponseStructure<>();

	        if (page.isEmpty()) {

	        	throw new NoRecordAvailableException("Page is empty");

	        } 
	        else {

	            res.setStatusCode(HttpStatus.OK.value());
	            res.setMessage("Records retrieved from page no : "+pN+" in a sorted way");
	            res.setData(page);

	            return res;
	           }
     }
	
	
	
	
	
}


