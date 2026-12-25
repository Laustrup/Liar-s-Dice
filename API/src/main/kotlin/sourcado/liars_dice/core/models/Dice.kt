package sourcado.liars_dice.core.models

import jakarta.persistence.Column
import jakarta.persistence.Table
import sourcado.liars_dice.core.models.common.id.SourcadoUUID
import java.util.*

class Dice(id: Id, eyes: Int) {
  class Id(override val signature: UUID, override val location: ServerLocation) : SourcadoUUID(signature, location)

  class DTO(eyes: Int)

  @Table(name = "dices")
  @jakarta.persistence.Entity
  class Entity(
    @jakarta.persistence.Id
    var id: UUID? = null,

    @Column(nullable = false)
    var eyes: Int = 0
  )
}
