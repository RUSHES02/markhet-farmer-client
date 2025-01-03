package com.example.markhetfarmerclient.home.presentation.components

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

class TabIndicatorShape(): Shape {
	override fun createOutline(
		size: Size,
		layoutDirection: LayoutDirection,
		density: Density
	): Outline {
		val width = size.width
		val height = size.height
		
		// Create a Path for the rectangle with a curved bottom line
		val path = Path().apply {
			moveTo(0f, 0f) // Top-left corner
			lineTo(width, 0f) // Top-right corner
			lineTo(width, height) // Right side slightly above bottom-right corner
			cubicTo(
				x1 = width - 25f,
				y1 = height,
				x2 = width - 25f,
				y2 = height - 25f,
				x3 = width / 2 + 80f,
				y3 = height / 2 + 80f
			)
			
			cubicTo(
				x1 = width/2 + 50f,
				y1 = height/2 + 50f,
				x2 = width/2 - 25f,
				y2 = height/2 + 25f,
				x3 = width / 2 - 80f,
				y3 = height / 2 + 80f
			)
			
			cubicTo(
				x1 = 25f,
				y1 = height - 25f,
				x2 = 25f,
				y2 = height,
				x3 = 0f,
				y3 = height
			)
			
			close() // Complete the path
		}
		
		return Outline.Generic(path)
	}
}