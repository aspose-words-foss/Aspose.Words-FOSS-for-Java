// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 08/10/2015 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * The TextBox control displays text from an organized set of data or user input.
 */
public class TextBoxControl extends MorphDataControl
{
    /// <summary>
    /// Ctor.
    /// </summary>
    TextBoxControl(String name)
    {
    	super(name);
	
        setSize(mDefaultSize);
    }

    /**
     * Gets type of Forms 2.0 control.
     *
     * @return Type of Forms 2.0 control. The returned value is one of {@link com.aspose.words.Forms2OleControlType} constants.
     */
    public /*override*/ /*Forms2OleControlType*/int getType() { return Forms2OleControlType.TEXTBOX; }

    /**
     * Gets a text of the control.
     *
     * @return A text of the control.
     */
    public String getText() { return getValue(); }
    /**
     * Sets a text of the control.
     *
     * @param value A text of the control.
     */
    public void setText(String value) { setValue(value); }

    /// <summary>
    /// Gets ClsidCacheIndex.
    /// </summary>
    /*override*/ /*ClsidCacheIndex*/int getClsidCacheIndex() { return ClsidCacheIndex.TEXT_BOX; }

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
    protected /*override*/ String getClsidVirtual() { return TEXT_BOX_CONTROL_CLSID; }

    private /*final*/ OleSize mDefaultSize = OleSize.fromPoints(72.0, 18.0);
}

