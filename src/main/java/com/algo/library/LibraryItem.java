package com.algo.library;

public abstract class LibraryItem {

    private String id;
    private String title;
    private boolean borrowed;
    private static int totalItemsCreated=0;
    private static int nextNumber=1;

    public LibraryItem(String title)
    {
        if(title==null||title.isBlank())
            throw new IllegalArgumentException("Title cannot be null or empty");
        else
        {
            this.title=title;
            this.id="ITEM-"+nextNumber;
            nextNumber++;
            totalItemsCreated++;
        }
    }

    public String getId()
    {
        return this.id;
    }

    public String getTitle()
    {
        return this.title;
    }

    public void setTitle(String title)
    {
        if(title==null||title.isBlank())
            throw new IllegalArgumentException("Title cannot be null or empty");
        else
            this.title=title;
    }

    public boolean isBorrowed()
    {
        return this.borrowed;
    }

    public void markBorrowed()
    {
        if(this.borrowed)
            throw new IllegalStateException("Item is already borrowed");
        else
        this.borrowed=true;
    }
    public void markReturned()
    {
        if(!this.borrowed)
            throw new IllegalStateException("Item is not borrowed");
        this.borrowed=false;
    }

    public static int getTotalItemsCreated()
    {
        return totalItemsCreated;
    }

    public abstract int getLoanPeriodDays();
    public abstract String getType();

    public void displayInfo()
    {
        System.out.println(getId() + " | " + getTitle()
        + " | " + getType()
        + " | loan: " + getLoanPeriodDays() + " days"
        + " | " + (isBorrowed() ? "OUT" : "available"));
    }

}
