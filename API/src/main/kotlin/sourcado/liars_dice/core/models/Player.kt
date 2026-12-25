package sourcado.liars_dice.core.models

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import sourcado.liars_dice.core.models.common.id.SourcadoUUID
import java.util.*

class Player(id: Id, title: String, dices: Collection<Dice>) {
  class Id(override val signature: UUID, override val location: ServerLocation) : SourcadoUUID(signature, location)

  class DTO(title: String, dices: Collection<Dice>)

  @Table(name = "players")
  @jakarta.persistence.Entity
  class Entity(
    @jakarta.persistence.Id
    var id: UUID? = null,

    @Column(nullable = false)
    var title: String = "",

    @OneToMany(mappedBy = "rooms", cascade = [CascadeType.ALL], orphanRemoval = true)
    var dices: MutableList<Dice.Entity> = mutableListOf()
  )
}