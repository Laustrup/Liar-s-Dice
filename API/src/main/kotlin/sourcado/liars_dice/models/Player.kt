package sourcado.liars_dice.models

import java.util.UUID

class Player(id: UUID, title: String, dices: Collection<Dice>) {
    class DTO(title: String, dices: Collection<Dice>)
}