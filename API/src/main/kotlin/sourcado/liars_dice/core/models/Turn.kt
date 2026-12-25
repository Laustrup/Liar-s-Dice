package sourcado.liars_dice.core.models

import jakarta.persistence.*
import sourcado.liars_dice.core.models.common.id.SourcadoUUID
import java.time.ZonedDateTime
import java.util.*

class Turn(
  id: Id,
  player: Player,
  game: Game,
  assumption: Assumption,
  timestamp: ZonedDateTime
) {
  class Id(override val signature: UUID, override val location: ServerLocation) : SourcadoUUID(signature, location)

  class Assumption(id: UUID, amount: Int, eyes: Int) {
    class DTO(amount: Int, eyes: Int)
  }

  class DTO(
    player: Player.DTO,
    assumption: Assumption.DTO,
    game: Game.DTO,
    timestamp: ZonedDateTime
  )

  @jakarta.persistence.Entity
  @Table(name = "turns")
  class Entity(
    @jakarta.persistence.Id
    var id: UUID? = null,

    @OneToOne(mappedBy = "games", cascade = [CascadeType.ALL], orphanRemoval = true)
    var player: Player.Entity? = null,

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "game_id")
    var game: Game.Entity? = null
  )
}