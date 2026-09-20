package sourcado.liars_dice.models

import java.util.UUID

class Room(id: UUID, players: Collection<Player>, games: Collection<Game>) {
    class DTO(players: Collection<Player.DTO>, games: Collection<Game.DTO>)
}