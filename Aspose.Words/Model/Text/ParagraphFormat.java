// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 10/05/2005 by Roman Korchagin
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ConvertUtilCore;
import com.aspose.ArgumentUtil;
import com.aspose.ms.System.Collections.SortedList;


/**
 * Represents all the formatting for a paragraph.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-paragraphs/">
 * Working with Paragraphs
 * </a>
 *  documentation article.
 * </p>
 */
public class ParagraphFormat implements IBorderAttrSource, IShadingAttrSource
{
    /// <summary>
    /// Ctor.
    /// </summary>
    /// <param name="parent">The object that provides paragraph attributes.</param>
    /// <param name="styles">The styles of the document, needed for resolution of some properties.
    /// It is possible to pass <c>null</c> here, but some of the properties will throw.</param>
    ParagraphFormat(IParaAttrSource parent, StyleCollection styles)
    {
        mParent = parent;
        mStyles = styles;
    }

    /**
     * Resets to default paragraph formatting.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Default paragraph formatting is Normal style, left aligned, no indentation, no spacing, no borders and no shading.
     * </p>
     */
    public void clearFormatting()
    {
        mParent.clearParaAttrs();
    }

    /**
     * Gets text alignment for the paragraph.
     *
     * @return Text alignment for the paragraph. The returned value is one of {@link com.aspose.words.ParagraphAlignment} constants.
     */
    public /*ParagraphAlignment*/int getAlignment() { return (/*ParagraphAlignment*/Integer)mParent.fetchParaAttr(ParaAttr.ALIGNMENT); }
    /**
     * Sets text alignment for the paragraph.
     *
     * @param value Text alignment for the paragraph. The value must be one of {@link com.aspose.words.ParagraphAlignment} constants.
     */
    public void setAlignment(/*ParagraphAlignment*/int value) { mParent.setParaAttr(ParaAttr.ALIGNMENT, value); }

    /**
     * Gets fonts vertical position on a line.
     *
     * @return Fonts vertical position on a line. The returned value is one of {@link com.aspose.words.BaselineAlignment} constants.
     */
    public /*BaselineAlignment*/int getBaselineAlignment() { return (/*BaselineAlignment*/Integer)mParent.fetchParaAttr(ParaAttr.BASELINE_ALIGNMENT); }
    /**
     * Sets fonts vertical position on a line.
     *
     * @param value Fonts vertical position on a line. The value must be one of {@link com.aspose.words.BaselineAlignment} constants.
     */
    public void setBaselineAlignment(/*BaselineAlignment*/int value) { mParent.setParaAttr(ParaAttr.BASELINE_ALIGNMENT, value); }

    boolean isJustified()
    {
        return
            ((getAlignment() == ParagraphAlignment.JUSTIFY) ||
            (getAlignment() == ParagraphAlignment.DISTRIBUTED));
    }

    /**
     * When {@code true}, {@link com.aspose.words.ParagraphFormat#getSpaceBefore()} / {@link com.aspose.words.ParagraphFormat#setSpaceBefore(double)} and {@link com.aspose.words.ParagraphFormat#getSpaceAfter()} / {@link com.aspose.words.ParagraphFormat#setSpaceAfter(double)} will be ignored between the paragraphs of the same style.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This setting only takes affect when applied to a paragraph style. If applied to a paragraph directly, it has no effect.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getNoSpaceBetweenParagraphsOfSameStyle() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.NO_SPACE_BETWEEN_SAME_STYLE); }
    /**
     * When {@code true}, {@link com.aspose.words.ParagraphFormat#getSpaceBefore()} / {@link com.aspose.words.ParagraphFormat#setSpaceBefore(double)} and {@link com.aspose.words.ParagraphFormat#getSpaceAfter()} / {@link com.aspose.words.ParagraphFormat#setSpaceAfter(double)} will be ignored between the paragraphs of the same style.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This setting only takes affect when applied to a paragraph style. If applied to a paragraph directly, it has no effect.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setNoSpaceBetweenParagraphsOfSameStyle(boolean value) { mParent.setParaAttr(ParaAttr.NO_SPACE_BETWEEN_SAME_STYLE, value); }

    boolean getSideBySide() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.SIDE_BY_SIDE); }
    void setSideBySide(boolean value) { mParent.setParaAttr(ParaAttr.SIDE_BY_SIDE, value); }

    /**
     * True if all lines in the paragraph are to remain on the same page.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getKeepTogether() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.KEEP_TOGETHER); }
    /**
     * True if all lines in the paragraph are to remain on the same page.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setKeepTogether(boolean value) { mParent.setParaAttr(ParaAttr.KEEP_TOGETHER, value); }

    /**
     * True if the paragraph is to remains on the same page as the paragraph that follows it.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getKeepWithNext() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.KEEP_WITH_NEXT); }
    /**
     * True if the paragraph is to remains on the same page as the paragraph that follows it.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setKeepWithNext(boolean value) { mParent.setParaAttr(ParaAttr.KEEP_WITH_NEXT, value); }

    /**
     * True if a page break is forced before the paragraph.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getPageBreakBefore() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.PAGE_BREAK_BEFORE); }
    /**
     * True if a page break is forced before the paragraph.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setPageBreakBefore(boolean value) { mParent.setParaAttr(ParaAttr.PAGE_BREAK_BEFORE, value); }

    /**
     * Specifies whether the current paragraph's lines should be exempted from line numbering which is applied in the parent section.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getSuppressLineNumbers() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.SUPPRESS_LINE_NUMBERS); }
    /**
     * Specifies whether the current paragraph's lines should be exempted from line numbering which is applied in the parent section.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setSuppressLineNumbers(boolean value) { mParent.setParaAttr(ParaAttr.SUPPRESS_LINE_NUMBERS, value); }

    /**
     * Specifies whether the current paragraph should be exempted from any hyphenation which is applied in the document settings.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getSuppressAutoHyphens() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.SUPPRESS_AUTO_HYPHENS); }
    /**
     * Specifies whether the current paragraph should be exempted from any hyphenation which is applied in the document settings.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setSuppressAutoHyphens(boolean value) { mParent.setParaAttr(ParaAttr.SUPPRESS_AUTO_HYPHENS, value); }

    /**
     * True if the first and last lines in the paragraph are to remain on the same page as the rest of the paragraph.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getWidowControl() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.WIDOW_CONTROL); }
    /**
     * True if the first and last lines in the paragraph are to remain on the same page as the rest of the paragraph.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setWidowControl(boolean value) { mParent.setParaAttr(ParaAttr.WIDOW_CONTROL, value); }

    /**
     * Gets a flag indicating whether inter-character spacing is automatically adjusted between regions of Latin text and regions of East Asian text in the current paragraph.
     *
     * @return A flag indicating whether inter-character spacing is automatically adjusted between regions of Latin text and regions of East Asian text in the current paragraph.
     */
    public boolean getAddSpaceBetweenFarEastAndAlpha() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.ADD_SPACE_BETWEEN_FAR_EAST_AND_ALPHA); }
    /**
     * Sets a flag indicating whether inter-character spacing is automatically adjusted between regions of Latin text and regions of East Asian text in the current paragraph.
     *
     * @param value A flag indicating whether inter-character spacing is automatically adjusted between regions of Latin text and regions of East Asian text in the current paragraph.
     */
    public void setAddSpaceBetweenFarEastAndAlpha(boolean value) { mParent.setParaAttr(ParaAttr.ADD_SPACE_BETWEEN_FAR_EAST_AND_ALPHA, value); }

    /**
     * Gets a flag indicating whether inter-character spacing is automatically adjusted between regions of numbers and regions of East Asian text in the current paragraph.
     *
     * @return A flag indicating whether inter-character spacing is automatically adjusted between regions of numbers and regions of East Asian text in the current paragraph.
     */
    public boolean getAddSpaceBetweenFarEastAndDigit() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.ADD_SPACE_BETWEEN_FAR_EAST_AND_DIGIT); }
    /**
     * Sets a flag indicating whether inter-character spacing is automatically adjusted between regions of numbers and regions of East Asian text in the current paragraph.
     *
     * @param value A flag indicating whether inter-character spacing is automatically adjusted between regions of numbers and regions of East Asian text in the current paragraph.
     */
    public void setAddSpaceBetweenFarEastAndDigit(boolean value) { mParent.setParaAttr(ParaAttr.ADD_SPACE_BETWEEN_FAR_EAST_AND_DIGIT, value); }

    /**
     * Gets a flag indicating whether East Asian line-breaking rules are applied to the current paragraph.
     *
     * @return A flag indicating whether East Asian line-breaking rules are applied to the current paragraph.
     */
    public boolean getFarEastLineBreakControl() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.FAR_EAST_LINE_BREAK_CONTROL); }
    /**
     * Sets a flag indicating whether East Asian line-breaking rules are applied to the current paragraph.
     *
     * @param value A flag indicating whether East Asian line-breaking rules are applied to the current paragraph.
     */
    public void setFarEastLineBreakControl(boolean value) { mParent.setParaAttr(ParaAttr.FAR_EAST_LINE_BREAK_CONTROL, value); }

    /**
     * If this property is {@code false}, Latin text in the middle of a word can be wrapped for the current paragraph. Otherwise Latin text is wrapped by whole words.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getWordWrap() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.WORD_WRAP); }
    /**
     * If this property is {@code false}, Latin text in the middle of a word can be wrapped for the current paragraph. Otherwise Latin text is wrapped by whole words.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setWordWrap(boolean value) { mParent.setParaAttr(ParaAttr.WORD_WRAP, value); }

    /**
     * Gets a flag indicating whether hanging punctuation is enabled for the current paragraph.
     *
     * @return A flag indicating whether hanging punctuation is enabled for the current paragraph.
     */
    public boolean getHangingPunctuation() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.HANGING_PUNCTUATION); }
    /**
     * Sets a flag indicating whether hanging punctuation is enabled for the current paragraph.
     *
     * @param value A flag indicating whether hanging punctuation is enabled for the current paragraph.
     */
    public void setHangingPunctuation(boolean value) { mParent.setParaAttr(ParaAttr.HANGING_PUNCTUATION, value); }

    boolean getTopLinePunctuation() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.TOP_LINE_PUNCTUATION); }
    void setTopLinePunctuation(boolean value) { mParent.setParaAttr(ParaAttr.TOP_LINE_PUNCTUATION, value); }

    boolean getAutoAdjustRightIndent() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.AUTO_ADJUST_RIGHT_INDENT); }
    void setAutoAdjustRightIndent(boolean value) { mParent.setParaAttr(ParaAttr.AUTO_ADJUST_RIGHT_INDENT, value); }

    /**
     * Gets whether this is a right-to-left paragraph.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@code true}, the runs and other inline objects in this paragraph are laid out right to left.
     * </p>
     * </p>
     *
     * @return Whether this is a right-to-left paragraph.
     */
    public boolean getBidi() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.BIDI); }
    /**
     * Sets whether this is a right-to-left paragraph.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@code true}, the runs and other inline objects in this paragraph are laid out right to left.
     * </p>
     * </p>
     *
     * @param value Whether this is a right-to-left paragraph.
     */
    public void setBidi(boolean value) { mParent.setParaAttr(ParaAttr.BIDI, value); }

    /**
     * Gets the value (in points) that represents the left indent for paragraph.
     *
     * @return The value (in points) that represents the left indent for paragraph.
     */
    public double getLeftIndent() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.LEFT_INDENT)); }
    /**
     * Sets the value (in points) that represents the left indent for paragraph.
     *
     * @param value The value (in points) that represents the left indent for paragraph.
     */
    public void setLeftIndent(double value)
    {
        mParent.removeParaAttr(ParaAttr.LEFT_INDENT_UNITS);
        mParent.setParaAttr(ParaAttr.LEFT_INDENT, ConvertUtilCore.pointToTwip(value));
    }

    /**
     * Gets the left indent value (in characters) for the specified paragraphs.
     *
     * @return The left indent value (in characters) for the specified paragraphs.
     */
    public double getCharacterUnitLeftIndent() { return ((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.LEFT_INDENT_UNITS)) / 100.0; }
    /**
     * Sets the left indent value (in characters) for the specified paragraphs.
     *
     * @param value The left indent value (in characters) for the specified paragraphs.
     */
    public void setCharacterUnitLeftIndent(double value) { mParent.setParaAttr(ParaAttr.LEFT_INDENT_UNITS, (int)(value * 100.0)); }

    /**
     * Gets the value (in points) that represents the right indent for paragraph.
     *
     * @return The value (in points) that represents the right indent for paragraph.
     */
    public double getRightIndent() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.RIGHT_INDENT)); }
    /**
     * Sets the value (in points) that represents the right indent for paragraph.
     *
     * @param value The value (in points) that represents the right indent for paragraph.
     */
    public void setRightIndent(double value)
    {
        mParent.removeParaAttr(ParaAttr.RIGHT_INDENT_UNITS);
        mParent.setParaAttr(ParaAttr.RIGHT_INDENT, ConvertUtilCore.pointToTwip(value));
    }

    /**
     * Gets the right indent value (in characters) for the specified paragraphs.
     *
     * @return The right indent value (in characters) for the specified paragraphs.
     */
    public double getCharacterUnitRightIndent() { return ((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.RIGHT_INDENT_UNITS)) / 100.0; }
    /**
     * Sets the right indent value (in characters) for the specified paragraphs.
     *
     * @param value The right indent value (in characters) for the specified paragraphs.
     */
    public void setCharacterUnitRightIndent(double value) { mParent.setParaAttr(ParaAttr.RIGHT_INDENT_UNITS, (int)(value * 100.0)); }

    /**
     * Gets the value (in points) for a first line or hanging indent.
     * <p>
     * Use positive values to set the first-line indent, and negative values to set the hanging indent.
     * </p>
     *
     * @return The value (in points) for a first line or hanging indent.
     */
    public double getFirstLineIndent() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FIRST_LINE_INDENT)); }
    /**
     * Sets the value (in points) for a first line or hanging indent.
     * <p>
     * Use positive values to set the first-line indent, and negative values to set the hanging indent.
     * </p>
     *
     * @param value The value (in points) for a first line or hanging indent.
     */
    public void setFirstLineIndent(double value)
    {
        mParent.removeParaAttr(ParaAttr.FIRST_LINE_INDENT_UNITS);
        mParent.setParaAttr(ParaAttr.FIRST_LINE_INDENT, ConvertUtilCore.pointToTwip(value));
    }

    /**
     * Gets the value (in characters) for the first-line or hanging indent.
     * <p>
     * Use positive values to set the first-line indent, and negative values to set the hanging indent.
     * </p>
     *
     * @return The value (in characters) for the first-line or hanging indent.
     */
    public double getCharacterUnitFirstLineIndent() { return ((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FIRST_LINE_INDENT_UNITS)) / 100.0; }
    /**
     * Sets the value (in characters) for the first-line or hanging indent.
     * <p>
     * Use positive values to set the first-line indent, and negative values to set the hanging indent.
     * </p>
     *
     * @param value The value (in characters) for the first-line or hanging indent.
     */
    public void setCharacterUnitFirstLineIndent(double value) { mParent.setParaAttr(ParaAttr.FIRST_LINE_INDENT_UNITS, (int)(value * 100.0)); }

    /**
     * True if the amount of spacing before the paragraph is set automatically.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When set to {@code true}, overrides the effect of {@link com.aspose.words.ParagraphFormat#getSpaceBefore()} / {@link com.aspose.words.ParagraphFormat#setSpaceBefore(double)}.
     * </p>
     * </p>
     * <p>
     * <p>
     * When you set paragraph Space Before and Space After to Auto, Microsoft Word adds 14 points spacing between paragraphs automatically according to the following rules:
     * </p>
     * <ul>
     * <li>
     * Normally, spacing is added after all paragraphs.
     * </li>
     * <li>
     * In a bulleted or numbered list, spacing is added only after the last item in the list. Spacing is not added between the list items.
     * </li>
     * <li>
     * In a nested bulleted or numbered list spacing is not added.
     * </li>
     * <li>
     * Spacing is normally added after a table.
     * </li>
     * <li>
     * Spacing is not added after a table if it is the last block in a table cell.
     * </li>
     * <li>
     * Spacing is not added after the last paragraph in a table cell.
     * </li>
     * </ul>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getSpaceBeforeAuto() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.SPACE_BEFORE_AUTO); }
    /**
     * True if the amount of spacing before the paragraph is set automatically.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When set to {@code true}, overrides the effect of {@link com.aspose.words.ParagraphFormat#getSpaceBefore()} / {@link com.aspose.words.ParagraphFormat#setSpaceBefore(double)}.
     * </p>
     * </p>
     * <p>
     * <p>
     * When you set paragraph Space Before and Space After to Auto, Microsoft Word adds 14 points spacing between paragraphs automatically according to the following rules:
     * </p>
     * <ul>
     * <li>
     * Normally, spacing is added after all paragraphs.
     * </li>
     * <li>
     * In a bulleted or numbered list, spacing is added only after the last item in the list. Spacing is not added between the list items.
     * </li>
     * <li>
     * In a nested bulleted or numbered list spacing is not added.
     * </li>
     * <li>
     * Spacing is normally added after a table.
     * </li>
     * <li>
     * Spacing is not added after a table if it is the last block in a table cell.
     * </li>
     * <li>
     * Spacing is not added after the last paragraph in a table cell.
     * </li>
     * </ul>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setSpaceBeforeAuto(boolean value) { mParent.setParaAttr(ParaAttr.SPACE_BEFORE_AUTO, value); }

    /**
     * True if the amount of spacing after the paragraph is set automatically.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When set to {@code true}, overrides the effect of {@link com.aspose.words.ParagraphFormat#getSpaceAfter()} / {@link com.aspose.words.ParagraphFormat#setSpaceAfter(double)}.
     * </p>
     * </p>
     * <p>
     * <p>
     * When you set paragraph Space Before and Space After to Auto, Microsoft Word adds 14 points spacing between paragraphs automatically according to the following rules:
     * </p>
     * <ul>
     * <li>
     * Normally, spacing is added after all paragraphs.
     * </li>
     * <li>
     * In a bulleted or numbered list, spacing is added only after the last item in the list. Spacing is not added between the list items.
     * </li>
     * <li>
     * In a nested bulleted or numbered list spacing is not added.
     * </li>
     * <li>
     * Spacing is normally added after a table.
     * </li>
     * <li>
     * Spacing is not added after a table if it is the last block in a table cell.
     * </li>
     * <li>
     * Spacing is not added after the last paragraph in a table cell.
     * </li>
     * </ul>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getSpaceAfterAuto() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.SPACE_AFTER_AUTO); }
    /**
     * True if the amount of spacing after the paragraph is set automatically.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When set to {@code true}, overrides the effect of {@link com.aspose.words.ParagraphFormat#getSpaceAfter()} / {@link com.aspose.words.ParagraphFormat#setSpaceAfter(double)}.
     * </p>
     * </p>
     * <p>
     * <p>
     * When you set paragraph Space Before and Space After to Auto, Microsoft Word adds 14 points spacing between paragraphs automatically according to the following rules:
     * </p>
     * <ul>
     * <li>
     * Normally, spacing is added after all paragraphs.
     * </li>
     * <li>
     * In a bulleted or numbered list, spacing is added only after the last item in the list. Spacing is not added between the list items.
     * </li>
     * <li>
     * In a nested bulleted or numbered list spacing is not added.
     * </li>
     * <li>
     * Spacing is normally added after a table.
     * </li>
     * <li>
     * Spacing is not added after a table if it is the last block in a table cell.
     * </li>
     * <li>
     * Spacing is not added after the last paragraph in a table cell.
     * </li>
     * </ul>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setSpaceAfterAuto(boolean value) { mParent.setParaAttr(ParaAttr.SPACE_AFTER_AUTO, value); }

    /**
     * Gets the amount of spacing (in points) before the paragraph.
     *
     * @throws java.lang.IllegalArgumentException Throws when argument was out of the range of valid values.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Has no effect when {@link com.aspose.words.ParagraphFormat#getSpaceBeforeAuto()} / {@link com.aspose.words.ParagraphFormat#setSpaceBeforeAuto(boolean)} is {@code true}.
     * </p>
     * <p>
     * Valid values range from 0 to 1584 inclusive.
     * </p>
     * </p>
     * @return The amount of spacing (in points) before the paragraph.
     */
    public double getSpaceBefore() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.SPACE_BEFORE)); }
    /**
     * Sets the amount of spacing (in points) before the paragraph.
     *
     * @throws java.lang.IllegalArgumentException Throws when argument was out of the range of valid values.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Has no effect when {@link com.aspose.words.ParagraphFormat#getSpaceBeforeAuto()} / {@link com.aspose.words.ParagraphFormat#setSpaceBeforeAuto(boolean)} is {@code true}.
     * </p>
     * <p>
     * Valid values range from 0 to 1584 inclusive.
     * </p>
     * </p>
     * @param value The amount of spacing (in points) before the paragraph.
     */
    public void setSpaceBefore(double value)
    {
        ArgumentUtil.validateRange(value, 0.0, 0.0, 1584.0, 1584.0, true, "SpaceBefore");

        // AM. Actually Word does not remove units when normal spacing/indent set but
        // lets postpone till customer requests.
        mParent.removeParaAttr(ParaAttr.SPACE_BEFORE_UNITS);
        mParent.setParaAttr(ParaAttr.SPACE_BEFORE, ConvertUtilCore.pointToTwip(value));
    }

    /**
     * Gets the amount of spacing (in gridlines) before the paragraphs.
     *
     * @return The amount of spacing (in gridlines) before the paragraphs.
     */
    public double getLineUnitBefore() { return ((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.SPACE_BEFORE_UNITS)) / 100.0; }
    /**
     * Sets the amount of spacing (in gridlines) before the paragraphs.
     *
     * @param value The amount of spacing (in gridlines) before the paragraphs.
     */
    public void setLineUnitBefore(double value) { mParent.setParaAttr(ParaAttr.SPACE_BEFORE_UNITS, (int)(value * 100.0)); }

    /**
     * Gets the amount of spacing (in points) after the paragraph.
     *
     * @throws java.lang.IllegalArgumentException Throws when argument was out of the range of valid values.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Has no effect when {@link com.aspose.words.ParagraphFormat#getSpaceAfterAuto()} / {@link com.aspose.words.ParagraphFormat#setSpaceAfterAuto(boolean)} is {@code true}.
     * </p>
     * <p>
     * Valid values ​​range from 0 to 1584 inclusive.
     * </p>
     * </p>
     * @return The amount of spacing (in points) after the paragraph.
     */
    public double getSpaceAfter() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.SPACE_AFTER)); }
    /**
     * Sets the amount of spacing (in points) after the paragraph.
     *
     * @throws java.lang.IllegalArgumentException Throws when argument was out of the range of valid values.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Has no effect when {@link com.aspose.words.ParagraphFormat#getSpaceAfterAuto()} / {@link com.aspose.words.ParagraphFormat#setSpaceAfterAuto(boolean)} is {@code true}.
     * </p>
     * <p>
     * Valid values ​​range from 0 to 1584 inclusive.
     * </p>
     * </p>
     * @param value The amount of spacing (in points) after the paragraph.
     */
    public void setSpaceAfter(double value)
    {
        // FIX 19480. Added validation.
        ArgumentUtil.validateRange(value, 0.0, 0.0, 1584.0, 1584.0, true, "SpaceAfter");

        mParent.removeParaAttr(ParaAttr.SPACE_AFTER_UNITS);
        mParent.setParaAttr(ParaAttr.SPACE_AFTER, ConvertUtilCore.pointToTwip(value));
    }

    /**
     * Gets the amount of spacing (in gridlines) after the paragraphs.
     *
     * @return The amount of spacing (in gridlines) after the paragraphs.
     */
    public double getLineUnitAfter() { return ((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.SPACE_AFTER_UNITS)) / 100.0; }
    /**
     * Sets the amount of spacing (in gridlines) after the paragraphs.
     *
     * @param value The amount of spacing (in gridlines) after the paragraphs.
     */
    public void setLineUnitAfter(double value) { mParent.setParaAttr(ParaAttr.SPACE_AFTER_UNITS, (int)(value * 100.0)); }

    /**
     * Gets the line spacing for the paragraph.
     *
     * @return The line spacing for the paragraph. The returned value is one of {@link com.aspose.words.LineSpacingRule} constants.
     */
    public /*LineSpacingRule*/int getLineSpacingRule() { return ((LineSpacing)mParent.fetchParaAttr(ParaAttr.LINE_SPACING)).getRule(); }
    /**
     * Sets the line spacing for the paragraph.
     *
     * @param value The line spacing for the paragraph. The value must be one of {@link com.aspose.words.LineSpacingRule} constants.
     */
    public void setLineSpacingRule(/*LineSpacingRule*/int value)
    {
        LineSpacing lineSpacing = (LineSpacing)fetchOrCreateComplexParaAttr(ParaAttr.LINE_SPACING);
        lineSpacing.setRule(value);
    }

    /**
     * Gets the line spacing (in points) for the paragraph.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.ParagraphFormat#getLineSpacingRule()} / {@link com.aspose.words.ParagraphFormat#setLineSpacingRule(int)} property is set to {@link com.aspose.words.LineSpacingRule#AT_LEAST}, the line spacing can be greater than or equal to, but never less than the specified {@link com.aspose.words.ParagraphFormat#getLineSpacing()} / {@link com.aspose.words.ParagraphFormat#setLineSpacing(double)} value.
     * </p>
     * <p>
     * When {@link com.aspose.words.ParagraphFormat#getLineSpacingRule()} / {@link com.aspose.words.ParagraphFormat#setLineSpacingRule(int)} property is set to {@link com.aspose.words.LineSpacingRule#EXACTLY}, the line spacing never changes from the specified {@link com.aspose.words.ParagraphFormat#getLineSpacing()} / {@link com.aspose.words.ParagraphFormat#setLineSpacing(double)} value, even if a larger font is used within the paragraph.
     * </p>
     * </p>
     *
     * @return The line spacing (in points) for the paragraph.
     */
    public double getLineSpacing() { return ConvertUtilCore.twipToPoint(((LineSpacing)mParent.fetchParaAttr(ParaAttr.LINE_SPACING)).getValue()); }
    /**
     * Sets the line spacing (in points) for the paragraph.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When {@link com.aspose.words.ParagraphFormat#getLineSpacingRule()} / {@link com.aspose.words.ParagraphFormat#setLineSpacingRule(int)} property is set to {@link com.aspose.words.LineSpacingRule#AT_LEAST}, the line spacing can be greater than or equal to, but never less than the specified {@link com.aspose.words.ParagraphFormat#getLineSpacing()} / {@link com.aspose.words.ParagraphFormat#setLineSpacing(double)} value.
     * </p>
     * <p>
     * When {@link com.aspose.words.ParagraphFormat#getLineSpacingRule()} / {@link com.aspose.words.ParagraphFormat#setLineSpacingRule(int)} property is set to {@link com.aspose.words.LineSpacingRule#EXACTLY}, the line spacing never changes from the specified {@link com.aspose.words.ParagraphFormat#getLineSpacing()} / {@link com.aspose.words.ParagraphFormat#setLineSpacing(double)} value, even if a larger font is used within the paragraph.
     * </p>
     * </p>
     *
     * @param value The line spacing (in points) for the paragraph.
     */
    public void setLineSpacing(double value)
    {
        LineSpacing lineSpacing = (LineSpacing)fetchOrCreateComplexParaAttr(ParaAttr.LINE_SPACING);
        lineSpacing.setValue(ConvertUtilCore.pointToTwip(value));
    }

    /**
     * Gets a flag indicating whether the left and right indents are of the same width.
     *
     * @return A flag indicating whether the left and right indents are of the same width.
     */
    public boolean getMirrorIndents() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.MIRROR_INDENTS); }
    /**
     * Sets a flag indicating whether the left and right indents are of the same width.
     *
     * @param value A flag indicating whether the left and right indents are of the same width.
     */
    public void setMirrorIndents(boolean value) { mParent.setParaAttr(ParaAttr.MIRROR_INDENTS, value); }

    /// <summary>
    /// Gets the LineSpacing / 12 value.
    /// </summary>
    double getLineSpacingInLines() { return ConvertUtilCore.pointToLine(getLineSpacing()); }

    /**
     * True when the paragraph style is one of the built-in Heading styles.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isHeading() { return getStyle().isHeading(); }

    /**
     * True when the paragraph is an item in a bulleted or numbered list.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isListItem() { return (getListId() != 0); }

    /// <summary>
    /// In Word documents, lists may consist of up to nine levels, numbered 0 to 8.
    /// </summary>
    int getListLevel() { return (/*int*/Integer)mParent.fetchParaAttr(ParaAttr.LIST_LEVEL); }
    void setListLevel(int value) { mParent.setParaAttr(ParaAttr.LIST_LEVEL, value); }

    /// <summary>
    /// This is actually ilfo. I should probably rename it into ilfo.
    /// </summary>
    int getListId() { return (/*int*/Integer)mParent.fetchParaAttr(ParaAttr.LIST_ID); }
    void setListId(int value) { mParent.setParaAttr(ParaAttr.LIST_ID, value); }

    /**
     * Specifies the outline level of the paragraph in the document.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.OutlineLevel} constants.
     */
    public /*OutlineLevel*/int getOutlineLevel() { return (/*OutlineLevel*/Integer)mParent.fetchParaAttr(ParaAttr.OUTLINE_LEVEL); }
    /**
     * Specifies the outline level of the paragraph in the document.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.OutlineLevel} constants.
     */
    public void setOutlineLevel(/*OutlineLevel*/int value)
    {
        if ((value < OutlineLevel.LEVEL_1) || (value > OutlineLevel.BODY_TEXT))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        mParent.setParaAttr(ParaAttr.OUTLINE_LEVEL, value);
    }

    /// <summary>
    /// Text frame.
    /// </summary>
    double getFrameWidth() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_WIDTH)); }
    void setFrameWidth(double value) { mParent.setParaAttr(ParaAttr.FRAME_WIDTH, ConvertUtilCore.pointToTwip(value)); }

    /// <summary>
    /// Text frame.
    /// </summary>
    /*HeightRule*/int getFrameHeightRule()
    {
        Height height = (Height)mParent.fetchParaAttr(ParaAttr.FRAME_HEIGHT);
        return height.getRule();
    }
    void setFrameHeightRule(/*HeightRule*/int value)
    {
        Height height = (Height)fetchOrCreateComplexParaAttr(ParaAttr.FRAME_HEIGHT);
        height.setRule(value);
    }

    /// <summary>
    /// Text frame.
    /// </summary>
    double getFrameHeight()
    {
        Height height = (Height)mParent.fetchParaAttr(ParaAttr.FRAME_HEIGHT);
        return ConvertUtilCore.twipToPoint(height.getValue());
    }
    void setFrameHeight(double value)
    {
        Height height = (Height)fetchOrCreateComplexParaAttr(ParaAttr.FRAME_HEIGHT);
        height.setValue(ConvertUtilCore.pointToTwip(value));
    }

    /// <summary>
    /// Text frame.
    /// </summary>
    double getFrameLeft() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_LEFT)); }
    void setFrameLeft(double value) { mParent.setParaAttr(ParaAttr.FRAME_LEFT, ConvertUtilCore.pointToTwip(value)); }

    /// <summary>
    /// Text frame.
    /// </summary>
    double getFrameTop() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_TOP)); }
    void setFrameTop(double value) { mParent.setParaAttr(ParaAttr.FRAME_TOP, ConvertUtilCore.pointToTwip(value)); }

    /// <summary>
    /// Text frame.
    /// </summary>
    /*HorizontalAlignment*/int getHorizontalAlignment() { return (/*HorizontalAlignment*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_HORIZONTAL_ALIGNMENT); }
    void setHorizontalAlignment(/*HorizontalAlignment*/int value) { mParent.setParaAttr(ParaAttr.FRAME_HORIZONTAL_ALIGNMENT, value); }

    /// <summary>
    /// Text frame.
    /// </summary>
    /*VerticalAlignment*/int getVerticalAlignment() { return (/*VerticalAlignment*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_VERTICAL_ALIGNMENT); }
    void setVerticalAlignment(/*VerticalAlignment*/int value) { mParent.setParaAttr(ParaAttr.FRAME_VERTICAL_ALIGNMENT, value); }

    /// <summary>
    /// Text frame.
    /// </summary>
    boolean getFrameLockAnchor() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.FRAME_LOCK_ANCHOR); }
    void setFrameLockAnchor(boolean value) { mParent.setParaAttr(ParaAttr.FRAME_LOCK_ANCHOR, value); }

    /// <summary>
    /// Text frame.
    /// </summary>
    /*RelativeHorizontalPosition*/int getRelativeHorizontalPosition() { return (/*RelativeHorizontalPosition*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_RELATIVE_HORIZONTAL_POSITION); }
    void setRelativeHorizontalPosition(/*RelativeHorizontalPosition*/int value) { mParent.setParaAttr(ParaAttr.FRAME_RELATIVE_HORIZONTAL_POSITION, value); }

    /// <summary>
    /// Text frame.
    /// </summary>
    /*RelativeVerticalPosition*/int getRelativeVerticalPosition() { return (/*RelativeVerticalPosition*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_RELATIVE_VERTICAL_POSITION); }
    void setRelativeVerticalPosition(/*RelativeVerticalPosition*/int value) { mParent.setParaAttr(ParaAttr.FRAME_RELATIVE_VERTICAL_POSITION, value); }

    /// <summary>
    /// Text frame.
    /// </summary>
    /*WrapType*/int getWrapType() { return (/*WrapType*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_WRAP_TYPE); }
    void setWrapType(/*WrapType*/int value) { mParent.setParaAttr(ParaAttr.FRAME_WRAP_TYPE, value); }

    /// <summary>
    /// Text frame.
    /// </summary>
    double getFrameHorizontalDistanceFromText() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_HORIZONTAL_DISTANCE_FROM_TEXT)); }
    void setFrameHorizontalDistanceFromText(double value) { mParent.setParaAttr(ParaAttr.FRAME_HORIZONTAL_DISTANCE_FROM_TEXT, ConvertUtilCore.pointToTwip(value)); }

    /// <summary>
    /// Text frame.
    /// </summary>
    double getFrameVerticalDistanceFromText() { return ConvertUtilCore.twipToPoint((/*int*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_VERTICAL_DISTANCE_FROM_TEXT)); }
    void setFrameVerticalDistanceFromText(double value) { mParent.setParaAttr(ParaAttr.FRAME_VERTICAL_DISTANCE_FROM_TEXT, ConvertUtilCore.pointToTwip(value)); }

    /// <summary>
    /// Text frame.
    /// </summary>
    /*TextOrientation*/int getFrameTextOrientation() { return (/*TextOrientation*/Integer)mParent.fetchParaAttr(ParaAttr.FRAME_TEXT_ORIENTATION); }
    void setFrameTextOrientation(/*TextOrientation*/int value) { mParent.setParaAttr(ParaAttr.FRAME_TEXT_ORIENTATION, value); }

    /// <summary>
    /// Text frame.
    /// </summary>
    boolean getFrameSuppressOverlap() { return (/*boolean*/Boolean) mParent.fetchParaAttr(ParaAttr.FRAME_SUPPRESS_OVERLAP); }
    void setFrameSuppressOverlap(boolean value) { mParent.setParaAttr(ParaAttr.FRAME_SUPPRESS_OVERLAP, value); }

    /**
     * Gets the number of lines of the paragraph text used to calculate the drop cap height.
     *
     * @return The number of lines of the paragraph text used to calculate the drop cap height.
     */
    public int getLinesToDrop() { return (/*int*/Integer)mParent.fetchParaAttr(ParaAttr.DROP_CAP_LINES_TO_DROP); }
    /**
     * Sets the number of lines of the paragraph text used to calculate the drop cap height.
     *
     * @param value The number of lines of the paragraph text used to calculate the drop cap height.
     */
    public void setLinesToDrop(int value)
    {
        if (value < 0)
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        mParent.setParaAttr(ParaAttr.DROP_CAP_LINES_TO_DROP, value);
    }

    /**
     * Gets the position for a drop cap text.
     *
     * @return The position for a drop cap text. The returned value is one of {@link com.aspose.words.DropCapPosition} constants.
     */
    public /*DropCapPosition*/int getDropCapPosition() { return (/*DropCapPosition*/Integer)mParent.fetchParaAttr(ParaAttr.DROP_CAP_POSITION); }
    /**
     * Sets the position for a drop cap text.
     *
     * @param value The position for a drop cap text. The value must be one of {@link com.aspose.words.DropCapPosition} constants.
     */
    public void setDropCapPosition(/*DropCapPosition*/int value)
    {
        if ((mParent.getDirectParaAttr(ParaAttr.DROP_CAP_POSITION) == null) && (value == DropCapPosition.NONE))
            return;

        mParent.setParaAttr(ParaAttr.DROP_CAP_POSITION, value);

        // andrnosk: WORDSNET-6606 We need to set specific FrameRelativeHorizontalPosition and
        // FrameRelativeVerticalPosition upon specifying DropCapPosition.
        setDropCapFrameRelativePosition(value);
    }

    /// <summary>
    /// Set specific DropCap Frame Relative position.
    /// </summary>
    private void setDropCapFrameRelativePosition(/*DropCapPosition*/int value)
    {
        switch (value)
        {
            case DropCapPosition.MARGIN:
                {
                    mParent.setParaAttr(ParaAttr.FRAME_RELATIVE_HORIZONTAL_POSITION, RelativeHorizontalPosition.PAGE);
                    mParent.setParaAttr(ParaAttr.FRAME_RELATIVE_VERTICAL_POSITION, RelativeHorizontalPosition.DEFAULT);
                    break;
                }
            case DropCapPosition.NORMAL:
                {
                    mParent.setParaAttr(ParaAttr.FRAME_RELATIVE_HORIZONTAL_POSITION, RelativeHorizontalPosition.DEFAULT);
                    mParent.setParaAttr(ParaAttr.FRAME_RELATIVE_VERTICAL_POSITION, RelativeHorizontalPosition.DEFAULT);
                    break;
                }
            case DropCapPosition.NONE:
            default:
                break;
        }
    }

    /**
     * Returns a {@link com.aspose.words.Shading} object that refers to the shading formatting for the paragraph.
     *
     * @return A {@link com.aspose.words.Shading} object that refers to the shading formatting for the paragraph.
     */
    public Shading getShading()
    {
        //<<GetOrCreateComplexAttr>> pattern
        Shading shading = (Shading)mParent.getDirectParaAttr(ParaAttr.SHADING);
        if (shading == null)
        {
            ParagraphFormat parent = this;
            shading = new Shading(parent, ParaAttr.SHADING);
            shading = shading;
            mParent.setParaAttr(ParaAttr.SHADING, shading);
        }
        return shading;
    }

    /**
     * Gets collection of borders of the paragraph.
     *
     * @return Collection of borders of the paragraph.
     */
    public BorderCollection getBorders()
    {
        if (mBorders == null)
            mBorders = new BorderCollection(this);
        return mBorders;
    }

    /**
     * Gets the paragraph style applied to this formatting.
     *
     * @return The paragraph style applied to this formatting.
     */
    public Style getStyle()
    {
        if (mStyles == null)
            return null;

        /*RevisionsView*/int revisionsView = (mStyles.getDocument().getNodeType() == NodeType.DOCUMENT)
            ? ((Document)mStyles.getDocument()).getRevisionsView()
            : RevisionsView.ORIGINAL;

        // Try to get RevisionViews aware Istd.
        int istd = (mParent.getDirectParaAttr(ParaAttr.ISTD, revisionsView) != null)
            ? (/*int*/Integer)mParent.getDirectParaAttr(ParaAttr.ISTD, revisionsView)
            : getIstd();

        return mStyles.fetchByIstd(istd, StyleIndex.NORMAL);
    }
    /**
     * Sets the paragraph style applied to this formatting.
     *
     * @param value The paragraph style applied to this formatting.
     */
    public void setStyle(Style value)
    {
        if (value == null)
            throw new NullPointerException("Value cannot be null.\r\nParameter name: " + "value");

        if (value.getDocument() != mStyles.getDocument())
            throw new IllegalArgumentException("This style belongs to a different document.");

        if (value.getType() != StyleType.PARAGRAPH)
            throw new IllegalArgumentException("This style is not a paragraph style.");

        setIstd(value.getIstd());
    }

    /**
     * Gets the name of the paragraph style applied to this formatting.
     *
     * @return The name of the paragraph style applied to this formatting.
     */
    public String getStyleName() { return getStyle().getName(); }
    /**
     * Sets the name of the paragraph style applied to this formatting.
     *
     * @param value The name of the paragraph style applied to this formatting.
     */
    public void setStyleName(String value) { setStyle(mStyles.fetchByName(value)); }

    /**
     * Gets the locale independent style identifier of the paragraph style applied to this formatting.
     *
     * @return The locale independent style identifier of the paragraph style applied to this formatting. The returned value is one of {@link com.aspose.words.StyleIdentifier} constants.
     */
    public /*StyleIdentifier*/int getStyleIdentifier() { return getStyle().getStyleIdentifier(); }
    /**
     * Sets the locale independent style identifier of the paragraph style applied to this formatting.
     *
     * @param value The locale independent style identifier of the paragraph style applied to this formatting. The value must be one of {@link com.aspose.words.StyleIdentifier} constants.
     */
    public void setStyleIdentifier(/*StyleIdentifier*/int value) { setStyle(mStyles.fetchBySti(value)); }

    /**
     * Specifies whether the current paragraph should use the document grid lines per page settings when laying out the contents in the paragraph.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getSnapToGrid() { return (/*boolean*/Boolean)mParent.fetchParaAttr(ParaAttr.SNAP_TO_GRID); }
    /**
     * Specifies whether the current paragraph should use the document grid lines per page settings when laying out the contents in the paragraph.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setSnapToGrid(boolean value) { mParent.setParaAttr(ParaAttr.SNAP_TO_GRID, value); }

    int getIstd()
    {
        Object istd = mParent.getDirectParaAttr(ParaAttr.ISTD);
        // When getting the style of the paragraph, don't try to retrieve the value from the parent
        // since the parent is the style and it will result in an endless loop.
        return (istd != null) ? (/*int*/Integer)istd : (/*int*/Integer)ParaPr.fetchDefaultAttr(ParaAttr.ISTD);
    }
    void setIstd(int value)
    {
        mParent.setParaAttr(ParaAttr.ISTD, value);
    }

    /**
     * Gets the collection of custom tab stops defined for this object.
     *
     * @return The collection of custom tab stops defined for this object.
     */
    public TabStopCollection getTabStops()
    {
        //<<GetOrCreateComplexAttr>> pattern
        TabStopCollection tabStops = (TabStopCollection)mParent.getDirectParaAttr(ParaAttr.TAB_STOPS);
        if (tabStops == null)
        {
            tabStops = new TabStopCollection();
            mParent.setParaAttr(ParaAttr.TAB_STOPS, tabStops);
        }
        return tabStops;
    }

    /// <summary>
    /// Gets the attribute from the attribute collection or from one of the parents.
    /// </summary>
    Object fetchAttr(int key)
    {
        return mParent.fetchParaAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IBorderAttrSource.*/getDirectBorderAttr(int key)
    {
        return mParent.getDirectParaAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IBorderAttrSource.*/fetchInheritedBorderAttr(int key)
    {
        return mParent.fetchInheritedParaAttr(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IBorderAttrSource.*/setBorderAttr(int key, Object value)
    {
        mParent.setParaAttr(key, value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public SortedList<Integer, Integer> /*IBorderAttrSource.*/getPossibleBorderKeys() { return ParaPr.POSSIBLE_BORDER_KEYS; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IShadingAttrSource.*/fetchInheritedShadingAttr(int key)
    {
        return mParent.fetchInheritedParaAttr(key);
    }

    private Object fetchOrCreateComplexParaAttr(int key)
    {
        Object directValue = mParent.getDirectParaAttr(key);

        if (directValue != null)
            return directValue;

        Object defaultValue = ParaPr.fetchDefaultAttr(key);

        Object clonedValue = ((IComplexAttr)defaultValue).deepCloneComplexAttr();
        mParent.setParaAttr(key, clonedValue);

        return clonedValue;
    }

    private /*final*/ IParaAttrSource mParent;
    private /*final*/ StyleCollection mStyles;
    private BorderCollection mBorders;

    /// <summary>
    /// Microsoft Word adds 14 points when auto space after or before is turned on.
    /// </summary>
    static final float AUTO_SPACE_SIZE = 14f;

}

