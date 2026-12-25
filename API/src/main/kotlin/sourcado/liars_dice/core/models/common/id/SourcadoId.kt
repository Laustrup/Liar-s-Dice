package sourcado.liars_dice.core.models.common.id

sealed class SourcadoId<SIGNATURE>(
  open val signature: SIGNATURE,
  open val location: ServerLocation
) {

  companion object {
    const val SPLITTER = "+"
  }

  enum class ServerLocation {
    EU
  }
}
