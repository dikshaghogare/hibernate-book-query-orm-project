package com.hibernate.dao;

import java.util.List;

import com.hibernate.entity.Book;

public interface BookDao {

	public void insertBookDetails(Book book);
	
	public void updateBookDetails(Book book);
	
	public Book showBookById(int bookId);
	
	public List<Book> showBookData();
	
	public void deleteBookById(int bookId);
	
	public List<String> getAuthorNames();
	
	public List<Book> showBookPriceByDescending();
	
	public List<Book> showBookPriceBetween();
	
	public Book showBookDetailsWhere(int bookId,double bookPrice);
	
	public List<Book> showBookDetailsLike();
	
	public List<Book> fetchAllBookDetails();
	
	public List<Book> fetchBookByAuthor(String author);
	
	public List<Book> fetchBookPriceAbove(double price);
	
	public List<Book> fetchBookNameLike(String bookName);
	
	public List<Book> fetchBookAuthorIsNull();
	
	public List<Book> fetchBookByPriceAndAuthor(double price,String author);
	
	public List<Book> fetchBookStartsWith(String s);
	
	public List<Book> fetchBookEndsWith(String s);
	
	public List<Book> fetchBookPriceGreaterThan(double price);
	
	public List<Book> fetchBookPriceLessThan(double price);
	
	public List<Book> fetchBookPriceLessEqual(double price);
	
	public List<Book> fetchBookBetweenPrice(double start,double end);
	
	public List<Book> fetchBookAuthorsInList();
	
	public List<Book> fetchBookNotEqualName(String bookName);
	
	public List<Book> fetchBookAuthorIsNotNull();
	
	public List<Book> fetchBookAuthorOrPrice(String author,double price);
	
	public List<Book> fetchBookNotAuthorOrPrice(String author,double price);
	
	public List<Book> fetchBookConjunctionNamePrice(String bookName,double bookPrice);
	
	public List<Book> fetchBookDisjunctionNamePrice(String bookName,double bookPrice);
	
	public List<Book> fetchBookDetailsAllEqual(String bookAuthor,double  bookPrice);
}
