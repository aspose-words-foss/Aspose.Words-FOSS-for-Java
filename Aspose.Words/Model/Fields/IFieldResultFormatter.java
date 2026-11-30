// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 21/03/2017 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********




/**
 * Implement this interface if you want to control how the field result is formatted.
 */
public interface IFieldResultFormatter
{
    /**
     * Called when Aspose.Words applies a numeric format switch, i.e. \# "#.##".
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The implementation should return {@code null} to indicate that the default formatting should be applied.
     * </p>
     */
    public String formatNumeric(double value, String format);

    /**
     * Called when Aspose.Words applies a date/time format switch, i.e. \@ "dd.MM.yyyy".
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The implementation should return {@code null} to indicate that the default formatting should be applied.
     * </p>
     */
    public String formatDateTime(java.util.Date value, String format, /*CalendarType*/int calendarType);

    /**
     * Called when Aspose.Words applies a capitalization format switch, i.e. \* Upper.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The implementation should return {@code null} to indicate that the default formatting should be applied.
     * </p>
     */
    public String format(String value, /*GeneralFormat*/int format);

    /**
     * Called when Aspose.Words applies a number format switch, i.e. \* Ordinal.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The implementation should return {@code null} to indicate that the default formatting should be applied.
     * </p>
     */
    public String format(double value, /*GeneralFormat*/int format);
}

