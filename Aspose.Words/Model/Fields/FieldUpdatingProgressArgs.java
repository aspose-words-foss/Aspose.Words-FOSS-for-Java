// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 12/10/2022 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Provides data for the field updating progress event.
 */
public final class FieldUpdatingProgressArgs
{
    FieldUpdatingProgressArgs(int totalFieldsCount, int updatedFieldsCount, boolean updateCompleted)
    {
        mTotalFieldsCount = totalFieldsCount;
        mUpdatedFieldsCount = updatedFieldsCount;
        mUpdateCompleted = updateCompleted;
    }

    /**
     * Gets the total fields count to be updated.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The value is not constant and may be increased during updating process.
     * </p>
     *
     * @return The total fields count to be updated.
     */
    public int getTotalFieldsCount() { return mTotalFieldsCount; };

    private  int mTotalFieldsCount;

    /**
     * Gets the number of updated fields.
     *
     * @return The number of updated fields.
     */
    public int getUpdatedFieldsCount() { return mUpdatedFieldsCount; };

    private  int mUpdatedFieldsCount;

    /**
     * Gets a value indicating whether field updating is completed.
     *
     * @return A value indicating whether field updating is completed.
     */
    public boolean getUpdateCompleted() { return mUpdateCompleted; };

    private  boolean mUpdateCompleted;
}

