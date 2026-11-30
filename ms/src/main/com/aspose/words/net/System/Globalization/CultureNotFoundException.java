package com.aspose.words.net.System.Globalization;

/**
 * Thrown when a culture name or culture ID is not known, the Java counterpart of .NET's
 * <code>System.Globalization.CultureNotFoundException</code>.
 */
public final class CultureNotFoundException extends RuntimeException
{
    public CultureNotFoundException(Exception e)
    {
        super(e);
    }

    public CultureNotFoundException(int cultureId)
    {
        super("Culture ID '" + cultureId + "' is not supported");
    }

    public CultureNotFoundException(String cultureName)
    {
        super("Culture '" + cultureName + "' is not supported");
    }

    public CultureNotFoundException(String cultureName, String altName)
    {
        super("Culture '" + cultureName + "' and Alter name '" + altName + "' are not supported");
    }
}
