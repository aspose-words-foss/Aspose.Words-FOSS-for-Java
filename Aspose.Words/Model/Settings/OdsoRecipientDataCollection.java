// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 05/10/2009 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import java.util.Iterator;
import com.aspose.ms.System.Collections.msArrayList;
import java.util.ArrayList;


/**
 * A typed collection of {@link com.aspose.words.OdsoRecipientData}
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/mail-merge-and-reporting/">
 * Mail Merge and Reporting
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * </p>
 *
 * @see com.aspose.words.OdsoRecipientData
 * @see com.aspose.words.Odso#getRecipientDatas()
 * @see com.aspose.words.Odso#setRecipientDatas(com.aspose.words.OdsoRecipientDataCollection)
 */
public class OdsoRecipientDataCollection implements Iterable<OdsoRecipientData>
{
    /**
     * Gets the number of elements contained in the collection.
     *
     * @return The number of elements contained in the collection.
     */
    public int getCount() { return mItems.size(); }

    /**
     * Gets an item in this collection.
     *
     * @return An item in this collection.
     */
    public OdsoRecipientData get(int index) { return mItems.get(index); }
    /**
     * Sets an item in this collection.
     *
     * @param value An item in this collection.
     */
    public void set(int index, OdsoRecipientData value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mItems.set(index, value);
    }

    /**
     * Returns an iterator object that can be used to iterate over all items in the collection.
     */
    public Iterator<OdsoRecipientData> iterator()
    {
        return mItems.iterator();
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /**
     * Adds an object to the end of this collection.
     *
     * @param value The object to add. Cannot be {@code null}.
     */
    public int add(OdsoRecipientData value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        msArrayList.add(mItems, value);
        return mItems.size() - 1;
    }

    /**
     * Removes all elements from this collection.
     */
    public void clear()
    {
        mItems.clear();
    }

    /**
     * Removes the element at the specified index.
     *
     * @param index The zero-based index of the element.
     */
    public void removeAt(int index)
    {
        mItems.remove(index);
    }

    private /*final*/ ArrayList<OdsoRecipientData> mItems = new ArrayList<OdsoRecipientData>();
}

