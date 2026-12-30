package com.egormelnikoff.schedulerutmiit.core.common.domain

interface AppRepos {
    suspend fun copyText(text: String)
    fun dialPhone(phone: String)
    fun shareText(text: String)
    fun goToMap(address: String)
    fun sendEmail(email: String, subject: String? = null)
    fun launchUrl(url: String)
}