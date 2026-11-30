// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 14/12/2014 by Ilya Navrotskiy

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Allows to specify various import options to format output.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-load-options/">
 * Specify Load Options
 * </a>
 *  documentation article.
 * </p>
 */
public class ImportFormatOptions
{
    /**
     * Gets a boolean value that specifies how styles will be imported when they have equal names in source and destination documents. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this option is <b>enabled</b>, the source style will be expanded into a direct attributes inside a destination document, if {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} importing mode is used.
     * </p>
     * <p>
     * When this option is <b>disabled</b>, the source style will be expanded only if it is numbered. Existing destination attributes will not be overridden, including lists.
     * </p>
     * </p>
     *
     * @return A boolean value that specifies how styles will be imported when they have equal names in source and destination documents.
     */
    public boolean getSmartStyleBehavior() { return mSmartStyleBehavior; };
    /**
     * Sets a boolean value that specifies how styles will be imported when they have equal names in source and destination documents. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this option is <b>enabled</b>, the source style will be expanded into a direct attributes inside a destination document, if {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} importing mode is used.
     * </p>
     * <p>
     * When this option is <b>disabled</b>, the source style will be expanded only if it is numbered. Existing destination attributes will not be overridden, including lists.
     * </p>
     * </p>
     *
     * @param value A boolean value that specifies how styles will be imported when they have equal names in source and destination documents.
     */
    public void setSmartStyleBehavior(boolean value) { mSmartStyleBehavior = value; };

    private boolean mSmartStyleBehavior;

    /**
     * Gets a boolean value that specifies how the numbering will be imported when it clashes in source and destination documents. The default value is {@code false}.
     *
     * @return A boolean value that specifies how the numbering will be imported when it clashes in source and destination documents.
     */
    public boolean getKeepSourceNumbering() { return mKeepSourceNumbering; };
    /**
     * Sets a boolean value that specifies how the numbering will be imported when it clashes in source and destination documents. The default value is {@code false}.
     *
     * @param value A boolean value that specifies how the numbering will be imported when it clashes in source and destination documents.
     */
    public void setKeepSourceNumbering(boolean value) { mKeepSourceNumbering = value; };

    private boolean mKeepSourceNumbering;

    /**
     * Gets a boolean value that specifies that source formatting of textboxes content ignored if {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode is used. The default value is {@code true}.
     *
     * @return A boolean value that specifies that source formatting of textboxes content ignored if {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode is used.
     */
    public boolean getIgnoreTextBoxes() { return mIgnoreTextBoxes; }
    /**
     * Sets a boolean value that specifies that source formatting of textboxes content ignored if {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode is used. The default value is {@code true}.
     *
     * @param value A boolean value that specifies that source formatting of textboxes content ignored if {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode is used.
     */
    public void setIgnoreTextBoxes(boolean value) { mIgnoreTextBoxes = value; }

    /**
     * Gets a boolean value that specifies that source formatting of headers/footers content ignored if {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode is used. The default value is {@code true}.
     *
     * @return A boolean value that specifies that source formatting of headers/footers content ignored if {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode is used.
     */
    public boolean getIgnoreHeaderFooter() { return mIgnoreHeaderFooter; }
    /**
     * Sets a boolean value that specifies that source formatting of headers/footers content ignored if {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode is used. The default value is {@code true}.
     *
     * @param value A boolean value that specifies that source formatting of headers/footers content ignored if {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode is used.
     */
    public void setIgnoreHeaderFooter(boolean value) { mIgnoreHeaderFooter = value; }

    /**
     * Gets a boolean value that specifies whether pasted lists will be merged with surrounding lists. The default value is {@code false}.
     *
     * @return A boolean value that specifies whether pasted lists will be merged with surrounding lists.
     */
    public boolean getMergePastedLists() { return mMergePastedLists; };
    /**
     * Sets a boolean value that specifies whether pasted lists will be merged with surrounding lists. The default value is {@code false}.
     *
     * @param value A boolean value that specifies whether pasted lists will be merged with surrounding lists.
     */
    public void setMergePastedLists(boolean value) { mMergePastedLists = value; };

    private boolean mMergePastedLists;

    /**
     * Gets a boolean value indicating either to copy conflicting styles in {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By default, if a matching style already exists in a destination document, the source style formatting is expanded into direct node attributes and the style of this node is reset to a default.
     * </p>
     * <p>
     *  When this option is set to {@code true}, the source style will be forcibly copied into destination document with unique name and applied to the imported node.
     * </p>
     * <p>
     *  Note, in this case it is not guaranteed that formatting of the imported node in destination document will be preserved.
     * </p>
     * </p>
     *
     * @return A boolean value indicating either to copy conflicting styles in {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode.
     */
    public boolean getForceCopyStyles() { return mForceCopyStyles; };
    /**
     * Sets a boolean value indicating either to copy conflicting styles in {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By default, if a matching style already exists in a destination document, the source style formatting is expanded into direct node attributes and the style of this node is reset to a default.
     * </p>
     * <p>
     *  When this option is set to {@code true}, the source style will be forcibly copied into destination document with unique name and applied to the imported node.
     * </p>
     * <p>
     *  Note, in this case it is not guaranteed that formatting of the imported node in destination document will be preserved.
     * </p>
     * </p>
     *
     * @param value A boolean value indicating either to copy conflicting styles in {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} mode.
     */
    public void setForceCopyStyles(boolean value) { mForceCopyStyles = value; };

    private boolean mForceCopyStyles;

    /**
     * Gets a boolean value that specifies whether to adjust sentence and word spacing automatically. The default value is {@code false}.
     *
     * @return A boolean value that specifies whether to adjust sentence and word spacing automatically.
     */
    public boolean getAdjustSentenceAndWordSpacing() { return mAdjustSentenceAndWordSpacing; };
    /**
     * Sets a boolean value that specifies whether to adjust sentence and word spacing automatically. The default value is {@code false}.
     *
     * @param value A boolean value that specifies whether to adjust sentence and word spacing automatically.
     */
    public void setAdjustSentenceAndWordSpacing(boolean value) { mAdjustSentenceAndWordSpacing = value; };

    private boolean mAdjustSentenceAndWordSpacing;

    /**
     * Gets a boolean value indicating whether to change a first imported section type to the {@link com.aspose.words.SectionStart#NEW_PAGE} forcibly when call {@link com.aspose.words.Document#appendDocument(com.aspose.words.Document, int, com.aspose.words.ImportFormatOptions)}.
     * <p>
     * The default value is {@code true}.
     * </p>
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Please note that this option is only relevant for the {@link com.aspose.words.Document#appendDocument(com.aspose.words.Document, int, com.aspose.words.ImportFormatOptions)} method and has no effect on other import-related methods.
     * </p>
     *
     * @return A boolean value indicating whether to change a first imported section type to the {@link com.aspose.words.SectionStart#NEW_PAGE} forcibly when call {@link com.aspose.words.Document#appendDocument(com.aspose.words.Document, int, com.aspose.words.ImportFormatOptions)}.
     */
    public boolean getAppendDocumentWithNewPage() { return mAppendDocumentWithNewPage; }
    /**
     * Sets a boolean value indicating whether to change a first imported section type to the {@link com.aspose.words.SectionStart#NEW_PAGE} forcibly when call {@link com.aspose.words.Document#appendDocument(com.aspose.words.Document, int, com.aspose.words.ImportFormatOptions)}.
     * <p>
     * The default value is {@code true}.
     * </p>
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Please note that this option is only relevant for the {@link com.aspose.words.Document#appendDocument(com.aspose.words.Document, int, com.aspose.words.ImportFormatOptions)} method and has no effect on other import-related methods.
     * </p>
     *
     * @param value A boolean value indicating whether to change a first imported section type to the {@link com.aspose.words.SectionStart#NEW_PAGE} forcibly when call {@link com.aspose.words.Document#appendDocument(com.aspose.words.Document, int, com.aspose.words.ImportFormatOptions)}.
     */
    public void setAppendDocumentWithNewPage(boolean value) { mAppendDocumentWithNewPage = value; }

    /// <summary>
    /// Gets or sets a flag indicating that an existing list with the same definition should be used when importing
    /// paragraphs with numbering.
    /// </summary>
    boolean getUseExistingLists() { return mUseExistingLists; }; void setUseExistingLists(boolean value) { mUseExistingLists = value; };

    private boolean mUseExistingLists;

    /// <summary>
    /// Gets or sets a flag indicating that we are in <see cref="DocumentMerger"/> mode.
    /// </summary>
    boolean isMerger() { return mIsMerger; }; void isMerger(boolean value) { mIsMerger = value; };

    private boolean mIsMerger;

    /// <summary>
    /// Gets or sets a boolean value indicating either to insert a source document as inline into a destination document.
    /// The default value is <c>false</c>.
    /// </summary>
    /// <remarks>
    /// <para>This option has effect only for
    /// <see cref="DocumentBuilder.InsertDocument(Aspose.Words.Document,Aspose.Words.ImportFormatMode)"/> method.</para>
    /// <para>In this inline mode the content of the paragraph of the destination document,
    /// before which the source document is inserted, will be moved into the last
    /// paragraph of the inserted source document. Actually, this means that
    /// paragraph break of the last inserted paragraph is removed.</para>
    /// <para>Note, if the last node of the source document is not a paragraph, then this option is not working.</para>
    /// </remarks>
    boolean getInlineMode() { return mInlineMode; }; void setInlineMode(boolean value) { mInlineMode = value; };

    private boolean mInlineMode;

    /// <summary>
    /// Gets or sets flag indicating that bookmarks with duplicate names being imported is renamed to be unique
    /// </summary>
    boolean getRenameDuplicateBookmarks() { return mRenameDuplicateBookmarks; }; void setRenameDuplicateBookmarks(boolean value) { mRenameDuplicateBookmarks = value; };

    private boolean mRenameDuplicateBookmarks = true;

    private boolean mIgnoreTextBoxes = true;
    private boolean mIgnoreHeaderFooter = true;
    private boolean mAppendDocumentWithNewPage = true;
}

