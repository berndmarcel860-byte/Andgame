package com.andgame.game

import android.content.Context
import android.util.Log
import androidx.activity.ComponentActivity
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.rewarded.RewardItem
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback

class RewardedAdManager(
    context: Context,
    private val adUnitId: String
) {

    private val appContext = context.applicationContext
    private var rewardedAd: RewardedAd? = null

    init {
        load()
    }

    fun showRewardedAd(
        activity: ComponentActivity,
        onReward: () -> Unit,
        onFallback: () -> Unit
    ) {
        val ad = rewardedAd
        if (ad == null) {
            onFallback()
            load()
            return
        }

        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                rewardedAd = null
                load()
            }

            override fun onAdFailedToShowFullScreenContent(adError: com.google.android.gms.ads.AdError) {
                rewardedAd = null
                onFallback()
                load()
            }
        }

        ad.show(activity) { _: RewardItem ->
            onReward()
        }
    }

    private fun load() {
        RewardedAd.load(
            appContext,
            adUnitId,
            AdRequest.Builder().build(),
            object : RewardedAdLoadCallback() {
                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.d("RewardedAdManager", "Ad failed to load: ${error.message}")
                    rewardedAd = null
                }

                override fun onAdLoaded(ad: RewardedAd) {
                    rewardedAd = ad
                }
            }
        )
    }
}
