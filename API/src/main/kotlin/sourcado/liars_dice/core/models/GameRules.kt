package sourcado.liars_dice.core.models

import jakarta.persistence.Column
import jakarta.persistence.Table
import sourcado.liars_dice.core.models.common.id.SourcadoUUID
import java.util.*

class GameRules(id: Id, diceLimit: Int, eyesLimit: Int) {
  class Id(override val signature: UUID, override val location: ServerLocation) : SourcadoUUID(signature, location)

  class DTO(diceLimit: Int, eyesLimit: Int)

  @Table(name = "game_rules")
  @jakarta.persistence.Entity
  class Entity(
    @jakarta.persistence.Id
    var id: UUID? = null,

    @Column(nullable = false)
    var diceLimit: Int = 0,

    @Column(nullable = false)
    var eyesLimit: Int = 0,
  )
}
