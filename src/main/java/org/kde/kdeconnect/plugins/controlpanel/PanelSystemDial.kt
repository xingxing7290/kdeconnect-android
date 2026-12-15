/*
 * SPDX-License-Identifier: GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL
 */
package org.kde.kdeconnect.plugins.controlpanel

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import org.kde.kdeconnect_tp.R

/**
 * Desktop hardware dial: a glanceable, read-only summary of the paired computer's CPU, memory,
 * disk, network and uptime. Display-only by design — the idle controller swallows the waking
 * gesture, so nothing here is tappable. The clock is small and pinned to a corner because the
 * hardware readings are the primary content.
 */
@Composable
internal fun PanelSystemDial(
    now: Calendar,
    sysInfo: PanelSystemInfo?,
    modifier: Modifier,
    ink: Color = Color(0xFF202722),
    quiet: Color = Color(0xFF5F655F),
    connection: PanelConnection = PanelConnection.READY,
    nowSeconds: Long = now.timeInMillis / 1000,
) {
    val fresh = sysInfo?.fresh(nowSeconds, SYSINFO_STALE_MS) == true
    val clock = SimpleDateFormat("HH:mm", panelDisplayLocale()).format(Date(now.timeInMillis))

    Column(modifier.padding(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            PanelDialText(
                text = stringResource(R.string.control_panel_dial_sys_title),
                color = ink,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            PanelDialText(
                text = clock,
                color = quiet,
                fontSize = 12.sp,
                fontFamily = FontFamily.Monospace,
                maxLines = 1,
                modifier = Modifier.testTag("panel-dial-sys-clock"),
            )
        }
        Spacer(Modifier.height(6.dp))

        val notice = sysInfoNotice(connection, sysInfo, fresh)
        if (notice != null) {
            PanelDialText(
                text = notice,
                color = quiet,
                fontSize = 11.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.testTag("panel-dial-sys-notice"),
            )
            return@Column
        }

        val state = checkNotNull(sysInfo)
        val cpu = stringResource(R.string.control_panel_dial_sys_cpu) to state.cpuText
        val memory = stringResource(R.string.control_panel_dial_sys_memory) to state.memoryText
        val disk = stringResource(R.string.control_panel_dial_sys_disk) to state.diskText
        val network = stringResource(R.string.control_panel_dial_sys_network) to
            "${PanelSystemInfo.formatRate(state.rxBytesPerSec)} / ${PanelSystemInfo.formatRate(state.txBytesPerSec)}"
        val uptime = stringResource(R.string.control_panel_dial_sys_uptime) to PanelSystemInfo.formatUptime(state.uptimeSeconds)
        val processes = stringResource(R.string.control_panel_dial_sys_processes) to (state.processCount?.toString() ?: "--")
        val rowSpacing = 4.dp
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            // Reserve one extra line for the longer network reading. Scrolling is not an option:
            // the activity consumes the first gesture to wake the panel.
            val singleColumnHeight = with(LocalDensity.current) { 15.sp.toDp() } * 7 + rowSpacing * 5
            val compact = maxHeight < singleColumnHeight
            Column(verticalArrangement = Arrangement.spacedBy(rowSpacing)) {
                if (compact) {
                    for ((first, second) in listOf(cpu to memory, disk to processes)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            SysRow(first, ink, quiet, Modifier.weight(1f), valueWeight = 1f)
                            SysRow(second, ink, quiet, Modifier.weight(1f), valueWeight = 1f)
                        }
                    }
                    CompactNetworkRow(network, ink, quiet)
                    SysRow(uptime, ink, quiet)
                } else {
                    for (reading in listOf(cpu, memory, disk, network, uptime, processes)) {
                        SysRow(reading, ink, quiet)
                    }
                }
            }
        }
    }
}

@Composable
private fun SysRow(reading: Pair<String, String>, ink: Color, quiet: Color, modifier: Modifier = Modifier, valueWeight: Float = 2f) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        PanelDialText(text = reading.first, color = quiet, fontSize = 11.sp, modifier = Modifier.weight(1f))
        Column(Modifier.weight(valueWeight), horizontalAlignment = Alignment.End) {
            PanelDialText(text = reading.second, color = ink, fontSize = 12.sp, fontFamily = FontFamily.Monospace)
        }
    }
}

@Composable
private fun CompactNetworkRow(reading: Pair<String, String>, ink: Color, quiet: Color) {
    // Fit the localized label and both rates on one line so uptime remains visible below them.
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        BasicText(
            text = reading.first,
            modifier = Modifier.weight(1f),
            style = TextStyle(color = quiet, fontSize = 11.sp, lineHeight = 13.75.sp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            autoSize = TextAutoSize.StepBased(minFontSize = 8.sp, maxFontSize = 11.sp, stepSize = 0.5.sp),
        )
        BasicText(
            text = reading.second,
            modifier = Modifier.weight(3f),
            style = TextStyle(color = ink, fontSize = 12.sp, lineHeight = 15.sp,
                fontFamily = FontFamily.Monospace, textAlign = TextAlign.End),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            autoSize = TextAutoSize.StepBased(minFontSize = 9.sp, maxFontSize = 12.sp, stepSize = 0.5.sp),
        )
    }
}

@Composable
private fun sysInfoNotice(connection: PanelConnection, sysInfo: PanelSystemInfo?, fresh: Boolean): String? {
    return when {
        connection != PanelConnection.READY -> stringResource(R.string.control_panel_dial_sys_offline)
        sysInfo == null || sysInfo.status == PanelSystemInfo.STATUS_DISABLED ->
            stringResource(R.string.control_panel_dial_sys_not_configured)
        sysInfo.status == PanelSystemInfo.STATUS_ERROR -> stringResource(R.string.control_panel_dial_sys_error)
        !fresh -> stringResource(R.string.control_panel_dial_sys_stale)
        else -> null
    }
}

/** Shares the stale window with the dial so it flips to "out of date" predictably. */
internal const val SYSINFO_STALE_MS: Int = 20_000
