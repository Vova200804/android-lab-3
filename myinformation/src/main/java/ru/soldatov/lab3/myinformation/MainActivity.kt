package ru.soldatov.lab3.myinformation

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AlternateEmail
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                ProfileScreen()
            }
        }
    }
}

private val Ink = Color(0xFF133E39)
private val Accent = Color(0xFF08694E)
private val Hairline = Color(0xFFBFDCD0)

@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    Surface(modifier = modifier.fillMaxSize(), color = Color(0xFFF0FAF5), contentColor = Ink) {
        BoxWithConstraints(
            modifier = Modifier.safeDrawingPadding(),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 480.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .heightIn(min = maxHeight)
                    .padding(horizontal = 24.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Spacer(Modifier.height(32.dp))
                ProfileHeading()
                ProfileDetails(Modifier.padding(top = 40.dp))
            }
        }
    }
}

@Composable
private fun ProfileHeading() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(R.drawable.profile_mark),
            contentDescription = null,
            modifier = Modifier.size(144.dp),
        )
        Text(
            text = stringResource(R.string.surname),
            modifier = Modifier.padding(top = 20.dp),
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = stringResource(R.string.given_name),
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
        )
        Text(
            text = stringResource(R.string.field),
            modifier = Modifier.padding(top = 12.dp),
            color = Accent,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun ProfileDetails(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val links = LocalUriHandler.current
    val url = stringResource(R.string.profile_uri)
    Column(modifier = modifier) {
        DetailRow(
            icon = Icons.Outlined.Code,
            label = stringResource(R.string.language),
            value = stringResource(R.string.kotlin),
        )
        HorizontalDivider(color = Hairline)
        DetailRow(
            icon = Icons.Outlined.Layers,
            label = stringResource(R.string.ui),
            value = stringResource(R.string.compose),
        )
        HorizontalDivider(color = Hairline)
        DetailRow(
            icon = Icons.Outlined.AlternateEmail,
            label = stringResource(R.string.profile),
            value = stringResource(R.string.handle),
            modifier = Modifier.clickable(onClickLabel = stringResource(R.string.open_profile)) {
                try {
                    links.openUri(url)
                } catch (_: IllegalArgumentException) {
                    Toast.makeText(context, R.string.no_browser, Toast.LENGTH_SHORT).show()
                }
            },
        )
    }
}

@Composable
private fun DetailRow(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = Accent)
        Text(text = label, modifier = Modifier.weight(2f), color = Accent, fontSize = 14.sp)
        Text(
            text = value,
            modifier = Modifier.weight(3f),
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.End,
        )
    }
}

@Preview(showBackground = true, widthDp = 412, heightDp = 850)
@Composable
private fun ProfilePreview() {
    MaterialTheme { ProfileScreen() }
}
