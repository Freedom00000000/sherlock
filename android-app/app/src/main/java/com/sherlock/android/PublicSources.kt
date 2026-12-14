package com.sherlock.android

object PublicSources {
    const val CVR = "https://datacvr.virk.dk/"
    val REGISTRIES = listOf(
        "Danmark · CVR" to CVR,
        "Danmark · Erhvervsstyrelsen" to "https://erhvervsstyrelsen.dk/det-centrale-virksomhedsregister-cvr",
        "Danmark · Finanstilsynet" to "https://virksomhedsregister.finanstilsynet.dk/index-en.html",
        "EU · Selskabsregistre" to "https://e-justice.europa.eu/topics/registers-business-insolvency-land/business-registers-eu-countries_en",
        "EU · Momsnummer (VIES)" to "https://ec.europa.eu/taxation_customs/vies/",
        "Storbritannien · Companies House" to "https://find-and-update.company-information.service.gov.uk/",
        "Globalt · GLEIF" to "https://search.gleif.org/",
        "USA · SEC EDGAR" to "https://www.sec.gov/edgar/search/"
    )
    const val GUIDANCE = "Kontrollér den officielle kilde, registreringsnummer og dato. Sammenlign uafhængige kilder. Et brugernavnsmatch er ikke bevis for identitet. Gem ikke unødvendige personoplysninger."
}
