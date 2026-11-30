// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 24/02/2019 by Ilya Navrotskiy

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.msString;
import com.aspose.ArgumentUtil;

/**
 * Specifies how list levels are indented when document is exporting to {@link com.aspose.words.SaveFormat#TEXT} format.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/save-a-document/">
 * Save a Document
 * </a>
 *  documentation article.
 * </p>
 */
public class TxtListIndentation
{
    /// <summary>
    /// Returns a indentation string for a specified level number. 
    /// </summary>
    String getIndent(int levelNumber)
    {
        if (!hasIndentation() || (levelNumber <= 0))
            return "";

        return msString.newString(mCharacter, mCount * levelNumber);
    }

    /**
     * Gets how many {@link com.aspose.words.TxtListIndentation#getCharacter()} / {@link com.aspose.words.TxtListIndentation#setCharacter(char)} to use as indentation per one list level. The default value is 0, that means no indentation.
     *
     * @return How many {@link com.aspose.words.TxtListIndentation#getCharacter()} / {@link com.aspose.words.TxtListIndentation#setCharacter(char)} to use as indentation per one list level.
     */
    public int getCount() { return mCount; }
    /**
     * Sets how many {@link com.aspose.words.TxtListIndentation#getCharacter()} / {@link com.aspose.words.TxtListIndentation#setCharacter(char)} to use as indentation per one list level. The default value is 0, that means no indentation.
     *
     * @param value How many {@link com.aspose.words.TxtListIndentation#getCharacter()} / {@link com.aspose.words.TxtListIndentation#setCharacter(char)} to use as indentation per one list level.
     */
    public void setCount(int value)
    {
        ArgumentUtil.checkNonNegative(value, "Count");
        mCount = value;
    }

    /**
     * Gets which character to use for indenting list levels. The default value is '\0', that means there is no indentation.
     *
     * @return Which character to use for indenting list levels.
     */
    public char getCharacter() { return mCharacter; }
    /**
     * Sets which character to use for indenting list levels. The default value is '\0', that means there is no indentation.
     *
     * @param value Which character to use for indenting list levels.
     */
    public void setCharacter(char value) { mCharacter = value; }

    /// <summary>
    /// Returns true, if this ListIndentation object has non-empty indentation.
    /// </summary>
    private boolean hasIndentation() { return ((mCount > 0) && (mCharacter != '\u0000')); }

    private int mCount;
    private char mCharacter;
}

