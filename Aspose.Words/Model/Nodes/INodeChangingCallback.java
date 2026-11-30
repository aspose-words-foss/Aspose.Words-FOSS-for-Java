// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 10/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Implement this interface if you want to receive notifications when nodes are inserted or removed in the document.
 */
public interface INodeChangingCallback
{
    /**
     * Called just before a node belonging to this document is about to be inserted into another node.
     */
    public void nodeInserting(NodeChangingArgs args) throws Exception;

    /**
     * Called when a node belonging to this document has been inserted into another node.
     */
    public void nodeInserted(NodeChangingArgs args) throws Exception;

    /**
     * Called just before a node belonging to this document is about to be removed from the document.
     */
    public void nodeRemoving(NodeChangingArgs args) throws Exception;

    /**
     * Called when a node belonging to this document has been removed from its parent.
     */
    public void nodeRemoved(NodeChangingArgs args) throws Exception;
}

