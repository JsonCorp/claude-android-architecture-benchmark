package com.englishai.app.domain.model

data class DiaryAnalysis(
    val grammarIssues: List<DiaryFix>,
    val expressions: List<DiaryFix>,
    val takeaway: DiaryTakeaway?,
)

data class DiaryFix(val from: String, val to: String, val note: String)
data class DiaryTakeaway(val title: String, val sub: String)
