package com.aspose.words;

import com.aspose.CryptoUtilPal;

// Sets FIPS mode. Works on Java only at the moment.

/**
 * Specifies security settings for a document.
 * <p>
 * Aspose.Words for Java is able to work in both FIPS mode and non-FIPS mode.
 * By default it works in non-FIPS mode.
 * In order to enable FIPS mode one should call {@link #startFipsMode()}.
 * It is not possible to return back to non-FIPS inside current thread.
 * </p>
 */
public class SecuritySettings
{
    /**
     * Turns on FIPS mode.
     * Transition back to non-FIPS mode is impossible inside current thread.
     */
    public static void startFipsMode()
    {
        CryptoUtilPal.startFipsMode();
    }

    /**
     * Indicates whether Aspose.Words works in FIPS mode.
     *
     * @return true if Aspose.Words works in FIPS mode.
     */
    public static boolean isInFipsMode()
    {
        return CryptoUtilPal.isInFipsMode();
    }
}
