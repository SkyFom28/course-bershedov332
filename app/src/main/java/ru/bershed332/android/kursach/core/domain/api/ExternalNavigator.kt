package ru.bershed332.android.kursach.core.domain.api

import ru.bershed332.android.kursach.core.domain.models.EmailData

interface ExternalNavigator {

    fun openUrlLink(link: String)

    fun sendEmail(emailData: EmailData)

    fun share(link: String)

    fun makePhoneCall(number: String)
}
