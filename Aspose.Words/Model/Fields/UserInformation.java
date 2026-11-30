// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 26/10/2016 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Specifies information about the user.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 */
public class UserInformation
{

    /**
     * Gets the user's name.
     *
     * @return The user's name.
     */
    public String getName() { return mName; };
    /**
     * Sets the user's name.
     *
     * @param value The user's name.
     */
    public void setName(String value) { mName = value; };

    private String mName;

    /**
     * Gets the user's initials.
     *
     * @return The user's initials.
     */
    public String getInitials() { return mInitials; };
    /**
     * Sets the user's initials.
     *
     * @param value The user's initials.
     */
    public void setInitials(String value) { mInitials = value; };

    private String mInitials;

    /**
     * Gets the user's postal address.
     *
     * @return The user's postal address.
     */
    public String getAddress() { return mAddress; };
    /**
     * Sets the user's postal address.
     *
     * @param value The user's postal address.
     */
    public void setAddress(String value) { mAddress = value; };

    private String mAddress;

    /**
     * Default user information.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Use the {@link com.aspose.words.FieldOptions#getCurrentUser()} / {@link com.aspose.words.FieldOptions#setCurrentUser(com.aspose.words.UserInformation)} property to specify user information for single document.
     * </p>
     *
     * @return The corresponding {@link com.aspose.words.UserInformation} value.
     */
    public static UserInformation getDefaultUser() { return mDefaultUser; };

    private static UserInformation mDefaultUser;
    static/* UserInformation()*/
    {
        mDefaultUser = new UserInformation();
    }
}

