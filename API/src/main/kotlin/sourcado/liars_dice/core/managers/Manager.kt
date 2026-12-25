package sourcado.liars_dice.core.managers

import org.springframework.http.HttpStatus

interface Manager<ENTITY, DTO> {

  class Exception(val httpStatus: HttpStatus) : RuntimeException()
}