// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/10/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.java.collections.StringSwitchMap;


/**
 * Implements the IMPORT field.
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
 * Retrieves the picture contained in the document.
 * </p>
 */
public class FieldImport extends Field implements IFieldCodeTokenInfoProvider, IFieldIncludePictureCode
{
    /*override*/ FieldUpdateAction updateCore() throws Exception
    {
        return FieldIncludePictureUpdater.update(this);
    }

    /**
     * Gets the location of the picture.
     *
     * @return The location of the picture.
     */
    public String getSourceFullName() { return getFieldCodeCache().getArgumentAsString(SOURCE_FULL_NAME_ARGUMENT_INDEX); }
    /**
     * Sets the location of the picture.
     *
     * @param value The location of the picture.
     */
    public void setSourceFullName(String value) throws Exception { getFieldCodeCache().setArgument(SOURCE_FULL_NAME_ARGUMENT_INDEX, value); }

    /**
     * Gets the name of the filter for the format of the graphic that is to be inserted.
     *
     * @return The name of the filter for the format of the graphic that is to be inserted.
     */
    public String getGraphicFilter() { return getFieldCodeCache().getSwitchArgumentAsString(GRAPHIC_FILTER_SWITCH); }
    /**
     * Sets the name of the filter for the format of the graphic that is to be inserted.
     *
     * @param value The name of the filter for the format of the graphic that is to be inserted.
     */
    public void setGraphicFilter(String value) throws Exception { getFieldCodeCache().setSwitch(GRAPHIC_FILTER_SWITCH, value); }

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
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FieldSwitchType*/int /*IFieldCodeTokenInfoProvider.*/getSwitchType(String switchName)
    {
        switch (gStringSwitchMap.of(switchName))
        {
            case /*GRAPHIC_FILTER_SWITCH*/0:
                return FieldSwitchType.HAS_ARGUMENT;
            case /*IS_LINKED_SWITCH*/1:
                return FieldSwitchType.FLAG;
            default:
                return FieldSwitchType.UNKNOWN;
        }
    }

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //String IFieldIncludePictureCode.SourceFullName

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //boolean IFieldIncludePictureCode.IsLinked

    private static final int SOURCE_FULL_NAME_ARGUMENT_INDEX = 0;

    private static final String GRAPHIC_FILTER_SWITCH = "\\c";
    private static final String IS_LINKED_SWITCH = "\\d";

	//JAVA-added for string switch emulation
	private static final StringSwitchMap gStringSwitchMap = new StringSwitchMap
	(
		"\\c",
		"\\d"
	);

}

