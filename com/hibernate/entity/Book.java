package com.hibernate.entity;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import org.hibernate.annotations.Check;

import lombok.Data;

@Data
@Entity
@Table(name = "book_details")
@Check(constraints = "book_price>50")
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "book_id")
	private int bookId;
	@Column(name = "book_name",unique = true)
	private String bookName;
	@Column(name = "book_author",length=20)
	private String bookAuthor;
	@Column(name = "book_price")
	private double bookPrice;
	
	@PrePersist
	protected void onCreate() {
		if(bookAuthor==null)
			bookAuthor="N/A";
	}
	
	public void printBookDetails(List<Book> bookList){
		bookList.stream().forEach(s->System.out.println(s));
	}
	public void printRecordList(List<String> bookNameList){
		bookNameList.stream().forEach(s->System.out.println("name:"+s));
	}
	
	public void printObjectRecordList(List<Object[]> list) {
		for(Object[] row:list) {
			String col1=String.valueOf(row[0]);
			String col2=String.valueOf(row[1]);
			System.out.println(col1+"-"+col2);
		}
	}
}
