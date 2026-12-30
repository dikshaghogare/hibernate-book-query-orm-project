package com.hibernate.imple;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Conjunction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;

import com.hibernate.dao.BookDao;
import com.hibernate.entity.Book;

public class BookDaoImple implements BookDao {

	private static final SessionFactory factory = new Configuration().configure().buildSessionFactory();

	private Session getSession() {
		return factory.openSession();
	}

	@Override
	public void insertBookDetails(Book book) {

		Session session = getSession();

		Transaction transaction = session.beginTransaction();
		session.save(book);
		transaction.commit();

		session.close();
		System.out.println("Book Details Saved Successfully...");
	}

	@Override
	public void updateBookDetails(Book book) {
		Session session = getSession();

		Transaction transaction = session.beginTransaction();
		session.update(book);
		transaction.commit();

		session.close();
		System.out.println("Book Details Updated Successfully...");
	}

	@Override
	public Book showBookById(int bookId) {

		Session session = getSession();

		Book book = session.get(Book.class, bookId);

		session.close();
		return book;
	}

	@Override
	public List<Book> showBookData() {

		Session session = getSession();

		List<Book> bookList = session.createQuery("from Book", Book.class).list();

		session.close();
		return bookList;
	}

	@Override
	public void deleteBookById(int bookId) {

		Session session = getSession();

		Transaction transaction = session.beginTransaction();
		Book book = session.get(Book.class, bookId);
		if (book != null) {
            session.delete(book);
            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("Book not found.");
        }
		transaction.commit();

		session.close();
		System.out.println("Book details deleted Successfully...");
	}

	@Override
	public List<String> getAuthorNames() {

		Session session = getSession();

		String query = "select b.bookAuthor from Book b group by b.bookAuthor";

		Query<String> allAuthorNames = session.createQuery(query, String.class);
		List<String> authorList = allAuthorNames.list();

		session.close();
		return authorList;
	}

	@Override
	public List<Book> showBookPriceByDescending() {

		Session session = getSession();

		String query = "from Book b order by b.bookPrice desc";

		Query priceByDesc = session.createQuery(query);
		List<Book> bookList = priceByDesc.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> showBookPriceBetween() {

		Session session = getSession();

		String query = "from Book b where b.bookPrice between 1000 and 3000 order by b.bookPrice";

		Query priceByDesc = session.createQuery(query);
		List<Book> bookList = priceByDesc.list();

		session.close();
		return bookList;
	}

	@Override
	public Book showBookDetailsWhere(int bookId, double bookPrice) {

		Session session = getSession();

		String query = "from Book b where b.bookId = :id and b.bookPrice = :price";

		Query q = session.createQuery(query);
		q.setParameter("id", bookId);
		q.setParameter("price", bookPrice);

		Book b = (Book) q.uniqueResult();
		session.close();
		return b;
	}

	@Override
	public List<Book> showBookDetailsLike() {

		Session session = getSession();

		String query = "from Book b where b.bookAuthor like :author";

		Query q = session.createQuery(query);
		q.setParameter("author", "%s%");
		List<Book> bookList = q.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchAllBookDetails() {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookByAuthor(String author) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion = Restrictions.eq("bookAuthor", author);
		criteria.add(criterion);
		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBooksWithPriceGreaterThanOrEqual(double price) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class).
				add(Restrictions.ge("bookPrice", price));
		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBooksByNameContaining(String bookName) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class).
				add(Restrictions.like("bookName","%"+bookName+"%"));
		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookAuthorIsNull() {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class).add(Restrictions.isNull("bookAuthor"));
		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookByPriceAndAuthor(double price, String author) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion1 = Restrictions.ge("bookPrice", price);
		Criterion criterion2 = Restrictions.eq("bookAuthor", author);
		Criterion combinationCriterion = Restrictions.and(criterion1, criterion2);
		criteria.add(combinationCriterion);
		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBooksByNameStartsWith(String letter) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion = Restrictions.like("bookName", letter + "%");
		criteria.add(criterion);

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBooksByNameEndsWith(String letter) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion = Restrictions.ilike("bookName", "%" + letter);
		criteria.add(criterion);

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookPriceGreaterThan(double price) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class).add(Restrictions.gt("bookPrice", price));

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookPriceLessThan(double price) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class).add(Restrictions.lt("bookPrice", price));

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookPriceLessEqual(double price) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class).add(Restrictions.le("bookPrice", price));

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookBetweenPrice(double start, double end) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion = Restrictions.between("bookPrice", start, end);
		criteria.add(criterion);

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookAuthorsInList() {

		Session session = getSession();
		
		List<String> authorList = 
				Arrays.asList("James Clear", "Robert Kiyosaki", "Paulo Coelho");

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion = Restrictions.in("bookAuthor", authorList);
		criteria.add(criterion);

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookNotEqualName(String bookName) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion = Restrictions.ne("bookName", bookName);
		criteria.add(criterion);

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookAuthorIsNotNull() {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion = Restrictions.isNotNull("bookAuthor");
		criteria.add(criterion);

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookAuthorOrPrice(String author, double price) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion1 = Restrictions.eq("bookAuthor", author);
		Criterion criterion2 = Restrictions.gt("bookPrice", price);
		Criterion combineCriterion = Restrictions.or(criterion1, criterion2);
		criteria.add(combineCriterion);

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookNotAuthorOrPrice(String author, double price) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion1 = Restrictions.eq("bookAuthor", author);
		Criterion criterion2 = Restrictions.gt("bookPrice", price);
		Criterion combineCriterion = Restrictions.not(Restrictions.or(criterion1, criterion2));
		criteria.add(combineCriterion);

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookConjunctionNamePrice(String bookName, double bookPrice) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);

		Conjunction conjunction = Restrictions.conjunction();
		conjunction.add(Restrictions.eq("bookName", bookName));
		conjunction.add(Restrictions.gt("bookPrice", bookPrice));
		criteria.add(conjunction);

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookDisjunctionNamePrice(String bookName, double bookPrice) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);

		Disjunction disjunction = Restrictions.disjunction();
		disjunction.add(Restrictions.eq("bookName", bookName));
		disjunction.add(Restrictions.gt("bookPrice", bookPrice));
		criteria.add(disjunction);

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookDetailsAllEqual(String bookAuthor, double bookPrice) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);

		Map<String, Object> map = new HashMap<>();
		map.put("bookAuthor", bookAuthor);
		map.put("bookPrice", bookPrice);

		criteria.add(Restrictions.allEq(map));

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchAllBookDetailsPriceOrder() {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
//		criteria.addOrder(Order.desc("bookPrice"));
		criteria.addOrder(Order.asc("bookPrice"));

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<Book> fetchBookNameOrder(String author) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion = Restrictions.eq("bookAuthor", author);
		criteria.add(criterion);
		criteria.addOrder(Order.asc("bookName"));
//		criteria.setFirstResult(1);
		criteria.setMaxResults(2);

		List<Book> bookList = criteria.list();

		session.close();
		return bookList;
	}

	@Override
	public List<String> fetchBookNameOnly() {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Projection projection = Projections.property("bookName");
		criteria.setProjection(projection);

		List<String> bookNameList = criteria.list();

		session.close();
		return bookNameList;
	}

	@Override
	public List<Object[]> fetchBookNameAuthor() {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);

		Projection projection1 = Projections.property("bookName");
		Projection projection2 = Projections.property("bookAuthor");

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(projection1);
		projectionList.add(projection2);

		criteria.setProjection(projectionList);
		criteria.addOrder(Order.asc("bookName"));

		List<Object[]> list = criteria.list();

		session.close();
		return list;
	}

	@Override
	public List<Object[]> fetchBookNameAuthorByAuthor(String author) {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		Criterion criterion = Restrictions.eq("bookAuthor", author);

		Projection projection1 = Projections.property("bookName");
		Projection projection2 = Projections.property("bookAuthor");

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(projection1);
		projectionList.add(projection2);

		criteria.add(criterion);
		criteria.setProjection(projectionList);
		criteria.addOrder(Order.asc("bookName"));
		criteria.setMaxResults(4);

		List<Object[]> list = criteria.list();

		session.close();
		return list;
	}

	@Override
	public double fetchBookMaxPrice() {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);

		Projection projection = Projections.max("bookPrice");
		criteria.setProjection(projection);

		double maxPrice = (double) criteria.uniqueResult();
		session.close();
		return maxPrice;
	}

	@Override
	public Long countBooks() {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);

		Projection projection = Projections.count("bookName");
		criteria.setProjection(projection);

		Long bookCount = (Long) criteria.uniqueResult();
		session.close();
		return bookCount;
	}

	@Override
	public double fetchBookMinPrice() {

		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);

		Projection projection = Projections.min("bookPrice");
		criteria.setProjection(projection);

		double minPrice = (double) criteria.uniqueResult();
		session.close();
		return minPrice;
	}

	@Override
	public double fetchAveragePrice() {
		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);

		Projection projection=Projections.avg("bookPrice");
		criteria.setProjection(projection);
		
		double avgPrice=(double)criteria.uniqueResult();
		session.close();
		return avgPrice;
	}

	@Override
	public double fetchSumOfPrice() {
		
		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);

		Projection projection=Projections.sum("bookPrice");
		criteria.setProjection(projection);
		
		double sumPrice=(double)criteria.uniqueResult();
		session.close();
		return sumPrice;
	}

	@Override
	public List<Object[]> fetchBookCountByAuthor() {
		
		Session session = getSession();

		Criteria criteria = session.createCriteria(Book.class);
		
		Projection projection1=Projections.groupProperty("bookAuthor");
		Projection projection2=Projections.count("bookId");
		
		ProjectionList projectionList=Projections.projectionList();
		projectionList.add(projection1);
		projectionList.add(projection2);
		
		criteria.setProjection(projectionList);
		
		List<Object[]> list=criteria.list();
		session.close();
		return list;
	}

}
