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

package sithakuru.sinhala.keyboard

import org.junit.Assert.assertEquals
import org.junit.Test

class EnterKeyBehaviorTest {

    private val singleLineText = EnterKeyBehavior.TYPE_CLASS_TEXT
    private val multiLineText = EnterKeyBehavior.TYPE_CLASS_TEXT or EnterKeyBehavior.TYPE_TEXT_FLAG_MULTI_LINE
    private val imeMultiLineText = EnterKeyBehavior.TYPE_CLASS_TEXT or EnterKeyBehavior.TYPE_TEXT_FLAG_IME_MULTI_LINE

    @Test
    fun resolvesStandardEditorActionsOnSingleLineFields() {
        val cases = listOf(
            EnterKeyBehavior.IME_ACTION_GO to EnterKeyBehavior.Icon.GO,
            EnterKeyBehavior.IME_ACTION_SEARCH to EnterKeyBehavior.Icon.SEARCH,
            EnterKeyBehavior.IME_ACTION_SEND to EnterKeyBehavior.Icon.SEND,
            EnterKeyBehavior.IME_ACTION_NEXT to EnterKeyBehavior.Icon.NEXT,
            EnterKeyBehavior.IME_ACTION_DONE to EnterKeyBehavior.Icon.DONE,
            EnterKeyBehavior.IME_ACTION_PREVIOUS to EnterKeyBehavior.Icon.PREVIOUS
        )
        for ((imeAction, expectedIcon) in cases) {
            assertEquals(
                EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.EditorAction(imeAction), expectedIcon),
                EnterKeyBehavior.resolve(singleLineText, imeAction)
            )
        }
    }

    @Test
    fun respectsEditorActionOnMultiLineFieldWithoutNoEnterActionFlag() {
        // Chat apps with "Enter is Send" enabled set TYPE_TEXT_FLAG_MULTI_LINE + IME_ACTION_SEND
        // without IME_FLAG_NO_ENTER_ACTION.
        assertEquals(
            EnterKeyBehavior.Resolved(
                EnterKeyBehavior.Action.EditorAction(EnterKeyBehavior.IME_ACTION_SEND),
                EnterKeyBehavior.Icon.SEND
            ),
            EnterKeyBehavior.resolve(multiLineText, EnterKeyBehavior.IME_ACTION_SEND)
        )
    }

    @Test
    fun insertsNewlineOnMultiLineFieldWithNoEnterActionFlagOrNoAction() {
        val sendWithNoEnterAction = EnterKeyBehavior.IME_ACTION_SEND or EnterKeyBehavior.IME_FLAG_NO_ENTER_ACTION
        val doneWithNoEnterAction = EnterKeyBehavior.IME_ACTION_DONE or EnterKeyBehavior.IME_FLAG_NO_ENTER_ACTION

        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.Newline, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(multiLineText, sendWithNoEnterAction)
        )
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.Newline, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(multiLineText, doneWithNoEnterAction)
        )
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.Newline, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(multiLineText, EnterKeyBehavior.IME_ACTION_NONE)
        )
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.Newline, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(multiLineText, EnterKeyBehavior.IME_ACTION_UNSPECIFIED)
        )
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.Newline, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(imeMultiLineText, doneWithNoEnterAction)
        )
    }

    @Test
    fun sendsEnterKeyEventForRawAndSingleLineNoActionEditors() {
        val singleLineNoEnterAction = EnterKeyBehavior.IME_ACTION_DONE or EnterKeyBehavior.IME_FLAG_NO_ENTER_ACTION

        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.SendKeyEvent, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(EnterKeyBehavior.TYPE_NULL, EnterKeyBehavior.IME_ACTION_NONE)
        )
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.SendKeyEvent, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(EnterKeyBehavior.TYPE_NULL, EnterKeyBehavior.IME_ACTION_UNSPECIFIED)
        )
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.SendKeyEvent, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(singleLineText, EnterKeyBehavior.IME_ACTION_NONE)
        )
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.SendKeyEvent, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(singleLineText, EnterKeyBehavior.IME_ACTION_UNSPECIFIED)
        )
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.SendKeyEvent, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(singleLineText, singleLineNoEnterAction)
        )
    }

    @Test
    fun supportsCustomActionIdUnlessSuppressedByNoEnterActionFlag() {
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.EditorAction(42), EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(singleLineText, EnterKeyBehavior.IME_ACTION_UNSPECIFIED, actionId = 42)
        )
        assertEquals(
            EnterKeyBehavior.Resolved(
                EnterKeyBehavior.Action.EditorAction(EnterKeyBehavior.IME_ACTION_SEARCH),
                EnterKeyBehavior.Icon.SEARCH
            ),
            EnterKeyBehavior.resolve(
                multiLineText,
                EnterKeyBehavior.IME_ACTION_UNSPECIFIED,
                actionId = EnterKeyBehavior.IME_ACTION_SEARCH
            )
        )
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.Newline, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(
                multiLineText,
                EnterKeyBehavior.IME_FLAG_NO_ENTER_ACTION,
                actionId = 42
            )
        )
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.Newline, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(
                multiLineText,
                EnterKeyBehavior.IME_ACTION_UNSPECIFIED,
                actionId = EnterKeyBehavior.IME_ACTION_NONE
            )
        )
    }

    @Test
    fun doesNotTreatMultiLineBitOnNonTextInputTypeAsMultiLineText() {
        val numberWithHighBit = EnterKeyBehavior.TYPE_CLASS_NUMBER or EnterKeyBehavior.TYPE_TEXT_FLAG_MULTI_LINE
        assertEquals(
            EnterKeyBehavior.Resolved(EnterKeyBehavior.Action.SendKeyEvent, EnterKeyBehavior.Icon.RETURN),
            EnterKeyBehavior.resolve(numberWithHighBit, EnterKeyBehavior.IME_ACTION_NONE)
        )
    }
}
