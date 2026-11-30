// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 20/01/2020 by Alexey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.IO.Stream;


/**
 * Defines an interface for external reader plugins that can read a file into a document.
 */
public interface IDocumentReaderPlugin
{
    /**
     * Reads the data from the specified stream into the {@link com.aspose.words.Document} instance.
     *
     * @param src The source stream to read the document from.
     * @param loadOptions An additional load options to load the document.
     * @param document The instance of the {@link com.aspose.words.Document} class to read the data to. If the instance contains some content, it will be overridden by the data from the source stream
     */
    public void read(java.io.InputStream src, LoadOptions loadOptions, Document document);
}

