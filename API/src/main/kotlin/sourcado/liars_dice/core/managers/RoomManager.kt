package sourcado.liars_dice.core.managers

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import sourcado.liars_dice.core.models.Room
import sourcado.liars_dice.core.persistence.repositories.RoomRepository

@Service
class RoomManager(
  private val roomRepository: RoomRepository,
  private val roomMapper: Room.Mapping
) : Manager<Room, Room.DTO> {

  fun get(id: Room.Id): Room {
    val room = roomRepository.findById(id).orElse(null)
      ?: throw EntityNotFoundException("Could not find room with id: $id")

    return roomMapper.fromEntity(room)
  }
}