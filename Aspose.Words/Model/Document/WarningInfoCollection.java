// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 01/09/2011 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.Iterator;
import com.aspose.ms.System.Collections.msArrayList;
import java.util.ArrayList;


/**
 * Represents a typed collection of {@link com.aspose.words.WarningInfo} objects.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/programming-with-documents/">
 * Programming with Documents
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
 * You can use this collection object as the simplest form of {@link com.aspose.words.IWarningCallback} implementation to gather all warnings that Aspose.Words generates during a load or save operation. Create an instance of this class and assign it to the {@link com.aspose.words.LoadOptions#getWarningCallback()} / {@link com.aspose.words.LoadOptions#setWarningCallback(com.aspose.words.IWarningCallback)} or {@link com.aspose.words.DocumentBase#getWarningCallback()} / {@link com.aspose.words.DocumentBase#setWarningCallback(com.aspose.words.IWarningCallback)} property.
 * </p>
 * </p>
 *
 * @see com.aspose.words.WarningInfo
 * @see com.aspose.words.IWarningCallback
 */
public class WarningInfoCollection implements IWarningCallback, Iterable<WarningInfo>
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
    public WarningInfo get(int index) { return mItems.get(index); }

    /**
     * Returns an iterator object that can be used to iterate over all items in the collection.
     */
    public Iterator<WarningInfo> iterator()
    {
        return mItems.iterator();
    }

    /// <summary>
    /// Returns an <ms>enumerator</ms><java>iterator</java><cpp>enumerator</cpp> object that can be used to iterate over all items in the collection.
    /// </summary>
    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /**
     * Removes all elements from the collection.
     */
    public void clear()
    {
        mItems.clear();
    }

    /**
     * Implements the {@link com.aspose.words.IWarningCallback} interface. Adds a warning to this collection.
     */
    public void warning(WarningInfo info)
    {
        msArrayList.add(mItems, info);
    }

    private /*final*/ ArrayList<WarningInfo> mItems = new ArrayList<WarningInfo>();
}

