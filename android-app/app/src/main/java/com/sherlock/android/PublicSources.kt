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
    // Manual review of own accounts only.
    val SOCIAL_SELF_CHECK = listOf(
        "Egen konto · Facebook" to "https://www.facebook.com/",
        "Egen konto · Instagram" to "https://www.instagram.com/",
        "Egen konto · Threads" to "https://www.threads.com/",
        "Egen konto · TikTok" to "https://www.tiktok.com/",
        "Egen konto · Snapchat" to "https://www.snapchat.com/",
        "Egen konto · X" to "https://x.com/",
        "Egen konto · YouTube" to "https://www.youtube.com/",
        "Egen konto · Reddit" to "https://www.reddit.com/",
        "Egen konto · Pinterest" to "https://www.pinterest.com/",
        "Egen konto · LinkedIn" to "https://www.linkedin.com/",
        "Egen konto · Bluesky" to "https://bsky.app/",
        "Egen konto · Mastodon" to "https://joinmastodon.org/",
        "Egen konto · Tumblr" to "https://www.tumblr.com/",
        "Egen konto · Discord" to "https://discord.com/",
        "Egen konto · Telegram" to "https://telegram.org/",
        "Egen konto · WhatsApp" to "https://www.whatsapp.com/",
        "Egen konto · Signal" to "https://signal.org/",
        "Egen konto · Messenger" to "https://www.messenger.com/",
        "Egen konto · Twitch" to "https://www.twitch.tv/",
        "Egen konto · Steam" to "https://store.steampowered.com/",
        "Egen konto · Roblox" to "https://www.roblox.com/",
        "Egen konto · GitHub" to "https://github.com/",
        "Egen konto · GitLab" to "https://gitlab.com/",
        "Egen konto · Medium" to "https://medium.com/",
        "Egen konto · Substack" to "https://substack.com/",
        "Egen konto · Flickr" to "https://www.flickr.com/",
        "Egen konto · Vimeo" to "https://vimeo.com/",
        "Egen konto · SoundCloud" to "https://soundcloud.com/",
        "Egen konto · Strava" to "https://www.strava.com/",
        "Egen konto · Meetup" to "https://www.meetup.com/",
        "Egen konto · Quora" to "https://www.quora.com/",
        "Egen konto · WeChat" to "https://www.wechat.com/",
        "Egen konto · LINE" to "https://line.me/",
        "Egen konto · Viber" to "https://www.viber.com/",
        "Egen konto · VK" to "https://vk.com/",
        "Egen konto · Weibo" to "https://weibo.com/"
    )
    const val GUIDANCE = "Kontrollér den officielle kilde, registreringsnummer og dato. Sammenlign uafhængige kilder. Et brugernavnsmatch er ikke bevis for identitet. Gem ikke unødvendige personoplysninger."
}
