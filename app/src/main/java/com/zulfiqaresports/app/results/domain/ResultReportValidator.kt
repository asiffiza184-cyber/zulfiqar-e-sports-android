package com.zulfiqaresports.app.results.domain

import com.zulfiqaresports.app.results.model.ResultReport

object ResultReportValidator {
    const val REQUIRED_PLAYER_COUNT = 48

    /** Public export is possible only for a complete and internally consistent match. */
    fun validateFinalReport(report: ResultReport) {
        require(report.recordId.isNotBlank()) { "Record ID is missing." }
        require(report.recordName.isNotBlank()) { "Record name is missing." }
        require(report.players.size == REQUIRED_PLAYER_COUNT) {
            "A final report requires exactly $REQUIRED_PLAYER_COUNT players. Found ${report.players.size}."
        }

        val normalizedUids = report.players.map { it.uid.trim() }
        require(normalizedUids.none { it.isEmpty() }) { "One or more Free Fire UIDs are missing." }
        require(normalizedUids.distinct().size == normalizedUids.size) {
            "Duplicate Free Fire UIDs were found in this record."
        }
        val eliminationNumbers = report.players.map { it.eliminationNumber }
        require(eliminationNumbers.toSet() == (1..48).toSet()) {
            "Every elimination number from 1 to 48 must appear exactly once."
        }
        require(report.players.count { it.booyah } == 1) { "Exactly one Booyah winner is required." }

        report.players.forEachIndexed { index, player ->
            require(player.playerId.isNotBlank()) { "Player ${index + 1} has no player ID." }
            require(player.displayName.isNotBlank()) { "Player ${index + 1} has no display name." }
            require(player.eliminationNumber in 1..48) { "Elimination number is invalid for ${player.displayName}." }
            require(player.kills >= 0) { "Kills cannot be negative for ${player.displayName}." }
            require(player.eliminationPoints == 49 - player.eliminationNumber) {
                "Elimination points do not match the elimination number for ${player.displayName}."
            }
            require(player.killPoints == player.kills) {
                "Kill points do not match kills for ${player.displayName}."
            }
            require(!player.booyah || player.eliminationNumber == 1) {
                "Booyah can only be assigned to elimination number 1."
            }
            require(player.booyahPoints == if (player.booyah) 2 else 0) {
                "Booyah bonus is invalid for ${player.displayName}."
            }
            require(player.totalPoints == player.eliminationPoints + player.killPoints + player.booyahPoints) {
                "Total points are inconsistent for ${player.displayName}."
            }
        }
    }
}
