package com.onepercentbetter.list_streams.common

import androidx.annotation.StringRes
import com.onepercentbetter.feature.list.streams.R
import kotlin.collections.first

enum class ContentType(@StringRes val contentName: Int, @StringRes val contentNameAsPlural: Int) {
    SHOW(R.string.list_content_type_show, R.string.list_content_type_show_plural),
    FILM(R.string.list_content_type_film, R.string.list_content_type_film_plural);

    companion object {
        fun getContentName(contentType: ContentType) =
            ContentType.entries.first { contentType == it }.contentName

        fun getContentNameAsPlural(contentType: ContentType) =
            ContentType.entries.first { contentType == it }.contentNameAsPlural
    }
}