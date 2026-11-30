// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 16/02/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Implements the MACROBUTTON field.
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
 * <p>
 * Allows a macro or command to be run.
 * </p>
 * <p>
 * In Aspose.Words this field can also act as a merge field.
 * </p>
 * </p>
 */
public class FieldMacroButton extends Field implements IMergeFieldSurrogate
{
    /*override*/ NodeRange getFakeResult() throws Exception
    {
        FieldArgument text = getFieldCodeCache().getArgument(DISPLAY_TEXT_ARGUMENT_INDEX);

        return FieldButtonFakeResultBuilder.buildFieldButtonFakeResult(text);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public String /*IMergeFieldSurrogate.*/getMergeFieldName()
    {
        return getDisplayText();
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public boolean /*IMergeFieldSurrogate.*/canWorkAsMergeField()
    {
        return false;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public boolean /*IMergeFieldSurrogate.*/isMergeValueRequired()
    {
        return false;
    }

    /**
     * Gets the name of the macro or command to run.
     *
     * @return The name of the macro or command to run.
     */
    public String getMacroName() { return getFieldCodeCache().getArgumentAsString(MACRO_NAME_ARGUMENT_INDEX); }
    /**
     * Sets the name of the macro or command to run.
     *
     * @param value The name of the macro or command to run.
     */
    public void setMacroName(String value) throws Exception { getFieldCodeCache().setArgument(MACRO_NAME_ARGUMENT_INDEX, value); }

    /**
     * Gets the text to appear as the "button" that is selected to run the macro or command.
     *
     * @return The text to appear as the "button" that is selected to run the macro or command.
     */
    public String getDisplayText() { return getFieldCodeCache().getArgumentAsString(DISPLAY_TEXT_ARGUMENT_INDEX); }
    /**
     * Sets the text to appear as the "button" that is selected to run the macro or command.
     *
     * @param value The text to appear as the "button" that is selected to run the macro or command.
     */
    public void setDisplayText(String value) throws Exception { getFieldCodeCache().setArgument(DISPLAY_TEXT_ARGUMENT_INDEX, value);}

    private static final int MACRO_NAME_ARGUMENT_INDEX = 0;

    private static final int DISPLAY_TEXT_ARGUMENT_INDEX = 1;
}

