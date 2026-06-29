package com.kidstables.engine

import com.kidstables.domain.model.LearningLanguage
import com.kidstables.domain.model.MathQuestion
import com.kidstables.domain.model.MathTopic

data class TableLessonTemplate(
    val id: Int,
    val table: Int,
    val title: String,
    val titleHi: String,
    val questions: List<MathQuestion>
) {
    fun titleFor(language: LearningLanguage): String = when (language) {
        LearningLanguage.HINDI -> titleHi
        else -> title
    }
}

object TablesLessonBank {

    val all: List<TableLessonTemplate> = listOf(
        table(1, "Table of 1", "1 का पहाड़ा"),
        table(2, "Table of 2", "2 का पहाड़ा"),
        table(3, "Table of 3", "3 का पहाड़ा"),
        table(4, "Table of 4", "4 का पहाड़ा"),
        table(5, "Table of 5", "5 का पहाड़ा"),
        table(6, "Table of 6", "6 का पहाड़ा"),
        table(7, "Table of 7", "7 का पहाड़ा"),
        table(8, "Table of 8", "8 का पहाड़ा"),
        table(9, "Table of 9", "9 का पहाड़ा"),
        table(10, "Table of 10", "10 का पहाड़ा"),
        table(11, "Table of 11", "11 का पहाड़ा"),
        table(12, "Table of 12", "12 का पहाड़ा"),
        table(13, "Table of 13", "13 का पहाड़ा"),
        table(14, "Table of 14", "14 का पहाड़ा"),
        table(15, "Table of 15", "15 का पहाड़ा"),
        table(16, "Table of 16", "16 का पहाड़ा"),
        table(17, "Table of 17", "17 का पहाड़ा"),
        table(18, "Table of 18", "18 का पहाड़ा"),
        table(19, "Table of 19", "19 का पहाड़ा"),
        table(20, "Table of 20", "20 का पहाड़ा"),
    )

    fun byIndex(index: Int): TableLessonTemplate = all[index.coerceIn(0, all.lastIndex)]

    fun byTable(table: Int): TableLessonTemplate? = all.find { it.table == table }

    private fun table(n: Int, title: String, titleHi: String): TableLessonTemplate {
        val questions = (1..10).map { m ->
            val product = n * m
            val wrong1 = product + n
            val wrong2 = maxOf(1, product - n)
            val wrong3 = product + 1
            MathQuestion(
                id = m,
                promptEn = "$n × $m = ?",
                promptHi = "$n × $m = ?",
                equation = "$n × $m = ?",
                options = listOf("$product", "$wrong1", "$wrong2", "$wrong3"),
                correctIndex = 0
            )
        }
        return TableLessonTemplate(n, n, title, titleHi, questions)
    }
}
