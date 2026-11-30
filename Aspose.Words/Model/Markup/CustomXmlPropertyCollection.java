// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 18/01/2008 by Roman Korchagin
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.DictionaryExtension;
import java.util.Iterator;
import com.aspose.SortedStringListGeneric;


/**
 * Represents a collection of custom XML attributes or smart tag properties.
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
 * Items are {@link com.aspose.words.CustomXmlProperty} objects.
 * </p>
 * </p>
 */
public class CustomXmlPropertyCollection implements Iterable<CustomXmlProperty>
{
    /// <summary>
    /// Don't need public ctor.
    /// </summary>
    CustomXmlPropertyCollection()
    {
    }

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
     * Gets a property with the specified name.
     *
     * @param name Case-sensitive name of the property to locate.
     * @return The corresponding {@link com.aspose.words.CustomXmlProperty} value.
     */
    public CustomXmlProperty get(String name) { return DictionaryExtension.getValueOrNull(mItems, name); }


    /**
     * Gets a property at the specified index.
     *
     * @param index Zero-based index of the property.
     * @return A property at the specified index.
     */
    public CustomXmlProperty get(int index) { return mItems.getByIndex(index); }

    /**
     * Returns an iterator object that can be used to iterate over all items in the collection.
     */
    public Iterator<CustomXmlProperty> iterator()
    {
        return mItems.getValues().iterator();
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /**
     * Adds a property to the collection.
     *
     * @param property The property to add.
     */
    public void add(CustomXmlProperty property)
    {
        mItems.add(property.getName(), property);
    }

    /// <summary>
    /// Adds a property to the collection. Replaces if the property with the given name already exists.
    /// Useful when loading documents.
    /// </summary>
    void addSafe(CustomXmlProperty property)
    {
        mItems.set(property.getName(), property);
    }

    /**
     * Determines whether the collection contains a property with the given name.
     *
     * @param name Case-sensitive name of the property to locate.
     * @return {@code true} if the item is found in the collection; otherwise, {@code false}.
     */
    public boolean contains(String name)
    {
        return mItems.containsKey(name);
    }

    /**
     * Returns the zero-based index of the specified property in the collection.
     *
     * @param name The case-sensitive name of the property.
     * @return The zero based index. Negative value if not found.
     */
    public int indexOfKey(String name)
    {
        return mItems.indexOfKey(name);
    }

    /**
     * Removes a property with the specified name from the collection.
     *
     * @param name The case-sensitive name of the property.
     */
    public void remove(String name)
    {
        mItems.remove(name);
    }

    /**
     * Removes a property at the specified index.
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

    /// <summary>
    /// Makes a deep copy of the collection.
    /// </summary>
    CustomXmlPropertyCollection deepClone()
    {
        // We don't have derived classes therefore we simply create a new object, don't memberwise clone.
        CustomXmlPropertyCollection lhs = new CustomXmlPropertyCollection();

        for (CustomXmlProperty property : this)
            lhs.add(property.deepClone());

        return lhs;
    }

    private /*final*/ SortedStringListGeneric<CustomXmlProperty> mItems = new SortedStringListGeneric<CustomXmlProperty>();
}

