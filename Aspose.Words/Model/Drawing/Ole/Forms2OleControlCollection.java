// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 08/10/2015 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.Iterator;
import com.aspose.ms.System.Collections.msArrayList;
import java.util.ArrayList;


/**
 * Represents collection of {@link com.aspose.words.Forms2OleControl} objects.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-ole-objects/">
 * Working with Ole Objects
 * </a>
 *  documentation article.
 * </p>
 */
public class Forms2OleControlCollection implements Iterable<Forms2OleControl>
{
    /**
     * Gets enumerator.
     */
    public Iterator<Forms2OleControl> iterator()
    {
        return mItems.iterator();
    }

    /// <summary>
    /// Gets enumerator.
    /// </summary>
    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /// <summary>
    /// Adds a specified control to the collection.
    /// </summary>
    Forms2OleControl add(Forms2OleControl control)
    {
        msArrayList.add(mItems, control);
        return control;
    }

    /**
     * Gets {@link com.aspose.words.Forms2OleControl} object at a specified index.
     *
     * @return {@link com.aspose.words.Forms2OleControl} object at a specified index.
     */
    public Forms2OleControl get(int index) { return mItems.get(index); }

    /**
     * Gets count of objects in the collection.
     *
     * @return Count of objects in the collection.
     */
    public int getCount() { return mItems.size(); }

    /// <summary>
    /// Gets an internal list of the items.
    /// </summary>
    ArrayList<Forms2OleControl> getItems() { return mItems; }

    private /*final*/ ArrayList<Forms2OleControl> mItems = new ArrayList<Forms2OleControl>();
}

