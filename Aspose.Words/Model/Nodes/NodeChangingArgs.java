// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 10/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Provides data for methods of the {@link com.aspose.words.INodeChangingCallback} interface.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/aspose-words-document-object-model/">
 * Aspose.Words Document Object Model (DOM)
 * </a>
 *  documentation article.
 * </p>
 *
 * @see com.aspose.words.DocumentBase
 * @see com.aspose.words.INodeChangingCallback
 * @see com.aspose.words.NodeChangingAction
 */
public class NodeChangingArgs
{
    NodeChangingArgs(Node node, Node oldParent, Node newParent, /*NodeChangingAction*/int action)
    {
        mNode = node;
        mOldParent = oldParent;
        mNewParent = newParent;
        mAction = action;
    }

    /**
     * Gets the {@link com.aspose.words.NodeChangingArgs#getNode()} that is being added or removed.
     *
     * @return The {@link com.aspose.words.NodeChangingArgs#getNode()} that is being added or removed.
     */
    public Node getNode() { return mNode; }

    /**
     * Gets the node's parent before the operation began.
     *
     * @return The node's parent before the operation began.
     */
    public Node getOldParent() { return mOldParent; }

    /**
     * Gets the node's parent that will be set after the operation completes.
     *
     * @return The node's parent that will be set after the operation completes.
     */
    public Node getNewParent() { return mNewParent; }

    /**
     * Gets a value indicating what type of node change event is occurring.
     *
     * @return A value indicating what type of node change event is occurring. The returned value is one of {@link com.aspose.words.NodeChangingAction} constants.
     */
    public /*NodeChangingAction*/int getAction() { return mAction; }

    private /*final*/ Node mNode;
    private /*final*/ Node mOldParent;
    private /*final*/ Node mNewParent;
    private /*final*/ /*NodeChangingAction*/int mAction;
}

