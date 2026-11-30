// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/10/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.StringUtil;

/**
 * Implements the USERADDRESS field.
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
 * Retrieves the current user's postal address.
 * </p>
 */
public class FieldUserAddress extends Field
{
    /*override*/ FieldUpdateAction updateCore()
    {
        String result = getFieldCodeCache().hasArgument(USER_ADDRESS_ARGUMENT_INDEX)
            ? getUserAddress()
            : fetchDocument().getFieldOptions().getEffectiveUser().getAddress();

        result = StringUtil.truncate(result, MAX_RESULT_LENGTH);

        return new FieldUpdateActionApplyResult(this, result);
    }

    /**
     * Gets the current user's postal address.
     *
     * @return The current user's postal address.
     */
    public String getUserAddress() { return getFieldCodeCache().getArgumentAsString(USER_ADDRESS_ARGUMENT_INDEX); }
    /**
     * Sets the current user's postal address.
     *
     * @param value The current user's postal address.
     */
    public void setUserAddress(String value) throws Exception { getFieldCodeCache().setArgument(USER_ADDRESS_ARGUMENT_INDEX, value); }

    private static final int USER_ADDRESS_ARGUMENT_INDEX = 0;
    private static final int MAX_RESULT_LENGTH = 255;
}

