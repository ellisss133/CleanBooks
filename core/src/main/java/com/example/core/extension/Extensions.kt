package com.example.core.extension

fun String.removeHtmlTags(): String =
    this.replace(Regex("<[^>]*>"), "")

fun String?.orEmpty(): String = this ?: ""
