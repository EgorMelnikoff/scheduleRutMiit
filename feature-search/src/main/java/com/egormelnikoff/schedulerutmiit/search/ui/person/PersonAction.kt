package com.egormelnikoff.schedulerutmiit.search.ui.person

internal interface PersonAction {
    data object OnBack : PersonAction
    data object OnP2R : PersonAction
    data object OnScheduleClicked: PersonAction
    data object OnLinkClicked : PersonAction
}