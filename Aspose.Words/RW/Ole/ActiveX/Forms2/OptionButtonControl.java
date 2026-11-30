// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 08/10/2015 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.NullableBool;


/**
 * The OptionButton control enables a single choice in a limited set of mutually exclusive choices.
 */
public class OptionButtonControl extends MorphDataControl
{
    /// <summary>
    /// Ctor.
    /// </summary>
    OptionButtonControl(String name)
    {
    	super(name);
	
        setDisplayStyle(DisplayStyle.OPTION_BUTTON);
        setSize(mDefaultSize);
    }

    /**
     * Gets type of Forms 2.0 control.
     *
     * @return Type of Forms 2.0 control. The returned value is one of {@link com.aspose.words.Forms2OleControlType} constants.
     */
    public /*override*/ /*Forms2OleControlType*/int getType() { return Forms2OleControlType.OPTION_BUTTON; }

    /**
     * Gets a boolean value indicating either this {@link com.aspose.words.OptionButtonControl} is selected or not.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, this property allows you to select multiple items in a group of {@link com.aspose.words.OptionButtonControl} with the same {@link com.aspose.words.Forms2OleControl#getGroupName()} / {@link com.aspose.words.Forms2OleControl#setGroupName(java.lang.String)}. It is up to you to take care of deselecting a previously selected item when you make this {@link com.aspose.words.OptionButtonControl} selected.
     * </p>
     *
     * @return A boolean value indicating either this {@link com.aspose.words.OptionButtonControl} is selected or not.
     */
    public boolean getSelected() { return (OleUtil.toNullableBool(getValue()) == NullableBool.TRUE); }
    /**
     * Sets a boolean value indicating either this {@link com.aspose.words.OptionButtonControl} is selected or not.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, this property allows you to select multiple items in a group of {@link com.aspose.words.OptionButtonControl} with the same {@link com.aspose.words.Forms2OleControl#getGroupName()} / {@link com.aspose.words.Forms2OleControl#setGroupName(java.lang.String)}. It is up to you to take care of deselecting a previously selected item when you make this {@link com.aspose.words.OptionButtonControl} selected.
     * </p>
     *
     * @param value A boolean value indicating either this {@link com.aspose.words.OptionButtonControl} is selected or not.
     */
    public void setSelected(boolean value) { setValue(OleUtil.toString(value? NullableBool.TRUE : NullableBool.FALSE)); }

    /// <summary>
    /// Gets ClsidCacheIndex.
    /// </summary>
    /*override*/ /*ClsidCacheIndex*/int getClsidCacheIndex() { return ClsidCacheIndex.OPTION_BUTTON; }

    /// <summary>
    /// Gets or sets a selected state of the control.
    /// </summary>
    /*NullableBool*/byte getSelectedInternal() { return OleUtil.toNullableBool(getValue()); }
    void setSelectedInternal(/*NullableBool*/byte value) { setValue(OleUtil.toString(value)); }

    String getFontName() { return (String)Pr.fetchAttr(Forms2Attr.FONT_NAME); }
    void setFontName(String value) { Pr.setAttr(Forms2Attr.FONT_NAME, value); }

    /*uint*/int getFontHeight() { return (/*uint*/Integer)Pr.fetchAttr(Forms2Attr.FONT_HEIGHT); }
    void setFontHeight(/*uint*/int value) { Pr.setAttr(Forms2Attr.FONT_HEIGHT, value); }

    /*FontEffects*//*uint*/int getFontEffects() { return (/*FontEffects*/Integer)Pr.fetchAttr(Forms2Attr.FONT_EFFECTS); }
    void setFontEffects(/*FontEffects*//*uint*/int value) { Pr.setAttr(Forms2Attr.FONT_EFFECTS, value); }

    /*ParagraphAlign*/int getParagraphAlign() { return (/*ParagraphAlign*/Integer)Pr.fetchAttr(Forms2Attr.PARAGRAPH_ALIGN); }
    void setParagraphAlign(/*ParagraphAlign*/int value) { Pr.setAttr(Forms2Attr.PARAGRAPH_ALIGN, value); }

    /**
     * Gets a Clsid of the embedded object.
     *
     * @return A Clsid of the embedded object.
     */
    protected /*override*/ String getClsidVirtual() { return OPTION_BUTTON_CONTROL_CLSID; }

    private /*final*/ OleSize mDefaultSize = OleSize.fromPoints(108.0, 18.0);
}

