package sourcado.liars_dice.core.persistence.repositories

import org.springframework.data.jpa.repository.JpaRepository
import sourcado.liars_dice.core.models.Room

interface RoomRepository : JpaRepository<Room.Entity, Room.Id>
