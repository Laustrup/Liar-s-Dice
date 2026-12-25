package sourcado.liars_dice.core.managers

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import java.util.function.Supplier

@Service
class ManagerService {

  fun <DTO : Any> handle(supplier: Supplier<DTO>): ResponseEntity<DTO> {
    return resolveLogic(supplier)
  }

  private fun <DTO : Any> resolveLogic(supplier: Supplier<DTO>): ResponseEntity<DTO> {
    return try {
      ResponseEntity(supplier.get(), HttpStatus.OK)
    } catch (exception: Manager.Exception) {
      ResponseEntity(exception.httpStatus)
    }
  }
}