package com.zulfiqaresports.app.results.model

/** Public-safe result model: player identity and match performance only. */
data class ResultPlayer(
    val playerId: String,
    val displayName: String,
    val uid: String,
    val eliminationNumber: Int,
    val eliminationPoints: Int,
    val kills: Int,
    val killPoints: Int,
    val booyah: Boolean,
    val booyahPoints: Int,
    val totalPoints: Int
)

data class ResultReport(
    val recordId: String,
    val recordName: String,
    val generatedAtEpochMillis: Long,
    val players: List<ResultPlayer>,
    val scoringRuleLabel: String = "Elimination points + kill points + Booyah bonus"
)

data class RankedPlayer(
    val rank: Int,
    val player: ResultPlayer
)

enum class ReportAudience {
    PUBLIC,
    ADMIN
}
