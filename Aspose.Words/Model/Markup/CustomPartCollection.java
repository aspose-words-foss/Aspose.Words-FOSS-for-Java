// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 03/05/2010 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.Iterator;
import com.aspose.ms.System.Collections.msArrayList;
import java.util.ArrayList;


/**
 * Represents a collection of {@link com.aspose.words.CustomPart} objects.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-content-control-sdt/">
 * Structured Document Tags or Content Control
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * You do not normally need to create instances of this class. You access custom parts related to the OOXML package via the {@link com.aspose.words.Document#getPackageCustomParts()} / {@link com.aspose.words.Document#setPackageCustomParts(com.aspose.words.CustomPartCollection)} property.
 * </p>
 * </p>
 *
 * @see com.aspose.words.CustomPart
 * @see com.aspose.words.Document#getPackageCustomParts()
 * @see com.aspose.words.Document#setPackageCustomParts(com.aspose.words.CustomPartCollection)
 */
public class CustomPartCollection implements Iterable<CustomPart>
{
    /**
     * Gets the number of elements contained in the collection.
     *
     * @return The number of elements contained in the collection.
     */
    public int getCount() { return mItems.size(); }

    /**
     * Gets an item at the specified index.
     *
     * @param index Zero-based index of the item.
     * @return An item at the specified index.
     */
    public CustomPart get(int index) { return mItems.get(index); }
    /**
     * Sets an item at the specified index.
     *
     * @param index Zero-based index of the item.
     * @param value An item at the specified index.
     */
    public void set(int index, CustomPart value) { mItems.set(index, value); }

    /**
     * Returns an iterator object that can be used to iterate over all items in the collection.
     */
    public Iterator<CustomPart> iterator()
    {
        return mItems.iterator();
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /**
     * Adds an item to the collection.
     *
     * @param part The item to add.
     */
    public void add(CustomPart part)
    {
        msArrayList.add(mItems, part);
    }

    /**
     * Removes an item at the specified index.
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

    /**
     * Makes a deep copy of this collection and its items.
     */
    public CustomPartCollection deepClone()
    {
        // We don't have derived classes therefore we simply create a new object, don't memberwise clone.
        CustomPartCollection lhs = new CustomPartCollection();

        for (CustomPart item : mItems)
            lhs.add(item.deepClone());

        return lhs;
    }

    private /*final*/ ArrayList<CustomPart> mItems = new ArrayList<CustomPart>();
}

