package sourcado.liars_dice.models

import java.util.UUID

class Player(id: UUID, dices: Collection<Dice>) {
    class DTO(dices: Collection<Dice>)
}