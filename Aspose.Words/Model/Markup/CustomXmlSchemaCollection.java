// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 26/08/2011 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.Iterator;
import java.util.ArrayList;
import com.aspose.ArgumentUtil;
import com.aspose.ms.System.Collections.msArrayList;


/**
 * A collection of strings that represent XML schemas that are associated with a custom XML part.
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
 * You do not create instances of this class. You access the collection of XML schemas of a custom XML part via the {@link com.aspose.words.CustomXmlPart#getSchemas()} property.
 * </p>
 * </p>
 *
 * @see com.aspose.words.CustomXmlPart
 * @see com.aspose.words.CustomXmlPart#getSchemas()
 */
public class CustomXmlSchemaCollection implements Iterable<String>
{
    /// <summary>
    /// Public ctor not needed.
    /// </summary>
    CustomXmlSchemaCollection()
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

    private /*final*/ ArrayList<String> mItems = new ArrayList<String>();

    /**
     * Adds an item to the collection.
     *
     * @param value The item to add.
     */
    public void add(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        msArrayList.add(mItems, value);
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

    /**
     * Makes a deep clone of this object.
     */
    public CustomXmlSchemaCollection deepClone()
    {
        // We don't have derived classes therefore we simply create a new object, don't memberwise clone.
        CustomXmlSchemaCollection lhs = new CustomXmlSchemaCollection();

        for (String item : this)
            lhs.add(item);

        return lhs;
    }
}

