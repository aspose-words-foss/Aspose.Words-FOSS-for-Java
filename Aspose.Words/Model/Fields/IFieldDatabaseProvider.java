// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 15/06/2022 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Implement this interface to provide data for the {@link com.aspose.words.FieldDatabase} field when it's updated.
 */
public interface IFieldDatabaseProvider
{
    /**
     * Returns query result.
     *
     * @param fileName The complete path and file name of the database specified in the \d field switch.
     * @param connection The connection to the data specified in the \c field switch.
     * @param query The set of SQL instructions that query the database specified in the \s field switch.
     * @param field The field being updated.
     * @return The {@link com.aspose.words.FieldDatabaseDataTable} instance that should be used for the field's update.
     */
    public FieldDatabaseDataTable getQueryResult(String fileName, String connection, String query, FieldDatabase field);
}

