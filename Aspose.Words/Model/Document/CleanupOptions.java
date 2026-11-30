// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 24/05/2017 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Allows to specify options for document cleaning.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/clean-up-a-document/">
 * Clean Up a Document
 * </a>
 *  documentation article.
 * </p>
 */
public class CleanupOptions
{
    /**
     * Specifies whether unused styles should be removed from document. Default value is {@code true}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getUnusedStyles() { return mUnusedStyles; }
    /**
     * Specifies whether unused styles should be removed from document. Default value is {@code true}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setUnusedStyles(boolean value) { mUnusedStyles = value; }

    /**
     * Specifies whether unused list and list definitions should be removed from document. Default value is {@code true}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getUnusedLists() { return mUnusedLists; }
    /**
     * Specifies whether unused list and list definitions should be removed from document. Default value is {@code true}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setUnusedLists(boolean value) { mUnusedLists = value; }

    /**
     * Gets/sets a flag indicating whether duplicate styles should be removed from document. Default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getDuplicateStyle() { return mDuplicateStyle; }
    /**
     * Gets/sets a flag indicating whether duplicate styles should be removed from document. Default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setDuplicateStyle(boolean value) { mDuplicateStyle = value; }

    /**
     * Specifies that unused {@link com.aspose.words.Style#getBuiltIn()} styles should be removed from document.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getUnusedBuiltinStyles() { return mUnusedBuiltinStyles; }
    /**
     * Specifies that unused {@link com.aspose.words.Style#getBuiltIn()} styles should be removed from document.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setUnusedBuiltinStyles(boolean value) { mUnusedBuiltinStyles = value; }

    private boolean mUnusedLists = true;
    private boolean mUnusedStyles = true;
    private boolean mDuplicateStyle = false;
    private boolean mUnusedBuiltinStyles = false;
}

