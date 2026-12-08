/*
 * This file is part of Sithakuru.
 *
 * Sithakuru is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, version 3.
 *
 * Sithakuru is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Sithakuru.  If not, see <https://www.gnu.org/licenses/>.
 *
 */

package sithakuru.sinhala.keyboard.layouts

import sithakuru.sinhala.keyboard.R
import sithakuru.sinhala.keyboard.data.Action
import sithakuru.sinhala.keyboard.CharCode
import sithakuru.sinhala.keyboard.CharText
import sithakuru.sinhala.keyboard.datatype.KeyData
import sithakuru.sinhala.keyboard.datatype.KeyInputData

open class English(
    indicator: String = "E",
    showEmojiKey: Boolean = true,
    showClipboardKey: Boolean = false
) : BaseLayout(indicator, showEmojiKey, showClipboardKey) {
    private fun letterKey(code: Int, label: String, popup: KeyInputData): KeyData =
        KeyData(code, label, popupInputData = popup)

    override val lower = mutableMapOf(
        1 to rowNumbers,
        2 to listOf(
            letterKey(CharCode.SMALL_LETTER_Q, CharText.SMALL_LETTER_Q, POPUP_Q),
            letterKey(CharCode.SMALL_LETTER_W, CharText.SMALL_LETTER_W, POPUP_W),
            letterKey(CharCode.SMALL_LETTER_E, CharText.SMALL_LETTER_E, POPUP_E),
            letterKey(CharCode.SMALL_LETTER_R, CharText.SMALL_LETTER_R, POPUP_R),
            letterKey(CharCode.SMALL_LETTER_T, CharText.SMALL_LETTER_T, POPUP_T),
            letterKey(CharCode.SMALL_LETTER_Y, CharText.SMALL_LETTER_Y, POPUP_Y),
            letterKey(CharCode.SMALL_LETTER_U, CharText.SMALL_LETTER_U, POPUP_U),
            letterKey(CharCode.SMALL_LETTER_I, CharText.SMALL_LETTER_I, POPUP_I),
            letterKey(CharCode.SMALL_LETTER_O, CharText.SMALL_LETTER_O, POPUP_O),
            letterKey(CharCode.SMALL_LETTER_P, CharText.SMALL_LETTER_P, POPUP_P)
        ),
        3 to listOf(
            letterKey(CharCode.SMALL_LETTER_A, CharText.SMALL_LETTER_A, POPUP_A),
            letterKey(CharCode.SMALL_LETTER_S, CharText.SMALL_LETTER_S, POPUP_S),
            letterKey(CharCode.SMALL_LETTER_D, CharText.SMALL_LETTER_D, POPUP_D),
            letterKey(CharCode.SMALL_LETTER_F, CharText.SMALL_LETTER_F, POPUP_F),
            letterKey(CharCode.SMALL_LETTER_G, CharText.SMALL_LETTER_G, POPUP_G),
            letterKey(CharCode.SMALL_LETTER_H, CharText.SMALL_LETTER_H, POPUP_H),
            letterKey(CharCode.SMALL_LETTER_J, CharText.SMALL_LETTER_J, POPUP_J),
            letterKey(CharCode.SMALL_LETTER_K, CharText.SMALL_LETTER_K, POPUP_K),
            letterKey(CharCode.SMALL_LETTER_L, CharText.SMALL_LETTER_L, POPUP_L)
        ),
        4 to listOf(
            Action.SHIFT.toKeyData(iconRes = R.drawable.ic_shift, widthMultiplier = 1.5F),
            letterKey(CharCode.SMALL_LETTER_Z, CharText.SMALL_LETTER_Z, POPUP_Z),
            letterKey(CharCode.SMALL_LETTER_X, CharText.SMALL_LETTER_X, POPUP_X),
            letterKey(CharCode.SMALL_LETTER_C, CharText.SMALL_LETTER_C, POPUP_C),
            letterKey(CharCode.SMALL_LETTER_V, CharText.SMALL_LETTER_V, POPUP_V),
            letterKey(CharCode.SMALL_LETTER_B, CharText.SMALL_LETTER_B, POPUP_B),
            letterKey(CharCode.SMALL_LETTER_N, CharText.SMALL_LETTER_N, POPUP_N),
            letterKey(CharCode.SMALL_LETTER_M, CharText.SMALL_LETTER_M, POPUP_M),
            Action.BACKSPACE.toKeyData(iconRes = R.drawable.ic_backspace, widthMultiplier = 1.5F)
        ),
        5 to rowBottom
    )

    override val upper = mutableMapOf(
        1 to rowNumbers,
        2 to listOf(
            letterKey(CharCode.CAPITAL_LETTER_Q, CharText.CAPITAL_LETTER_Q, POPUP_Q),
            letterKey(CharCode.CAPITAL_LETTER_W, CharText.CAPITAL_LETTER_W, POPUP_W),
            letterKey(CharCode.CAPITAL_LETTER_E, CharText.CAPITAL_LETTER_E, POPUP_E),
            letterKey(CharCode.CAPITAL_LETTER_R, CharText.CAPITAL_LETTER_R, POPUP_R),
            letterKey(CharCode.CAPITAL_LETTER_T, CharText.CAPITAL_LETTER_T, POPUP_T),
            letterKey(CharCode.CAPITAL_LETTER_Y, CharText.CAPITAL_LETTER_Y, POPUP_Y),
            letterKey(CharCode.CAPITAL_LETTER_U, CharText.CAPITAL_LETTER_U, POPUP_U),
            letterKey(CharCode.CAPITAL_LETTER_I, CharText.CAPITAL_LETTER_I, POPUP_I),
            letterKey(CharCode.CAPITAL_LETTER_O, CharText.CAPITAL_LETTER_O, POPUP_O),
            letterKey(CharCode.CAPITAL_LETTER_P, CharText.CAPITAL_LETTER_P, POPUP_P)
        ),
        3 to listOf(
            letterKey(CharCode.CAPITAL_LETTER_A, CharText.CAPITAL_LETTER_A, POPUP_A),
            letterKey(CharCode.CAPITAL_LETTER_S, CharText.CAPITAL_LETTER_S, POPUP_S),
            letterKey(CharCode.CAPITAL_LETTER_D, CharText.CAPITAL_LETTER_D, POPUP_D),
            letterKey(CharCode.CAPITAL_LETTER_F, CharText.CAPITAL_LETTER_F, POPUP_F),
            letterKey(CharCode.CAPITAL_LETTER_G, CharText.CAPITAL_LETTER_G, POPUP_G),
            letterKey(CharCode.CAPITAL_LETTER_H, CharText.CAPITAL_LETTER_H, POPUP_H),
            letterKey(CharCode.CAPITAL_LETTER_J, CharText.CAPITAL_LETTER_J, POPUP_J),
            letterKey(CharCode.CAPITAL_LETTER_K, CharText.CAPITAL_LETTER_K, POPUP_K),
            letterKey(CharCode.CAPITAL_LETTER_L, CharText.CAPITAL_LETTER_L, POPUP_L)
        ),
        4 to listOf(
            Action.SHIFT.toKeyData(iconRes = R.drawable.ic_shift_pressed, widthMultiplier = 1.5F),
            letterKey(CharCode.CAPITAL_LETTER_Z, CharText.CAPITAL_LETTER_Z, POPUP_Z),
            letterKey(CharCode.CAPITAL_LETTER_X, CharText.CAPITAL_LETTER_X, POPUP_X),
            letterKey(CharCode.CAPITAL_LETTER_C, CharText.CAPITAL_LETTER_C, POPUP_C),
            letterKey(CharCode.CAPITAL_LETTER_V, CharText.CAPITAL_LETTER_V, POPUP_V),
            letterKey(CharCode.CAPITAL_LETTER_B, CharText.CAPITAL_LETTER_B, POPUP_B),
            letterKey(CharCode.CAPITAL_LETTER_N, CharText.CAPITAL_LETTER_N, POPUP_N),
            letterKey(CharCode.CAPITAL_LETTER_M, CharText.CAPITAL_LETTER_M, POPUP_M),
            Action.BACKSPACE.toKeyData(iconRes = R.drawable.ic_backspace, widthMultiplier = 1.5F)
        ),
        5 to rowBottom
    )

    companion object {
        // Matches Symbols.lower 1-to-1 so long-press positions mirror the #! layer.
        private val POPUP_Q = KeyInputData(CharCode.LOW_LINE, CharText.LOW_LINE)
        private val POPUP_W = KeyInputData(CharCode.REVERSE_SOLIDUS, CharText.REVERSE_SOLIDUS)
        private val POPUP_E = KeyInputData(CharCode.VERTICAL_LINE, CharText.VERTICAL_LINE)
        private val POPUP_R = KeyInputData(CharCode.EQUALS_SIGN, CharText.EQUALS_SIGN)
        private val POPUP_T = KeyInputData(CharCode.LEFT_SQUARE_BRACKET, CharText.LEFT_SQUARE_BRACKET)
        private val POPUP_Y = KeyInputData(CharCode.RIGHT_SQUARE_BRACKET, CharText.RIGHT_SQUARE_BRACKET)
        private val POPUP_U = KeyInputData(CharCode.LESS_THAN_SIGN, CharText.LESS_THAN_SIGN)
        private val POPUP_I = KeyInputData(CharCode.GREATER_THAN_SIGN, CharText.GREATER_THAN_SIGN)
        private val POPUP_O = KeyInputData(CharCode.LEFT_CURLY_BRACKET, CharText.LEFT_CURLY_BRACKET)
        private val POPUP_P = KeyInputData(CharCode.RIGHT_CURLY_BRACKET, CharText.RIGHT_CURLY_BRACKET)

        private val POPUP_A = KeyInputData(CharCode.COMMERCIAL_AT, CharText.COMMERCIAL_AT)
        private val POPUP_S = KeyInputData(CharCode.NUMBER_SIGN, CharText.NUMBER_SIGN)
        private val POPUP_D = KeyInputData(CharCode.CIRCUMFLEX_ACCENT, CharText.CIRCUMFLEX_ACCENT)
        private val POPUP_F = KeyInputData(CharCode.PERCENT_SIGN, CharText.PERCENT_SIGN)
        private val POPUP_G = KeyInputData(CharCode.AMPERSAND, CharText.AMPERSAND)
        private val POPUP_H = KeyInputData(CharCode.HYPHEN_MINUS, CharText.HYPHEN_MINUS)
        private val POPUP_J = KeyInputData(CharCode.PLUS_SIGN, CharText.PLUS_SIGN)
        private val POPUP_K = KeyInputData(CharCode.LEFT_PARENTHESIS, CharText.LEFT_PARENTHESIS)
        private val POPUP_L = KeyInputData(CharCode.RIGHT_PARENTHESIS, CharText.RIGHT_PARENTHESIS)

        private val POPUP_Z = KeyInputData(CharCode.ASTERISK, CharText.ASTERISK)
        private val POPUP_X = KeyInputData(CharCode.QUOTATION_MARK, CharText.QUOTATION_MARK)
        private val POPUP_C = KeyInputData(CharCode.APOSTROPHE, CharText.APOSTROPHE)
        private val POPUP_V = KeyInputData(CharCode.COLON, CharText.COLON)
        private val POPUP_B = KeyInputData(CharCode.SEMICOLON, CharText.SEMICOLON)
        private val POPUP_N = KeyInputData(CharCode.EXCLAMATION_MARK, CharText.EXCLAMATION_MARK)
        private val POPUP_M = KeyInputData(CharCode.QUESTION_MARK, CharText.QUESTION_MARK)
    }
}
