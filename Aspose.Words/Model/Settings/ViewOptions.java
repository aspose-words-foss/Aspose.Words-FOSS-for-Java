// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/11/2005 by Roman Korchagin, Michael Morozoff

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Provides various options that control how a document is shown in Microsoft Word.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/work-with-word-document-options-and-appearance/">
 * Work with Options and Appearance of Word Documents
 * </a>
 *  documentation article.
 * </p>
 *
 * @see com.aspose.words.Document
 * @see com.aspose.words.Document#getViewOptions()
 */
public class ViewOptions implements Cloneable
{
    ViewOptions()
    {
        setViewType(ViewType.NORMAL);
        setZoomPercent(100);
        setZoomType(ZoomType.NONE);
    }

    /**
     * Controls the view mode in Microsoft Word.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Although Aspose.Words is able to read and write this option, its usage is application-specific. For example MS Word 2013 does not respect the value of this option.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.ViewType} constants.
     */
    public /*ViewType*/int getViewType() { return mViewType; };
    /**
     * Controls the view mode in Microsoft Word.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Although Aspose.Words is able to read and write this option, its usage is application-specific. For example MS Word 2013 does not respect the value of this option.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.ViewType} constants.
     */
    public void setViewType(/*ViewType*/int value) { mViewType = value; };

    private /*ViewType*/int mViewType;

    /**
     * Gets a zoom value based on the size of the window.
     *
     * @return A zoom value based on the size of the window. The returned value is one of {@link com.aspose.words.ZoomType} constants.
     */
    public /*ZoomType*/int getZoomType() { return mZoomType; };
    /**
     * Sets a zoom value based on the size of the window.
     *
     * @param value A zoom value based on the size of the window. The value must be one of {@link com.aspose.words.ZoomType} constants.
     */
    public void setZoomType(/*ZoomType*/int value) { mZoomType = value; };

    private /*ZoomType*/int mZoomType;

    /**
     * Gets the percentage at which you want to view your document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Although Aspose.Words is able to read and write this option, its usage is application-specific. For example MS Word 2013 does not respect the value of this option.
     * </p>
     * </p>
     *
     * @return The percentage at which you want to view your document.
     */
    public int getZoomPercent() { return mZoomPercent; };
    /**
     * Sets the percentage at which you want to view your document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Although Aspose.Words is able to read and write this option, its usage is application-specific. For example MS Word 2013 does not respect the value of this option.
     * </p>
     * </p>
     *
     * @param value The percentage at which you want to view your document.
     */
    public void setZoomPercent(int value) { mZoomPercent = value; };

    private int mZoomPercent;

    /**
     * Turns off display of the space between the top of the text and the top edge of the page.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getDoNotDisplayPageBoundaries() { return mDoNotDisplayPageBoundaries; };
    /**
     * Turns off display of the space between the top of the text and the top edge of the page.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setDoNotDisplayPageBoundaries(boolean value) { mDoNotDisplayPageBoundaries = value; };

    private boolean mDoNotDisplayPageBoundaries;

    /**
     * Controls display of the background shape in print layout view.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getDisplayBackgroundShape() { return mDisplayBackgroundShape; };
    /**
     * Controls display of the background shape in print layout view.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setDisplayBackgroundShape(boolean value) { mDisplayBackgroundShape = value; };

    private boolean mDisplayBackgroundShape;

    /**
     * Specifies whether the document is in forms design mode.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Currently works only for documents in WordML format.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getFormsDesign() { return mFormsDesign; };
    /**
     * Specifies whether the document is in forms design mode.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Currently works only for documents in WordML format.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setFormsDesign(boolean value) { mFormsDesign = value; };

    private boolean mFormsDesign;

    ViewOptions deepClone()
    {
        return (ViewOptions)memberwiseClone();
    }

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

