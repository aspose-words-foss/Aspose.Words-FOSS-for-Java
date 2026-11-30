// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 01/12/2013 by Konstantin Kornilov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.Map;
import java.util.Iterator;
import com.aspose.SortedStringListGeneric;


/**
 * A collection of individual bookmarks outline level.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-bookmarks/">
 * Working with Bookmarks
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
 * Key is a case-insensitive string bookmark name. Value is a int bookmark outline level.
 * </p>
 * <p>
 * Bookmark outline level may be a value from 0 to 9. Specify 0 and Word bookmark will not be displayed in the document outline. Specify 1 and Word bookmark will be displayed in the document outline at level 1; 2 for level 2 and so on.
 * </p>
 * </p>
 */
public class BookmarksOutlineLevelCollection implements Iterable<Map.Entry<String, Integer>>
{
    /**
     * Gets the number of elements contained in the collection.
     *
     * @return The number of elements contained in the collection.
     */
    public int getCount() { return mItems.getCount(); }

    /**
     * <overloads>
     * Provides access to the collection items.
     * </overloads>
     * Gets or a sets a bookmark outline level by the bookmark name.
     *
     * @param name Case-insensitive name of the bookmark.
     * @return The outline level of the bookmark. Valid range is 0 to 9.
     */
    public int get(String name) { return mItems.get(name); }
    /**
     * <overloads>
     * Provides access to the collection items.
     * </overloads>
     * Gets or a sets a bookmark outline level by the bookmark name.
     *
     * @param name Case-insensitive name of the bookmark.
     * @param value The outline level of the bookmark. Valid range is 0 to 9.
     */
    public void set(String name, int value)
    {
        if ((value < 0) || (value > 9))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        mItems.set(name, value);
    }


    /**
     * Gets a bookmark outline level at the specified index.
     *
     * @param index Zero-based index of the bookmark.
     * @return The outline level of the bookmark. Valid range is 0 to 9.
     */
    public int get(int index) { return mItems.getValues().get(index); }
    /**
     * Sets a bookmark outline level at the specified index.
     *
     * @param index Zero-based index of the bookmark.
     * @param value The outline level of the bookmark. Valid range is 0 to 9.
     */
    public void set(int index, int value)
    {
        if ((value < 0) || (value > 9))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        String key = mItems.getKeys().get(index);
        mItems.set(key, value);
    }

    /**
     * Adds a bookmark to the collection.
     *
     * @param name The case-insensitive name of the bookmark to add.
     * @param outlineLevel The outline level of the bookmark. Valid range is 0 to 9.
     */
    public void add(String name, int outlineLevel)
    {
        if ((outlineLevel < 0) || (outlineLevel > 9))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "outlineLevel");

        mItems.add(name, outlineLevel);
    }

    /**
     * Determines whether the collection contains a bookmark with the given name.
     *
     * @param name Case-insensitive name of the bookmark to locate.
     * @return {@code true} if item is found in the collection; otherwise, {@code false}.
     */
    public boolean contains(String name)
    {
        return mItems.containsKey(name);
    }

    /**
     * Returns the zero-based index of the specified bookmark in the collection.
     *
     * @param name The case-insensitive name of the bookmark.
     * @return The zero based index. Negative value if not found.
     */
    public int indexOfKey(String name)
    {
        return mItems.indexOfKey(name);
    }

    /**
     * Removes a bookmark with the specified name from the collection.
     *
     * @param name The case-insensitive name of the bookmark.
     */
    public void remove(String name)
    {
        mItems.remove(name);
    }

    /**
     * Removes a bookmark at the specified index.
     *
     * @param index The zero based index.
     */
    public void removeAt(int index)
    {
        mItems.removeAt(index);
    }

    /**
     * Removes all elements from the collection.
     */
    public void clear()
    {
        mItems.clear();
    }

    /**
     * Returns an iterator object that can be used to iterate over all items in the collection.
     */
    public Iterator<Map.Entry<String, Integer>> iterator()
    {
        return mItems.iterator();
    }

    /// <summary>
    /// Returns an <ms>enumerator</ms><java>iterator</java><cpp>enumerator</cpp> object that can be used to iterate over all items in the collection.
    /// </summary>
    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    private /*final*/ SortedStringListGeneric<Integer> mItems = new SortedStringListGeneric<Integer>(false);
}

