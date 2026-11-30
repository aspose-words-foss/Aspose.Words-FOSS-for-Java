// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 10/10/2012 by Ivan Lyagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Implements the FILLIN field.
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
 * Prompts the user to enter text.
 * </p>
 */
public class FieldFillIn extends Field implements IFieldCodeTokenInfoProvider
{
    /*override*/ FieldUpdateAction updateCore()
    {
        return FieldUserPromptingUtil.getFieldUpdateAction(this);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FieldSwitchType*/int /*IFieldCodeTokenInfoProvider.*/getSwitchType(String switchName)
    {
        return FieldUserPromptingUtil.getSwitchType(switchName);
    }

    /**
     * Gets the prompt text (the title of the prompt window).
     *
     * @return The prompt text (the title of the prompt window).
     */
    public String getPromptText() { return FieldUserPromptingUtil.getPromptText(this); }
    /**
     * Sets the prompt text (the title of the prompt window).
     *
     * @param value The prompt text (the title of the prompt window).
     */
    public void setPromptText(String value) throws Exception { FieldUserPromptingUtil.setPromptText(this, value); }

    /**
     * Gets whether the user response should be recieved once per a mail merge operation.
     *
     * @return Whether the user response should be recieved once per a mail merge operation.
     */
    public boolean getPromptOnceOnMailMerge() { return FieldUserPromptingUtil.getPromptOnceOnMailMerge(this); }
    /**
     * Sets whether the user response should be recieved once per a mail merge operation.
     *
     * @param value Whether the user response should be recieved once per a mail merge operation.
     */
    public void setPromptOnceOnMailMerge(boolean value) throws Exception { FieldUserPromptingUtil.setPromptOnceOnMailMerge(this, value); }

    /**
     * Gets default user response (initial value contained in the prompt window).
     *
     * @return Default user response (initial value contained in the prompt window).
     */
    public String getDefaultResponse() { return FieldUserPromptingUtil.getDefaultResponse(this); }
    /**
     * Sets default user response (initial value contained in the prompt window).
     *
     * @param value Default user response (initial value contained in the prompt window).
     */
    public void setDefaultResponse(String value) throws Exception { FieldUserPromptingUtil.setDefaultResponse(this, value); }
}

