// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 18/07/2017 by Alexey Morozov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Provides typed access to a collection of {@link com.aspose.words.Comment} nodes.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-comments/">
 * Working with Comments
 * </a>
 *  documentation article.
 * </p>
 */
public class CommentCollection extends NodeCollection<Comment>
{
    /// <summary>
    /// Implements matching of comments that are children of given comment.
    /// </summary>
    private static class CommentReplyMatcher extends NodeMatcher
    {
        private /*final*/ Comment mParentComment;
        CommentReplyMatcher(Comment parentComment)
        {
            mParentComment = parentComment;
        }

        /*override*/ boolean isMatch(Node node)
        {
            if (node.getNodeType() != NodeType.COMMENT)
                return false;

            return (((Comment)node).getParentId() == mParentComment.getId());
        }

        /*override*/ boolean isSkipMarkupNodes() { return true; }
    }

    CommentCollection(DocumentBase doc, Comment parentComment)
    {
    	super(doc, new CommentReplyMatcher(parentComment), true);
	
    }

    /**
     * Retrieves a {@link com.aspose.words.Comment} at the given index.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The index is zero-based.
     * </p>
     * <p>
     * Negative indexes are allowed and indicate access from the back of the collection. For example -1 means the last item, -2 means the second before last and so on.
     * </p>
     * <p>
     * If index is greater than or equal to the number of items in the list, this returns a null reference.
     * </p>
     * <p>
     * If index is negative and its absolute value is greater than the number of items in the list, this returns a null reference.
     * </p>
     * </p>
     *
     * @param index An index into the collection.
     * @return The corresponding {@link com.aspose.words.Comment} value.
     */
    public /*new*/ Comment get(int index) { return (Comment)super.get(index); }
}

