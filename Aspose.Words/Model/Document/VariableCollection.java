// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 12/08/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.Map;
import com.aspose.ArgumentUtil;
import com.aspose.StringUtil;
import java.util.Iterator;
import com.aspose.SortedStringListGeneric;


/**
 * A collection of document variables.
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
 * Variable names and values are strings.
 * </p>
 * <p>
 * Variable names are case-insensitive.
 * </p>
 * </p>
 */
public class VariableCollection implements Iterable<Map.Entry<String, String>>
{
    VariableCollection()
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
     * Gets or a sets a document variable by the case-insensitive name. {@code null} values are not allowed as a right hand side of the assignment and will be replaced by empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String get(String name)
    {
        ArgumentUtil.checkHasChars(name, "name");
        return mItems.getSafe(name,"");
    }
    /**
     * <overloads>
     * Provides access to the collection items.
     * </overloads>
     * Gets or a sets a document variable by the case-insensitive name. {@code null} values are not allowed as a right hand side of the assignment and will be replaced by empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void set(String name, String value)
    {
        ArgumentUtil.checkHasChars(name, "name");
        // andrnosk: WORDSNET-5100 If value is not null use value otherwise use empty string.
        mItems.set(name, StringUtil.hasChars(value) ? value : "");
    }


    /**
     * Gets a document variable at the specified index. {@code null} values are not allowed as a right hand side of the assignment and will be replaced by empty string.
     *
     * @param index Zero-based index of the document variable.
     * @return A document variable at the specified index.
     */
    public String get(int index)
    {
        return mItems.getValues().get(index);
    }
    // andrnosk: WORDSNET-5100 If value is not null use value otherwise use empty string.
    /**
     * Sets a document variable at the specified index. {@code null} values are not allowed as a right hand side of the assignment and will be replaced by empty string.
     *
     * @param index Zero-based index of the document variable.
     * @param value A document variable at the specified index.
     */
    public void set(int index, String value)
    {
        String key = mItems.getKeys().get(index);
        mItems.set(key, (StringUtil.hasChars(value))
            ? value
            : "");
    }

    /**
     * Returns an enumerator object that can be used to iterate over all variable in the collection.
     */
    public Iterator<Map.Entry<String, String>> iterator()
    {
        return mItems.iterator();
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /**
     * Adds a document variable to the collection.
     *
     * @param name The case-insensitive name of the variable to add.
     * @param value The value of the variable. The value cannot be {@code null}, if value is null empty string will be used instead.
     */
    public void add(String name, String value)
    {
        // RESILIENCY 16524 - The problem occurred because there is few variables with the same name in the document. 
        // andrnosk: WORDSNET-5100 If value is not null use value otherwise use empty string.
        mItems.set(name, StringUtil.hasChars(value) ? value : "");
    }

    /**
     * Determines whether the collection contains a document variable with the given name.
     *
     * @param name Case-insensitive name of the document variable to locate.
     * @return {@code true} if item is found in the collection; otherwise, {@code false}.
     */
    public boolean contains(String name)
    {
        return mItems.containsKey(name);
    }

    /**
     * Returns the zero-based index of the specified document variable in the collection.
     *
     * @param name The case-insensitive name of the variable.
     * @return The zero based index. Negative value if not found.
     */
    public int indexOfKey(String name)
    {
        return mItems.indexOfKey(name);
    }

    /**
     * Removes a document variable with the specified name from the collection.
     *
     * @param name The case-insensitive name of the variable.
     */
    public void remove(String name)
    {
        mItems.remove(name);
    }

    /**
     * Removes a document variable at the specified index.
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
    VariableCollection deepClone()
    {
        // We don't have derived classes therefore we simply create a new object, don't memberwise clone.
        VariableCollection lhs = new VariableCollection();

        for (Map.Entry<String, String> entry : this)
            lhs.add(entry.getKey(), entry.getValue());

        return lhs;
    }

    private /*final*/ SortedStringListGeneric<String> mItems = new SortedStringListGeneric<String>(false);
}

