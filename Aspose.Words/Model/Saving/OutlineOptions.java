// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 01/12/2013 by Konstantin Kornilov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Allows to specify outline options.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/save-a-document/">
 * Save a Document
 * </a>
 *  documentation article.
 * </p>
 */
public class OutlineOptions
{
    /**
     * <p>
     * Gets or sets a value determining whether or not to create missing outline levels when the document is exported.
     * </p>
     * <p>
     * Default value for this property is {@code false}.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getCreateMissingOutlineLevels() { return mCreateMissingOutlineLevels; }
    /**
     * <p>
     * Gets or sets a value determining whether or not to create missing outline levels when the document is exported.
     * </p>
     * <p>
     * Default value for this property is {@code false}.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setCreateMissingOutlineLevels(boolean value) { mCreateMissingOutlineLevels = value; }


    /**
     * Specifies how many levels of headings (paragraphs formatted with the Heading styles) to include in the document outline.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Specify 0 for no headings in the outline; specify 1 for one level of headings in the outline and so on.
     * </p>
     * <p>
     * Default is 0. Valid range is 0 to 9.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getHeadingsOutlineLevels() { return mHeadingsOutlineLevels; }
    /**
     * Specifies how many levels of headings (paragraphs formatted with the Heading styles) to include in the document outline.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Specify 0 for no headings in the outline; specify 1 for one level of headings in the outline and so on.
     * </p>
     * <p>
     * Default is 0. Valid range is 0 to 9.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setHeadingsOutlineLevels(int value)
    {
        if ((value < 0) || (value > 9))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        mHeadingsOutlineLevels = value;
    }

    /**
     * Specifies how many levels in the document outline to show expanded when the file is viewed.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Note that this options will not work when saving to XPS.
     * </p>
     * <p>
     * Specify 0 and the document outline will be collapsed; specify 1 and the first level items in the outline will be expanded and so on.
     * </p>
     * <p>
     * Default is 0. Valid range is 0 to 9.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getExpandedOutlineLevels() { return mExpandedOutlineLevels; }
    /**
     * Specifies how many levels in the document outline to show expanded when the file is viewed.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Note that this options will not work when saving to XPS.
     * </p>
     * <p>
     * Specify 0 and the document outline will be collapsed; specify 1 and the first level items in the outline will be expanded and so on.
     * </p>
     * <p>
     * Default is 0. Valid range is 0 to 9.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setExpandedOutlineLevels(int value)
    {
        if ((value < 0) || (value > 9))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        mExpandedOutlineLevels = value;
    }

    /**
     * Specifies the default level in the document outline at which to display Word bookmarks.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Individual bookmarks level could be specified using {@link com.aspose.words.OutlineOptions#getBookmarksOutlineLevels()} property.
     * </p>
     * <p>
     * Specify 0 and Word bookmarks will not be displayed in the document outline. Specify 1 and Word bookmarks will be displayed in the document outline at level 1; 2 for level 2 and so on.
     * </p>
     * <p>
     * Default is 0. Valid range is 0 to 9.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getDefaultBookmarksOutlineLevel() { return mDefaultBookmarksOutlineLevel; }
    /**
     * Specifies the default level in the document outline at which to display Word bookmarks.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Individual bookmarks level could be specified using {@link com.aspose.words.OutlineOptions#getBookmarksOutlineLevels()} property.
     * </p>
     * <p>
     * Specify 0 and Word bookmarks will not be displayed in the document outline. Specify 1 and Word bookmarks will be displayed in the document outline at level 1; 2 for level 2 and so on.
     * </p>
     * <p>
     * Default is 0. Valid range is 0 to 9.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setDefaultBookmarksOutlineLevel(int value)
    {
        if ((value < 0) || (value > 9))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        mDefaultBookmarksOutlineLevel = value;
    }

    /**
     * Allows to specify individual bookmarks outline level.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If bookmark level is not specified in this collection then {@link com.aspose.words.OutlineOptions#getDefaultBookmarksOutlineLevel()} / {@link com.aspose.words.OutlineOptions#setDefaultBookmarksOutlineLevel(int)} value is used.
     * </p>
     * </p>
     *
     * @return The corresponding {@link com.aspose.words.BookmarksOutlineLevelCollection} value.
     */
    public BookmarksOutlineLevelCollection getBookmarksOutlineLevels() { return mBookmarksOutlineLevels; }

    /**
     * Specifies whether or not to create outlines for headings (paragraphs formatted with the Heading styles) inside tables.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getCreateOutlinesForHeadingsInTables() { return mCreateHeadingOutlinesFromTables; }
    /**
     * Specifies whether or not to create outlines for headings (paragraphs formatted with the Heading styles) inside tables.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setCreateOutlinesForHeadingsInTables(boolean value) { mCreateHeadingOutlinesFromTables = value; }

    private int mHeadingsOutlineLevels;
    private int mExpandedOutlineLevels;
    private int mDefaultBookmarksOutlineLevel;
    private /*final*/ BookmarksOutlineLevelCollection mBookmarksOutlineLevels = new BookmarksOutlineLevelCollection();
    private boolean mCreateMissingOutlineLevels;
    private boolean mCreateHeadingOutlinesFromTables;
}

