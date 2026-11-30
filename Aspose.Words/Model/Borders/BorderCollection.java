// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 01/05/2005 by Roman Korchagin
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.NoSuchElementException;
import com.aspose.ms.System.msObject;
import java.awt.Color;
import com.aspose.DrColor;
import java.util.Iterator;
import com.aspose.words.ref.RefInt;


/**
 * A collection of {@link com.aspose.words.Border} objects.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/programming-with-documents/">
 * Programming with Documents
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * Different document elements have different borders. For example, {@link com.aspose.words.ParagraphFormat} has {@link com.aspose.words.BorderCollection#getBottom()}, {@link com.aspose.words.BorderCollection#getLeft()}, {@link com.aspose.words.BorderCollection#getRight()} and {@link com.aspose.words.BorderCollection#getTop()} borders. You can specify different formatting for each border independently or enumerate through all borders and apply same formatting.
 * </p>
 */
public final class BorderCollection implements Iterable<Border>
{
    BorderCollection(IBorderAttrSource parent)
    {
        mParent = parent;
    }

    /**
     * Compares collections of borders.
     */
    public boolean equals(BorderCollection brColl) throws Exception
    {
        if (msObject.referenceEquals(this, brColl))
        {
            return true;
        }

        return (getLeft().equals(brColl.getLeft())) &&
               (getRight().equals(brColl.getRight())) &&
               (getTop().equals(brColl.getTop())) &&
               (getBottom().equals(brColl.getBottom())) &&
               (getHorizontal().equals(brColl.getHorizontal())) &&
               (getVertical().equals(brColl.getVertical())) &&
               (getColor().equals(brColl.getColor())) &&
               (getColorInternal().equals(brColl.getColorInternal())) &&
               (((getDistanceFromText()) == (brColl.getDistanceFromText()))) &&
               (((getLineWidth()) == (brColl.getLineWidth()))) &&
               (getLineStyle() == brColl.getLineStyle()) &&
               (getCount() == brColl.getCount()) &&
               (getShadow() == brColl.getShadow()) &&
               (isVisible() == brColl.isVisible());
    }

    /**
     * <overloads>
     * Retrieves a {@link com.aspose.words.Border} object.
     * </overloads>
     * Retrieves a {@link com.aspose.words.Border} object by border type.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Note that not all borders are present for different document elements. This method throws an exception if you request a border not applicable to the current object.
     * </p>
     * </p>
     *
     * @param borderType A {@link com.aspose.words.BorderType} value that specifies the type of the border to retrieve. The value must be one of {@link com.aspose.words.BorderType} constants.
     * @return The corresponding {@link com.aspose.words.Border} value.
     */
    public Border getByBorderType(/*BorderType*/int borderType) throws Exception
    {
        int borderKey = 0;
        RefInt referenceToBorderKey = new RefInt(borderKey);
        boolean outRefCondition0 = !mParent.getPossibleBorderKeys().tryGetValue(borderType, /*out*/ referenceToBorderKey);
        borderKey = referenceToBorderKey.get();
        if (outRefCondition0)
            throw new IllegalStateException("The requested border is not available for this object.");

        //<<GetOrCreateComplexAttr>> pattern
        Border border = (Border)mParent.getDirectBorderAttr(borderKey);
        if (border == null)
        {
            //If the border is not specified directly on this object, create an inherited border.
            border = new Border(mParent, borderKey);
            border = border;
            mParent.setBorderAttr(borderKey, border);
        }
        return border;
    }


    /**
     * Retrieves a {@link com.aspose.words.Border} object by index.
     *
     * @param index Zero-based index of the border to retrieve.
     * @return The corresponding {@link com.aspose.words.Border} value.
     */
    public Border get(int index) throws Exception
    {
        //Convert the index into border type and retrieve the border by border type.
        /*BorderType*/int borderType = mParent.getPossibleBorderKeys().getKeys().get(index);
        return this.getByBorderType(borderType);
    }

    /**
     * Gets the left border.
     *
     * @return The left border.
     */
    public Border getLeft() throws Exception { return this.getByBorderType(BorderType.LEFT); }

    /**
     * Gets the right border.
     *
     * @return The right border.
     */
    public Border getRight() throws Exception { return this.getByBorderType(BorderType.RIGHT); }

    /**
     * Gets the top border.
     *
     * @return The top border.
     */
    public Border getTop() throws Exception { return this.getByBorderType(BorderType.TOP); }

    /**
     * Gets the bottom border.
     *
     * @return The bottom border.
     */
    public Border getBottom() throws Exception { return this.getByBorderType(BorderType.BOTTOM); }

    /**
     * Gets the horizontal border that is used between cells or conforming paragraphs.
     *
     * @return The horizontal border that is used between cells or conforming paragraphs.
     */
    public Border getHorizontal() throws Exception { return this.getByBorderType(BorderType.HORIZONTAL); }

    /**
     * Gets the vertical border that is used between cells.
     *
     * @return The vertical border that is used between cells.
     */
    public Border getVertical() throws Exception { return this.getByBorderType(BorderType.VERTICAL); }

    /**
     * Gets the number of borders in the collection.
     *
     * @return The number of borders in the collection.
     */
    public int getCount() { return mParent.getPossibleBorderKeys().getCount(); }

    /**
     * Gets the border width in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Returns the width of the first border in the collection.
     * </p>
     * <p>
     * Sets the width of all borders in the collection excluding diagonal borders.
     * </p>
     * </p>
     *
     * @return The border width in points.
     */
    public double getLineWidth() throws Exception { return this.get(0).getLineWidth(); }
    /**
     * Sets the border width in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Returns the width of the first border in the collection.
     * </p>
     * <p>
     * Sets the width of all borders in the collection excluding diagonal borders.
     * </p>
     * </p>
     *
     * @param value The border width in points.
     */
    public void setLineWidth(double value) throws Exception
    {
        for (/*BorderType*/int borderType : (Iterable</*BorderType*/Integer>) mParent.getPossibleBorderKeys().getKeys())
        {
            if (isCommonBorder(borderType))
                this.getByBorderType(borderType).setLineWidth(value);
        }
    }

    /**
     * Gets the border style.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Returns the style of the first border in the collection.
     * </p>
     * <p>
     * Sets the style of all borders in the collection excluding diagonal borders.
     * </p>
     * </p>
     *
     * @return The border style. The returned value is one of {@link com.aspose.words.LineStyle} constants.
     */
    public /*LineStyle*/int getLineStyle() throws Exception { return this.get(0).getLineStyle(); }
    /**
     * Sets the border style.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Returns the style of the first border in the collection.
     * </p>
     * <p>
     * Sets the style of all borders in the collection excluding diagonal borders.
     * </p>
     * </p>
     *
     * @param value The border style. The value must be one of {@link com.aspose.words.LineStyle} constants.
     */
    public void setLineStyle(/*LineStyle*/int value) throws Exception
    {
        for (/*BorderType*/int borderType : (Iterable</*BorderType*/Integer>) mParent.getPossibleBorderKeys().getKeys())
        {
            if (isCommonBorder(borderType))
                this.getByBorderType(borderType).setLineStyle(value);
        }
    }

    /**
     * Gets the border color.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Returns the color of the first border in the collection.
     * </p>
     * <p>
     * Sets the color of all borders in the collection excluding diagonal borders.
     * </p>
     * </p>
     *
     * @return The border color.
     */
    public Color getColor() throws Exception { return getColorInternal().toNativeColor(); }
    /**
     * Sets the border color.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Returns the color of the first border in the collection.
     * </p>
     * <p>
     * Sets the color of all borders in the collection excluding diagonal borders.
     * </p>
     * </p>
     *
     * @param value The border color.
     */
    public void setColor(Color value) throws Exception { setColorInternal(DrColor.fromNativeColor(value)); }

    DrColor getColorInternal() throws Exception { return this.get(0).getColorInternal(); }
    void setColorInternal(DrColor value) throws Exception
    {
        for (/*BorderType*/int borderType : (Iterable</*BorderType*/Integer>) mParent.getPossibleBorderKeys().getKeys())
        {
            if (isCommonBorder(borderType))
                this.getByBorderType(borderType).setColorInternal(value);
        }
    }

    boolean getFrame() throws Exception { return this.get(0).getFrame(); }
    void setFrame(boolean value) throws Exception
    {
        for (/*BorderType*/int borderType : (Iterable</*BorderType*/Integer>) mParent.getPossibleBorderKeys().getKeys())
        {
            if (isCommonBorder(borderType))
                this.getByBorderType(borderType).setFrame(value);
        }
    }

    /// <summary>
    /// Returns True if specified border is available in the collection.
    /// </summary>
    boolean isPossible(/*BorderType*/int borderType)
    {
        return mParent.getPossibleBorderKeys().containsKey(borderType);
    }

    /**
     * Gets distance of the border from text in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Gets the distance from text for the first border.
     * </p>
     * <p>
     * Sets the distance from text for all borders in the collection excluding diagonal borders.
     * </p>
     * <p>
     * Has no effect and will be automatically reset to zero for borders of table cells.
     * </p>
     * </p>
     *
     * @return Distance of the border from text in points.
     */
    public double getDistanceFromText() throws Exception { return this.get(0).getDistanceFromText(); }
    /**
     * Sets distance of the border from text in points.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Gets the distance from text for the first border.
     * </p>
     * <p>
     * Sets the distance from text for all borders in the collection excluding diagonal borders.
     * </p>
     * <p>
     * Has no effect and will be automatically reset to zero for borders of table cells.
     * </p>
     * </p>
     *
     * @param value Distance of the border from text in points.
     */
    public void setDistanceFromText(double value) throws Exception
    {
        for (/*BorderType*/int borderType : (Iterable</*BorderType*/Integer>) mParent.getPossibleBorderKeys().getKeys())
        {
            if (isCommonBorder(borderType))
                this.getByBorderType(borderType).setDistanceFromText(value);
        }
    }

    /**
     * Gets a value indicating whether the border has a shadow.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Gets the value from the first border in the collection.
     * </p>
     * <p>
     * Sets the value for all borders in the collection excluding diagonal borders.
     * </p>
     * </p>
     *
     * @return A value indicating whether the border has a shadow.
     */
    public boolean getShadow() throws Exception { return this.get(0).getShadow(); }
    /**
     * Sets a value indicating whether the border has a shadow.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Gets the value from the first border in the collection.
     * </p>
     * <p>
     * Sets the value for all borders in the collection excluding diagonal borders.
     * </p>
     * </p>
     *
     * @param value A value indicating whether the border has a shadow.
     */
    public void setShadow(boolean value) throws Exception
    {
        for (/*BorderType*/int borderType : (Iterable</*BorderType*/Integer>) mParent.getPossibleBorderKeys().getKeys())
        {
            if (isCommonBorder(borderType))
                this.getByBorderType(borderType).setShadow(value);
        }
    }

    /**
     * Removes all borders of an object.
     */
    public void clearFormatting()
    {
        for (Border border : this)
            border.clearFormatting();
    }

    /**
     * Returns an enumerator object that can be used to iterate over all borders in the collection.
     */
    public Iterator<Border> iterator()
    {
        return new BordersEnumerator(this);
    }

    /// <summary>
    /// Returns an enumerator object that can be used to iterate over all borders in the collection.
    /// </summary>
    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /// <summary>
    /// Returns true if at least one of the borders is visible.
    /// </summary>
    boolean isVisible()
    {
        for (Border border : this)
        {
            if (border.isVisible())
                return true;
        }
        return false;
    }

    /// <summary>
    /// Returns true if this is not a diagonal border.
    /// </summary>
    private static boolean isCommonBorder(/*BorderType*/int borderType)
    {
        return ((borderType != BorderType.DIAGONAL_DOWN) && (borderType != BorderType.DIAGONAL_UP));
    }

    /// <summary>
    /// Enumerates over the borders of an object. We need to implement this enumerator because:
    /// 1. The borders are not stored in a single collection that I can simply enumerate.
    /// 2. Some borders that might not yet exist and need to be created on demand.
    /// </summary>
    private final static class BordersEnumerator implements Iterator<Border>
    {
        BordersEnumerator(BorderCollection borders)
        {
            mBorders = borders;
            mBorderIndex = -1;
        }

        public void dispose()
        {
            // Nothing to dispose.
        }

        public boolean hasNext()
        {
            if (mBorderIndex >= (mBorders.getCount() - 1))
                return false;

            mBorderIndex++;
            return true;
        }

        public void reset()
        {
            mBorderIndex = -1;
        }

        
        public Border next() { 	/*JAVA-added try/catch to wrap a checked exception into unchecked one*/ 	try 	{ return mBorders.get(mBorderIndex); 	} 	catch (Exception e) 	{ 		throw new RuntimeException(e); 	} }
        
        //JAVA-deleted Namesake Explicit Interface Implementation property:
        //Object IEnumerator.Current

        private /*final*/ BorderCollection mBorders;
        private int mBorderIndex;

    //JAVA-added for IEnumerator emulation
    public void remove() 
    {
        throw new UnsupportedOperationException();
    }
    }


    private /*final*/ IBorderAttrSource mParent;
}

