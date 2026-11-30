// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 26/08/2010 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.java.collections.StringSwitchMap;

/**
 * Implements the LINK field.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * For information copied from another application, this field links that information to its original source file.
 * </p>
 */
public class FieldLink extends Field implements IFieldCodeTokenInfoProvider
{
    /**
     * Gets the application type of the link information.
     *
     * @return The application type of the link information.
     */
    public String getProgId() { return getFieldCodeCache().getArgumentAsString(PROG_ID_ARGUMENT_INDEX); }
    /**
     * Sets the application type of the link information.
     *
     * @param value The application type of the link information.
     */
    public void setProgId(String value) throws Exception { getFieldCodeCache().setArgument(PROG_ID_ARGUMENT_INDEX, value); }

    /**
     * Gets the name and location of the source file.
     *
     * @return The name and location of the source file.
     */
    public String getSourceFullName() { return getFieldCodeCache().getArgumentAsString(SOURCE_FULL_NAME_ARGUMENT_INDEX); }
    /**
     * Sets the name and location of the source file.
     *
     * @param value The name and location of the source file.
     */
    public void setSourceFullName(String value) throws Exception { getFieldCodeCache().setArgument(SOURCE_FULL_NAME_ARGUMENT_INDEX, value); }

    /**
     * Gets the portion of the source file that's being linked.
     *
     * @return The portion of the source file that's being linked.
     */
    public String getSourceItem() { return getFieldCodeCache().getArgumentAsString(SOURCE_ITEM_ARGUMENT_INDEX); }
    /**
     * Sets the portion of the source file that's being linked.
     *
     * @param value The portion of the source file that's being linked.
     */
    public void setSourceItem(String value) throws Exception { getFieldCodeCache().setArgument(SOURCE_ITEM_ARGUMENT_INDEX, value); }

    /**
     * Gets whether to update this field automatically.
     *
     * @return Whether to update this field automatically.
     */
    public boolean getAutoUpdate() { return getFieldCodeCache().hasSwitch(AUTO_UPDATE_SWITCH); }
    /**
     * Sets whether to update this field automatically.
     *
     * @param value Whether to update this field automatically.
     */
    public void setAutoUpdate(boolean value) throws Exception { getFieldCodeCache().setSwitch(AUTO_UPDATE_SWITCH, value); }

    /**
     * Gets whether to insert the linked object as a bitmap.
     *
     * @return Whether to insert the linked object as a bitmap.
     */
    public boolean getInsertAsBitmap() { return getFieldCodeCache().hasSwitch(INSERT_AS_BITMAP_SWITCH); }
    /**
     * Sets whether to insert the linked object as a bitmap.
     *
     * @param value Whether to insert the linked object as a bitmap.
     */
    public void setInsertAsBitmap(boolean value) throws Exception { getFieldCodeCache().setSwitch(INSERT_AS_BITMAP_SWITCH, value); }

    /**
     * Gets whether to reduce the file size by not storing graphics data with the document.
     *
     * @return Whether to reduce the file size by not storing graphics data with the document.
     */
    public boolean isLinked() { return getFieldCodeCache().hasSwitch(IS_LINKED_SWITCH); }
    /**
     * Sets whether to reduce the file size by not storing graphics data with the document.
     *
     * @param value Whether to reduce the file size by not storing graphics data with the document.
     */
    public void isLinked(boolean value) throws Exception { getFieldCodeCache().setSwitch(IS_LINKED_SWITCH, value); }

    /**
     * Gets a way the linked object updates its formatting.
     *
     * @return A way the linked object updates its formatting.
     */
    public String getFormatUpdateType() { return getFieldCodeCache().getSwitchArgumentAsString(FORMAT_UPDATE_TYPE_SWITCH); }
    /**
     * Sets a way the linked object updates its formatting.
     *
     * @param value A way the linked object updates its formatting.
     */
    public void setFormatUpdateType(String value) throws Exception { getFieldCodeCache().setSwitchAsInt32(FORMAT_UPDATE_TYPE_SWITCH, value); }

    /**
     * Gets whether to insert the linked object as HTML format text.
     *
     * @return Whether to insert the linked object as HTML format text.
     */
    public boolean getInsertAsHtml() { return getFieldCodeCache().hasSwitch(INSERT_AS_HTML_SWITCH); }
    /**
     * Sets whether to insert the linked object as HTML format text.
     *
     * @param value Whether to insert the linked object as HTML format text.
     */
    public void setInsertAsHtml(boolean value) throws Exception { getFieldCodeCache().setSwitch(INSERT_AS_HTML_SWITCH, value); }

    /**
     * Gets whether to insert the linked object as a picture.
     *
     * @return Whether to insert the linked object as a picture.
     */
    public boolean getInsertAsPicture() { return getFieldCodeCache().hasSwitch(INSERT_AS_PICTURE_SWITCH); }
    /**
     * Sets whether to insert the linked object as a picture.
     *
     * @param value Whether to insert the linked object as a picture.
     */
    public void setInsertAsPicture(boolean value) throws Exception { getFieldCodeCache().setSwitch(INSERT_AS_PICTURE_SWITCH, value); }

    /**
     * Gets whether to insert the linked object in rich-text format (RTF).
     *
     * @return Whether to insert the linked object in rich-text format (RTF).
     */
    public boolean getInsertAsRtf() { return getFieldCodeCache().hasSwitch(INSERT_AS_RTF_SWITCH); }
    /**
     * Sets whether to insert the linked object in rich-text format (RTF).
     *
     * @param value Whether to insert the linked object in rich-text format (RTF).
     */
    public void setInsertAsRtf(boolean value) throws Exception { getFieldCodeCache().setSwitch(INSERT_AS_RTF_SWITCH, value); }

    /**
     * Gets whether to insert the linked object in text-only format.
     *
     * @return Whether to insert the linked object in text-only format.
     */
    public boolean getInsertAsText() { return getFieldCodeCache().hasSwitch(INSERT_AS_TEXT_SWITCH); }
    /**
     * Sets whether to insert the linked object in text-only format.
     *
     * @param value Whether to insert the linked object in text-only format.
     */
    public void setInsertAsText(boolean value) throws Exception { getFieldCodeCache().setSwitch(INSERT_AS_TEXT_SWITCH, value); }

    /**
     * Gets whether to insert the linked object as Unicode text.
     *
     * @return Whether to insert the linked object as Unicode text.
     */
    public boolean getInsertAsUnicode() { return getFieldCodeCache().hasSwitch(INSERT_AS_UNICODE_SWITCH); }
    /**
     * Sets whether to insert the linked object as Unicode text.
     *
     * @param value Whether to insert the linked object as Unicode text.
     */
    public void setInsertAsUnicode(boolean value) throws Exception { getFieldCodeCache().setSwitch(INSERT_AS_UNICODE_SWITCH, value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FieldSwitchType*/int /*IFieldCodeTokenInfoProvider.*/getSwitchType(String switchName)
    {
        switch (gStringSwitchMap.of(switchName))
        {
            case /*AUTO_UPDATE_SWITCH*/0:
            case /*INSERT_AS_BITMAP_SWITCH*/1:
            case /*IS_LINKED_SWITCH*/2:
            case /*INSERT_AS_HTML_SWITCH*/3:
            case /*INSERT_AS_PICTURE_SWITCH*/4:
            case /*INSERT_AS_RTF_SWITCH*/5:
            case /*INSERT_AS_TEXT_SWITCH*/6:
            case /*INSERT_AS_UNICODE_SWITCH*/7:
                return FieldSwitchType.FLAG;
            case /*FORMAT_UPDATE_TYPE_SWITCH*/8:
                return FieldSwitchType.HAS_ARGUMENT;
            default:
                return FieldSwitchType.UNKNOWN;
        }
    }

    static final int PROG_ID_ARGUMENT_INDEX = 0;
    static final int SOURCE_FULL_NAME_ARGUMENT_INDEX = 1;
    static final int SOURCE_ITEM_ARGUMENT_INDEX = 2;

    static final String AUTO_UPDATE_SWITCH = "\\a";
    static final String INSERT_AS_BITMAP_SWITCH = "\\b";
    static final String IS_LINKED_SWITCH = "\\d";
    static final String FORMAT_UPDATE_TYPE_SWITCH = "\\f";
    static final String INSERT_AS_HTML_SWITCH = "\\h";
    static final String INSERT_AS_PICTURE_SWITCH = "\\p";
    static final String INSERT_AS_RTF_SWITCH = "\\r";
    static final String INSERT_AS_TEXT_SWITCH = "\\t";
    static final String INSERT_AS_UNICODE_SWITCH = "\\u";

	//JAVA-added for string switch emulation
	private static final StringSwitchMap gStringSwitchMap = new StringSwitchMap
	(
		"\\a",
		"\\b",
		"\\d",
		"\\h",
		"\\p",
		"\\r",
		"\\t",
		"\\u",
		"\\f"
	);

}

