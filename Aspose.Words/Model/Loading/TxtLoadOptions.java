// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 26/03/2017 by Alexander Sevidov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.awt.Color;


/**
 * Allows to specify additional options when loading {@link com.aspose.words.LoadFormat#TEXT} document into a {@link com.aspose.words.Document} object.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-load-options/">
 * Specify Load Options
 * </a>
 *  documentation article.
 * </p>
 */
public class TxtLoadOptions extends LoadOptions
{
    /**
     * Initializes a new instance of this class with default values.
     */
    public TxtLoadOptions()
    {
    }

    /// <summary>
    /// Creates a new instance of this class from a specified <see cref="LoadOptions"/> object.
    /// </summary>
    TxtLoadOptions(LoadOptions loadOptions)
    {
    	super(loadOptions);
	
    }

    /**
     * Gets a boolean value indicating either automatic numbering detection will be performed while loading a document. The default value is {@code true}.
     *
     * @return A boolean value indicating either automatic numbering detection will be performed while loading a document.
     */
    public boolean getAutoNumberingDetection() { return mAutoNumberingDetection; }
    /**
     * Sets a boolean value indicating either automatic numbering detection will be performed while loading a document. The default value is {@code true}.
     *
     * @param value A boolean value indicating either automatic numbering detection will be performed while loading a document.
     */
    public void setAutoNumberingDetection(boolean value) { mAutoNumberingDetection = value; }

    /**
     * Allows to specify how numbered list items are recognized when document is imported from plain text format. The default value is {@code true}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     *  If this option is set to {@code false}, lists recognition algorithm detects list paragraphs, when list numbers ends with either dot, right bracket or bullet symbols (such as "•", "*", "-" or "o").
     * </p>
     * <p>
     *  If this option is set to {@code true}, whitespaces are also used as list number delimiters: list recognition algorithm for Arabic style numbering (1., 1.1.2.) uses both whitespaces and dot (".") symbols.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getDetectNumberingWithWhitespaces() { return mDetectNumberingWithWhitespaces; }
    /**
     * Allows to specify how numbered list items are recognized when document is imported from plain text format. The default value is {@code true}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     *  If this option is set to {@code false}, lists recognition algorithm detects list paragraphs, when list numbers ends with either dot, right bracket or bullet symbols (such as "•", "*", "-" or "o").
     * </p>
     * <p>
     *  If this option is set to {@code true}, whitespaces are also used as list number delimiters: list recognition algorithm for Arabic style numbering (1., 1.1.2.) uses both whitespaces and dot (".") symbols.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setDetectNumberingWithWhitespaces(boolean value) { mDetectNumberingWithWhitespaces = value; }

    /**
     * Gets preferred option of a trailing space handling. Default value is {@link com.aspose.words.TxtTrailingSpacesOptions#TRIM}.
     *
     * @return Preferred option of a trailing space handling. The returned value is one of {@link com.aspose.words.TxtTrailingSpacesOptions} constants.
     */
    public /*TxtTrailingSpacesOptions*/int getTrailingSpacesOptions() { return mTrailingSpacesOptions; }
    /**
     * Sets preferred option of a trailing space handling. Default value is {@link com.aspose.words.TxtTrailingSpacesOptions#TRIM}.
     *
     * @param value Preferred option of a trailing space handling. The value must be one of {@link com.aspose.words.TxtTrailingSpacesOptions} constants.
     */
    public void setTrailingSpacesOptions(/*TxtTrailingSpacesOptions*/int value) { mTrailingSpacesOptions = value; }

    /**
     * Gets preferred option of a leading space handling. Default value is {@link com.aspose.words.TxtLeadingSpacesOptions#CONVERT_TO_INDENT}.
     *
     * @return Preferred option of a leading space handling. The returned value is one of {@link com.aspose.words.TxtLeadingSpacesOptions} constants.
     */
    public /*TxtLeadingSpacesOptions*/int getLeadingSpacesOptions() { return mLeadingSpacesOptions; }
    /**
     * Sets preferred option of a leading space handling. Default value is {@link com.aspose.words.TxtLeadingSpacesOptions#CONVERT_TO_INDENT}.
     *
     * @param value Preferred option of a leading space handling. The value must be one of {@link com.aspose.words.TxtLeadingSpacesOptions} constants.
     */
    public void setLeadingSpacesOptions(/*TxtLeadingSpacesOptions*/int value) { mLeadingSpacesOptions = value; }

    /**
     * Gets a document direction. The default value is {@link com.aspose.words.DocumentDirection#LEFT_TO_RIGHT}.
     *
     * @return A document direction. The returned value is one of {@link com.aspose.words.DocumentDirection} constants.
     */
    public /*DocumentDirection*/int getDocumentDirection() { return mDocumentDirection; }
    /**
     * Sets a document direction. The default value is {@link com.aspose.words.DocumentDirection#LEFT_TO_RIGHT}.
     *
     * @param value A document direction. The value must be one of {@link com.aspose.words.DocumentDirection} constants.
     */
    public void setDocumentDirection(/*DocumentDirection*/int value) { mDocumentDirection = value; }

    /**
     * Specifies either to detect hyperlinks in text. The default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getDetectHyperlinks() { return mDetectHyperlinks; };
    /**
     * Specifies either to detect hyperlinks in text. The default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setDetectHyperlinks(boolean value) { mDetectHyperlinks = value; };

    private boolean mDetectHyperlinks;

    /// <summary>
    /// Specifies a <see cref="Color"/> to apply to hyperlinks detected in text.
    /// The default value is <see cref="Color.Blue"/>.
    /// <seealso cref="DetectHyperlinks"/>
    /// </summary>
    /// <dev>Internal for now, but a very possible candidate for a public API.
    /// When publish do not forget add 'seealso' to <see cref="DetectHyperlinks"/> property.
    /// Also note, the corresponding Test25529A() is added already.</dev>
    Color getHyperlinksColor() { return mHyperlinksColor; }
    void setHyperlinksColor(Color value) { mHyperlinksColor = value; }

    /// <summary>
    /// Specifies a <see cref="Underline"/> to apply to hyperlinks detected in text.
    /// The default value is <see cref="Underline.Single"/>.
    /// <seealso cref="DetectHyperlinks"/>
    /// </summary>
    /// <dev>Internal for now, but a very possible candidate for a public API.
    /// When publish do not forget add 'seealso' to <see cref="DetectHyperlinks"/> property.
    /// Also note, the corresponding Test25529A() is added already.</dev>
    /*Underline*/int getHyperlinksUnderline() { return mHyperlinksUnderline; }
    void setHyperlinksUnderline(/*Underline*/int value) { mHyperlinksUnderline = value; }

    private boolean mDetectNumberingWithWhitespaces = true;

    private /*TxtLeadingSpacesOptions*/int mLeadingSpacesOptions = TxtLeadingSpacesOptions.CONVERT_TO_INDENT;
    private /*TxtTrailingSpacesOptions*/int mTrailingSpacesOptions = TxtTrailingSpacesOptions.TRIM;

    private /*DocumentDirection*/int mDocumentDirection = DocumentDirection.LEFT_TO_RIGHT;

    private boolean mAutoNumberingDetection = true;

    private Color mHyperlinksColor = Color.BLUE;
    private /*Underline*/int mHyperlinksUnderline = Underline.SINGLE;
}


