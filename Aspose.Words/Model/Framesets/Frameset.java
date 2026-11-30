// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 31/08/2010 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.Debug;
import com.aspose.StringUtil;
import com.aspose.DrColor;


/**
 * Represents a frames page or a single frame on a frames page.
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
 * If the {@link com.aspose.words.Frameset#getChildFramesets()} property contains items, this instance is a frames page, otherwise it is a single frame.
 * </p>
 */
public class Frameset
{
    /// <summary>
    /// Sets the <see cref="FrameDefaultUrl"/> property without any checks.
    /// </summary>
    void setFrameDefaultUrlInternal(String value)
    {
        mFrameDefaultUrl = value;
    }

    /// <summary>
    /// Sets the <see cref="IsFrameLinkToFile"/> property without any checks.
    /// </summary>
    void setIsFrameLinkToFile(boolean value)
    {
        mIsFrameLinkToFile = value;
    }

    /**
     * Gets the web page URL or document file name to display in this frame.
     *
     * @return The web page URL or document file name to display in this frame.
     */
    public String getFrameDefaultUrl() { return (hasChild() ? null : mFrameDefaultUrl); }
    /**
     * Sets the web page URL or document file name to display in this frame.
     *
     * @param value The web page URL or document file name to display in this frame.
     */
    public void setFrameDefaultUrl(String value)
    {
        if (hasChild())
        {
            throw new IllegalStateException(
                "The property cannot be set if the current instance is a frames page.");
        }

        mFrameDefaultUrl = value;
    }

    /**
     * Gets a value indicating whether the web page or document file name specified in the {@link com.aspose.words.Frameset#getFrameDefaultUrl()} / {@link com.aspose.words.Frameset#setFrameDefaultUrl(java.lang.String)} property is an external resource the frame is linked with.
     *
     * @return A value indicating whether the web page or document file name specified in the {@link com.aspose.words.Frameset#getFrameDefaultUrl()} / {@link com.aspose.words.Frameset#setFrameDefaultUrl(java.lang.String)} property is an external resource the frame is linked with.
     */
    public boolean isFrameLinkToFile() { return !hasChild() && mIsFrameLinkToFile; }
    /**
     * Sets a value indicating whether the web page or document file name specified in the {@link com.aspose.words.Frameset#getFrameDefaultUrl()} / {@link com.aspose.words.Frameset#setFrameDefaultUrl(java.lang.String)} property is an external resource the frame is linked with.
     *
     * @param value A value indicating whether the web page or document file name specified in the {@link com.aspose.words.Frameset#getFrameDefaultUrl()} / {@link com.aspose.words.Frameset#setFrameDefaultUrl(java.lang.String)} property is an external resource the frame is linked with.
     */
    public void isFrameLinkToFile(boolean value)
    {
        if (hasChild())
        {
            throw new IllegalStateException(
                "The property cannot be set if the current instance is a frames page.");
        }

        mIsFrameLinkToFile = value;
    }

    /**
     * Gets the collection of child frames and frames pages.
     *
     * @return The collection of child frames and frames pages.
     */
    public FramesetCollection getChildFramesets() { return mChildFramesets; }

    /// <summary>
    /// Specifies advisory information about a single frame or frameset. 
    /// This property is analogous to the title attribute on the frame or frameset element in HTML.
    /// </summary>
    /// <remarks>
    /// This frame property is absent in binary DOC but present in DOCX.
    /// </remarks>
    String getTitle() { return mTitle; }
    void setTitle(String value) { mTitle = value; }

    /// <summary>
    /// Frame name or null if object is a frameset.
    /// </summary>
    String getName() { return (hasChild() ? null : mName); }
    void setName(String value)
    {
        // Frameset shouldn't have a name.
        Debug.assertTrue(!hasChild());
        // 17.15.2.30. name (Frame Name) (a) The standard does not limit the length of the value of the val attribute.
        // Word restricts the value of this attribute to be at most 255 characters.
        if (StringUtil.hasChars(value) && value.length() > 255)
            value = value.substring((0), (0) + (255));

        mName = value;
    }

    /// <summary>
    /// Frame filename's data or <c>null</c> if this object is frameset.
    /// </summary>
    byte[] getFileData() { return ((hasChild()) ? null : mFileData); }
    void setFileData(byte[] value)
    {
        // If this object is frameset it shouldn't have file and data.
        Debug.assertTrue(!hasChild());
        mFileData = value;
    }

    /// <summary>
    /// Specifies the units of a frame divider position.
    /// </summary>
    /*FrameDividerPositionType*/int getDividerPositionType() { return mDividerPositionType; }
    void setDividerPositionType(/*FrameDividerPositionType*/int value) { mDividerPositionType = value; }

    /// <summary>
    /// Specifies the position of a frame divider.
    /// </summary>
    int getDividerPositionValue() { return mDividerPositionValue; }
    void setDividerPositionValue(int value) { mDividerPositionValue = value; }

    /// <summary>
    /// Specifies how child frames are arranged.
    /// </summary>
    /*FrameLayoutType*/int getLayoutType() { return mLayoutType; }
    void setLayoutType(/*FrameLayoutType*/int value) { mLayoutType = value; }

    /// <summary>
    /// Specifies the left and right margins, in pixels, for this frame.
    /// </summary>
    int getMarginX() { return mMarginX; }
    void setMarginX(int value) { mMarginX = value; }

    /// <summary>
    /// Specifies the top and bottom margins, in pixels, for this frame.
    /// </summary>
    int getMarginY() { return mMarginY; }
    void setMarginY(int value) { mMarginY = value; }

    /// <summary>
    /// Specifies the scrollbar behavior for the frame.
    /// </summary>
    /*FrameScrollType*/int getScrollType() { return mScrollType; }
    void setScrollType(/*FrameScrollType*/int value) { mScrollType = value; }

    /// <summary>
    /// Specifies whether the size of the frame is locked and cannot be changed.
    /// </summary>
    boolean getNoResize() { return mNoResize; }
    void setNoResize(boolean value) { mNoResize = value; }

    /// <summary>
    /// Returns true if Frame object has any child Frame.
    /// </summary>
    boolean hasChild() { return getChildFramesets().getCount() > 0; }

    /// <summary>
    /// Specifies frame border type for entire frameset.
    /// </summary>
    /*FramesetBorderType*/int getFramesetBorderType() { return mFramesetBorderType; }
    void setFramesetBorderType(/*FramesetBorderType*/int value) { mFramesetBorderType = value; }

    /// <summary>
    /// Specifies frame border color for entire frameset.
    /// </summary>
    DrColor getFramesetBorderColor() { return mFramesetBorderColor; }
    void setFramesetBorderColor(DrColor value) { mFramesetBorderColor = value; }

    /// <summary>
    /// Specifies the width, in twips, of the borders and dividers.
    /// </summary>
    /// <remarks>
    /// If this value is 0 the default border width is used.
    /// 
    /// In docx default width of the splitters in this document shall be 4.5 points (90 twentieths of a point) wide.
    /// Spec says If the noBorder element (§17.15.2.31) is also specified, then this element shall be ignored and no splitters shall be displayed.
    /// you should mention about this in remarks for this property.
    /// </remarks>
    int getFramesetBorderWidth() { return mFramesetBorderWidth; }
    void setFramesetBorderWidth(int value) { mFramesetBorderWidth = value; }

    /// <summary>
    /// Gets <c>true</c> if the frame object has border, <c>false</c> otherwise.
    /// </summary>
    boolean hasBorder() { return (mFramesetBorderType != FramesetBorderType.NONE) && (mFramesetBorderWidth > 0); }

    private String mTitle;
    private String mName;
    private String mFrameDefaultUrl;
    private byte[] mFileData;
    private /*FrameScrollType*/int mScrollType = FrameScrollType.AUTO;
    private /*FrameLayoutType*/int mLayoutType = FrameLayoutType.VERTICAL;
    private /*FrameDividerPositionType*/int mDividerPositionType = FrameDividerPositionType.RELATIVE;
    private int mDividerPositionValue = 1;
    private boolean mIsFrameLinkToFile;
    private boolean mNoResize;
    private int mMarginX;
    private int mMarginY;
    private /*final*/ FramesetCollection mChildFramesets = new FramesetCollection();
    private DrColor mFramesetBorderColor = DrColor.EMPTY;
    private int mFramesetBorderWidth; 
    private /*FramesetBorderType*/int mFramesetBorderType = FramesetBorderType.SIMPLE;
}

