package sourcado.liars_dice.core.models.common.id

import sourcado.liars_dice.core.models.common.id.converters.SourcadoIdConverter
import java.util.*

abstract class SourcadoUUID(
  override val signature: UUID,
  override val location: ServerLocation
) : SourcadoId<UUID>(signature, location) {

  interface UUIDSourcadoIdConverter<ID : SourcadoUUID> : SourcadoIdConverter<ID, UUID> {
    override fun getSignature(signature: String): UUID {
      return UUID.fromString(signature)
    }
  }
}
