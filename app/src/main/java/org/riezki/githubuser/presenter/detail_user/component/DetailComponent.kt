package org.riezki.githubuser.presenter.detail_user.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import org.riezki.githubuser.R

/**
 * @author riezky maisyar
 */


@Composable
fun RowChips(
    followers: Int,
    following: Int,
    repos: Int,
    gists: Int
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            StatChip(stringResource(R.string.followers), followers)
            Spacer(Modifier.width(4.dp))
            StatChip(stringResource(R.string.following), following)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            StatChip(stringResource(R.string.repos), repos)
            Spacer(Modifier.width(4.dp))
            StatChip(stringResource(R.string.gists), gists)
        }
    }
}

@Composable
fun StatChip(
    title: String,
    value: Int
) {
    AssistChip(
        onClick = {},
        label = { Text("$title: $value") },
        leadingIcon = {
            Icon(imageVector = Icons.Default.Person, contentDescription = null)
        },
        colors = AssistChipDefaults.assistChipColors()
    )
}

@Composable
fun InfoRow(icon: ImageVector, label: String) {
    if (label.isBlank()) return
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Icon(imageVector = icon, contentDescription = null)
        Text(text = label, style = MaterialTheme.typography.bodyMedium)
    }
}