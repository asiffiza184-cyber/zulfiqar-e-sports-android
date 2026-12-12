package com.zulfiqaresports.app.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zulfiqaresports.app.ui.components.SettingsPageHeader
import com.zulfiqaresports.app.ui.theme.ZfqColors

/** Read-only rules page: the scoring formula is fixed and cannot be manually edited. */
@Composable
fun ScoringRulesScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        SettingsPageHeader("Scoring rules", "Automatic match points", onBack)
        Card(modifier = Modifier.animateContentSize(), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = ZfqColors.Surface)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("ELIMINATION POINTS", color = ZfqColors.Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text("48 remaining = 1 point · 47 = 2 points · 46 = 3 points … 1 = 48 points", color = ZfqColors.Text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, lineHeight = 21.sp)
                Text("Formula: 49 − elimination number", color = ZfqColors.Muted, fontSize = 12.sp)
            }
        }
        Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = ZfqColors.Surface)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Text("KILL POINTS", color = ZfqColors.Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text("1 kill = 1 point", color = ZfqColors.Text, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
        Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = ZfqColors.Surface)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Text("BOOYAH BONUS", color = ZfqColors.Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text("Winner receives 2 additional points.", color = ZfqColors.Text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                Text("Booyah is valid only for elimination number 1.", color = ZfqColors.Muted, fontSize = 12.sp)
            }
        }
        Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = ZfqColors.Surface)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("AUTOMATIC TOTAL", color = ZfqColors.Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text("Elimination points + kill points + Booyah bonus", color = ZfqColors.Text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                Text("App points, totals aur ranking khud calculate karti hai. Manual points entry available nahi.", color = ZfqColors.Muted, fontSize = 12.sp, lineHeight = 18.sp)
            }
        }
    }
}
