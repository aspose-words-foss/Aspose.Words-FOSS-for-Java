// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 16/07/2009 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.java.collections.StringSwitchMap;
import com.aspose.FormatterPal;


/**
 * Implements the DATE field.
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
 * Inserts the current date and time. By default, the Gregorian calendar is used.
 * </p>
 */
public class FieldDate extends Field implements IFieldCodeTokenInfoProvider, IFieldWithCalendar
{
    /*override*/ FieldUpdateAction updateCore()
    {
        /*CalendarType*/int calendarType = FieldDateUtils.resolveCalendarType(this);
        return new FieldUpdateActionApplyResult(this, new DateTimeConstant(fetchDocument().getCurrentDateTimeCache(), calendarType));
    }

    /*override*/ String getDefaultDateTimeFormat()
    {
        // Can't use .NET's standard specifier here as Word does not have them.
        return FormatterPal.getShortDatePatternCurrent();
    }

    /**
     * Gets whether to use the Hijri Lunar or Hebrew Lunar calendar.
     *
     * @return Whether to use the Hijri Lunar or Hebrew Lunar calendar.
     */
    public boolean getUseLunarCalendar() { return getFieldCodeCache().hasSwitch(USE_LUNAR_CALENDAR_SWITCH); }
    /**
     * Sets whether to use the Hijri Lunar or Hebrew Lunar calendar.
     *
     * @param value Whether to use the Hijri Lunar or Hebrew Lunar calendar.
     */
    public void setUseLunarCalendar(boolean value) throws Exception { getFieldCodeCache().setSwitch(USE_LUNAR_CALENDAR_SWITCH, value); }

    /**
     * Gets whether to use a format last used by the hosting application when inserting a new DATE field.
     *
     * @return Whether to use a format last used by the hosting application when inserting a new DATE field.
     */
    public boolean getUseLastFormat() { return getFieldCodeCache().hasSwitch(USE_LAST_FORMAT_SWITCH); }
    /**
     * Sets whether to use a format last used by the hosting application when inserting a new DATE field.
     *
     * @param value Whether to use a format last used by the hosting application when inserting a new DATE field.
     */
    public void setUseLastFormat(boolean value) throws Exception { getFieldCodeCache().setSwitch(USE_LAST_FORMAT_SWITCH, value); }

    /**
     * Gets whether to use the Saka Era calendar.
     *
     * @return Whether to use the Saka Era calendar.
     */
    public boolean getUseSakaEraCalendar() { return getFieldCodeCache().hasSwitch(USE_SAKA_ERA_CALENDAR_SWITCH); }
    /**
     * Sets whether to use the Saka Era calendar.
     *
     * @param value Whether to use the Saka Era calendar.
     */
    public void setUseSakaEraCalendar(boolean value) throws Exception { getFieldCodeCache().setSwitch(USE_SAKA_ERA_CALENDAR_SWITCH, value); }

    /**
     * Gets whether to use the Um-al-Qura calendar.
     *
     * @return Whether to use the Um-al-Qura calendar.
     */
    public boolean getUseUmAlQuraCalendar() { return getFieldCodeCache().hasSwitch(USE_UM_AL_QURA_CALENDAR_SWITCH); }
    /**
     * Sets whether to use the Um-al-Qura calendar.
     *
     * @param value Whether to use the Um-al-Qura calendar.
     */
    public void setUseUmAlQuraCalendar(boolean value) throws Exception { getFieldCodeCache().setSwitch(USE_UM_AL_QURA_CALENDAR_SWITCH, value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FieldSwitchType*/int /*IFieldCodeTokenInfoProvider.*/getSwitchType(String switchName)
    {
        switch (gStringSwitchMap.of(switchName))
        {
            case /*USE_LUNAR_CALENDAR_SWITCH*/0:
            case /*USE_LAST_FORMAT_SWITCH*/1:
            case /*USE_SAKA_ERA_CALENDAR_SWITCH*/2:
            case /*USE_UM_AL_QURA_CALENDAR_SWITCH*/3:
            {
                return FieldSwitchType.FLAG;
            }
            default:
            {
                return FieldSwitchType.UNKNOWN;
            }
        }
    }

    private static final String USE_LUNAR_CALENDAR_SWITCH = "\\h";
    private static final String USE_LAST_FORMAT_SWITCH = "\\l";
    private static final String USE_SAKA_ERA_CALENDAR_SWITCH = "\\s";
    private static final String USE_UM_AL_QURA_CALENDAR_SWITCH = "\\u";

	//JAVA-added for string switch emulation
	private static final StringSwitchMap gStringSwitchMap = new StringSwitchMap
	(
		"\\h",
		"\\l",
		"\\s",
		"\\u"
	);

}

