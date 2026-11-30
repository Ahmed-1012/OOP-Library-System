
package com.algo.library;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private String memberId;
    private String name;
    private int maxAllowed;
    private List<LibraryItem> borrowedItems;

    public Member(String memberId, String name, int maxAllowed)
    {
        if(name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be null or empty");

        if(maxAllowed <= 0)
            throw new IllegalArgumentException("maxAllowed must be greater than zero");

        this.memberId = memberId;
        this.name = name;
        this.maxAllowed = maxAllowed;
        this.borrowedItems = new ArrayList<>();
    }

    public String getMemberId()
    {
        return this.memberId;
    }

    public void setMemberId(String memberId)
    {
        this.memberId = memberId;
    }

    public String getName()
    {
        return this.name;
    }

    public void setName(String name)
    {
        if(name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be null or empty");

        this.name = name;
    }

    public int getMaxAllowed()
    {
        return this.maxAllowed;
    }

    public void setMaxAllowed(int maxAllowed)
    {
        if(maxAllowed <= 0)
            throw new IllegalArgumentException("maxAllowed must be greater than zero");

        if(maxAllowed < borrowedItems.size())
            throw new IllegalArgumentException("maxAllowed cannot be less than current borrowed items");

        this.maxAllowed = maxAllowed;
    }

    public List<LibraryItem> getBorrowedItems()
    {
        return new ArrayList<>(borrowedItems);
    }

    public int getBorrowedCount()
    {
        return borrowedItems.size();
    }

    public boolean canBorrowMore()
    {
        return borrowedItems.size() < maxAllowed;
    }

    void addBorrowedItem(LibraryItem item)
    {
        if(item == null)
            throw new IllegalArgumentException("Item cannot be null");

        if(!canBorrowMore())
            throw new IllegalStateException("Member reached borrowing limit");

        if(borrowedItems.contains(item))
            throw new IllegalStateException("Item already exists in member's borrowed list");

        borrowedItems.add(item);
    }

    void removeBorrowedItem(LibraryItem item)
    {
        if(!borrowedItems.remove(item))
            throw new IllegalStateException("Item not found in member's borrowed list");
    }
}
