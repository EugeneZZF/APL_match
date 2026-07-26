package io.github.eugenezzf.data.repository

import io.github.eugenezzf.data.local.LocalMatchCache
import io.github.eugenezzf.data.remote.EplApiService
import io.github.eugenezzf.domain.model.Match
import io.github.eugenezzf.util.DateTimeUtils

class MatchRepository(
    private val api: EplApiService,
    private val cache: LocalMatchCache
) {
    suspend fun fetchMatches(): List<Match> {
        return try {
            val dtos = api.getMatches()
            if (dtos.isNotEmpty()) {
                cache.saveMatches(dtos)
            }
            val result = ArrayList<Match>()
            for (dto in dtos) {
                result.add(
                    Match(
                        matchNumber = dto.matchNumber,
                        roundNumber = dto.roundNumber,
                        dateUtc = dto.dateUtc,
                        localDate = DateTimeUtils.formatToLocalDate(dto.dateUtc),
                        localTime = DateTimeUtils.formatToLocalTime(dto.dateUtc),
                        location = dto.location ?: "Stadium",
                        homeTeam = dto.homeTeam,
                        awayTeam = dto.awayTeam,
                        homeTeamScore = dto.homeTeamScore,
                        awayTeamScore = dto.awayTeamScore,
                        winner = dto.winner
                    )
                )
            }
            result
        } catch (e: Exception) {
            val cachedDtos = cache.getMatches()
            val result = ArrayList<Match>()
            for (dto in cachedDtos) {
                result.add(
                    Match(
                        matchNumber = dto.matchNumber,
                        roundNumber = dto.roundNumber,
                        dateUtc = dto.dateUtc,
                        localDate = DateTimeUtils.formatToLocalDate(dto.dateUtc),
                        localTime = DateTimeUtils.formatToLocalTime(dto.dateUtc),
                        location = dto.location ?: "Stadium",
                        homeTeam = dto.homeTeam,
                        awayTeam = dto.awayTeam,
                        homeTeamScore = dto.homeTeamScore,
                        awayTeamScore = dto.awayTeamScore,
                        winner = dto.winner
                    )
                )
            }
            result
        }
    }
}
