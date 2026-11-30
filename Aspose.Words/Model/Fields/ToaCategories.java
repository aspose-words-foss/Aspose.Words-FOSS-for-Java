// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 04/04/2017 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.IntToObjDictionary;


/**
 * Represents a table of authorities categories.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 */
public class ToaCategories
{

    public ToaCategories()
    {
        mCategoryNames.set(1, "Cases");
        mCategoryNames.set(2, "Statutes");
        mCategoryNames.set(3, "Other Authorities");
        mCategoryNames.set(4, "Rules");
        mCategoryNames.set(5, "Treatises");
        mCategoryNames.set(6, "Regulations");
        mCategoryNames.set(7, "Constitutional Provisions");
    }

    /**
     * Gets the default table of authorities categories.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Use the {@link com.aspose.words.FieldOptions#getToaCategories()} / {@link com.aspose.words.FieldOptions#setToaCategories(com.aspose.words.ToaCategories)} property to specify table of authorities categories for a single document.
     * </p>
     *
     * @return The default table of authorities categories.
     */
    public static ToaCategories getDefaultCategories() { return mDefaultCategories; };

    private static ToaCategories mDefaultCategories;

    /**
     * Gets the category heading by category number.
     *
     * @return The category heading by category number.
     */
    public String get(int number)
    {
        String categoryName = mCategoryNames.get(number);
        return categoryName != null
            ? categoryName
            : Integer.toString(number);
    }
    /**
     * Sets the category heading by category number.
     *
     * @param value The category heading by category number.
     */
    public void set(int number, String value) { mCategoryNames.set(number, value); }

    private /*final*/ IntToObjDictionary<String> mCategoryNames = new IntToObjDictionary<String>();
    static/* ToaCategories()*/
    {
        mDefaultCategories = new ToaCategories();
    }
}

