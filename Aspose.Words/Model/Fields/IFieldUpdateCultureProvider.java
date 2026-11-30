// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 26/11/2018 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Globalization.msCultureInfo;


/**
 * When implemented, provides a {@link com.aspose.words.net.System.Globalization.CultureInfo} object that should be used during the update of a particular field.
 */
public interface IFieldUpdateCultureProvider
{
    /**
     * Returns a {@link com.aspose.words.net.System.Globalization.CultureInfo} object to be used during the field's update.
     *
     * @param culture The name of the culture requested for the field being updated.
     * @param field The field being updated.
     * @return The culture object that should be used for the field's update.
     */
    public com.aspose.words.net.System.Globalization.CultureInfo getCulture(String culture, Field field);
}

