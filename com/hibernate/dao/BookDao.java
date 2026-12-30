package com.hibernate.dao;

import java.util.List;

import com.hibernate.entity.Book;

public interface BookDao {

	// ================= CRUD Operations =================
	
	public void insertBookDetails(Book book);
	
	public void updateBookDetails(Book book);
	
	public Book showBookById(int bookId);
	
	public List<Book> showBookData();
	
	public void deleteBookById(int bookId);
	
	// ================= HQL Queries =================
	
	public List<String> getAuthorNames();
	
	public List<Book> showBookPriceByDescending();
	
	public List<Book> showBookPriceBetween();
	
	public Book showBookDetailsWhere(int bookId,double bookPrice);
	
	public List<Book> showBookDetailsLike();
	
	// ================= Criteria API =================
	
	public List<Book> fetchAllBookDetails();
	
	public List<Book> fetchBookByAuthor(String author);
	
	public List<Book> fetchBooksWithPriceGreaterThanOrEqual(double price);
	
	public List<Book> fetchBooksByNameContaining(String bookName);
	
	public List<Book> fetchBookAuthorIsNull();
	
	public List<Book> fetchBookByPriceAndAuthor(double price,String author);
	
	public List<Book> fetchBooksByNameStartsWith(String letter);
	
	public List<Book> fetchBooksByNameEndsWith(String letter);
	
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
	
	// ================= Criteria API - ORDER BY =================
	
	public List<Book> fetchAllBookDetailsPriceOrder();
	
	public List<Book> fetchBookNameOrder(String author);
	
	// ================= Criteria API - PROJECTION =================
	
	public List<String> fetchBookNameOnly();
	
	public List<Object[]> fetchBookNameAuthor();
	
	public List<Object[]> fetchBookNameAuthorByAuthor(String author);
	
	// ================= Aggregate Functions using Projection =================
	
	public double fetchBookMaxPrice();
	
	public double fetchBookMinPrice();
	
	public Long countBooks();
	
	public double fetchAveragePrice();
	
	public double fetchSumOfPrice();
	
	// ================= GROUP BY using Projection =================
	
	public List<Object[]> fetchBookCountByAuthor();
	
}
