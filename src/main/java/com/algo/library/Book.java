
package com.algo.library;

public class Book extends LibraryItem {

    private String author;
    private int pages;
    public Book(String title, String author, int pages)
    {
        super(title);
        if(author == null || author.isBlank())
            throw new IllegalArgumentException("Author cannot be null or empty");
        if(pages <= 0)
            throw new IllegalArgumentException("Pages must be greater than zero");
        this.author = author;
        this.pages = pages;
    }

    public String getAuthor()
    {
        return this.author;
    }

    public void setAuthor(String author)
    {
        if(author == null || author.isBlank())
            throw new IllegalArgumentException("Author cannot be null or empty");
        this.author = author;
    }

    public int getPages()
    {
        return this.pages;
    }

    public void setPages(int pages)
    {
        if(pages <= 0)
            throw new IllegalArgumentException("Pages must be greater than zero");
        this.pages = pages;
    }

    @Override
    public int getLoanPeriodDays()
    {
        return 21;
    }

    @Override
    public String getType()
    {
        return "Book";
    }
}
