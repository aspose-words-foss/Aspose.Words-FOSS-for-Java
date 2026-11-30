// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 27/07/2006 by Roman Korchagin


package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ConvertUtilCore;
import com.aspose.ArgumentUtil;


/**
 * Defines the text and formatting of the text path (of a WordArt object).
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-shapes/">
 * Working with Shapes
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
 * Use the {@link com.aspose.words.Shape#getTextPath()} property to access WordArt properties of a shape. You do not create instances of the {@link com.aspose.words.TextPath} class directly.
 * </p>
 * </p>
 *
 * @see com.aspose.words.Shape#getTextPath()
 */
public class TextPath
{
    TextPath(IShapeAttrSource parent)
    {
        mParent = parent;
    }

    /**
     * Defines whether the text is displayed.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getOn() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_ON); }
    /**
     * Defines whether the text is displayed.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setOn(boolean value) { setAttr(ShapeAttr.GEO_TEXT_ON, value); }

    /**
     * Defines whether the text fits the path of a shape.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getFitPath() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_BEST_FIT); }
    /**
     * Defines whether the text fits the path of a shape.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setFitPath(boolean value) { setAttr(ShapeAttr.GEO_TEXT_BEST_FIT, value); }

    /**
     * Defines whether the text fits bounding box of a shape.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getFitShape() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_STRETCH); }
    /**
     * Defines whether the text fits bounding box of a shape.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setFitShape(boolean value) { setAttr(ShapeAttr.GEO_TEXT_STRETCH, value); }

    /**
     * Defines the family of the textpath font.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is Arial.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getFontFamily() { return (String)fetchAttr(ShapeAttr.GEO_TEXT_FONT); }
    /**
     * Defines the family of the textpath font.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is Arial.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setFontFamily(String value) { setAttr(ShapeAttr.GEO_TEXT_FONT, value); }

    /**
     * Defines the size of the font in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 36.
     * </p>
     * </p>
     *
     * @return The corresponding {@code double} value.
     */
    public double getSize() { return ConvertUtilCore.fixedToDouble((/*int*/Integer)fetchAttr(ShapeAttr.GEO_TEXT_SIZE)); }
    /**
     * Defines the size of the font in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 36.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code double} value.
     */
    public void setSize(double value) { setAttr(ShapeAttr.GEO_TEXT_SIZE, ConvertUtilCore.doubleToFixed(value)); }

    /**
     * True if the font is formatted as bold.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getBold() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_BOLD); }
    /**
     * True if the font is formatted as bold.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setBold(boolean value) { setAttr(ShapeAttr.GEO_TEXT_BOLD, value); }

    /**
     * True if the font is formatted as italic.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getItalic() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_ITALIC); }
    /**
     * True if the font is formatted as italic.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setItalic(boolean value) { setAttr(ShapeAttr.GEO_TEXT_ITALIC, value); }

    /**
     * True if the font is formatted as small capital letters.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getSmallCaps() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_SMALL_CAPS); }
    /**
     * True if the font is formatted as small capital letters.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setSmallCaps(boolean value) { setAttr(ShapeAttr.GEO_TEXT_SMALL_CAPS, value); }

    /**
     * Determines whether the letters of the text are rotated.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getRotateLetters() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_VERTICAL); }
    /**
     * Determines whether the letters of the text are rotated.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setRotateLetters(boolean value) { setAttr(ShapeAttr.GEO_TEXT_VERTICAL, value); }

    /**
     * Determines whether extra space is removed above and below the text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getTrim() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_SHRINK_FIT); }
    /**
     * Determines whether extra space is removed above and below the text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setTrim(boolean value) { setAttr(ShapeAttr.GEO_TEXT_SHRINK_FIT, value); }
    
    /**
     * Determines whether kerning is turned on.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getKerning() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_KERNING); }
    /**
     * Determines whether kerning is turned on.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setKerning(boolean value) { setAttr(ShapeAttr.GEO_TEXT_KERNING, value); }

    /**
     * Defines whether a shadow is applied to the text on a text path.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getShadow() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_SHADOW); }
    /**
     * Defines whether a shadow is applied to the text on a text path.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setShadow(boolean value) { setAttr(ShapeAttr.GEO_TEXT_SHADOW, value); }

    /**
     * True if the font is underlined.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getUnderline() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_UNDERLINE); }
    /**
     * True if the font is underlined.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setUnderline(boolean value) { setAttr(ShapeAttr.GEO_TEXT_UNDERLINE, value); }

    /**
     * True if the font is formatted as strikethrough text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getStrikeThrough() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_STRIKE_THROUGH); }
    /**
     * True if the font is formatted as strikethrough text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setStrikeThrough(boolean value) { setAttr(ShapeAttr.GEO_TEXT_STRIKE_THROUGH, value); }

    /**
     * Determines whether all letters will be the same height regardless of initial case.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getSameLetterHeights() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_NORMALIZE); }
    /**
     * Determines whether all letters will be the same height regardless of initial case.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setSameLetterHeights(boolean value) { setAttr(ShapeAttr.GEO_TEXT_NORMALIZE, value); }

    /**
     * Defines the text of the text path.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is an empty string.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getText() { return (String)fetchAttr(ShapeAttr.GEO_TEXT_TEXT); }
    /**
     * Defines the text of the text path.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is an empty string.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setText(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        setAttr(ShapeAttr.GEO_TEXT_TEXT, value);
    }

    /**
     * Defines the alignment of text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.TextPathAlignment#CENTER}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.TextPathAlignment} constants.
     */
    public /*TextPathAlignment*/int getTextPathAlignment() { return (/*TextPathAlignment*/Integer)fetchAttr(ShapeAttr.GEO_TEXT_ALIGN); }
    /**
     * Defines the alignment of text.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@link com.aspose.words.TextPathAlignment#CENTER}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.TextPathAlignment} constants.
     */
    public void setTextPathAlignment(/*TextPathAlignment*/int value) { setAttr(ShapeAttr.GEO_TEXT_ALIGN, value); }

    /**
     * Determines whether the layout order of rows is reversed.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * <p>
     * If {@code true}, the layout order of rows is reversed. This attribute is used for vertical text layout.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getReverseRows() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_REVERSE_ROWS); }
    /**
     * Determines whether the layout order of rows is reversed.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * <p>
     * If {@code true}, the layout order of rows is reversed. This attribute is used for vertical text layout.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setReverseRows(boolean value) { setAttr(ShapeAttr.GEO_TEXT_REVERSE_ROWS, value); }

    /**
     * Defines the amount of spacing for text. 1 means 100%.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 1.
     * </p>
     * </p>
     *
     * @return The corresponding {@code double} value.
     */
    public double getSpacing() { return ConvertUtilCore.fixedToDouble((/*int*/Integer)fetchAttr(ShapeAttr.GEO_TEXT_SPACING)); }
    /**
     * Defines the amount of spacing for text. 1 means 100%.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 1.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code double} value.
     */
    public void setSpacing(double value)
    {
        setAttr(ShapeAttr.GEO_TEXT_SPACING, ConvertUtilCore.doubleToFixed(value));
        setAttr(ShapeAttr.GEO_TEXT_TIGHT, true);
    }

    /**
     * Determines whether a straight textpath will be used instead of the shape path.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * <p>
     * If {@code true}, the text runs along a path from left to right along the x value of the lower boundary of the shape.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getXScale() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.GEO_TEXT_DX_MEASURE); }
    /**
     * Determines whether a straight textpath will be used instead of the shape path.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * <p>
     * If {@code true}, the text runs along a path from left to right along the x value of the lower boundary of the shape.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setXScale(boolean value) { setAttr(ShapeAttr.GEO_TEXT_DX_MEASURE, value); }
    
    private Object fetchAttr(int key)
    {
        return mParent.fetchShapeAttr(key);
    }

    private void setAttr(int key, Object value)
    {
        mParent.setShapeAttr(key, value);
    }

    private /*final*/ IShapeAttrSource mParent;
}

