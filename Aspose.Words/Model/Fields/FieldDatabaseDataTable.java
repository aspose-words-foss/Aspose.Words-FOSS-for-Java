// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 15/06/2022 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.ArrayList;


/**
 * Provides data for the {@link com.aspose.words.FieldDatabase} field result.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 */
public class FieldDatabaseDataTable
{
    /**
     * Initializes a new instance of the {@link com.aspose.words.FieldDatabaseDataTable} class.
     */
    public FieldDatabaseDataTable(/*params*/ String... columnNames)
    {
        mColumnNames = columnNames;
        mRows = new ArrayList<FieldDatabaseDataRow>();
    }

    /**
     * Gets columns that belong to this table.
     *
     * @return Columns that belong to this table.
     */
    public String[] getColumnNames() { return mColumnNames; };

    private  String[] mColumnNames;

    /**
     * Gets rows that belong to this table.
     *
     * @return Rows that belong to this table.
     */
    public ArrayList<FieldDatabaseDataRow> getRows() { return mRows; };

    private ArrayList<FieldDatabaseDataRow> mRows;
}

