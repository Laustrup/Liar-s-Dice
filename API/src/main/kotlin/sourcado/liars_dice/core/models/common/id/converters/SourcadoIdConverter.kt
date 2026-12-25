package sourcado.liars_dice.core.models.common.id.converters

import sourcado.liars_dice.core.models.common.id.SourcadoId
import sourcado.liars_dice.core.models.common.id.SourcadoId.Companion.SPLITTER
import sourcado.liars_dice.core.models.common.id.SourcadoId.ServerLocation

interface SourcadoIdConverter<ID : SourcadoId<SIGNATURE>, SIGNATURE> {

  fun convert(id: String): ID {
    val split = id.split(SPLITTER)

    if (split.size != 2) {
      throw IllegalArgumentException("Id must have 1 of $SPLITTER characters to be parsed.")
    }

    return conversion(getSignature(split[0]), getLocation(split))
  }

  private fun getLocation(split: List<String>): ServerLocation {
    val location = split[1]

    if (!ServerLocation.entries.any { it.name == location }) {
      throw Exception.locationIsNotValid(location)
    }

    return try {
      ServerLocation.valueOf(location)
    } catch (_: IllegalArgumentException) {
      throw Exception.locationIsNotValid(location)
    }
  }

  fun getSignature(signature: String): SIGNATURE
  fun conversion(signature: SIGNATURE, location: ServerLocation): ID

  class Exception(override val message: String) : RuntimeException(message) {

    companion object {
      fun canNotConvertUnknownId(id: String): Exception {
        return Exception("Can't convert id of '$id'")
      }

      fun locationIsNotValid(location: String): Exception {
        return Exception("Location '$location' is not valid for id.")
      }
    }
  }
}