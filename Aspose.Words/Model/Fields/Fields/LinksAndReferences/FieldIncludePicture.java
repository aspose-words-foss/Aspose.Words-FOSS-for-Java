// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 01/08/2012 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;
import com.aspose.ms.java.collections.StringSwitchMap;


/**
 * Implements the INCLUDEPICTURE field.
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
 * Retrieves a picture and displays it as the field result.
 * </p>
 */
public class FieldIncludePicture extends Field implements IFieldCodeTokenInfoProvider, IFieldIncludePictureCode
{
    /*override*/ FieldUpdateAction updateCore() throws Exception
    {
        return FieldIncludePictureUpdater.update(this);
    }

    /*override*/ void beforeUnlink() throws Exception
    {
        NodeRange range = getFieldResultRange();
        for (Node node : range)
        {
            Shape shape = ms.as(node, Shape.class);
            if (shape != null)
                shape.getImageData().setSourceFullName("");
        }
    }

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
            case /*RESIZE_HORIZONTALLY_SWITCH*/2:
            case /*RESIZE_VERTICALLY_SWITCH*/3:
                return FieldSwitchType.FLAG;
            default:
                return FieldSwitchType.UNKNOWN;
        }
    }

    /**
     * Gets the location of the picture using an IRI.
     *
     * @return The location of the picture using an IRI.
     */
    public String getSourceFullName() { return getFieldCodeCache().getArgumentAsString(SOURCE_FULL_NAME_ARGUMENT_INDEX); }
    /**
     * Sets the location of the picture using an IRI.
     *
     * @param value The location of the picture using an IRI.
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
     * Gets whether to resize the picture horizontally from the source.
     *
     * @return Whether to resize the picture horizontally from the source.
     */
    public boolean getResizeHorizontally() { return getFieldCodeCache().hasSwitch(RESIZE_HORIZONTALLY_SWITCH); }
    /**
     * Sets whether to resize the picture horizontally from the source.
     *
     * @param value Whether to resize the picture horizontally from the source.
     */
    public void setResizeHorizontally(boolean value) throws Exception { getFieldCodeCache().setSwitch(RESIZE_HORIZONTALLY_SWITCH, value); }

    /**
     * Gets whether to resize the picture vertically from the source.
     *
     * @return Whether to resize the picture vertically from the source.
     */
    public boolean getResizeVertically() { return getFieldCodeCache().hasSwitch(RESIZE_VERTICALLY_SWITCH); }
    /**
     * Sets whether to resize the picture vertically from the source.
     *
     * @param value Whether to resize the picture vertically from the source.
     */
    public void setResizeVertically(boolean value) throws Exception { getFieldCodeCache().setSwitch(RESIZE_VERTICALLY_SWITCH, value); }

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //String IFieldIncludePictureCode.SourceFullName

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //boolean IFieldIncludePictureCode.IsLinked

    private static final int SOURCE_FULL_NAME_ARGUMENT_INDEX = 0;

    private static final String GRAPHIC_FILTER_SWITCH = "\\c";
    private static final String IS_LINKED_SWITCH = "\\d";
    private static final String RESIZE_HORIZONTALLY_SWITCH = "\\x";
    private static final String RESIZE_VERTICALLY_SWITCH = "\\y";

	//JAVA-added for string switch emulation
	private static final StringSwitchMap gStringSwitchMap = new StringSwitchMap
	(
		"\\c",
		"\\d",
		"\\x",
		"\\y"
	);

}

