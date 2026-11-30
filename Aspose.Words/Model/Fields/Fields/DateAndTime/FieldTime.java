// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 16/07/2009 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.FormatterPal;


/**
 * Implements the TIME field.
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
 * Inserts the current date and time.
 * </p>
 */
public class FieldTime extends Field
{
    /*override*/ FieldUpdateAction updateCore()
    {
        return new FieldUpdateActionApplyResult(this, new DateTimeConstant(fetchDocument().getCurrentDateTimeCache()));
    }

    /*override*/ String getDefaultDateTimeFormat()
    {
        // Can't use .NET's standard specifier here as Word does not have them.
        return FormatterPal.getShortTimePatternCurrent();
    }
}

