package sourcado.liars_dice.models

import java.time.ZonedDateTime
import java.util.UUID

class Game(
    id: UUID,
    rules: GameRules,
    winner: Player?,
    turns: Collection<Turn>,
    inviteNumber: Int,
    started: ZonedDateTime,
    finished: ZonedDateTime
) {
    class DTO(
        rules: GameRules.DTO,
        winner: Player.DTO?,
        turns: Collection<Turn>,
        inviteNumber: Int,
        started: ZonedDateTime,
        finished: ZonedDateTime
    )
}