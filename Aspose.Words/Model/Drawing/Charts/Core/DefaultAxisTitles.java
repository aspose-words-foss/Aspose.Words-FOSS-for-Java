// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 06/06/2023 by Alexander Zhiltsov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.LinkedHashMap;
import com.aspose.ms.System.StringComparer;


/// <summary>
/// Allows to get axis default title text.
/// </summary>
/*static*/ class DefaultAxisTitles
{
	/* Simulation of static class by using private constructor */
	private DefaultAxisTitles()
	{}


    /// <summary>
    /// Returns the default chart title text based on the current culture.
    /// </summary>
    static String getTitle()
    {
        return DmlChartUtil.getTitle(G_AXIS_TITLES);
    }

    private static /*final*/ LinkedHashMap<String, String> G_AXIS_TITLES =
        new LinkedHashMap<String, String>();
    static/* DefaultAxisTitles()*/
    {
        G_AXIS_TITLES.put(DmlChartUtil.ENGLISH_CULTURE, "Axis Title");// English
        G_AXIS_TITLES.put("ru", "Название оси");        // Russian
        G_AXIS_TITLES.put("ja", "軸ラベル");             // Japanese
        G_AXIS_TITLES.put("zh", "坐标轴标题");           // ChineseChina
        G_AXIS_TITLES.put("zh-tw", "座標軸標題");        // ChineseTaiwan
        G_AXIS_TITLES.put("fr", "Titre de l'axe");      // French
        G_AXIS_TITLES.put("es", "Título del eje");      // Spanish
        G_AXIS_TITLES.put("pt", "Título do Eixo");      // Portuguese
        G_AXIS_TITLES.put("it", "Titolo asse");         // Italian
        G_AXIS_TITLES.put("de", "Achsentitel");         // German
        G_AXIS_TITLES.put("ko", "축 제목");              // Korean
    }
}

