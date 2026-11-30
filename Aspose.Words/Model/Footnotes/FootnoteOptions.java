// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 29/07/2007 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.Debug;

/**
 * Represents the footnote numbering options for a document or section.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-footnote-and-endnote/">
 * Working with Footnote and Endnote
 * </a>
 *  documentation article.
 * </p>
 *
 * @see com.aspose.words.Document#getFootnoteOptions()
 * @see com.aspose.words.PageSetup#getFootnoteOptions()
 */
public final class FootnoteOptions implements IFootnoteOptions
{
    FootnoteOptions(ISectionAttrSource parent)
    {
        Debug.assertTrue(parent != null);
        mParent = parent;
    }

    /**
     * Specifies the footnotes position.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.FootnotePosition} constants.
     */
    public /*FootnotePosition*/int getPosition() { return (/*FootnotePosition*/Integer)fetchAttr(SectAttr.FOOTNOTE_LOCATION); }
    /**
     * Specifies the footnotes position.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.FootnotePosition} constants.
     */
    public void setPosition(/*FootnotePosition*/int value) { setAttr(SectAttr.FOOTNOTE_LOCATION, value); }

    /**
     * Specifies the number format for automatically numbered footnotes.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Not all number styles are applicable for this property. For the list of applicable number styles see the Insert Footnote or Endnote dialog box in Microsoft Word. If you select a number style that is not applicable, Microsoft Word will revert to a default value.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.NumberStyle} constants.
     */
    public /*NumberStyle*/int getNumberStyle() { return (/*NumberStyle*/Integer)fetchAttr(SectAttr.FOOTNOTE_NUMBER_STYLE); }
    /**
     * Specifies the number format for automatically numbered footnotes.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Not all number styles are applicable for this property. For the list of applicable number styles see the Insert Footnote or Endnote dialog box in Microsoft Word. If you select a number style that is not applicable, Microsoft Word will revert to a default value.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.NumberStyle} constants.
     */
    public void setNumberStyle(/*NumberStyle*/int value) { setAttr(SectAttr.FOOTNOTE_NUMBER_STYLE, value); }

    /**
     * Specifies the starting number or character for the first automatically numbered footnotes.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property has effect only when {@link com.aspose.words.FootnoteOptions#getRestartRule()} / {@link com.aspose.words.FootnoteOptions#setRestartRule(int)} is set to {@link com.aspose.words.FootnoteNumberingRule#CONTINUOUS}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getStartNumber() { return (/*int*/Integer)fetchAttr(SectAttr.FOOTNOTE_START_NUMBER); }
    /**
     * Specifies the starting number or character for the first automatically numbered footnotes.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property has effect only when {@link com.aspose.words.FootnoteOptions#getRestartRule()} / {@link com.aspose.words.FootnoteOptions#setRestartRule(int)} is set to {@link com.aspose.words.FootnoteNumberingRule#CONTINUOUS}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setStartNumber(int value) { setAttr(SectAttr.FOOTNOTE_START_NUMBER, value); }

    /**
     * Determines when automatic numbering restarts.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.FootnoteNumberingRule} constants.
     */
    public /*FootnoteNumberingRule*/int getRestartRule() { return (/*FootnoteNumberingRule*/Integer)fetchAttr(SectAttr.FOOTNOTE_NUMBERING_RULE); }
    /**
     * Determines when automatic numbering restarts.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.FootnoteNumberingRule} constants.
     */
    public void setRestartRule(/*FootnoteNumberingRule*/int value) { setAttr(SectAttr.FOOTNOTE_NUMBERING_RULE, value); }

    /**
     * Specifies the number of columns with which the footnotes area is formatted.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If this property has the value of 0, the footnotes area is formatted with a number of columns based on the number of columns on the displayed page. The default value is 0.
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getColumns() { return (/*int*/Integer)fetchAttr(SectAttr.FOOTNOTE_COLUMNS); }
    /**
     * Specifies the number of columns with which the footnotes area is formatted.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If this property has the value of 0, the footnotes area is formatted with a number of columns based on the number of columns on the displayed page. The default value is 0.
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setColumns(int value) { setAttr(SectAttr.FOOTNOTE_COLUMNS, value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FootnoteLocation*/int /*IFootnoteOptions.*/getLocation() { return (/*FootnoteLocation*/int)getPosition(); }
    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IFootnoteOptions.*/setLocation(/*FootnoteLocation*/int value) { setPosition((/*FootnotePosition*/int)value); }

    private Object fetchAttr(int key)
    {
        return mParent.fetchSectionAttr(key);
    }

    private void setAttr(int key, Object value)
    {
        mParent.setSectionAttr(key, value);
    }

    private /*final*/ ISectionAttrSource mParent;
}

