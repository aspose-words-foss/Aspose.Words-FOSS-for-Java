// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 21/11/2005 by Roman Korchagin
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.Iterator;
import com.aspose.ArgumentUtil;
import com.aspose.ms.System.msString;
import java.util.ArrayList;



/**
 * A collection of strings that represent all the items in a drop-down form field.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 *
 * @see com.aspose.words.FormField
 * @see com.aspose.words.FormField#getDropDownItems()
 */
public class DropDownItemCollection implements Iterable<String>, IComplexAttr
{
    /// <summary>
    /// Don't need public ctor.
    /// </summary>
    DropDownItemCollection()
    {
    }

    /**
     * Gets the number of elements contained in the collection.
     *
     * @return The number of elements contained in the collection.
     */
    public int getCount() { return mItems.size(); }

    /**
     * Gets the element at the specified index.
     *
     * @return The element at the specified index.
     */
    public String get(int index) { return mItems.get(index); }
    /**
     * Sets the element at the specified index.
     *
     * @param value The element at the specified index.
     */
    public void set(int index, String value) { mItems.set(index, value); }

    /**
     * Returns an iterator object that can be used to iterate over all items in the collection.
     */
    public Iterator<String> iterator()
    {
        return mItems.iterator();
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /**
     * Adds a string to the end of the collection.
     *
     * @param value The string to add to the end of the collection.
     * @return <tt>
     * true
     * </tt>
     *  (as per the general contract of Collection.add).
     */
    public int add(String value)
    {
        int index = getCount();
        insert(index, value);
        return index;
    }

    /**
     * Determines whether the collection contains the specified value.
     *
     * @param value Case-sensitive value to locate.
     * @return {@code true} if the item is found in the collection; otherwise, {@code false}.
     */
    public boolean contains(String value)
    {
        return mItems.contains(value);
    }

    /**
     * Returns the zero-based index of the specified value in the collection.
     *
     * @param value The case-sensitive value to locate.
     * @return The zero based index. Negative value if not found.
     */
    public int indexOf(String value)
    {
        return mItems.indexOf(value);
    }

    /**
     * Inserts a string into the collection at the specified index.
     *
     * @param index The zero-based index at which value is inserted.
     * @param value The string to insert.
     */
    public void insert(int index, String value)
    {
        ArgumentUtil.checkNotNull(value, "value");

        if (getCount() >= MAX_ITEMS_COUNT)
            throw new IllegalStateException(msString.format(
                "There can be a maximum of {0} items in a dropdown form field.", MAX_ITEMS_COUNT));

        mItems.add(index, value);
    }

    /**
     * Removes the specified value from the collection.
     *
     * @param name The case-sensitive value to remove.
     */
    public void remove(String name)
    {
        mItems.remove(name);
    }

    /**
     * Removes a value at the specified index.
     *
     * @param index The zero based index.
     */
    public void removeAt(int index)
    {
        mItems.remove(index);
    }

    /**
     * Removes all elements from the collection.
     */
    public void clear()
    {
        mItems.clear();
    }

    DropDownItemCollection deepClone()
    {
        // We don't have derived classes therefore we simply create a new object, don't memberwise clone.
        DropDownItemCollection lhs = new DropDownItemCollection();

        for (String item : this)
            lhs.add(item);

        return lhs;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public 
    boolean /*IComplexAttr.*/isInheritedComplexAttr() { return false; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    
    public IComplexAttr /*IComplexAttr.*/deepCloneComplexAttr()
    {
        return deepClone();
    }

    /// <summary>
    /// Maximum number of drop down items MS Word allows.
    /// </summary>
    static final int MAX_ITEMS_COUNT = 25;

    private /*final*/ ArrayList<String> mItems = new ArrayList<String>();
}

