package com.egormelnikoff.schedulerutmiit.core.settings.api.domain

interface CheckLatestReleaseUseCase {
    suspend operator fun invoke(): Boolean
}