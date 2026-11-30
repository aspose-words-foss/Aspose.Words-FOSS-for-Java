// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 15/08/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Text.RegularExpressions.Match;
import com.aspose.ArgumentUtil;


/**
 * Provides data for a custom replace operation.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/find-and-replace/">
 * Find and Replace
 * </a>
 *  documentation article.
 * </p>
 *
 * @see com.aspose.words.IReplacingCallback
 * @see com.aspose.words.Range
 * @see com.aspose.words.Range#replace(java.lang.String, java.lang.String, com.aspose.words.FindReplaceOptions)
 */
public class ReplacingArgs
{
    /// <summary>
    /// Ctor.
    /// </summary>
    ReplacingArgs(Match match, int matchOffset, Node matchStartNode, Node matchEndNode, String replacement)
    {
        mMatch = match;
        mMatchNode = matchStartNode;
        mMatchEndNode = matchEndNode;
        mMatchOffset = matchOffset;
        mReplacement = replacement;
    }

    /// <summary>
    /// The <see cref="System.Text.RegularExpressions.Match"/> resulting from a single regular
    /// expression match during a <b>Replace</b>.
    /// </summary>
    /// <remarks>
    /// <p><ms><b>Match.Index"</b></ms><java><tt>Matcher.start()</tt></java><cpp><b>Match.Index"</b></cpp> gets the zero-based starting
    /// position of the match from the start of the find and replace range.</p>
    /// </remarks>
    //JAVA: property accessor is internalized
	Match getMatchInternal() { return mMatch; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * The {@link java.util.regex.Matcher} resulting from a single regular expression match during a <b>Replace</b>.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * <tt>
	 * Matcher.start()
	 * </tt>
	 *  gets the zero-based starting position of the match from the start of the find and replace range.
	 * </p>
	 * </p>
	 *
	 * @return The corresponding {@link java.util.regex.Matcher} value.
	 */
	public java.util.regex.Matcher getMatch() { return Match.toJava(getMatchInternal()); }

    /**
     * Gets the node that contains the beginning of the match.
     *
     * @return The node that contains the beginning of the match.
     */
    public Node getMatchNode() { return mMatchNode; };

    private Node mMatchNode;

    /**
     * Gets the node that contains the end of the match.
     *
     * @return The node that contains the end of the match.
     */
    public Node getMatchEndNode() { return mMatchEndNode; };

    private Node mMatchEndNode;

    /**
     * Gets the zero-based starting position of the match from the start of the node that contains the beginning of the match.
     *
     * @return The zero-based starting position of the match from the start of the node that contains the beginning of the match.
     */
    public int getMatchOffset() { return mMatchOffset; }

    /**
     * Gets the replacement string.
     *
     * @return The replacement string.
     */
    public String getReplacement() { return mReplacement; }
    /**
     * Sets the replacement string.
     *
     * @param value The replacement string.
     */
    public void setReplacement(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mReplacement = value;
    }
    private String mGroupName;

    /**
     * Identifies, by index, a captured group in the {@link com.aspose.words.ReplacingArgs#getMatch()} that is to be replaced with the {@link com.aspose.words.ReplacingArgs#getReplacement()} / {@link com.aspose.words.ReplacingArgs#setReplacement(java.lang.String)} string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default is zero.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getGroupIndex() { return mGroupIndex; }
    /**
     * Identifies, by index, a captured group in the {@link com.aspose.words.ReplacingArgs#getMatch()} that is to be replaced with the {@link com.aspose.words.ReplacingArgs#getReplacement()} / {@link com.aspose.words.ReplacingArgs#setReplacement(java.lang.String)} string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default is zero.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value.
     */
    public void setGroupIndex(int value) { mGroupIndex = value; }

    private /*final*/ Match mMatch;
    private /*final*/ int mMatchOffset;
    private String mReplacement;
    private int mGroupIndex;
}

