package io.github.samuelpinheiroclopes.guia_da_existencia.commands;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import io.github.samuelpinheiroclopes.guia_da_existencia.core.Bible;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Book;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Chapter;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Testament;
import io.github.samuelpinheiroclopes.guia_da_existencia.core.Versicle;

public abstract class BlivnReadCommand implements BibleReadCommand {
	protected final XPath xpath = XPathFactory.newInstance().newXPath();
	
	protected static String VERSICLE_QUERY(final String chapterOsisId) { return ".//verse[starts-with(@osisID, '" + chapterOsisId +".') and @sID]"; }
	protected static final String TESTAMENT_QUERY= "//div[@type='bookGroup']";
	protected static final String BOOKS_QUERY = ".//div[@type='book']";
	protected static final String CHAPTERS_QUERY = ".//chapter[@sID]";
	protected static final String TITLES_QUERY= ".//title";
		
	protected XPathExpression versiclesExpr(final String chapterOsisId) throws XPathExpressionException { return xpath.compile(VERSICLE_QUERY(chapterOsisId));}
	protected final XPathExpression testamentsExpr;
	protected final XPathExpression booksExpr;
	protected final XPathExpression chaptersExpr;
	protected final XPathExpression titlesExpr;
	
	public BlivnReadCommand() throws XPathExpressionException {
		this.testamentsExpr = xpath.compile(TESTAMENT_QUERY);
		this.booksExpr = xpath.compile(BOOKS_QUERY);
		this.chaptersExpr = xpath.compile(CHAPTERS_QUERY);
		this.titlesExpr = xpath.compile(TITLES_QUERY);
	}
	
	protected abstract String getBibleName();
	protected abstract String getResourcePath();
	
	public Bible read() throws ParserConfigurationException, SAXException, IOException, XPathExpressionException {
		// Obtaining file
		File xmlFile = new File(getResourcePath());
		
		// Building document
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setNamespaceAware(false);
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document document = builder.parse(xmlFile);
		
		// Fetch all important entities with all child entities
		final List<Testament> testaments = this.getAllTestaments(document);
		final List<Book> books = testaments.stream().flatMap(t -> t.books().stream()).toList();
		final List<Chapter> chapters = books.stream().flatMap(b -> b.chapters().stream()).toList();
		final List<Versicle> versicles = chapters.stream().flatMap(c -> c.versicles().stream()).toList();
		
		// returns the bible
		return new Bible(getBibleName(), testaments, books, chapters, versicles);
	}
	
	protected List<Testament> getAllTestaments(final Document document) throws XPathExpressionException {
		// Base Assignments
		final List<Testament> testaments = new ArrayList<Testament>();
		
		// Finding the testaments
		NodeList testamentNodes = (NodeList) this.testamentsExpr.evaluate(document, XPathConstants.NODESET);
		
		// For each testament...
		for (int i = 0; i < testamentNodes.getLength(); i++) {
			Testament testament = getTestament(testamentNodes.item(i));

			testaments.add(testament);
		}
		
		return testaments;
	}
	
	protected Testament getTestament(final Node testamentNode) throws XPathExpressionException {
		// Base Assignments
		final List<Book> books = new ArrayList<Book>();
		
		// Fetches it's name
		Node bookTitleNode = (Node) titlesExpr.evaluate(testamentNode, XPathConstants.NODE);
		String testamentCod = bookTitleNode.getTextContent();
		
		// Finding the versicles
		NodeList bookNodes = (NodeList) this.booksExpr.evaluate(testamentNode, XPathConstants.NODESET);
		
		// For each chapter...
		for (int i = 0; i < bookNodes.getLength(); i++) {
			Book book = getBook(bookNodes.item(i), testamentCod);

			books.add(book);
		}
		
		return new Testament(testamentCod, this.getBibleName(), books);
	}
	
	protected Book getBook(final Node bookNode, final String testamentCod) throws XPathExpressionException {
		// Validation
		if (bookNode.getNodeType() != Node.ELEMENT_NODE)
			throw new IllegalArgumentException();
		
		// Base Assignments
		final List<Chapter> chapters = new ArrayList<Chapter>();
		Element bookElement = (Element) bookNode;
		
		// Fetches it's osis id
		String bookOsisId = bookElement.getAttribute("osisID");
		// Fetches it's name
		Node bookTitleNode = (Node) titlesExpr.evaluate(bookElement, XPathConstants.NODE);
		String bookTitleStr = bookTitleNode.getTextContent();
		
		// Finding the chapters
		NodeList chapterNodes = (NodeList) this.chaptersExpr.evaluate(bookElement, XPathConstants.NODESET);
		
		// For each chapter
		for (int i = 0; i < chapterNodes.getLength(); i++) {
			Chapter chapter = getChapter(chapterNodes.item(i), bookNode, bookOsisId, testamentCod);

			chapters.add(chapter);
		}
		
		return new Book(bookOsisId, testamentCod, this.getBibleName(), bookTitleStr, chapters);
	}
	
	protected Chapter getChapter(
		final Node chapterNode,
		final Node bookNode,
		final String bookOsisId, 
		final String testamentName
	) throws XPathExpressionException {
		// Validation
		if (chapterNode.getNodeType() != Node.ELEMENT_NODE)
			throw new IllegalArgumentException();
		
		// Base Assignments
		final List<Versicle> versicles = new ArrayList<Versicle>();
		Element chapterElement = (Element) chapterNode;
		
		// Fetches it's osis id
		String chapterOsisId = chapterElement.getAttribute("osisID");
		
		Node currentNode = chapterElement.getNextSibling();
		
		// Finding the versicles
		NodeList versicleNodes = (NodeList) this.versiclesExpr(chapterOsisId).evaluate(bookNode, XPathConstants.NODESET);
		
		for (int i = 0; i < versicleNodes.getLength(); i++) {
			// Gets the first one
			final Node versicleNode = versicleNodes.item(i);
			
			// Fetches it's content
			String versicleOsisId = this.getVersicleOsisId(versicleNode);
			String versicleText = this.getVersicleText(versicleNode);
			
			// Adding to list
			versicles.add(new Versicle(versicleOsisId, chapterOsisId, bookOsisId, testamentName, this.getBibleName(), versicleText));
		}
		
		// New chapter
		return new Chapter(chapterOsisId, bookOsisId, testamentName, this.getBibleName(), versicles);
	}

	protected String getVersicleOsisId(final Node versicleNode) throws IllegalArgumentException {
		if (versicleNode.getNodeType() != Node.ELEMENT_NODE)
			throw new IllegalArgumentException();
		
		Element versicleElement = (Element) versicleNode;
		
		return versicleElement.getAttribute("osisID");
	}
	
	protected String getVersicleText(final Node versicle) {
	    StringBuilder versicleTextBuilder = new StringBuilder();
	    Node currentTextNode = versicle.getNextSibling();
	    
	    while (currentTextNode != null && !isEndOfVerse(currentTextNode)) {
	        
	        if (currentTextNode.getNodeType() == Node.TEXT_NODE) 
	            versicleTextBuilder.append(currentTextNode.getTextContent());
	        
	        currentTextNode = currentTextNode.getNextSibling();
	    }
	    
	    return versicleTextBuilder.toString().trim();
	}

	protected boolean isEndOfVerse(Node node) {
	    if (node.getNodeType() == Node.ELEMENT_NODE && node.getNodeName().equals("verse")) {
	        Element el = (Element) node;
	        
	        return el.hasAttribute("eID");
	    }
	    
	    return false;
	}
}
