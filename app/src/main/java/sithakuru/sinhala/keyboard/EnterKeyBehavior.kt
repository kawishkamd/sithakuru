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

/**
 * Pure Enter/Action key resolver following Android's [android.view.inputmethod.EditorInfo]
 * contract, free of Android framework dependencies for unit testing.
 */
object EnterKeyBehavior {
    // Mirror EditorInfo / InputType constants so this stays pure Kotlin.
    const val IME_MASK_ACTION = 0x000000ff
    const val IME_ACTION_UNSPECIFIED = 0x00000000
    const val IME_ACTION_NONE = 0x00000001
    const val IME_ACTION_GO = 0x00000002
    const val IME_ACTION_SEARCH = 0x00000003
    const val IME_ACTION_SEND = 0x00000004
    const val IME_ACTION_NEXT = 0x00000005
    const val IME_ACTION_DONE = 0x00000006
    const val IME_ACTION_PREVIOUS = 0x00000007
    const val IME_FLAG_NO_ENTER_ACTION = 0x40000000

    const val TYPE_NULL = 0x00000000
    const val TYPE_MASK_CLASS = 0x0000000f
    const val TYPE_CLASS_TEXT = 0x00000001
    const val TYPE_CLASS_NUMBER = 0x00000002
    const val TYPE_TEXT_FLAG_MULTI_LINE = 0x00020000
    const val TYPE_TEXT_FLAG_IME_MULTI_LINE = 0x00040000

    enum class Icon {
        RETURN,
        GO,
        SEARCH,
        SEND,
        NEXT,
        DONE,
        PREVIOUS
    }

    sealed class Action {
        data class EditorAction(val actionId: Int) : Action()
        object Newline : Action()
        object SendKeyEvent : Action()
    }

    data class Resolved(val action: Action, val icon: Icon)

    val DEFAULT: Resolved = Resolved(Action.SendKeyEvent, Icon.RETURN)

    /**
     * Resolves what the Enter/Action key should display and perform for an editor.
     *
     * Respects [IME_FLAG_NO_ENTER_ACTION] rather than unconditionally forcing a
     * newline on multi-line fields, so multi-line chat boxes with "Enter is Send"
     * still trigger their requested editor action.
     */
    fun resolve(inputType: Int, imeOptions: Int, actionId: Int = 0): Resolved {
        val noEnterAction = (imeOptions and IME_FLAG_NO_ENTER_ACTION) != 0
        val imeAction = imeOptions and IME_MASK_ACTION

        if (!noEnterAction) {
            if (actionId != IME_ACTION_UNSPECIFIED && actionId != IME_ACTION_NONE) {
                return Resolved(Action.EditorAction(actionId), iconForAction(actionId))
            }
            when (imeAction) {
                IME_ACTION_GO,
                IME_ACTION_SEARCH,
                IME_ACTION_SEND,
                IME_ACTION_NEXT,
                IME_ACTION_DONE,
                IME_ACTION_PREVIOUS -> return Resolved(Action.EditorAction(imeAction), iconForAction(imeAction))
            }
        }

        val isMultiLineText = (inputType and TYPE_MASK_CLASS) == TYPE_CLASS_TEXT &&
            (inputType and (TYPE_TEXT_FLAG_MULTI_LINE or TYPE_TEXT_FLAG_IME_MULTI_LINE)) != 0
        return if (isMultiLineText) {
            Resolved(Action.Newline, Icon.RETURN)
        } else {
            Resolved(Action.SendKeyEvent, Icon.RETURN)
        }
    }

    private fun iconForAction(action: Int): Icon = when (action) {
        IME_ACTION_GO -> Icon.GO
        IME_ACTION_SEARCH -> Icon.SEARCH
        IME_ACTION_SEND -> Icon.SEND
        IME_ACTION_NEXT -> Icon.NEXT
        IME_ACTION_DONE -> Icon.DONE
        IME_ACTION_PREVIOUS -> Icon.PREVIOUS
        else -> Icon.RETURN
    }
}
