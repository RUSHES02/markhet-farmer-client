package com.example.markhetfarmerclient.authentication.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.core.presentation.components.CustomButton
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.greySecondary4
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@Composable
fun WrongUser() {
	Scaffold {innerPadding ->
		Column(
			modifier = Modifier
				.fillMaxSize()
				.background(surfaceColor)
				.padding(innerPadding),
			verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
			horizontalAlignment = Alignment.CenterHorizontally
		) {
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.wrong_user_heading),
				style = MaterialTheme.typography.headlineMedium,
				color = greyPrimary1,
				textAlign = TextAlign.Left
			)
			
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.wrong_user_subhead),
				color = greySecondary4,
				style = MaterialTheme.typography.headlineSmall,
				textAlign = TextAlign.Center
			)
			
			Image(
				painter = painterResource(R.drawable.img_wrong_user),
				contentDescription = "wrong user"
			)
			
			CustomButton(
				text = "Go to Farmer App",
				onClick = {  }
			)
		}
	}
}