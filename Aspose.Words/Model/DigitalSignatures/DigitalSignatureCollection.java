// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 31/08/2010 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Collections.msArrayList;
import com.aspose.Debug;
import com.aspose.ms.System.Guid;
import com.aspose.StringUtil;
import java.util.Iterator;
import java.util.ArrayList;
import com.aspose.GuidToObjDictionary;


/**
 * Provides a read-only collection of digital signatures attached to a document.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-digital-signatures/">
 * Work with Digital Signatures
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * {@link com.aspose.words.Document#getDigitalSignatures()}
 * </p>
 */
public class DigitalSignatureCollection implements Iterable<DigitalSignature>
{
    /**
     * Returns {@code true} if all digital signatures in this collection are valid and the document has not been tampered with Also returns {@code true} if there are no digital signatures. Returns {@code false} if at least one digital signature is invalid.
     *
     * @return {@code true} if all digital signatures in this collection are valid and the document has not been tampered with Also returns {@code true} if there are no digital signatures.
     */
    public boolean isValid()
    {
        for (DigitalSignature signature : mItems)
        {
            if (!signature.isValid())
                return false;
        }

        return true;
    }

    /**
     * Gets the number of elements contained in the collection.
     *
     * @return The number of elements contained in the collection.
     */
    public int getCount() { return mItems.size(); }

    /**
     * Gets a document signature at the specified index.
     *
     * @param index Zero-based index of the signature.
     * @return A document signature at the specified index.
     */
    public DigitalSignature get(int index) { return mItems.get(index); }

    /// <summary>
    /// This method is used only internally. From user side this collection can be only read.
    /// </summary>
    void add(DigitalSignature signature)
    {
        msArrayList.add(mItems, signature);

        // Collect visible signatures SetupIDs.
        if(signature.getVisible())
        {
            // AM. I think only visible signatures have SetupID.
            mSignatureBySetupId.add(signature.getSetupId(), signature);
        }
        else
        {
            // AM. Non-visible signatures must not have SetupID.
            Debug.assertTrue(signature.getSetupId().equals(Guid.Empty));
        }
    }

    /// <summary>
    /// Returns DigitalSignature object by given SetupID or null if not found.
    /// </summary>
    DigitalSignature getBySetupId(String setupId)
    {
        if (!StringUtil.hasChars(setupId))
            return null;

        return mSignatureBySetupId.get(new Guid(setupId));
    }

    /**
     * Returns a dictionary iterator object that can be used to iterate over all items in the collection.
     */
    public Iterator<DigitalSignature> iterator()
    {
        return mItems.iterator();
    }
    
    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    private /*final*/ ArrayList<DigitalSignature> mItems = new ArrayList<DigitalSignature>();

    /// <summary>
    /// Provides quick access to visible signatures by SetupId.
    /// </summary>
    private /*final*/ GuidToObjDictionary<DigitalSignature> mSignatureBySetupId = 
        new GuidToObjDictionary<DigitalSignature>();
}

