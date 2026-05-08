package com.andgame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.andgame.game.GameScreen
import com.andgame.game.GameViewModel
import com.andgame.game.RewardedAdManager
import com.andgame.ui.theme.AndgameTheme
import com.google.android.gms.ads.MobileAds

class MainActivity : ComponentActivity() {

    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MobileAds.initialize(this)

        val rewardedAdManager = RewardedAdManager(
            context = this,
            adUnitId = getString(R.string.rewarded_ad_unit_id)
        )

        setContent {
            AndgameTheme {
                GameScreen(
                    state = viewModel.state,
                    onLaneTap = viewModel::chooseLane,
                    onUseBoost = viewModel::useReviveBoost,
                    onWatchAd = {
                        rewardedAdManager.showRewardedAd(
                            activity = this,
                            onReward = { viewModel.rewardCoins(25) },
                            onFallback = { viewModel.rewardCoins(10) }
                        )
                    },
                    onRestart = viewModel::restartRun
                )
            }
        }
    }
}
