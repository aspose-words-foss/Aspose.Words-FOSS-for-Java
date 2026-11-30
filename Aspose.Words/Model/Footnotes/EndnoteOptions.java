// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 21/06/2017 by Alexander Zhiltsov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.Debug;

/**
 * Represents the endnote numbering options for a document or section.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-footnote-and-endnote/">
 * Working with Footnote and Endnote
 * </a>
 *  documentation article.
 * </p>
 *
 * @see com.aspose.words.Document#getEndnoteOptions()
 * @see com.aspose.words.PageSetup#getEndnoteOptions()
 */
public final class EndnoteOptions implements IFootnoteOptions
{
    EndnoteOptions(ISectionAttrSource parent)
    {
        Debug.assertTrue(parent != null);
        mParent = parent;
    }

    /**
     * Specifies the endnotes position.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.EndnotePosition} constants.
     */
    public /*EndnotePosition*/int getPosition() { return (/*EndnotePosition*/Integer)fetchAttr(SectAttr.ENDNOTE_LOCATION); }
    /**
     * Specifies the endnotes position.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.EndnotePosition} constants.
     */
    public void setPosition(/*EndnotePosition*/int value) { setAttr(SectAttr.ENDNOTE_LOCATION, value); }

    /**
     * Specifies the number format for automatically numbered endnotes.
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
    public /*NumberStyle*/int getNumberStyle() { return (/*NumberStyle*/Integer)fetchAttr(SectAttr.ENDNOTE_NUMBER_STYLE); }
    /**
     * Specifies the number format for automatically numbered endnotes.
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
    public void setNumberStyle(/*NumberStyle*/int value) { setAttr(SectAttr.ENDNOTE_NUMBER_STYLE, value); }

    /**
     * Specifies the starting number or character for the first automatically numbered endnotes.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property has effect only when {@link com.aspose.words.EndnoteOptions#getRestartRule()} / {@link com.aspose.words.EndnoteOptions#setRestartRule(int)} is set to {@link com.aspose.words.FootnoteNumberingRule#CONTINUOUS}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getStartNumber() { return (/*int*/Integer)fetchAttr(SectAttr.ENDNOTE_START_NUMBER); }
    /**
     * Specifies the starting number or character for the first automatically numbered endnotes.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property has effect only when {@link com.aspose.words.EndnoteOptions#getRestartRule()} / {@link com.aspose.words.EndnoteOptions#setRestartRule(int)} is set to {@link com.aspose.words.FootnoteNumberingRule#CONTINUOUS}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setStartNumber(int value) { setAttr(SectAttr.ENDNOTE_START_NUMBER, value); }

    /**
     * Determines when automatic numbering restarts.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Not all values are applicable to endnotes. To ascertain which values are applicable see {@link com.aspose.words.FootnoteNumberingRule}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.FootnoteNumberingRule} constants.
     */
    public /*FootnoteNumberingRule*/int getRestartRule() { return (/*FootnoteNumberingRule*/Integer)fetchAttr(SectAttr.ENDNOTE_NUMBERING_RULE); }
    /**
     * Determines when automatic numbering restarts.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Not all values are applicable to endnotes. To ascertain which values are applicable see {@link com.aspose.words.FootnoteNumberingRule}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.FootnoteNumberingRule} constants.
     */
    public void setRestartRule(/*FootnoteNumberingRule*/int value) { setAttr(SectAttr.ENDNOTE_NUMBERING_RULE, value); }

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
    public void /*IFootnoteOptions.*/setLocation(/*FootnoteLocation*/int value) { setPosition((/*EndnotePosition*/int)value); }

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

