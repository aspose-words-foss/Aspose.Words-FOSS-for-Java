// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 31/08/2010 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.Iterator;
import com.aspose.ms.System.Collections.msArrayList;
import java.util.ArrayList;


/**
 * Represents a collection of instances of the {@link com.aspose.words.Frameset} class.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/programming-with-documents/">
 * Programming with Documents
 * </a>
 *  documentation article.
 * </p>
 */
public class FramesetCollection implements Iterable<Frameset>
{
    /**
     * Gets the number of frames or frames pages contained in the collection.
     *
     * @return The number of frames or frames pages contained in the collection.
     */
    public int getCount() { return mItems.size(); }

    /**
     * Gets a frame or frames page at the specified index.
     *
     * @return A frame or frames page at the specified index.
     */
    public Frameset get(int index) { return mItems.get(index); }

    /**
     * Returns an enumerator that iterates through the collection.
     */
    public Iterator<Frameset> iterator()
    {
        return mItems.iterator();
    }

    /// <summary>
    /// Returns a dictionary <ms>enumerator</ms><java>iterator</java><cpp>enumerator</cpp> object that can be used to iterate over all items in the collection.
    /// </summary>
    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /// <summary>
    /// Adds Frame object to collection.
    /// </summary>
    /// <param name="frame"></param>
    void add(Frameset frame)
    {
        msArrayList.add(mItems, frame);
    }

    private /*final*/ ArrayList<Frameset> mItems = new ArrayList<Frameset>();
}

