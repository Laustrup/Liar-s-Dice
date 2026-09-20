package sourcado.liars_dice.models

import java.util.UUID

class Room(id: UUID, players: Map<Int, Player>, games: Collection<Game>) {
    class DTO(players: Map<Int, Player.DTO>, games: Collection<Game.DTO>)
}