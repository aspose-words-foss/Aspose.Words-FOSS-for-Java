// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/10/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.java.collections.StringSwitchMap;


/**
 * Implements the INCLUDE field.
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
 * Inserts all or part of the text and graphics contained in another document.
 * </p>
 */
public class FieldInclude extends Field implements IFieldCodeTokenInfoProvider, IFieldIncludeTextCode
{
    /*override*/ FieldUpdateAction updateCore() throws Exception
    {
        return FieldIncludeTextUpdater.update(this);
    }

    /**
     * Gets the location of the document.
     *
     * @return The location of the document.
     */
    public String getSourceFullName() { return getFieldCodeCache().getArgumentAsString(SOURCE_FULL_NAME_ARGUMENT_INDEX); }
    /**
     * Sets the location of the document.
     *
     * @param value The location of the document.
     */
    public void setSourceFullName(String value) throws Exception { getFieldCodeCache().setArgument(SOURCE_FULL_NAME_ARGUMENT_INDEX, value); }

    /**
     * Gets the name of the bookmark in the document to include.
     *
     * @return The name of the bookmark in the document to include.
     */
    public String getBookmarkName() { return getFieldCodeCache().getArgumentAsString(BOOKMARK_NAME_INDEX); }
    /**
     * Sets the name of the bookmark in the document to include.
     *
     * @param value The name of the bookmark in the document to include.
     */
    public void setBookmarkName(String value) throws Exception { getFieldCodeCache().setArgument(BOOKMARK_NAME_INDEX, value); }

    /**
     * Gets whether to prevent fields in the included document from being updated.
     *
     * @return Whether to prevent fields in the included document from being updated.
     */
    public boolean getLockFields() { return getFieldCodeCache().hasSwitch(LOCK_FIELDS_SWITCH); }
    /**
     * Sets whether to prevent fields in the included document from being updated.
     *
     * @param value Whether to prevent fields in the included document from being updated.
     */
    public void setLockFields(boolean value) throws Exception { getFieldCodeCache().setSwitch(LOCK_FIELDS_SWITCH, value); }

    /**
     * Gets the name of the text converter for the format of the included file.
     *
     * @return The name of the text converter for the format of the included file.
     */
    public String getTextConverter() { return getFieldCodeCache().getSwitchArgumentAsString(TEXT_CONVERTER_SWITCH); }
    /**
     * Sets the name of the text converter for the format of the included file.
     *
     * @param value The name of the text converter for the format of the included file.
     */
    public void setTextConverter(String value) throws Exception { getFieldCodeCache().setSwitch(TEXT_CONVERTER_SWITCH, value); }

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //String IFieldIncludeTextCode.SourceFullName

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //String IFieldIncludeTextCode.BookmarkName

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //boolean IFieldIncludeTextCode.LockFields

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public String /*IFieldIncludeTextCode.*/getNamespaceMappings() { return null; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public String /*IFieldIncludeTextCode.*/getXPath() { return null; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public String /*IFieldIncludeTextCode.*/getXslTransformation() { return null; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public int /*IFieldIncludeTextCode.*/getSourceFullNameArgumentIndex() { return SOURCE_FULL_NAME_ARGUMENT_INDEX; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FieldSwitchType*/int /*IFieldCodeTokenInfoProvider.*/getSwitchType(String switchName)
    {
        switch (gStringSwitchMap.of(switchName))
        {
            case /*LOCK_FIELDS_SWITCH*/0:
                return FieldSwitchType.FLAG;
            case /*TEXT_CONVERTER_SWITCH*/1:
                return FieldSwitchType.HAS_ARGUMENT;
            default:
                return FieldSwitchType.UNKNOWN;
        }
    }

    private static final int SOURCE_FULL_NAME_ARGUMENT_INDEX = 0;
    private static final int BOOKMARK_NAME_INDEX = 1;

    private static final String LOCK_FIELDS_SWITCH = "\\!";
    private static final String TEXT_CONVERTER_SWITCH = "\\c";

	//JAVA-added for string switch emulation
	private static final StringSwitchMap gStringSwitchMap = new StringSwitchMap
	(
		"\\!",
		"\\c"
	);

}

