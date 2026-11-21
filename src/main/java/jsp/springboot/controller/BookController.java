package jsp.springboot.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.repository.BookRepository;
import jsp.springboot.service.BookService;

@RestController
@RequestMapping("api/book")
public class BookController {

    @Autowired
    private BookService bookService;
  
    // Insert a single record
    @PostMapping
    public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {

        return new ResponseEntity<>(bookService.saveBook(book),HttpStatus.CREATED);
    }


    // Insert multiple records
    @PostMapping("/all")
    public ResponseEntity<ResponseStructure<List<Book>>> saveAllBooks(@RequestBody List<Book> books) {

        return new ResponseEntity<>(bookService.saveAllBooks(books), HttpStatus.CREATED);
    }

    // Fetch all records
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks() {

            return new ResponseEntity<>(bookService.getAllBooks(), HttpStatus.OK);
        }
    

    // Fetch record by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Book>> getById(@PathVariable Integer id) {

    	return new ResponseEntity<>(bookService.getById(id), HttpStatus.OK);
        }
    

    // Update complete record
    @PutMapping
    public ResponseEntity<ResponseStructure<Book>> updateBook( @RequestBody Book book) {

  
            return new ResponseEntity<>(bookService.updateBook(book), HttpStatus.OK);
        }
    

    // Partial update
    @PatchMapping("/{id}")
    public ResponseEntity<ResponseStructure<Book>> updateBook(@PathVariable Integer id,@RequestBody Map<String, Object> map) {

       
        return new ResponseEntity<>(bookService.updateBook(id,map), HttpStatus.OK);
        
    }

    // Delete record
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteBook( @PathVariable Integer id) {

       
    	 return new ResponseEntity<>(bookService.deleteBook(id), HttpStatus.OK);
        }
    
    
    
    @GetMapping("/author/{author}")
    public ResponseEntity<ResponseStructure<List<Book>>> getByAuthor(@PathVariable String author) {

    	return new ResponseEntity<>(bookService.getByAuthor(author), HttpStatus.OK);
    }

    @GetMapping("/titleandauthor/{title}/{author}")
    public ResponseEntity<ResponseStructure<Book>> getByTitleAndAuthor(@PathVariable String title, @PathVariable String author) {

    	return new ResponseEntity<>(bookService.getByTitleAndAuthor(title,author), HttpStatus.OK);
    }

    @GetMapping("/titleorauthor/{title}/{author}")
    public ResponseEntity<ResponseStructure<List<Book>>> getByTitleOrAuthor(@PathVariable String title, @PathVariable String author) {
    	
    	return new ResponseEntity<>(bookService.getByTitleOrAuthor(title,author), HttpStatus.OK);
    }

    @GetMapping("/greater/{price}")
    public ResponseEntity<ResponseStructure<List<Book>>> getByPriceGreaterThan(@PathVariable double price) {
    	
    	return new ResponseEntity<>(bookService.getByPriceGreaterThan(price), HttpStatus.OK);
    }

    @GetMapping("/between/{start}/{end}")
    public ResponseEntity<ResponseStructure<List<Book>>> getByPriceBetween(@PathVariable double start, @PathVariable double end) {
    	
    	return new ResponseEntity<>(bookService.getByPriceBetween(start,end), HttpStatus.OK);

    }
    
    @GetMapping("/availability/{availability}")
    public ResponseEntity<ResponseStructure<List<Book>>> getByAvailability(@PathVariable boolean availability) {


    	return new ResponseEntity<>(bookService.getByAvailability(availability), HttpStatus.OK);
    }
    
    
    @GetMapping("/publishedYear/{publishedYear}")
    public ResponseEntity<ResponseStructure<List<Book>>> getByYear(@PathVariable int publishedYear) {

    	return new ResponseEntity<>(bookService.getByYear(publishedYear), HttpStatus.OK);
    }
    
    @GetMapping("/genre/{genre}")
    public ResponseEntity<ResponseStructure<List<Book>>> getByGenre(@PathVariable String  genre) {

    	return new ResponseEntity<>(bookService.getByGenre(genre), HttpStatus.OK);
    }
    
    //Page Number
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<ResponseStructure<Page<Book>>> getByPagination(@PathVariable Integer pageNumber,@PathVariable Integer pageSize) {

    	return new ResponseEntity<>(bookService.getByPagination(pageNumber,pageSize), HttpStatus.OK);
        }
    
    @GetMapping("/page/{fieldName}")
    public ResponseEntity<ResponseStructure<Page<Book>>> getBySorting(@PathVariable String fieldName) {

    	return new ResponseEntity<>(bookService.getBySorting(fieldName), HttpStatus.OK);
        }
    
    @GetMapping("/page/{pN}/{pS}/{field}")
    public ResponseEntity<ResponseStructure<Page<Book>>> getByPaginationAndSorting(@PathVariable Integer pN,@PathVariable Integer pS,@PathVariable String field) {

    	return new ResponseEntity<>(bookService.getByPaginationAndSorting(pN,pS,field), HttpStatus.OK);
        }
    
    
    
}




















//package jsp.springboot;
//
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PatchMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class BookController {
//	
//	@Autowired
//	private BookRepository bookRepository;


//	
//	//insert a single record at a time
//	//Method-->save(T)
//	@PostMapping("/book")
//	public ResponseStructure<Book> saveBook(@RequestBody Book book) {
//		ResponseStructure<Book> res=new ResponseStructure<>();
//		res.setStatusCode(HttpStatus.CREATED.value());
//		res.setMessage("Book saved Successfully");
//		res.setData(bookRepository.save(book));
//		return res;
//	}
////	//Insert a record
////	//Method --> T save(T ref)
////	@PostMapping
////	public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book)
////	{
////		ResponseStructure<Book> res=new ResponseStructure<Book>();
////		res.setStatusCode(HttpStatus.CREATED.value());
////		res.setMessage("Book record saved");
////		res.setData(bookRepository.save(book));
////		
////		return new ResponseEntity<>(res,HttpStatus.CREATED);
////	}
//	
//	//insert multiple records
//	//method-->list<T> saveAll(list<T> ref)
//	@PostMapping("/book/all")
//	public ResponseStructure<List<Book>> saveAllBook(@RequestBody List<Book> book) {
//		ResponseStructure<List<Book>> res=new ResponseStructure<>();
//		res.setStatusCode(HttpStatus.CREATED.value());
//		res.setMessage("Books saved Successfully");
//		res.setData(bookRepository.saveAll(book));
//		return res; 
//	}
//	
////	//inserting multiple records
////		//Method --> List<T> saveAll(List<T> ref)
////		
////		@PostMapping("/all")
////		public String saveAllBooks(@RequestBody List<Book> books)
////		{
////			bookRepository.saveAll(books);
////			return "All records saved";
////		}
//	
//	//fetch all the records
//	@GetMapping("/book")
//	public ResponseStructure<List<Book>> getAllBooks(){
//		List<Book> books= bookRepository.findAll();
//		ResponseStructure<List<Book>> res=new ResponseStructure<>();
//		if(books.isEmpty())
//		{
//			res.setStatusCode(HttpStatus.NOT_FOUND.value());
//			res.setMessage("DataBase is Empty");
//			return res;
//		}
//		else {
//			res.setStatusCode(HttpStatus.OK.value());
//			res.setMessage("All records retrieved successfully");
//			res.setData(books);
//			return res;
//		}
//	}
//	@GetMapping("/book/{id}")
//	public ResponseStructure<Book> getById(@PathVariable Integer id){
//		Optional<Book> opt=bookRepository.findById(id);
//		ResponseStructure<Book> res=new ResponseStructure<>();
//		if(opt.isPresent()) {
//			res.setStatusCode(HttpStatus.OK.value());
//			res.setMessage("record retrieved successfully");
//			res.setData(opt.get());
//			return res;
//		}
//		else {
//			res.setStatusCode(HttpStatus.NOT_FOUND.value());
//			res.setMessage("Book with the Id: "+id+" not exist in database");
//			return res;
//		}
//	}
//	@PutMapping("/book")
//	public ResponseStructure<Book> updateBook(@RequestBody Book book) {
//		ResponseStructure<Book> res=new ResponseStructure<>();
//		
//		if(book.getId() == null) {
//			res.setStatusCode(HttpStatus.FOUND.value());
//			res.setMessage("Id must be passed to update record");
//			return res;
//		}
//		Optional<Book> opt=bookRepository.findById(book.getId());
//		if(opt.isPresent()) {
//			res.setStatusCode(HttpStatus.OK.value());
//			res.setMessage("Book record updated");
//			res.setData(bookRepository.save(book));
//			return res;
//		}
//		else {
//			res.setStatusCode(HttpStatus.CONFLICT.value());
//			res.setMessage("Id does not exist in database");
//			return res;
//		}
//	}
//	@PatchMapping("/book/{id}")
//	public ResponseStructure<Book> updateBook(@PathVariable Integer id,@RequestBody Map<String, Object> map) {
//		ResponseStructure<Book> res=new ResponseStructure<Book>();
//		Optional<Book> opt=bookRepository.findById(id);
//		if(opt.isPresent()) {
//			Book book=opt.get();
//			for(Map.Entry<String, Object> entry:map.entrySet()) {
//				String key=entry.getKey();
//				Object value=entry.getValue();
//				switch(key) {
//				case "title":
//					book.setTitle((String)value);
//					break;
//				case "author":
//					book.setAuthor((String)value);
//					break;
//				case "genre":
//					book.setGenre((String)value);
//					break;
//				case "price":
//					book.setPrice((Double)value);
//					break;
//				case "publishedYear":
//					book.setPublishedYear((Integer)value);
//					break;
//				case "availability":
//					book.setAvailability((Boolean)value);
//					break;
//				}
//			}
//			res.setStatusCode(HttpStatus.OK.value());
//			res.setMessage("record updated");
//			res.setData(bookRepository.save(book));
//			return res;
//		}
//		else {
//			 res.setStatusCode(HttpStatus.NOT_FOUND.value());
//			 res.setMessage("Id does not exist in database");
//			 return res;
//		}
//	}
//	@DeleteMapping("/book/{id}")
//	public ResponseStructure<Book> deleteBook(@PathVariable Integer id) {
//		ResponseStructure<Book> res=new ResponseStructure<Book>();
//		Optional<Book> opt=bookRepository.findById(id);
//		if(opt.isPresent())
//		{
//			res.setStatusCode(HttpStatus.OK.value());
//			res.setMessage("Book deleted successfully");
//			res.setData(opt.get());
//			bookRepository.delete(opt.get());
//			return res;
//		}
//		else {
//			res.setStatusCode(HttpStatus.NOT_FOUND.value());
//			 res.setMessage("Id does not exist in database");
//			 return res;
//		}
//	}
//}
