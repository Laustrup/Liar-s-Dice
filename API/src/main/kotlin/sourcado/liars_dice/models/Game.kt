package sourcado.liars_dice.models

import java.time.ZonedDateTime
import java.util.UUID

class Game(
    id: UUID,
    rules: GameRules,
    started: ZonedDateTime,
    finished: ZonedDateTime
) {
    class DTO(
        rules: GameRules.DTO,
        started: ZonedDateTime,
        finished: ZonedDateTime
    )
}