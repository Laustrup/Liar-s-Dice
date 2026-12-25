package sourcado.liars_dice.core.models.common.id.converters.factories

import org.springframework.core.convert.converter.Converter
import org.springframework.core.convert.converter.ConverterFactory
import org.springframework.stereotype.Component
import sourcado.liars_dice.core.models.common.id.SourcadoId
import sourcado.liars_dice.core.models.common.id.converters.SourcadoIdConverter
import kotlin.reflect.full.companionObject

@Component
class SourcadoIdConverterFactory : ConverterFactory<String, SourcadoId<*>> {

  override fun <ID : SourcadoId<*>> getConverter(targetType: Class<ID>): Converter<String, out ID?> {
    return Converter { id ->
      @Suppress("UNCHECKED_CAST", "UPPER_BOUND_VIOLATED_IN_TYPE_OPERATOR_OR_PARAMETER_BOUNDS_WARNING")
      (targetType.kotlin.companionObject as? SourcadoIdConverter<ID, Any>
        ?: error(SourcadoIdConverter.Exception.canNotConvertUnknownId(id))
      ).convert(id)
    }
  }
}