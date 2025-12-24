package com.sample.data.model

import com.sample.data.remote.schema.MovieOverviewRemoteModel
import com.sample.domain.model.MovieOverview

internal fun MovieOverviewRemoteModel.asExternalModel(): MovieOverview {
    return MovieOverview(
        id = id,
        title = title,
        posterUrl = posterUrl,
        rating = voteAverage
    )
}
