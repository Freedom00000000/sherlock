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
    // Manual account/privacy review only. No profile enumeration or automated requests.
    val DATING_SELF_CHECK = listOf(
        "Egen konto · Tinder" to "https://tinder.com/",
        "Egen konto · Badoo" to "https://badoo.com/",
        "Egen konto · Bumble" to "https://bumble.com/",
        "Egen konto · Happn" to "https://www.happn.com/",
        "Egen konto · Dating.dk" to "https://www.dating.dk/",
        "Egen konto · Single.dk" to "https://www.single.dk/",
        "Egen konto · Hinge" to "https://hinge.co/",
        "Egen konto · Match" to "https://www.match.com/",
        "Egen konto · OkCupid" to "https://www.okcupid.com/",
        "Egen konto · Facebook Dating" to "https://www.facebook.com/"
    )
    const val GUIDANCE = "Kontrollér den officielle kilde, registreringsnummer og dato. Sammenlign uafhængige kilder. Et brugernavnsmatch er ikke bevis for identitet. Gem ikke unødvendige personoplysninger."
}
