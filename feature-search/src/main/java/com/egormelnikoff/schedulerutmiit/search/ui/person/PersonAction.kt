package com.egormelnikoff.schedulerutmiit.search.ui.person

internal sealed interface PersonAction {
    data object OnBack : PersonAction
    data object OnP2R : PersonAction
    data class OnUrlClicked (
        val url: String
    ) : PersonAction
    data class OnPhotoClicked(
        val photoUrl: String
    ) : PersonAction
    data object OnScheduleClicked: PersonAction
}