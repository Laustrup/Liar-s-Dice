package sourcado.liars_dice.models

import java.time.ZonedDateTime
import java.util.UUID

class Turn(
    id: UUID,
    player: Player,
    assumption: Assumption,
    timestamp: ZonedDateTime
) {
    class Assumption(id: UUID, amount: Int, eyes: Int) {
        class DTO(amount: Int, eyes: Int)
    }

    class DTO(
        player: Player.DTO,
        assumption: Assumption.DTO,
        timestamp: ZonedDateTime
    )
}