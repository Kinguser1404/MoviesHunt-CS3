package com.huntfix

import android.content.Context
import com.lagradost.cloudstream3.plugins.CloudstreamPlugin
import com.lagradost.cloudstream3.plugins.Plugin

@CloudstreamPlugin
class MoviesHuntFixPlugin : Plugin() {
    override fun load(context: Context) {
        registerMainAPI(MoviesHuntFixProvider())
        registerExtractorAPI(HubCloud())
        registerExtractorAPI(HubCloudMov())
        registerExtractorAPI(HubCloudPw())
        registerExtractorAPI(VCloud())
        registerExtractorAPI(VCloudZip())
        registerExtractorAPI(GDFlix())
        registerExtractorAPI(GDFlixDev())
        registerExtractorAPI(GDFlixVip())
        registerExtractorAPI(GDFlixApp())
        registerExtractorAPI(GdFlix1())
        registerExtractorAPI(GdFlix2())
        registerExtractorAPI(GDFlixNet())
        registerExtractorAPI(GDLink())
        registerExtractorAPI(LncdGDFlix())
    }
}
