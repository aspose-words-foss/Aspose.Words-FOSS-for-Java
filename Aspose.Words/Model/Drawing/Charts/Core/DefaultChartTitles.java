// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 24/08/2018 by Victor Moskvitin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.LinkedHashMap;
import com.aspose.ms.System.StringComparer;


/*static*/ class DefaultChartTitles
{
	/* Simulation of static class by using private constructor */
	private DefaultChartTitles()
	{}


    /// <summary>
    /// Returns the default chart title text based on the current culture.
    /// </summary>
    static String getTitle()
    {
        return DmlChartUtil.getTitle(G_CHART_TITLES);
    }

    private static /*final*/ LinkedHashMap<String, String> G_CHART_TITLES =
        new LinkedHashMap<String, String>();
    static/* DefaultChartTitles()*/
    {
        G_CHART_TITLES.put(DmlChartUtil.ENGLISH_CULTURE, "Chart Title");// English
        G_CHART_TITLES.put("ru", "Название диаграммы");      // Russian
        G_CHART_TITLES.put("ja", "グラフ タイトル");          // Japanese
        G_CHART_TITLES.put("zh", "图表标题");                // ChineseChina
        G_CHART_TITLES.put("zh-tw", "圖表標題");             // ChineseTaiwan
        G_CHART_TITLES.put("fr", "Titre du graphique");     // French
        G_CHART_TITLES.put("es", "Título del gráfico");     // Spanish
        G_CHART_TITLES.put("pt", "Título do gráfico");      // Portuguese
        G_CHART_TITLES.put("it", "Titolo del grafico");     // Italian
        G_CHART_TITLES.put("de", "Diagrammtitel");          // German
        G_CHART_TITLES.put("ko", "차트 제목");               // Korean
    }
}

