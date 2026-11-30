// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/10/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Implements the AUTONUMOUT field.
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
 * Inserts an automatic number in outline format.
 * </p>
 */
public class FieldAutoNumOut extends Field
{
    /*override*/ NodeRange getFakeResult() throws Exception
    {
        return FieldNumUtil.getFakeResultNodeRange(this);
    }
}

