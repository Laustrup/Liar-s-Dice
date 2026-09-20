package sourcado.liars_dice.models

import lombok.Getter
import lombok.RequiredArgsConstructor
import java.util.UUID

@Getter
@RequiredArgsConstructor
class Dice(id: UUID, eyes: Int) {
    class DTO(eyes: Int)
}
