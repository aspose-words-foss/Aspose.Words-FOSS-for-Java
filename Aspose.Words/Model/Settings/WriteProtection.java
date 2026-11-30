// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 29/07/2008 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import com.aspose.StringUtil;
import com.aspose.ArrayUtil;
import com.aspose.ms.System.msString;

/**
 * Specifies write protection settings for a document.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/protect-or-encrypt-a-document/">
 * Protect or Encrypt a Document
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * Write protection specifies whether the author has recommended that the document is to be opened as read-only and/or require a password to modify a document.
 * </p>
 * <p>
 * Write protection is different from document protection. Write protection is specified in Microsoft Word in the options of the Save As dialog box.
 * </p>
 * <p>
 * You do not create instances of this class directly. You access document protection settings via the {@link com.aspose.words.Document#getWriteProtection()} property.
 * </p>
 * </p>
 */
public class WriteProtection implements Cloneable
{
    /// <summary>
    /// No public ctor.
    /// </summary>
    WriteProtection()
    {
    }

    /// <summary>
    /// Makes a deep clone.
    /// </summary>
    WriteProtection deepClone()
    {
        WriteProtection lhs = (WriteProtection)memberwiseClone();
        lhs.mPasswordHash = mPasswordHash.deepClone();
        return lhs;
    }

    /**
     * Specifies whether the document author has recommended that the document be opened as read-only.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getReadOnlyRecommended() { return mReadOnlyRecommended; }
    /**
     * Specifies whether the document author has recommended that the document be opened as read-only.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setReadOnlyRecommended(boolean value) { mReadOnlyRecommended = value; }

    /**
     * Sets the write protection password for the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If a password is set, Microsoft Word will require the user to enter it or open the document as read-only.
     * </p>
     * </p>
     *
     * @param password The password to set. Cannot be {@code null}, but can be an empty string.
     */
    public void setPassword(String password)
    {
        ArgumentUtil.checkNotNull(password, "password");

        // RK This is unfortunate, but we have to store write protection password as clear text
        // because that's what MS Word does in DOC files.
        mPassword = password;

        // Clear the DOCX hash, it will be calculated on demand due to performance reasons.
        mPasswordHash.Hash = null;
    }

    /**
     * Returns {@code true} if the specified password is the same as the write-protection password the document was protected with. If document is not write-protected with password then returns {@code false}.
     */
    public boolean validatePassword(String password)
    {
        if (StringUtil.hasChars(password))
        {
            if (mPasswordHash.Hash != null)
            {
                PasswordHash hash = new PasswordHash();
                hash.calculateWriteProtectionHash(password, mPasswordHash);

                return ArrayUtil.isArrayEqual(mPasswordHash.Hash, hash.Hash);
            }
            else
            {
                return msString.equals(mPassword, password);
            }
        }

        return false;
    }

    /// <summary>
    /// Has to be internal because we don't want the users to retrieve the password.
    /// When this is an empty string, the password might still be present (hash only) if document 
    /// was read from DOCX for example.
    /// </summary>
    String getPassword()
    {
        return mPassword;
    }

    /// <summary>
    /// Specifies write protection password. 
    /// When not empty, write protection is turned on.
    /// Never null.
    /// </summary>
    PasswordHash getPasswordHash() { return mPasswordHash; }

    /**
     * Returns {@code true} when a write protection password is set.
     *
     * @return {@code true} when a write protection password is set.
     */
    public boolean isWriteProtected() { return (StringUtil.hasChars(mPassword) || !mPasswordHash.isEmpty()); }

    /// <summary>
    /// Updates DOCX hash from the password string if needed. Safe to call many times.
    /// This is a CPU intensive operation and therefore called only when needed.
    /// </summary>
    void updateDocxHash()
    {
        if (StringUtil.hasChars(mPassword) && mPasswordHash.isEmpty())
            mPasswordHash.calculateWriteProtectionHash(mPassword, mPasswordHash);
    }

    private boolean mReadOnlyRecommended;
    private String mPassword = "";
    private PasswordHash mPasswordHash = new PasswordHash();

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

