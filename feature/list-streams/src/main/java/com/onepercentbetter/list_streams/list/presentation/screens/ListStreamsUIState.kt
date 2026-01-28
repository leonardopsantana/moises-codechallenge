package com.onepercentbetter.list_streams.list.presentation.screens

import com.onepercentbetter.list_streams.list.domain.model.HighlightBanner
import com.onepercentbetter.list_streams.list.presentation.widgets.StreamsCarouselContent

data class ListStreamsUIState(
    val highlightBanner: HighlightBanner? = null,
    val streamsCarouselContent: List<StreamsCarouselContent>,
    val isLoading: Boolean
)