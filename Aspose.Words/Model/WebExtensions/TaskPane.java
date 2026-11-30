// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 09/10/2019 by Dmitry Sokolov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Represents an add-in task pane object.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/work-with-office-add-ins/">
 * Work with Office Add-ins
 * </a>
 *  documentation article.
 * </p>
 */
public class TaskPane
{
    /**
     * Specifies the index, enumerating from the outside to the inside, of this task pane among other persisted task panes docked in the same default location.
     *
     * @return The corresponding {@code int} value.
     */
    public int getRow() { return mRow; };
    /**
     * Specifies the index, enumerating from the outside to the inside, of this task pane among other persisted task panes docked in the same default location.
     *
     * @param value The corresponding {@code int} value.
     */
    public void setRow(int value) { mRow = value; };

    private int mRow;

    /**
     * Specifies the default width value for this task pane instance.
     *
     * @return The corresponding {@code double} value.
     */
    public double getWidth() { return mWidth; };
    /**
     * Specifies the default width value for this task pane instance.
     *
     * @param value The corresponding {@code double} value.
     */
    public void setWidth(double value) { mWidth = value; };

    private double mWidth;

    /**
     * Specifies whether the task pane is locked to the document in the UI and cannot be closed by the user.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isLocked() { return mIsLocked; };
    /**
     * Specifies whether the task pane is locked to the document in the UI and cannot be closed by the user.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void isLocked(boolean value) { mIsLocked = value; };

    private boolean mIsLocked;

    /**
     * Specifies whether the task pane shows as visible by default when the document opens.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isVisible() { return mIsVisible; };
    /**
     * Specifies whether the task pane shows as visible by default when the document opens.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void isVisible(boolean value) { mIsVisible = value; };

    private boolean mIsVisible;

    /**
     * Specifies the last-docked location of this task pane object.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.TaskPaneDockState} constants.
     */
    public /*TaskPaneDockState*/int getDockState() { return mDockState; };
    /**
     * Specifies the last-docked location of this task pane object.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.TaskPaneDockState} constants.
     */
    public void setDockState(/*TaskPaneDockState*/int value) { mDockState = value; };

    private /*TaskPaneDockState*/int mDockState;

    /**
     * Represents an web extension object.
     *
     * @return The corresponding {@link com.aspose.words.WebExtension} value.
     */
    public WebExtension getWebExtension() { return mExtension; }

    private /*final*/ WebExtension mExtension = new WebExtension();
}

