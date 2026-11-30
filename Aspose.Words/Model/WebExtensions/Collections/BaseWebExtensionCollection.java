// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 09/10/2019 by Dmitry Sokolov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Collections.msArrayList;
import java.util.Iterator;
import java.util.ArrayList;


/**
 * Base class for {@link com.aspose.words.TaskPaneCollection}, {@link com.aspose.words.WebExtensionBindingCollection}, {@link com.aspose.words.WebExtensionPropertyCollection} and {@link com.aspose.words.WebExtensionReferenceCollection} collections.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/work-with-office-add-ins/">
 * Work with Office Add-ins
 * </a>
 *  documentation article.
 * </p>
 *
 * @param <T> Type of a collection item.
 */
public abstract class BaseWebExtensionCollection<T extends Object> implements Iterable<T>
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
    public T get(int index)
    {
        return mItems.get(index);
    }
    /**
     * Sets an item at the specified index.
     *
     * @param index Zero-based index of the item.
     * @param value An item at the specified index.
     */
    public void set(int index, T value)
    {
        mItems.set(index, value);
    }

    /// <summary>
    /// Adds specified item to the collection.
    /// </summary>
    /// <param name="item">Item for adding.</param>
    public void add(T item)
    {
        if (item == null)
            throw new NullPointerException("Value cannot be null.\r\nParameter name: " + "item");

        msArrayList.add(mItems, item);
    }

    /**
     * Removes all elements from the collection.
     */
    public void clear()
    {
        mItems.clear();
    }

    /**
     * Removes the item at the specified index from the collection.
     *
     * @param index The zero-based index of the collection item.
     */
    public void remove(int index)
    {
        mItems.remove(index);
    }

    /// <summary>
    /// Gets first element from the collection or null when it is not exist.
    /// </summary>
    T getFirst() { return (mItems.size() > 0) ? mItems.get(0) : null; }

    /// <summary>
    /// Gets last element from the collection or null when it is not exist.
    /// </summary>
    T getLast() { return (mItems.size() > 0) ? mItems.get(mItems.size() - 1) : null; }

    //>>>>>>>> #region   IEnumerable<TaskPane>

    /**
     * Returns an enumerator that can iterate through a collection.
     *
     * @return
     */
    public Iterator<T> iterator()
    {
        return mItems.iterator();
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    //<<<<<<<< #endregion   IEnumerable<TaskPane>

    /// <summary>
    /// Container for collection items.
    /// </summary>
    private /*final*/ ArrayList<T> mItems = new ArrayList<T>();
}

