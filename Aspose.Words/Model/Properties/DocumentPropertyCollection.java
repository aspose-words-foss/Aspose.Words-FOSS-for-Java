// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 16/08/2005 by Roman Korchagin
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import com.aspose.DictionaryExtension;
import java.util.Iterator;
import java.util.Map;
import com.aspose.SortedStringListGeneric;


/**
 * Base class for {@link com.aspose.words.BuiltInDocumentProperties} and {@link com.aspose.words.CustomDocumentProperties} collections.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/work-with-document-properties/">
 * Work with Document Properties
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
 * The names of the properties are case-insensitive.
 * </p>
 * <p>
 * The properties in the collection are sorted alphabetically by name.
 * </p>
 * </p>
 *
 * @see com.aspose.words.BuiltInDocumentProperties
 * @see com.aspose.words.CustomDocumentProperties
 */
public abstract class DocumentPropertyCollection implements Iterable<DocumentProperty>
{
     /// <summary>
    /// Ctor.
    /// </summary>
    DocumentPropertyCollection()
    {
    }

    /**
     * Gets number of items in the collection.
     *
     * @return Number of items in the collection.
     */
    public int getCount() { return mItems.getCount(); }

    /**
     * <overloads>
     * Provides access to the collection items.
     * </overloads>
     * Returns a {@link com.aspose.words.DocumentProperty} object by the name of the property.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Returns {@code null} if a property with the specified name is not found.
     * </p>
     * </p>
     *
     * @param name The case-insensitive name of the property to retrieve.
     * @return The corresponding {@link com.aspose.words.DocumentProperty} value.
     */
    public /*virtual*/ DocumentProperty get(String name)
    {
        ArgumentUtil.checkHasChars(name, "name");
        return DictionaryExtension.getValueOrNull(mItems, name);
    }


    /**
     * Returns a {@link com.aspose.words.DocumentProperty} object by index.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * <b>Note: </b> In Java this method is slow because iterates over all nodes.
     * </p>
     * </p>
     *
     * @param index Zero-based index of the {@link com.aspose.words.DocumentProperty} to retrieve.
     * @return A {@link com.aspose.words.DocumentProperty} object by index.
     */
    public DocumentProperty get(int index) { return mItems.getByIndex(index); }

    /**
     * Returns an iterator object that can be used to iterate over all items in the collection.
     */
    public Iterator<DocumentProperty> iterator()
    {
        // RK This was originally implemented as iterator over items, not over dictionary entries
        // and has to stay that way to avoid breaking customers' code.
        return mItems.getValues().iterator();
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /// <summary>
    /// Adds new property to the collection or returns existing property if one with specified name already exists.
    /// Throws if <paramref name="name"/> is empty [OR] <paramref name="value"/> is <c>null</c>.
    /// </summary>
    /// <param name="name">Name of added property.</param>
    /// <param name="value">Value of added property.</param>
    /// <returns>Added property.</returns>
    /// <remarks>
    /// Compare the method with <see cref="Add"/>.
    /// </remarks>
    DocumentProperty addSafe(String name, Object value)
    {
        ArgumentUtil.checkHasChars(name, "name");
        ArgumentUtil.checkNotNull(value, "value");

        DocumentProperty property = DictionaryExtension.getValueOrNull(mItems, name);
        return (property != null) ? property : add(name, value);
    }

    /// <summary>
    /// Adds new property to the collection. Throws if <paramref name="name"/> is empty [OR]
    /// <paramref name="value"/> is <c>null</c> [OR] property with specified name already exists.
    /// </summary>
    /// <param name="name">Name of added property.</param>
    /// <param name="value">Value of added property.</param>
    /// <returns>Added property.</returns>
    /// <remarks>
    /// Compare the method with <see cref="AddSafe"/>.
    /// </remarks>
    DocumentProperty add(String name, Object value)
    {
        ArgumentUtil.checkHasChars(name, "name");
        ArgumentUtil.checkNotNull(value, "value");

        DocumentProperty property = new DocumentProperty(name, value);
        mItems.add(name, property);

        return property;
    }

    /**
     * Returns {@code true} if a property with the specified name exists in the collection.
     *
     * @param name The case-insensitive name of the property.
     * @return {@code true} if the property exists in the collection; {@code false} otherwise.
     */
    public boolean contains(String name)
    {
        return mItems.containsKey(name);
    }

    /**
     * Gets the index of a property by name.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * <b>Note: </b> In Java this method is slow because iterates over all nodes.
     * </p>
     * </p>
     *
     * @param name The case-insensitive name of the property.
     * @return The zero based index. Negative value if not found.
     */
    public int indexOf(String name)
    {
        return mItems.indexOfKey(name);
    }

    /**
     * Removes a property with the specified name from the collection.
     *
     * @param name The case-insensitive name of the property.
     */
    public void remove(String name)
    {
        ArgumentUtil.checkHasChars(name, "name");
        mItems.remove(name);
    }

    /**
     * Removes a property at the specified index.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * <b>Note: </b> In Java this method is slow because iterates over all nodes.
     * </p>
     * </p>
     *
     * @param index The zero based index.
     */
    public void removeAt(int index)
    {
        mItems.removeAt(index);
    }

    /**
     * Removes all properties from the collection.
     */
    public void clear()
    {
        mItems.clear();
    }

    /// <summary>
    /// Makes a copy of the object.
    /// </summary>
    DocumentPropertyCollection deepClone()
    {
        DocumentPropertyCollection lhs = create();

        for (Map.Entry<String, DocumentProperty> item : (Iterable<Map.Entry<String, DocumentProperty>>) mItems)
        {
            DocumentProperty property = item.getValue();
            lhs.mItems.add(item.getKey(), property.deepClone());
        }

        return lhs;
    }

    /// <summary>
    /// Virtual constructor. Creates empty collection of the same type as object whose method was called.
    /// Used as part of <see cref="Clone"/> operation.
    /// </summary>
    /// <remarks>
    /// This method should be internal AND protected but there is no such modifier in C# and it's more important
    /// to hide it from end user than from other classes in the assembly. So it's marked as internal.
    /// </remarks>
    abstract DocumentPropertyCollection create();

    private /*final*/ SortedStringListGeneric<DocumentProperty> mItems = new SortedStringListGeneric<DocumentProperty>(false);
}

