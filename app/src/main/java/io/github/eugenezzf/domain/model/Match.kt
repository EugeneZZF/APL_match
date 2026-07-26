package io.github.eugenezzf.domain.model

data class Match(
    val matchNumber: Int,
    val roundNumber: Int,
    val dateUtc: String,
    val localDate: String,
    val localTime: String,
    val location: String,
    val homeTeam: String,
    val awayTeam: String,
    val homeTeamScore: Int?,
    val awayTeamScore: Int?,
    val winner: String?
) {
    val scoreText: String
        get() = if (homeTeamScore != null && awayTeamScore != null) {
            "$homeTeamScore - $awayTeamScore"
        } else {
            "vs"
        }

    val isFinished: Boolean
        get() = homeTeamScore != null && awayTeamScore != null
}
