// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 15/12/2023 by Ilya Navrotskiy

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Allows to specify additional options when loading {@link com.aspose.words.LoadFormat#MARKDOWN} document into a {@link com.aspose.words.Document} object.
 */
public class MarkdownLoadOptions extends LoadOptions
{
    /**
     * Initializes a new instance of {@link com.aspose.words.MarkdownLoadOptions} class.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Automatically sets {@link com.aspose.words.LoadFormat} to {@link com.aspose.words.LoadFormat#MARKDOWN}.
     * </p>
     */
    public MarkdownLoadOptions()
    {
        setLoadFormat(LoadFormat.MARKDOWN);
    }

    /// <summary>
    /// Initializes a new instance of <see cref="MarkdownLoadOptions"/> class.
    /// </summary>
    /// <remarks>
    /// Automatically sets <see cref="LoadFormat"/> to <see cref="LoadFormat.Markdown"/>.
    /// </remarks>
    MarkdownLoadOptions(LoadOptions loadOptions)
    {
    	super(loadOptions);
	
        setLoadFormat(LoadFormat.MARKDOWN);
    }

    /**
     * Gets a boolean value indicating whether to preserve empty lines while load a {@link com.aspose.words.LoadFormat#MARKDOWN} document. The default value is {@code false}.
     * <p>
     * Normally, empty lines between block-level elements in Markdown are ignored. Empty lines at the beginning and end of the document are also ignored. This option allows to import such empty lines.
     * </p>
     *
     * @return A boolean value indicating whether to preserve empty lines while load a {@link com.aspose.words.LoadFormat#MARKDOWN} document.
     */
    public boolean getPreserveEmptyLines() { return mPreserveEmptyLines; };
    /**
     * Sets a boolean value indicating whether to preserve empty lines while load a {@link com.aspose.words.LoadFormat#MARKDOWN} document. The default value is {@code false}.
     * <p>
     * Normally, empty lines between block-level elements in Markdown are ignored. Empty lines at the beginning and end of the document are also ignored. This option allows to import such empty lines.
     * </p>
     *
     * @param value A boolean value indicating whether to preserve empty lines while load a {@link com.aspose.words.LoadFormat#MARKDOWN} document.
     */
    public void setPreserveEmptyLines(boolean value) { mPreserveEmptyLines = value; };

    private boolean mPreserveEmptyLines;

    /**
     * Gets a boolean value indicating either to recognize a sequence of two plus characters "++" as underline text formatting. The default value is {@code false}.
     *
     * @return A boolean value indicating either to recognize a sequence of two plus characters "++" as underline text formatting.
     */
    public boolean getImportUnderlineFormatting() { return mImportUnderlineFormatting; };
    /**
     * Sets a boolean value indicating either to recognize a sequence of two plus characters "++" as underline text formatting. The default value is {@code false}.
     *
     * @param value A boolean value indicating either to recognize a sequence of two plus characters "++" as underline text formatting.
     */
    public void setImportUnderlineFormatting(boolean value) { mImportUnderlineFormatting = value; };

    private boolean mImportUnderlineFormatting;

    /**
     * Gets a character value representing `soft line break`. The default value is {@code SPACE (U+0020)}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, setting this option to {@link com.aspose.words.ControlChar#LINE_BREAK_CHAR} allows you to load soft line breaks as hard line breaks.
     * </p>
     *
     * @return A character value representing `soft line break`.
     */
    public char getSoftLineBreakCharacter() { return mSoftLineBreakCharacter; }
    /**
     * Sets a character value representing `soft line break`. The default value is {@code SPACE (U+0020)}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, setting this option to {@link com.aspose.words.ControlChar#LINE_BREAK_CHAR} allows you to load soft line breaks as hard line breaks.
     * </p>
     *
     * @param value A character value representing `soft line break`.
     */
    public void setSoftLineBreakCharacter(char value) { mSoftLineBreakCharacter = value; }

    /// <summary>
    /// Represents a default <see cref="SoftLineBreakCharacter"/>.
    /// </summary>
    static final char DEFAULT_SOFT_LINE_BREAK_CHARACTER = ControlChar.SPACE_CHAR;

    private char mSoftLineBreakCharacter = DEFAULT_SOFT_LINE_BREAK_CHARACTER;
}

