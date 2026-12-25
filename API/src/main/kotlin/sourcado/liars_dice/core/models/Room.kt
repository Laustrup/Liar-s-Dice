package sourcado.liars_dice.core.models

import jakarta.persistence.CascadeType
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.mapstruct.Mapper
import sourcado.liars_dice.core.models.common.id.SourcadoId
import sourcado.liars_dice.core.models.common.id.SourcadoUUID
import java.util.*

class Room(id: Id, players: Map<Int, Player>, games: Collection<Game>) {

  class Id(override val signature: UUID, override val location: ServerLocation) : SourcadoUUID(signature, location) {

    companion object : UUIDSourcadoIdConverter<Id> {
      override fun conversion(
        signature: UUID,
        location: ServerLocation
      ): Id {
        return Id(signature, location)
      }
    }
  }

  class DTO(players: Map<Int, Player.DTO>, games: Collection<Game.DTO>)

  @Table(name = "rooms")
  @jakarta.persistence.Entity
  class Entity(

    @jakarta.persistence.Id
    var id: SourcadoId.ServerLocation? = null,

    @OneToMany(mappedBy = "rooms", cascade = [CascadeType.ALL], orphanRemoval = true)
    var players: MutableList<Player.Entity> = mutableListOf(),

    @OneToMany(mappedBy = "rooms", cascade = [CascadeType.ALL], orphanRemoval = true)
    var games: MutableList<Game.Entity> = mutableListOf(),
  )

  @Mapper
  interface Mapping {
    fun fromEntity(entity: Entity): Room
    fun toDto(room: Room): DTO
  }
}