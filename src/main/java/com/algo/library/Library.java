
package com.algo.library;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Library {

    private Map<String,LibraryItem>catalog;
    private Map<String,Member>members;
    private Set<String>borrowedIds;

    public Library()
    {
        this.catalog = new HashMap<>();
        this.members = new HashMap<>();
        this.borrowedIds = new HashSet<>();
    }

    public void addItem(LibraryItem item)
    {
        if(item == null)
            throw new IllegalArgumentException("Item cannot be null");
        if(catalog.containsKey(item.getId()))
            throw new IllegalArgumentException("Item already exists");

        catalog.put(item.getId(), item);
    }

    public void addMember(Member m)
    {
        if(m == null)
            throw new IllegalArgumentException("Member cannot be null");
        if(members.containsKey(m.getMemberId()))
            throw new IllegalArgumentException("Member already exists");

        members.put(m.getMemberId(), m);
    }

    public void borrowItem(String memberId, String itemId)
    throws LibraryException
    {
        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if(member == null)
            throw new LibraryException("Member does not exist");

        if(item == null)
            throw new LibraryException("Item does not exist");

        if(item.isBorrowed() || borrowedIds.contains(itemId))
            throw new LibraryException("Item is already borrowed");

        if(!member.canBorrowMore())
            throw new LibraryException("Member reached borrowing limit");

        if(member.getBorrowedItems().contains(item))
            throw new LibraryException("Member already holds this item");

        item.markBorrowed();
        member.addBorrowedItem(item);
        borrowedIds.add(itemId);
    }

    public void returnItem(String memberId, String itemId)
    throws LibraryException
    {
        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);
        if(member == null)
            throw new LibraryException("Member does not exist");
        if(item == null)
            throw new LibraryException("Item does not exist");
        if(!member.getBorrowedItems().contains(item))
            throw new LibraryException("This member does not hold this item");
        if(!item.isBorrowed() || !borrowedIds.contains(itemId))
            throw new LibraryException("Item borrowing records are inconsistent");

        item.markReturned();
        member.removeBorrowedItem(item);
        borrowedIds.remove(itemId);
    }

    public void listCatalog()
    {
        if(catalog.isEmpty())
        {
            System.out.println("The catalog is empty.");
            return;
        }
        for(LibraryItem item : catalog.values())
        {
            item.displayInfo();
        }
    }

    public void searchItemByTitle(String title)
    {
        if(title == null || title.isBlank())
            throw new IllegalArgumentException("Search title cannot be empty");
        boolean found = false;

        for(LibraryItem item : catalog.values())
        {
            if(item.getTitle().toLowerCase().contains(title.trim().toLowerCase()))
            {
                item.displayInfo();
                found = true;
            }
        }
        if(!found)
            System.out.println("No items found matching: " + title);
    }

    public void listAvailableItems()
    {
        boolean found = false;
        for(LibraryItem item : catalog.values())
        {
            if(!item.isBorrowed())
            {
                item.displayInfo();
                found = true;
            }
        }
        if(!found)
            System.out.println("No available items.");
    }

    public void printReport()
    {
        int totalItems = catalog.size();
        int currentlyBorrowed = borrowedIds.size();

        Map<String, Integer> typeCounts = new TreeMap<>();
        Map<String, String> borrowedBy = new TreeMap<>();

        for(LibraryItem item : catalog.values())
        {
            String type = item.getType();
            typeCounts.put(type, typeCounts.getOrDefault(type, 0) + 1);
        }
        for(Member member : members.values())
        {
            for(LibraryItem item : member.getBorrowedItems())
            {
                borrowedBy.put(item.getId(), member.getMemberId());
            }
        }

        System.out.println("\n========== LIBRARY REPORT ==========");
        System.out.println("Total items     : "+totalItems);
        System.out.println("Currently out   : "+currentlyBorrowed);
        System.out.println("Borrowed items  : "+borrowedBy);
        System.out.println("Items by type   : "+typeCounts);
        System.out.println("Total created   : "+LibraryItem.getTotalItemsCreated());
        System.out.println("====================================");
    }
}
