package sourcado.liars_dice.web

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import sourcado.liars_dice.core.managers.ManagerService
import sourcado.liars_dice.core.managers.RoomManager
import sourcado.liars_dice.core.models.Room

@RestController
@RequestMapping("/rooms/")
class RoomController(
  private val managerService: ManagerService,
  private val roomManager: RoomManager,
  private val roomMapper: Room.Mapping
) {

  @GetMapping("{id}")
  fun getRoom(@PathVariable("id") id: Room.Id): ResponseEntity<Room.DTO> {
    return managerService.handle {
      roomMapper.toDto(roomManager.get(id))
    }
  }
}