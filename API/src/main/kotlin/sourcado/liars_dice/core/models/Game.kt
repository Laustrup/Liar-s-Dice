package sourcado.liars_dice.core.models

import jakarta.persistence.*
import sourcado.liars_dice.core.models.common.id.SourcadoUUID
import java.time.ZonedDateTime
import java.util.*

class Game(
  id: Id,
  rules: GameRules,
  winner: Player?,
  turns: Collection<Turn>,
  inviteNumber: Int,
  started: ZonedDateTime,
  finished: ZonedDateTime
) {
  class Id(override val signature: UUID, override val location: ServerLocation) : SourcadoUUID(signature, location)

  class DTO(
    rules: GameRules.DTO,
    winner: Player.DTO?,
    turns: Collection<Turn>,
    inviteNumber: Int,
    started: ZonedDateTime,
    finished: ZonedDateTime
  )

  @Table(name = "games")
  @jakarta.persistence.Entity
  class Entity(
    @jakarta.persistence.Id
    var id: UUID? = null,

    @OneToOne(mappedBy = "games", cascade = [CascadeType.ALL], orphanRemoval = true)
    var rules: GameRules.Entity? = null,

    @OneToMany(mappedBy = "games", cascade = [CascadeType.ALL], orphanRemoval = true)
    var winners: MutableList<Player.Entity> = mutableListOf(),

    @OneToMany(mappedBy = "games", cascade = [CascadeType.ALL], orphanRemoval = true)
    var turns: MutableList<Turn.Entity> = mutableListOf(),

    @Column(nullable = false)
    var inviteNumber: Int = 0,

    @Column(nullable = false)
    var started: ZonedDateTime = ZonedDateTime.now(),

    @Column
    var finished: ZonedDateTime? = null,
  )
}