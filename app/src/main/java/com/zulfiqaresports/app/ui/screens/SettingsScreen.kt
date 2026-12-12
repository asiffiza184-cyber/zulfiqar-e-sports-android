package com.zulfiqaresports.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Backup
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Cloud
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.Storage
import androidx.compose.material.icons.outlined.WifiOff
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zulfiqaresports.app.R
import com.zulfiqaresports.app.ui.theme.ZfqColors

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onOpenScoringRules: () -> Unit,
    onOpenBackup: () -> Unit,
    onOpenActivityLog: () -> Unit,
    onOpenLocalStorage: () -> Unit,
    onOpenPreferences: () -> Unit,
    onOpenPrivacy: () -> Unit,
    onOpenAbout: () -> Unit,
    onOpenServerConnection: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().background(ZfqColors.Background)
            .verticalScroll(rememberScrollState()).padding(horizontal = 18.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(17.dp)
    ) {
        SettingsPageHeader("Settings", "ZFQ CONTROL CENTER · Manage your offline-first workspace", onBack)

        Row(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(19.dp))
                .background(ZfqColors.Surface).padding(15.dp),
            horizontalArrangement = Arrangement.spacedBy(13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.zfq_emblem_ui),
                contentDescription = "ZULFIQAR E SPORTS emblem",
                modifier = Modifier.size(76.dp).clip(RoundedCornerShape(14.dp)).background(Color.Black)
            )
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text("ZULFIQAR E SPORTS", color = ZfqColors.Text, fontSize = 14.sp, fontWeight = FontWeight.Black, letterSpacing = 0.7.sp)
                Text("OFFLINE-FIRST EDITION", color = ZfqColors.Gold, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.2.sp)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    Icon(Icons.Outlined.WifiOff, contentDescription = null, tint = ZfqColors.Green, modifier = Modifier.size(14.dp))
                    Text("Local data works without internet", color = ZfqColors.Green, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        SettingsSectionLabel("Server & connectivity", "The server package is already inside the app. Local mode stays fully available.")
        SettingsActionCard(
            "Server management", "Download the verified server ZIP, configure its address and review connection status",
            Icons.Outlined.Cloud, onOpenServerConnection, accent = ZfqColors.Gold, detail = "BUNDLED SERVER PACKAGE · OPTIONAL CONNECTION"
        )

        SettingsSectionLabel("Local data & recovery", "Manage the authoritative copy of your player and tournament records.")
        SettingsActionCard(
            "Local database", "View registered players, records and storage details",
            Icons.Outlined.Storage, onOpenLocalStorage, detail = "ROOM + SQLITE · LOCAL SOURCE OF TRUTH"
        )
        SettingsActionCard(
            "Backup & restore", "Manage automatic snapshots and portable encrypted backups",
            Icons.Outlined.Backup, onOpenBackup, detail = "ENCRYPTED PORTABLE BACKUPS"
        )

        SettingsSectionLabel("Tournament & app configuration", "Review the fixed match rules and day-to-day app preferences.")
        SettingsActionCard(
            "Scoring rules", "Review elimination, kills and Booyah point rules",
            Icons.Outlined.Calculate, onOpenScoringRules, accent = ZfqColors.Gold
        )
        SettingsActionCard(
            "App preferences", "Choose the startup screen and player-list display",
            Icons.Outlined.Tune, onOpenPreferences, accent = ZfqColors.Red
        )

        SettingsSectionLabel("Security & activity", "Review local actions and understand how sensitive data is protected.")
        SettingsActionCard(
            "Activity history", "Review record, player, export and backup actions",
            Icons.Outlined.History, onOpenActivityLog, accent = ZfqColors.Gold
        )
        SettingsActionCard(
            "Privacy & security", "Understand local storage, server connection and backup protection",
            Icons.Outlined.Lock, onOpenPrivacy, accent = ZfqColors.Green
        )

        SettingsSectionLabel("Project information")
        SettingsActionCard(
            "About ZFQ", "App version, purpose, official brand and compatibility information",
            Icons.Outlined.Info, onOpenAbout, accent = ZfqColors.Gold
        )

        Text(
            "Version 0.31.0-major-scoring · Offline-first + hosted Server",
            color = ZfqColors.Subtle,
            fontSize = 11.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 2.dp, bottom = 8.dp)
        )
    }
}
