// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/10/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.java.collections.StringSwitchMap;

/**
 * Implements the PRINT field.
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
 * An instruction to send the printer-specific control code characters to the selected printer when the document is printed.
 * </p>
 */
public class FieldPrint extends Field implements IFieldCodeTokenInfoProvider
{
    /**
     * Gets the printer-specific control code characters or PostScript instructions.
     *
     * @return The printer-specific control code characters or PostScript instructions.
     */
    public String getPrinterInstructions() { return getFieldCodeCache().getArgumentAsString(PRINTER_INSTRUCTIONS_ARGUMENT_INDEX); }
    /**
     * Sets the printer-specific control code characters or PostScript instructions.
     *
     * @param value The printer-specific control code characters or PostScript instructions.
     */
    public void setPrinterInstructions(String value) throws Exception { getFieldCodeCache().setArgument(PRINTER_INSTRUCTIONS_ARGUMENT_INDEX, value); }

    /**
     * Gets the drawing rectangle that the PostScript instructions operate on.
     *
     * @return The drawing rectangle that the PostScript instructions operate on.
     */
    public String getPostScriptGroup() { return getFieldCodeCache().getSwitchArgumentAsString(POST_SCRIPT_GROUP_SWITCH); }
    /**
     * Sets the drawing rectangle that the PostScript instructions operate on.
     *
     * @param value The drawing rectangle that the PostScript instructions operate on.
     */
    public void setPostScriptGroup(String value) throws Exception { getFieldCodeCache().setSwitch(POST_SCRIPT_GROUP_SWITCH, value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FieldSwitchType*/int /*IFieldCodeTokenInfoProvider.*/getSwitchType(String switchName)
    {
        switch (gStringSwitchMap.of(switchName))
        {
            case /*POST_SCRIPT_GROUP_SWITCH*/0:
                return FieldSwitchType.HAS_ARGUMENT;
            default:
                return FieldSwitchType.UNKNOWN;
        }
    }

    private static final int PRINTER_INSTRUCTIONS_ARGUMENT_INDEX = 0;

    private static final String POST_SCRIPT_GROUP_SWITCH = "\\p";

	//JAVA-added for string switch emulation
	private static final StringSwitchMap gStringSwitchMap = new StringSwitchMap
	(
		"\\p"
	);

}

