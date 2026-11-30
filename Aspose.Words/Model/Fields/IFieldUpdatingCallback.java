// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 05/07/2021 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Implement this interface if you want to have your own custom methods called during a field update.
 */
public interface IFieldUpdatingCallback
{
    /**
     * A user defined method that is called just before a field is updated.
     */
    public void fieldUpdating(Field field);

    /**
     * A user defined method that is called just after a field is updated.
     */
    public void fieldUpdated(Field field);
}

