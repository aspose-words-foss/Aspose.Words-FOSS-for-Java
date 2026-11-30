// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/10/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.java.collections.StringSwitchMap;

/**
 * Implements the AUTONUM field.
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
 * Inserts an automatic number.
 * </p>
 */
public class FieldAutoNum extends Field implements IFieldCodeTokenInfoProvider
{
    /*override*/ NodeRange getFakeResult() throws Exception
    {
        return FieldNumUtil.getFakeResultNodeRange(this);
    }

    /**
     * Gets the separator character to be used.
     *
     * @return The separator character to be used.
     */
    public String getSeparatorCharacter() { return getFieldCodeCache().getSwitchArgumentAsString(SEPARATOR_CHARACTER_SWITCH); }
    /**
     * Sets the separator character to be used.
     *
     * @param value The separator character to be used.
     */
    public void setSeparatorCharacter(String value) throws Exception { getFieldCodeCache().setSwitch(SEPARATOR_CHARACTER_SWITCH, value); }

    /// <summary>
    /// Gets a separator character by the separator string provided by the field's code.
    /// </summary>
    char getSeparatorCharacterCore() { return FieldNumUtil.getSeparatorCharacterCore(getSeparatorCharacter()); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FieldSwitchType*/int /*IFieldCodeTokenInfoProvider.*/getSwitchType(String switchName)
    {
        switch (gStringSwitchMap.of(switchName))
        {
            case /*SEPARATOR_CHARACTER_SWITCH*/0:
                return FieldSwitchType.HAS_ARGUMENT;
            default:
                return FieldSwitchType.UNKNOWN;
        }
    }

    private static final String SEPARATOR_CHARACTER_SWITCH = "\\s";

	//JAVA-added for string switch emulation
	private static final StringSwitchMap gStringSwitchMap = new StringSwitchMap
	(
		"\\s"
	);

}

