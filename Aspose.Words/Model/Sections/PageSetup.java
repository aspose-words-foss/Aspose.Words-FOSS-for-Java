// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/04/2011 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.Debug;
import com.aspose.ms.System.msMath;
import com.aspose.ArgumentUtil;
import com.aspose.ConvertUtilCore;
import com.aspose.ms.System.Drawing.msSizeF;
import com.aspose.ms.System.Drawing.msSize;
import com.aspose.ms.System.Collections.SortedList;
import com.aspose.ms.System.Collections.msDictionary;
import java.util.LinkedHashMap;


/**
 * Represents the page setup properties of a section.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-sections/">
 * Working with Sections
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
 * {@link com.aspose.words.PageSetup} object contains all the page setup attributes of a section (left margin, bottom margin, paper size, and so on) as properties.
 * </p>
 * </p>
 */
public class PageSetup implements IBorderAttrSource
{
    /// <summary>
    /// Ctor for tests only: styles are not specified.
    /// </summary>
    /// <param name="parent">Source of page setup properties.</param>
    /// <param name="docPr">Needed to access some global page setup properties.</param>
    PageSetup(ISectionAttrSource parent, DocPr docPr)
    {
    	this(parent, docPr, null, null);
	
    }

    /// <summary>
    /// Ctor.
    /// </summary>
    /// <param name="parent">Source of page setup properties.</param>
    /// <param name="docPr">Needed to access some global page setup properties.</param>
    /// <param name="styles">Needed to access Normal style to calculate <see cref="CharactersPerLine"/>.</param>
    /// <param name="firstSectionAttrSource">Needed to calculate content width/height and margins.</param>
    PageSetup(ISectionAttrSource parent, DocPr docPr, StyleCollection styles,
        ISectionAttrSource firstSectionAttrSource)
    {
        Debug.assertTrue(parent != null);
        Debug.assertTrue(docPr != null);

        mDocument = (styles != null) && (styles.getDocument() instanceof Document)
            ? styles.getDocument().fetchDocument()
            : null;
        mParent = parent;
        mDocPr = docPr;
        mStyles = styles;
        // If the first section attribute source is not specified, expect that 'parent' is attribute
        // source of the first/only section.
        mFirstSectionAttrSource = (firstSectionAttrSource != null) ? firstSectionAttrSource : parent;
    }

    /**
     * Resets page setup to default paper size, margins and orientation.
     */
    public void clearFormatting()
    {
        mParent.clearSectionAttrs();
    }

    /**
     * True if the document has different headers and footers for odd-numbered and even-numbered pages.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, changing this property affects all sections in the document.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getOddAndEvenPagesHeaderFooter() { return mDocPr.EvenAndOddHeaders; }
    /**
     * True if the document has different headers and footers for odd-numbered and even-numbered pages.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, changing this property affects all sections in the document.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setOddAndEvenPagesHeaderFooter(boolean value) { mDocPr.EvenAndOddHeaders = value; }

    /**
     * True if a different header or footer is used on the first page.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getDifferentFirstPageHeaderFooter() { return (/*boolean*/Boolean)fetchAttr(SectAttr.DIFFERENT_FIRST_PAGE_HEADER_FOOTER); }
    /**
     * True if a different header or footer is used on the first page.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setDifferentFirstPageHeaderFooter(boolean value) { setAttr(SectAttr.DIFFERENT_FIRST_PAGE_HEADER_FOOTER, value); }

    /**
     * For multiple page documents, gets or sets how a document is printed or rendered so that it can be bound as a booklet.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.MultiplePagesType} constants.
     */
    public /*MultiplePagesType*/int getMultiplePages() { return mDocPr.MultiplePages; }
    /**
     * For multiple page documents, gets or sets how a document is printed or rendered so that it can be bound as a booklet.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.MultiplePagesType} constants.
     */
    public void setMultiplePages(/*MultiplePagesType*/int value) { mDocPr.MultiplePages = value; }

    /**
     * Gets the number of pages to be included in each booklet.
     *
     * @return The number of pages to be included in each booklet.
     */
    public int getSheetsPerBooklet() { return mDocPr.BookFoldPrintingSheets; }
    /**
     * Sets the number of pages to be included in each booklet.
     *
     * @param value The number of pages to be included in each booklet.
     */
    public void setSheetsPerBooklet(int value) { mDocPr.BookFoldPrintingSheets = value; }

    /**
     * Gets the type of section break for the specified object.
     *
     * @return The type of section break for the specified object. The returned value is one of {@link com.aspose.words.SectionStart} constants.
     */
    public /*SectionStart*/int getSectionStart() { return (/*SectionStart*/Integer)fetchAttr(SectAttr.SECTION_START); }
    /**
     * Sets the type of section break for the specified object.
     *
     * @param value The type of section break for the specified object. The value must be one of {@link com.aspose.words.SectionStart} constants.
     */
    public void setSectionStart(/*SectionStart*/int value) { setAttr(SectAttr.SECTION_START, value); }

    /**
     * True if endnotes are printed at the end of the next section that doesn't suppress endnotes. Suppressed endnotes are printed before the endnotes in that section.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getSuppressEndnotes() { return (/*boolean*/Boolean)fetchAttr(SectAttr.SUPPRESS_ENDNOTES); }
    /**
     * True if endnotes are printed at the end of the next section that doesn't suppress endnotes. Suppressed endnotes are printed before the endnotes in that section.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setSuppressEndnotes(boolean value) { setAttr(SectAttr.SUPPRESS_ENDNOTES, value); }

    /**
     * Gets the vertical alignment of text on each page in a document or section.
     *
     * @return The vertical alignment of text on each page in a document or section. The returned value is one of {@link com.aspose.words.PageVerticalAlignment} constants.
     */
    public /*PageVerticalAlignment*/int getVerticalAlignment() { return (/*PageVerticalAlignment*/Integer)fetchAttr(SectAttr.VERTICAL_ALIGNMENT); }
    /**
     * Sets the vertical alignment of text on each page in a document or section.
     *
     * @param value The vertical alignment of text on each page in a document or section. The value must be one of {@link com.aspose.words.PageVerticalAlignment} constants.
     */
    public void setVerticalAlignment(/*PageVerticalAlignment*/int value) { setAttr(SectAttr.VERTICAL_ALIGNMENT, value); }

    /**
     * Specifies that this section contains bidirectional (complex scripts) text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@code true}, the columns in this section are laid out from right to left.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getBidi() { return (/*boolean*/Boolean)fetchAttr(SectAttr.BIDI); }
    /**
     * Specifies that this section contains bidirectional (complex scripts) text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@code true}, the columns in this section are laid out from right to left.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setBidi(boolean value) { setAttr(SectAttr.BIDI, value); }

    /**
     * Gets the layout mode of this section.
     *
     * @return The layout mode of this section. The returned value is one of {@link com.aspose.words.SectionLayoutMode} constants.
     */
    public /*SectionLayoutMode*/int getLayoutMode() { return (/*SectionLayoutMode*/Integer)fetchAttr(SectAttr.GRID_TYPE); }
    /**
     * Sets the layout mode of this section.
     *
     * @param value The layout mode of this section. The value must be one of {@link com.aspose.words.SectionLayoutMode} constants.
     */
    public void setLayoutMode(/*SectionLayoutMode*/int value) { setAttr(SectAttr.GRID_TYPE, (int)value); }

    /**
     * Gets the number of characters per line in the document grid.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Minimum value of the property is 1. Maximum value depends on page width and font size of the Normal style. Minimum character pitch is 90 percent of the font size. For example, maximum number of characters per line of a Letter page with one-inch margins is 43.
     * </p>
     * <p>
     * By default, the property has a value, on which character pitch equals to font size of the Normal style.
     * </p>
     * </p>
     *
     * @return The number of characters per line in the document grid.
     */
    public int getCharactersPerLine()
    {
        Debug.assertTrue(mStyles != null);
        Style normalStyle = mStyles.getByStyleIdentifier(StyleIdentifier.NORMAL);

        double pitch = normalStyle.getFont().getSize() + getCharSpace() / 4096d;

        // MS Word calculates average column width with using space that is set in the 'cols' element, it does
        // not calculate sum of all column spaces: do the same.
        return (int)msMath.truncate(getTextColumns().getWidth() / pitch);
    }
    /**
     * Sets the number of characters per line in the document grid.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Minimum value of the property is 1. Maximum value depends on page width and font size of the Normal style. Minimum character pitch is 90 percent of the font size. For example, maximum number of characters per line of a Letter page with one-inch margins is 43.
     * </p>
     * <p>
     * By default, the property has a value, on which character pitch equals to font size of the Normal style.
     * </p>
     * </p>
     *
     * @param value The number of characters per line in the document grid.
     */
    public void setCharactersPerLine(int value)
    {
        if (getCharactersPerLine() != value)
        {
            Debug.assertTrue(mStyles != null);
            Style normalStyle = mStyles.getByStyleIdentifier(StyleIdentifier.NORMAL);

            // Looks like MS Word uses the 0.9 factor without any depending on font face.
            int maxValue = (int)msMath.truncate(getTextColumns().getWidth() / (normalStyle.getFont().getSize() * 0.9));

            ArgumentUtil.checkRangeInclusive(value, 1, maxValue, "CharsPerLine");

            double pitch = getTextColumns().getWidth() / value;
            // We need to round to less integer to make the getter return the same value.
            setCharSpace((int)msMath.truncate((pitch - normalStyle.getFont().getSize()) * 4096.0));
        }
    }

    /**
     * Gets the number of lines per page in the document grid.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Minimum value of the property is 1. Maximum value depends on page height and font size of the Normal style. Minimum line pitch is 136 percent of the font size. For example, maximum number of lines per page of a Letter page with one-inch margins is 39.
     * </p>
     * <p>
     * By default, the property has a value, on which line pitch is in 1.5 times greater than font size of the Normal style.
     * </p>
     * </p>
     *
     * @return The number of lines per page in the document grid.
     */
    public int getLinesPerPage() { return (int)msMath.truncate(getContentHeightInTextDirection() / getLinePitch()); }
    /**
     * Sets the number of lines per page in the document grid.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Minimum value of the property is 1. Maximum value depends on page height and font size of the Normal style. Minimum line pitch is 136 percent of the font size. For example, maximum number of lines per page of a Letter page with one-inch margins is 39.
     * </p>
     * <p>
     * By default, the property has a value, on which line pitch is in 1.5 times greater than font size of the Normal style.
     * </p>
     * </p>
     *
     * @param value The number of lines per page in the document grid.
     */
    public void setLinesPerPage(int value)
    {
        if (getLinesPerPage() != value)
        {
            Debug.assertTrue(mStyles != null);
            Style normalStyle = mStyles.getByStyleIdentifier(StyleIdentifier.NORMAL);

            // Looks like MS Word uses the 1.36 factor without any depending on font face.
            int maxValue = (int)msMath.truncate(getContentHeightInTextDirection() / normalStyle.getFont().getSize() / 1.36);
            ArgumentUtil.checkRangeInclusive(value, 1, maxValue, "LinesPerPage");

            // We need to round to less integer to make the getter return the same value.
            setAttr(SectAttr.LINE_PITCH,
                (int)msMath.truncate(getContentHeightInTextDirection() / value * ConvertUtilCore.TWIPS_PER_POINT));
        }
    }

    /**
     * Gets the width of the page in points.
     *
     * @return The width of the page in points.
     */
    public double getPageWidth() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.PAGE_WIDTH)); }
    /**
     * Sets the width of the page in points.
     *
     * @param value The width of the page in points.
     */
    public void setPageWidth(double value) { setAttr(SectAttr.PAGE_WIDTH, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the height of the page in points.
     *
     * @return The height of the page in points.
     */
    public double getPageHeight() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.PAGE_HEIGHT)); }
    /**
     * Sets the height of the page in points.
     *
     * @param value The height of the page in points.
     */
    public void setPageHeight(double value) { setAttr(SectAttr.PAGE_HEIGHT, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets preset {@link com.aspose.words.Margins} of the page.
     *
     * @return Preset {@link com.aspose.words.Margins} of the page. The returned value is one of {@link com.aspose.words.Margins} constants.
     */
    public /*Margins*/int getMargins()
    {
        /*Margins*/int[] marginTypes = new /*Margins*/int[]
        {
            Margins.NORMAL, Margins.NARROW, Margins.MODERATE, Margins.WIDE, Margins.MIRRORED
        };

        for (/*Margins*/int margins : marginTypes)
        {
            LocaleDefaults.Margins marginValues = getMarginValues(margins);

            if ((marginValues.getLeft() == (/*int*/Integer)fetchAttr(SectAttr.LEFT_MARGIN)) &&
                (marginValues.getRight() == (/*int*/Integer)fetchAttr(SectAttr.RIGHT_MARGIN)) &&
                (marginValues.getTop() == (/*int*/Integer)fetchAttr(SectAttr.TOP_MARGIN)) &&
                (marginValues.getBottom() == (/*int*/Integer)fetchAttr(SectAttr.BOTTOM_MARGIN)) &&
                ((margins != Margins.MIRRORED) || (mDocPr.MultiplePages == MultiplePagesType.MIRROR_MARGINS)))
                return margins;
        }

        return Margins.CUSTOM;
    }

    /**
     * Sets preset {@link com.aspose.words.Margins} of the page.
     *
     * @param value Preset {@link com.aspose.words.Margins} of the page. The value must be one of {@link com.aspose.words.Margins} constants.
     */
    public void setMargins(/*Margins*/int value)
    {
        LocaleDefaults.Margins marginValues = getMarginValues(value);
        setAttr(SectAttr.LEFT_MARGIN, marginValues.getLeft());
        setAttr(SectAttr.RIGHT_MARGIN, marginValues.getRight());
        setAttr(SectAttr.TOP_MARGIN, marginValues.getTop());
        setAttr(SectAttr.BOTTOM_MARGIN, marginValues.getBottom());

        if (value == Margins.MIRRORED)
            mDocPr.MultiplePages = MultiplePagesType.MIRROR_MARGINS;
    }

    private static LocaleDefaults.Margins getMarginValues(/*Margins*/int margins)
    {
        if (margins == Margins.NORMAL)
            return LocaleDefaults.getPageMargins(SectPr.getCurrentLcid());

        return G_PAGE_MARGINS_PRESETS.get(margins);
    }

    /*SizeF*/long getPageSize() { return msSizeF.ctor((float)getPageWidth(), (float)getPageHeight()); }

    /// <summary>
    /// True if the gutter setting is applicable and it is a left gutter.
    /// </summary>
    boolean isLeftGutter() { return (mDocPr.isGutterSide() && !getRtlGutter()); }

    /// <summary>
    /// True if the gutter setting is applicable and it is a right gutter.
    /// </summary>
    boolean isRightGutter() { return (mDocPr.isGutterSide() && getRtlGutter()); }

    /// <summary>
    /// Gets distance of the left side of content area of page from the left page bound.
    /// </summary>
    /// <remarks>
    /// Note that the returned value may be not correct for even pages of the section since margins and gutter
    /// position may be different on odd and even pages depending on value of the <see cref="MultiplePages"/>
    /// property. Also MS Word may calculate margin size including gutter and page content size differently
    /// for different features/aspects (e.g. for column dimension, shape positioning, header/footer distance).
    /// </remarks>
    float getContentLeft()
    {
        PageMarginCalculator calculator = createPageMarginCalculator();
        return (float)ConvertUtilCore.twipToPoint(calculator.getMarginWithGutter(PageSide.LEFT, true));
    }

    /// <summary>
    /// Gets distance of the right side of content area of page from the left page bound.
    /// </summary>
    /// <remarks>
    /// Note that the returned value may be not correct for even pages of the section since margins and gutter
    /// position may be different on odd and even pages depending on value of the <see cref="MultiplePages"/>
    /// property. Also MS Word may calculate margin size including gutter and page content size differently
    /// for different features/aspects (e.g. for column dimension, shape positioning, header/footer distance).
    /// </remarks>
    float getContentRight() { return getContentLeft() + getContentWidth(); }

    /// <summary>
    /// Gets distance of the top side of content area of page from the top page bound.
    /// </summary>
    /// <remarks>
    /// Note that the returned value may be not correct for even pages of the section since margins and gutter
    /// position may be different on odd and even pages depending on value of the <see cref="MultiplePages"/>
    /// property. Also MS Word may calculate margin size including gutter and page content size differently
    /// for different features/aspects (e.g. for column dimension, shape positioning, header/footer distance).
    /// </remarks>
    float getContentTop()
    {
        PageMarginCalculator calculator = createPageMarginCalculator();
        return (float)ConvertUtilCore.twipToPoint(calculator.getMarginWithGutter(PageSide.TOP, true));
    }

    /// <summary>
    /// Gets distance of the bottom side of content area of page from the top page bound.
    /// </summary>
    /// <remarks>
    /// Note that the returned value may be not correct for even pages of the section since margins and gutter
    /// position may be different on odd and even pages depending on value of the <see cref="MultiplePages"/>
    /// property. Also MS Word may calculate margin size including gutter and page content size differently
    /// for different features/aspects (e.g. for column dimension, shape positioning, header/footer distance).
    /// </remarks>
    float getContentBottom() { return getContentTop() + getContentHeight(); }

    /// <summary>
    /// Returns page width minus left and right margins and minus gutter (if it is on the left or right side).
    /// </summary>
    /// <remarks>
    /// Note that MS Word may calculate margin size including gutter and page content size differently for
    /// different features/aspects (e.g. for column dimension, shape positioning, header/footer distance).
    /// So, the returned value may be not entirely correct in some cases.
    /// </remarks>
    float getContentWidth()
    {
        PageMarginCalculator calculator = createPageMarginCalculator();
        int leftMarginTwips = calculator.getMarginWithGutter(PageSide.LEFT, true);
        int rightMarginTwips = calculator.getMarginWithGutter(PageSide.RIGHT, true);

        return (float)(getPageWidth() - ConvertUtilCore.twipToPoint(leftMarginTwips + rightMarginTwips));
    }

    /// <summary>
    /// Returns page height minus top and bottom margins and minus gutter (if it is on the top or bottom side).
    /// </summary>
    /// <remarks>
    /// Note that MS Word may calculate margin size including gutter and page content size differently for
    /// different features/aspects (e.g. for column dimension, shape positioning, header/footer distance).
    /// So, the returned value may be not entirely correct in some cases. Using <see cref="PageMarginCalculator"/>
    /// may solve such a problem.
    /// </remarks>
    float getContentHeight()
    {
        PageMarginCalculator calculator = createPageMarginCalculator();
        int topMarginTwips = calculator.getMarginWithGutter(PageSide.TOP, true);
        int bottomMarginTwips = calculator.getMarginWithGutter(PageSide.BOTTOM, true);

        return (float)(getPageHeight() - ConvertUtilCore.twipToPoint(topMarginTwips + bottomMarginTwips));
    }

    /// <summary>
    /// Returns content width depending on text direction.
    /// </summary>
    double getContentWidthInTextDirection() { return isHorizontalTextLine() ? getContentWidth() : getContentHeight(); }

    /// <summary>
    /// Returns content height depending on text direction.
    /// </summary>
    double getContentHeightInTextDirection() { return isHorizontalTextLine() ? getContentHeight() : getContentWidth(); }

    /**
     * Gets the paper size.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Setting this property updates {@link com.aspose.words.PageSetup#getPageWidth()} / {@link com.aspose.words.PageSetup#setPageWidth(double)} and {@link com.aspose.words.PageSetup#getPageHeight()} / {@link com.aspose.words.PageSetup#setPageHeight(double)} values. Setting this value to {@link com.aspose.words.PaperSize#CUSTOM} does not change existing values.
     * </p>
     * </p>
     *
     * @return The paper size. The returned value is one of {@link com.aspose.words.PaperSize} constants.
     */
    public /*PaperSize*/int getPaperSize()
    {
        return WordUtil.sizeToPaperSize((/*int*/Integer)fetchAttr(SectAttr.PAGE_WIDTH), (/*int*/Integer)fetchAttr(SectAttr.PAGE_HEIGHT), isLandscape());
    }
    /**
     * Sets the paper size.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Setting this property updates {@link com.aspose.words.PageSetup#getPageWidth()} / {@link com.aspose.words.PageSetup#setPageWidth(double)} and {@link com.aspose.words.PageSetup#getPageHeight()} / {@link com.aspose.words.PageSetup#setPageHeight(double)} values. Setting this value to {@link com.aspose.words.PaperSize#CUSTOM} does not change existing values.
     * </p>
     * </p>
     *
     * @param value The paper size. The value must be one of {@link com.aspose.words.PaperSize} constants.
     */
    public void setPaperSize(/*PaperSize*/int value)
    {
        // FIX 1474 DV Setting PaperSize to Custom should not change the existing page width and height.
        if (value == PaperSize.CUSTOM)
            return;

        /*Size*/long size = WordUtil.paperSizeToSize(value);
        if (isLandscape())
        {
            // Flip width and height when in landscape mode.
            setAttr(SectAttr.PAGE_WIDTH, msSize.getHeight(size));
            setAttr(SectAttr.PAGE_HEIGHT, msSize.getWidth(size));
        }
        else
        {
            setAttr(SectAttr.PAGE_WIDTH, msSize.getWidth(size));
            setAttr(SectAttr.PAGE_HEIGHT, msSize.getHeight(size));
        }
    }

    private boolean isLandscape() { return (getOrientation() == Orientation.LANDSCAPE); }

    /**
     * Gets the orientation of the page.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Changing {@link com.aspose.words.PageSetup#getOrientation()} / {@link com.aspose.words.PageSetup#setOrientation(int)} swaps {@link com.aspose.words.PageSetup#getPageWidth()} / {@link com.aspose.words.PageSetup#setPageWidth(double)} and {@link com.aspose.words.PageSetup#getPageHeight()} / {@link com.aspose.words.PageSetup#setPageHeight(double)}.
     * </p>
     * </p>
     *
     * @return The orientation of the page. The returned value is one of {@link com.aspose.words.Orientation} constants.
     */
    public /*Orientation*/int getOrientation() { return (/*Orientation*/Integer)fetchAttr(SectAttr.ORIENTATION); }
    /**
     * Sets the orientation of the page.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Changing {@link com.aspose.words.PageSetup#getOrientation()} / {@link com.aspose.words.PageSetup#setOrientation(int)} swaps {@link com.aspose.words.PageSetup#getPageWidth()} / {@link com.aspose.words.PageSetup#setPageWidth(double)} and {@link com.aspose.words.PageSetup#getPageHeight()} / {@link com.aspose.words.PageSetup#setPageHeight(double)}.
     * </p>
     * </p>
     *
     * @param value The orientation of the page. The value must be one of {@link com.aspose.words.Orientation} constants.
     */
    public void setOrientation(/*Orientation*/int value)
    {
        if (getOrientation() != value)
        {
            setAttr(SectAttr.ORIENTATION, value);
            double temp = getPageWidth();
            setPageWidth(getPageHeight());
            setPageHeight(temp);

            // AM. Should we flip margins as well?
        }
    }

    /**
     * Gets the distance (in points) between the left edge of the page and the left boundary of the body text.
     *
     * @return The distance (in points) between the left edge of the page and the left boundary of the body text.
     */
    public double getLeftMargin() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.LEFT_MARGIN)); }
    /**
     * Sets the distance (in points) between the left edge of the page and the left boundary of the body text.
     *
     * @param value The distance (in points) between the left edge of the page and the left boundary of the body text.
     */
    public void setLeftMargin(double value) { setAttr(SectAttr.LEFT_MARGIN, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the distance (in points) between the right edge of the page and the right boundary of the body text.
     *
     * @return The distance (in points) between the right edge of the page and the right boundary of the body text.
     */
    public double getRightMargin() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.RIGHT_MARGIN)); }
    /**
     * Sets the distance (in points) between the right edge of the page and the right boundary of the body text.
     *
     * @param value The distance (in points) between the right edge of the page and the right boundary of the body text.
     */
    public void setRightMargin(double value) { setAttr(SectAttr.RIGHT_MARGIN, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the distance (in points) between the top edge of the page and the top boundary of the body text.
     *
     * @return The distance (in points) between the top edge of the page and the top boundary of the body text.
     */
    public double getTopMargin() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.TOP_MARGIN)); }
    /**
     * Sets the distance (in points) between the top edge of the page and the top boundary of the body text.
     *
     * @param value The distance (in points) between the top edge of the page and the top boundary of the body text.
     */
    public void setTopMargin(double value) { setAttr(SectAttr.TOP_MARGIN, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the distance (in points) between the bottom edge of the page and the bottom boundary of the body text.
     *
     * @return The distance (in points) between the bottom edge of the page and the bottom boundary of the body text.
     */
    public double getBottomMargin() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.BOTTOM_MARGIN)); }
    /**
     * Sets the distance (in points) between the bottom edge of the page and the bottom boundary of the body text.
     *
     * @param value The distance (in points) between the bottom edge of the page and the bottom boundary of the body text.
     */
    public void setBottomMargin(double value) { setAttr(SectAttr.BOTTOM_MARGIN, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the distance (in points) between the header and the top of the page.
     *
     * @return The distance (in points) between the header and the top of the page.
     */
    public double getHeaderDistance() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.HEADER_DISTANCE)); }
    /**
     * Sets the distance (in points) between the header and the top of the page.
     *
     * @param value The distance (in points) between the header and the top of the page.
     */
    public void setHeaderDistance(double value) { setAttr(SectAttr.HEADER_DISTANCE, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the distance (in points) between the footer and the bottom of the page.
     *
     * @return The distance (in points) between the footer and the bottom of the page.
     */
    public double getFooterDistance() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.FOOTER_DISTANCE)); }
    /**
     * Sets the distance (in points) between the footer and the bottom of the page.
     *
     * @param value The distance (in points) between the footer and the bottom of the page.
     */
    public void setFooterDistance(double value) { setAttr(SectAttr.FOOTER_DISTANCE, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the amount of extra space added to the margin for document binding.
     *
     * @return The amount of extra space added to the margin for document binding.
     */
    public double getGutter() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.GUTTER)); }
    /**
     * Sets the amount of extra space added to the margin for document binding.
     *
     * @param value The amount of extra space added to the margin for document binding.
     */
    public void setGutter(double value) { setAttr(SectAttr.GUTTER, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the paper tray (bin) to use for the first page of a section. The value is implementation (printer) specific.
     *
     * @return The paper tray (bin) to use for the first page of a section.
     */
    public int getFirstPageTray() { return (/*int*/Integer)fetchAttr(SectAttr.FIRST_PAGE_TRAY); }
    /**
     * Sets the paper tray (bin) to use for the first page of a section. The value is implementation (printer) specific.
     *
     * @param value The paper tray (bin) to use for the first page of a section.
     */
    public void setFirstPageTray(int value) { setAttr(SectAttr.FIRST_PAGE_TRAY, value); }

    /**
     * Gets the paper tray (bin) to be used for all but the first page of a section. The value is implementation (printer) specific.
     *
     * @return The paper tray (bin) to be used for all but the first page of a section.
     */
    public int getOtherPagesTray() { return (/*int*/Integer)fetchAttr(SectAttr.OTHER_PAGES_TRAY); }
    /**
     * Sets the paper tray (bin) to be used for all but the first page of a section. The value is implementation (printer) specific.
     *
     * @param value The paper tray (bin) to be used for all but the first page of a section.
     */
    public void setOtherPagesTray(int value) { setAttr(SectAttr.OTHER_PAGES_TRAY, value); }

    /**
     * Gets the heading level style that is applied to the chapter titles in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Can be a number from 0 through 9. 0 means no chapter number if applied to page number.
     * </p>
     * <p>
     * Before you can create page numbers that include chapter numbers, the document headings must have a numbered outline format applied.
     * </p>
     * </p>
     *
     * @return The heading level style that is applied to the chapter titles in the document.
     */
    public int getHeadingLevelForChapter() { return (/*int*/Integer)fetchAttr(SectAttr.HEADING_LEVEL_FOR_CHAPTER); }
    /**
     * Sets the heading level style that is applied to the chapter titles in the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Can be a number from 0 through 9. 0 means no chapter number if applied to page number.
     * </p>
     * <p>
     * Before you can create page numbers that include chapter numbers, the document headings must have a numbered outline format applied.
     * </p>
     * </p>
     *
     * @param value The heading level style that is applied to the chapter titles in the document.
     */
    public void setHeadingLevelForChapter(int value) { setAttr(SectAttr.HEADING_LEVEL_FOR_CHAPTER, value); }

    /**
     * Gets the separator character that appears between the chapter number and the page number.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Before you can create page numbers that include chapter numbers, the document headings must have a numbered outline format applied.
     * </p>
     * </p>
     *
     * @return The separator character that appears between the chapter number and the page number. The returned value is one of {@link com.aspose.words.ChapterPageSeparator} constants.
     */
    public /*ChapterPageSeparator*/int getChapterPageSeparator() { return (/*ChapterPageSeparator*/Integer)fetchAttr(SectAttr.CHAPTER_PAGE_SEPARATOR); }
    /**
     * Sets the separator character that appears between the chapter number and the page number.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Before you can create page numbers that include chapter numbers, the document headings must have a numbered outline format applied.
     * </p>
     * </p>
     *
     * @param value The separator character that appears between the chapter number and the page number. The value must be one of {@link com.aspose.words.ChapterPageSeparator} constants.
     */
    public void setChapterPageSeparator(/*ChapterPageSeparator*/int value) { setAttr(SectAttr.CHAPTER_PAGE_SEPARATOR, value); }

    /**
     * Gets the page number format.
     *
     * @return The page number format. The returned value is one of {@link com.aspose.words.NumberStyle} constants.
     */
    public /*NumberStyle*/int getPageNumberStyle() { return (/*NumberStyle*/Integer)fetchAttr(SectAttr.PAGE_NUMBER_STYLE); }
    /**
     * Sets the page number format.
     *
     * @param value The page number format. The value must be one of {@link com.aspose.words.NumberStyle} constants.
     */
    public void setPageNumberStyle(/*NumberStyle*/int value) { setAttr(SectAttr.PAGE_NUMBER_STYLE, value); }

    /**
     * True if page numbering restarts at the beginning of the section.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If set to {@code false}, the {@link com.aspose.words.PageSetup#getRestartPageNumbering()} / {@link com.aspose.words.PageSetup#setRestartPageNumbering(boolean)} property will override the {@link com.aspose.words.PageSetup#getPageStartingNumber()} / {@link com.aspose.words.PageSetup#setPageStartingNumber(int)} property so that page numbering can continue from the previous section.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getRestartPageNumbering() { return (/*boolean*/Boolean)fetchAttr(SectAttr.RESTART_PAGE_NUMBERING); }
    /**
     * True if page numbering restarts at the beginning of the section.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If set to {@code false}, the {@link com.aspose.words.PageSetup#getRestartPageNumbering()} / {@link com.aspose.words.PageSetup#setRestartPageNumbering(boolean)} property will override the {@link com.aspose.words.PageSetup#getPageStartingNumber()} / {@link com.aspose.words.PageSetup#setPageStartingNumber(int)} property so that page numbering can continue from the previous section.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setRestartPageNumbering(boolean value) { setAttr(SectAttr.RESTART_PAGE_NUMBERING, value); }

    /**
     * Gets the starting page number of the section.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The {@link com.aspose.words.PageSetup#getRestartPageNumbering()} / {@link com.aspose.words.PageSetup#setRestartPageNumbering(boolean)} property, if set to {@code false}, will override the {@link com.aspose.words.PageSetup#getPageStartingNumber()} / {@link com.aspose.words.PageSetup#setPageStartingNumber(int)} property so that page numbering can continue from the previous section.
     * </p>
     *
     * @return The starting page number of the section.
     */
    public int getPageStartingNumber() { return (/*int*/Integer)fetchAttr(SectAttr.PAGE_STARTING_NUMBER); }
    /**
     * Sets the starting page number of the section.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The {@link com.aspose.words.PageSetup#getRestartPageNumbering()} / {@link com.aspose.words.PageSetup#setRestartPageNumbering(boolean)} property, if set to {@code false}, will override the {@link com.aspose.words.PageSetup#getPageStartingNumber()} / {@link com.aspose.words.PageSetup#setPageStartingNumber(int)} property so that page numbering can continue from the previous section.
     * </p>
     *
     * @param value The starting page number of the section.
     */
    public void setPageStartingNumber(int value) { setAttr(SectAttr.PAGE_STARTING_NUMBER, value); }

    /**
     * Gets the way line numbering runs that is, whether it starts over at the beginning of a new page or section or runs continuously.
     *
     * @return The way line numbering runs that is, whether it starts over at the beginning of a new page or section or runs continuously. The returned value is one of {@link com.aspose.words.LineNumberRestartMode} constants.
     */
    public /*LineNumberRestartMode*/int getLineNumberRestartMode() { return (/*LineNumberRestartMode*/Integer)fetchAttr(SectAttr.LINE_NUMBER_RESTART_MODE); }
    /**
     * Sets the way line numbering runs that is, whether it starts over at the beginning of a new page or section or runs continuously.
     *
     * @param value The way line numbering runs that is, whether it starts over at the beginning of a new page or section or runs continuously. The value must be one of {@link com.aspose.words.LineNumberRestartMode} constants.
     */
    public void setLineNumberRestartMode(/*LineNumberRestartMode*/int value) { setAttr(SectAttr.LINE_NUMBER_RESTART_MODE, value); }

    /**
     * Gets the numeric increment for line numbers.
     *
     * @return The numeric increment for line numbers.
     */
    public int getLineNumberCountBy() { return (/*int*/Integer)fetchAttr(SectAttr.LINE_NUMBER_COUNT_BY); }
    /**
     * Sets the numeric increment for line numbers.
     *
     * @param value The numeric increment for line numbers.
     */
    public void setLineNumberCountBy(int value) { setAttr(SectAttr.LINE_NUMBER_COUNT_BY, value); }

    /**
     * Gets distance between the right edge of line numbers and the left edge of the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Set this property to zero for automatic distance between the line numbers and text of the document.
     * </p>
     *
     * @return Distance between the right edge of line numbers and the left edge of the document.
     */
    public double getLineNumberDistanceFromText() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.LINE_NUMBER_DISTANCE_FROM_TEXT)); }
    /**
     * Sets distance between the right edge of line numbers and the left edge of the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Set this property to zero for automatic distance between the line numbers and text of the document.
     * </p>
     *
     * @param value Distance between the right edge of line numbers and the left edge of the document.
     */
    public void setLineNumberDistanceFromText(double value) { setAttr(SectAttr.LINE_NUMBER_DISTANCE_FROM_TEXT, ConvertUtilCore.pointToTwip(value)); }

    /**
     * Gets the starting line number.
     *
     * @return The starting line number.
     */
    public int getLineStartingNumber() { return (/*int*/Integer)fetchAttr(SectAttr.LINE_STARTING_NUMBER); }
    /**
     * Sets the starting line number.
     *
     * @param value The starting line number.
     */
    public void setLineStartingNumber(int value) { setAttr(SectAttr.LINE_STARTING_NUMBER, value); }

    /**
     * Returns a collection that represents the set of text columns.
     *
     * @return A collection that represents the set of text columns.
     */
    public TextColumnCollection getTextColumns()
    {
        if (mTextColumnsCache == null)
            mTextColumnsCache = new TextColumnCollection(this);
        return mTextColumnsCache;
    }

    /**
     * Gets whether Microsoft Word uses gutters for the section based on a right-to-left language or a left-to-right language.
     *
     * @return Whether Microsoft Word uses gutters for the section based on a right-to-left language or a left-to-right language.
     */
    public boolean getRtlGutter() { return (/*boolean*/Boolean)fetchAttr(SectAttr.RTL_GUTTER); }
    /**
     * Sets whether Microsoft Word uses gutters for the section based on a right-to-left language or a left-to-right language.
     *
     * @param value Whether Microsoft Word uses gutters for the section based on a right-to-left language or a left-to-right language.
     */
    public void setRtlGutter(boolean value) { setAttr(SectAttr.RTL_GUTTER, value); }

    /**
     * Specifies where the page border is positioned relative to intersecting texts and objects.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getBorderAlwaysInFront() { return (/*boolean*/Boolean)fetchAttr(SectAttr.BORDER_ALWAYS_IN_FRONT); }
    /**
     * Specifies where the page border is positioned relative to intersecting texts and objects.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setBorderAlwaysInFront(boolean value) { setAttr(SectAttr.BORDER_ALWAYS_IN_FRONT, value); }

    /**
     * Gets a value that indicates whether the specified page border is measured from the edge of the page or from the text it surrounds.
     *
     * @return A value that indicates whether the specified page border is measured from the edge of the page or from the text it surrounds. The returned value is one of {@link com.aspose.words.PageBorderDistanceFrom} constants.
     */
    public /*PageBorderDistanceFrom*/int getBorderDistanceFrom() { return (/*PageBorderDistanceFrom*/Integer)fetchAttr(SectAttr.BORDER_DISTANCE_FROM); }
    /**
     * Sets a value that indicates whether the specified page border is measured from the edge of the page or from the text it surrounds.
     *
     * @param value A value that indicates whether the specified page border is measured from the edge of the page or from the text it surrounds. The value must be one of {@link com.aspose.words.PageBorderDistanceFrom} constants.
     */
    public void setBorderDistanceFrom(/*PageBorderDistanceFrom*/int value) { setAttr(SectAttr.BORDER_DISTANCE_FROM, value); }

    /**
     * Specifies which pages the page border is printed on.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.PageBorderAppliesTo} constants.
     */
    public /*PageBorderAppliesTo*/int getBorderAppliesTo() { return (/*PageBorderAppliesTo*/Integer)fetchAttr(SectAttr.BORDER_APPLIES_TO); }
    /**
     * Specifies which pages the page border is printed on.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.PageBorderAppliesTo} constants.
     */
    public void setBorderAppliesTo(/*PageBorderAppliesTo*/int value) { setAttr(SectAttr.BORDER_APPLIES_TO, value); }

    /**
     * Specifies whether the page border includes or excludes the header.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, changing this property affects all sections in the document.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getBorderSurroundsHeader() { return !mDocPr.BordersDoNotSurroundHeader; }
    /**
     * Specifies whether the page border includes or excludes the header.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, changing this property affects all sections in the document.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setBorderSurroundsHeader(boolean value) { mDocPr.BordersDoNotSurroundHeader = !value; }

    /**
     * Specifies whether the page border includes or excludes the footer.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, changing this property affects all sections in the document.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getBorderSurroundsFooter() { return !mDocPr.BordersDoNotSurroundFooter; }
    /**
     * Specifies whether the page border includes or excludes the footer.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, changing this property affects all sections in the document.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setBorderSurroundsFooter(boolean value) { mDocPr.BordersDoNotSurroundFooter = !value; }

    /**
     * Gets a collection of the page borders.
     *
     * @return A collection of the page borders.
     */
    public BorderCollection getBorders()
    {
        if (mBordersCache == null)
            mBordersCache = new BorderCollection(this);
        return mBordersCache;
    }

    /**
     * Provides options that control numbering and positioning of footnotes in this section.
     *
     * @return The corresponding {@link com.aspose.words.FootnoteOptions} value.
     */
    public FootnoteOptions getFootnoteOptions()
    {
        if (mFootnoteOptionsCache == null)
            mFootnoteOptionsCache = new FootnoteOptions(mParent);
        return mFootnoteOptionsCache;
    }

    /**
     * Provides options that control numbering and positioning of endnotes in this section.
     *
     * @return The corresponding {@link com.aspose.words.EndnoteOptions} value.
     */
    public EndnoteOptions getEndnoteOptions()
    {
        if (mEndnoteOptionsCache == null)
            mEndnoteOptionsCache = new EndnoteOptions(mParent);
        return mEndnoteOptionsCache;
    }

    /**
     * Allows to specify {@link com.aspose.words.PageSetup#getTextOrientation()} / {@link com.aspose.words.PageSetup#setTextOrientation(int)} for the whole page. Default value is {@link com.aspose.words.TextOrientation#HORIZONTAL}
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This property is only supported for MS Word native formats DOCX, WML, RTF and DOC.
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.TextOrientation} constants.
     */
    public /*TextOrientation*/int getTextOrientation() { return TextFlowOrientationConverter.fromTextFlow(getTextFlow()); }
    /**
     * Allows to specify {@link com.aspose.words.PageSetup#getTextOrientation()} / {@link com.aspose.words.PageSetup#setTextOrientation(int)} for the whole page. Default value is {@link com.aspose.words.TextOrientation#HORIZONTAL}
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * This property is only supported for MS Word native formats DOCX, WML, RTF and DOC.
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.TextOrientation} constants.
     */
    public void setTextOrientation(/*TextOrientation*/int value) { setTextFlow(TextFlowOrientationConverter.fromTextOrientation(value)); }

    /// <summary>
    /// Gets or sets space between characters that allows defining the number of characters per line for a document.
    /// docGrid/@char-space
    /// </summary>
    /// <remarks>
    /// This attribute's value shall be specified by multiplying the difference between the desired character
    /// pitch and the character pitch for that character in the font size of the Normal font by 4096. If this
    /// attribute is omitted, the default value is zero.
    /// </remarks>
    int getCharSpace() { return (/*int*/Integer)fetchAttr(SectAttr.CHAR_SPACE); }
    void setCharSpace(int value) { setAttr(SectAttr.CHAR_SPACE, value); }

    /// <summary>
    /// Gets or sets the line pitch and space between lines. The number of lines
    /// per page will automatically be adjusted to fit the space between the lines.
    /// docGrid/@line-pitch
    /// </summary>
    double getLinePitch() { return ConvertUtilCore.twipToPoint((/*int*/Integer)fetchAttr(SectAttr.LINE_PITCH)); }
    void setLinePitch(double value) { setAttr(SectAttr.LINE_PITCH, ConvertUtilCore.pointToTwip(value)); }

    /// <summary>
    /// Specifies the text direction within this section.
    /// </summary>
    /*TextFlow*/int getTextFlow() { return (/*TextFlow*/Integer)fetchAttr(SectAttr.TEXT_FLOW); }
    void setTextFlow(/*TextFlow*/int value) { setAttr(SectAttr.TEXT_FLOW, value); }

    /// <summary>
    /// Gets or sets internal paper code to ensure the proper type is chosen if size matches size
    /// of multiple paper types supported by your printer.
    ///
    /// Somewhat obscure field, does not look like PaperSize anyway.
    /// pgSz/@code in WordML.
    /// </summary>
    int getPaperCode() { return (/*int*/Integer)fetchAttr(SectAttr.PAPER_CODE); }
    void setPaperCode(int value) { setAttr(SectAttr.PAPER_CODE, value); }

    /// <summary>
    /// True when this section is unprotected in a protected document.
    /// </summary>
    boolean getUnlocked() { return (/*boolean*/Boolean)fetchAttr(SectAttr.UNLOCKED); }
    void setUnlocked(boolean value) { setAttr(SectAttr.UNLOCKED, value); }

    ISectionAttrSource getParent() { return mParent; }

    /// <summary>
    /// Gets a flag indicating that text line is oriented horizontally.
    /// </summary>
    private boolean isHorizontalTextLine()
    {
        return getTextOrientation() == TextOrientation.HORIZONTAL ||
            getTextOrientation() == TextOrientation.HORIZONTAL_ROTATED_FAR_EAST;
    }

    private Object fetchAttr(int key)
    {
        if ((mDocument != null) && (mDocument.getRevisionsView() == RevisionsView.FINAL))
            return fetchAttr(key, RevisionsView.FINAL);

        return mParent.fetchSectionAttr(key);
    }

    private Object fetchAttr(int key, /*RevisionsView*/int revisionsView)
    {
        return mParent.fetchSectionAttr(key, revisionsView);
    }

    private void setAttr(int key, Object value)
    {
        if ((mDocument != null) && (mDocument.getRevisionsView() == RevisionsView.FINAL))
            setAttr(key, value, RevisionsView.FINAL);
        else
            mParent.setSectionAttr(key, value);
    }

    private void setAttr(int key, Object value, /*RevisionsView*/int revisionsView)
    {
        mParent.setSectionAttr(key, value, revisionsView);
    }

    /// <summary>
    /// Creates an instance of <see cref="PageMarginCalculator"/> that allows calculation of page margins and
    /// other metrics for different multiple page setups.
    /// </summary>
    private PageMarginCalculator createPageMarginCalculator()
    {
        return new PageMarginCalculator(mParent, mDocPr,
            (/*Orientation*/Integer)mFirstSectionAttrSource.fetchSectionAttr(SectAttr.ORIENTATION));
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IBorderAttrSource.*/getDirectBorderAttr(int key)
    {
        return mParent.getDirectSectionAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IBorderAttrSource.*/fetchInheritedBorderAttr(int key)
    {
        return mParent.fetchInheritedSectionAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IBorderAttrSource.*/setBorderAttr(int key, Object value)
    {
        mParent.setSectionAttr(key, value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public SortedList<Integer, Integer> /*IBorderAttrSource.*/getPossibleBorderKeys() { return G_PAGE_BORDERS; }

    private /*final*/ Document mDocument;
    private /*final*/ ISectionAttrSource mParent;
    private /*final*/ DocPr mDocPr;
    private /*final*/ StyleCollection mStyles;
    private /*final*/ ISectionAttrSource mFirstSectionAttrSource;
    private TextColumnCollection mTextColumnsCache;
    private BorderCollection mBordersCache;
    private FootnoteOptions mFootnoteOptionsCache;
    private EndnoteOptions mEndnoteOptionsCache;

    /// <summary>
    /// Map of possible page border types to attribute names.
    /// </summary>
    private static /*final*/ SortedList<Integer, Integer> G_PAGE_BORDERS = new SortedList<Integer, Integer>();

    /// <summary>
    /// Map of page margins presets.
    /// </summary>
    private static /*final*/ LinkedHashMap<Integer, LocaleDefaults.Margins> G_PAGE_MARGINS_PRESETS = new LinkedHashMap<Integer, LocaleDefaults.Margins>();

    /// <summary>
    /// Static ctor.
    /// </summary>
    static/* PageSetup()*/
    {
        G_PAGE_BORDERS.add(BorderType.TOP, SectAttr.BORDER_TOP);
        G_PAGE_BORDERS.add(BorderType.LEFT, SectAttr.BORDER_LEFT);
        G_PAGE_BORDERS.add(BorderType.BOTTOM, SectAttr.BORDER_BOTTOM);
        G_PAGE_BORDERS.add(BorderType.RIGHT, SectAttr.BORDER_RIGHT);

        msDictionary.add(G_PAGE_MARGINS_PRESETS, Margins.NARROW, new LocaleDefaults.Margins(720, 720, 720, 720));
        msDictionary.add(G_PAGE_MARGINS_PRESETS, Margins.MODERATE, new LocaleDefaults.Margins(1080, 1080, 1440, 1440));
        msDictionary.add(G_PAGE_MARGINS_PRESETS, Margins.WIDE, new LocaleDefaults.Margins(2880, 2880, 1440, 1440));
        msDictionary.add(G_PAGE_MARGINS_PRESETS, Margins.MIRRORED, new LocaleDefaults.Margins(1800, 1440, 1440, 1440));
    }
}

