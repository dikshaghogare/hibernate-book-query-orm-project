package com.hibernate;

import java.util.List;

import com.hibernate.dao.BookDao;
import com.hibernate.entity.Book;
import com.hibernate.imple.BookDaoImple;

public class BookMain {

	public static void main(String[] args) {
		Book book=new Book();
		book.setBookAuthor("Napoleon Hill");
		book.setBookName("Think and Grow Rich");
		book.setBookPrice(4567);
		
		BookDao bookDao=new BookDaoImple();
		
//		bookDao.insertBookDetails(book);
//		bookDao.updateBookDetails(book);
		
//		Book book2=bookDao.showBookById(3);
//		System.out.println(book2);
	
//		bookDao.deleteBookById(4);
		
//		List<String> authorList=bookDao.getAuthorNames();
//		System.out.println(authorList);
		
//		Book book3=bookDao.showBookDetailsWhere(6, 700);
//		System.out.println(book3);
		
		Book book4=new Book();
		
		List<Book> bookList=null;
	
//		bookList=bookDao.showBookData();
//		bookList=bookDao.showBookPriceByDescending();
//		bookList=bookDao.showBookPriceBetween();
//		bookList=bookDao.showBookDetailsLike();
		
//		bookList=bookDao.fetchAllBookDetails();
//		bookList=bookDao.fetchBookByAuthor("James Clear");
//		bookList=bookDao.fetchBooksWithPriceGreaterThanOrEqual(2000);
//		bookList=bookDao.fetchBooksByNameContaining("Atomic");
//		bookList=bookDao.fetchBookByPriceAndAuthor(2000, "James Clear");
//		bookList=bookDao.fetchBookAuthorIsNull();
//		bookList=bookDao.fetchBooksByNameStartsWith("r");
//		bookList=bookDao.fetchBooksByNameEndsWith("s");
//		bookList=bookDao.fetchBookPriceGreaterThan(500);
//		bookList=bookDao.fetchBookPriceLessThan(600);
//		bookList=bookDao.fetchBookPriceLessEqual(1000);
//		bookList=bookDao.fetchBookBetweenPrice(500, 1000);
//		bookList=bookDao.fetchBookAuthorsInList();
//		bookList=bookDao.fetchBookNotEqualName("The 4-Hour Workweek");
//		bookList=bookDao.fetchBookAuthorIsNotNull();
//		bookList=bookDao.fetchBookAuthorOrPrice("James Clear", 1000);
//		bookList=bookDao.fetchBookNotAuthorOrPrice("James Clear", 1000);
//		bookList=bookDao.fetchBookConjunctionNamePrice("Brida", 500);
//		bookList=bookDao.fetchBookDisjunctionNamePrice("Brida", 4000);
//		bookList=bookDao.fetchBookDetailsAllEqual("Robert T. Kiyosaki",950);
		
//		bookList=bookDao.fetchAllBookDetailsPriceOrder();
//		bookList=bookDao.fetchBookNameOrder("James Clear");
		
//		book4.printBookDetails(bookList);
		
//		List<String> nameList=null;
//		nameList=bookDao.fetchBookNameOnly();
//		book4.printRecordList(nameList);
		
		List<Object[]> list=null;
//		list=bookDao.fetchBookNameAuthor();
//		list=bookDao.fetchBookNameAuthorByAuthor("James Clear");
//		book4.printObjectRecordList(list);
		
//		double maxPrice=bookDao.fetchBookMaxPrice();
//		System.out.println(maxPrice);
		
//		double minPrice=bookDao.fetchBookMinPrice();
//		System.out.println(minPrice);
		
//		Long countBooks=bookDao.countBooks();
//		System.out.println(countBooks);
		
//		double avgPrice=bookDao.fetchAveragePrice();
//		System.out.println(avgPrice);
		
//		double sumPrice=bookDao.fetchSumOfPrice();
//		System.out.println(sumPrice);
		
		list=bookDao.fetchBookCountByAuthor();
		book4.printObjectRecordList(list);
	}

}
