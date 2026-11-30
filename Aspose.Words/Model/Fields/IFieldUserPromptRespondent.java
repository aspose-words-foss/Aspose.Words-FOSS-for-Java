// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 10/10/2012 by Ivan Lyagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Represents the respondent to user prompts during field update.
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * The ASK and FILLIN fields are the examples of fields that prompt the user for some response. Implement this interface and assign it to the {@link com.aspose.words.FieldOptions#getUserPromptRespondent()} / {@link com.aspose.words.FieldOptions#setUserPromptRespondent(com.aspose.words.IFieldUserPromptRespondent)} property to establish interaction between field update and the user.
 * </p>
 */
public interface IFieldUserPromptRespondent
{
    /**
     * When implemented, returns a response from the user on prompting. Your implementation should return {@code null} to indicate that the user has not responded to the prompt (i.e. the user has pressed the Cancel button in the prompt window).
     *
     * @param promptText Prompt text (i.e. title of the prompt window).
     * @param defaultResponse Default user response (i.e. initial value contained in the prompt window).
     * @return User response (i.e. confirmed value contained in the prompt window).
     */
    public String respond(String promptText, String defaultResponse);
}

