package com.rasyidin.notes_app.presentations.themes

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import notes_app.composeapp.generated.resources.Res
import notes_app.composeapp.generated.resources.nunito_sans
import org.jetbrains.compose.resources.Font


object NyatetTypography {
    val nunitoFontFamily
        @Composable
        get() = FontFamily(
            Font(Res.font.nunito_sans, FontWeight.Normal),
            Font(Res.font.nunito_sans, FontWeight.Medium),
            Font(Res.font.nunito_sans, FontWeight.SemiBold),
            Font(Res.font.nunito_sans, FontWeight.Bold),
            Font(Res.font.nunito_sans, FontWeight.ExtraBold),
            Font(Res.font.nunito_sans, FontWeight.Black),
        )

    val titleBanner
        @Composable
        get() = TextStyle(
            fontFamily = nunitoFontFamily,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
        )

    val titleBold01
        @Composable
        get() = TextStyle(
            fontFamily = nunitoFontFamily,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
        )

    val titleBold02
        @Composable
        get() = TextStyle(
            fontFamily = nunitoFontFamily,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )

    val titleCard
        @Composable
        get() = TextStyle(
            fontFamily = nunitoFontFamily,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
        )

    val titleCard01
        @Composable
        get() = TextStyle(
            fontFamily = nunitoFontFamily,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
        )

    val desc01
        @Composable
        get() = TextStyle(
            fontFamily = nunitoFontFamily,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
        )

    val cardDesc01
        @Composable
        get() = TextStyle(
            fontFamily = nunitoFontFamily,
            fontSize = 13.sp,
            fontWeight = FontWeight.Normal,
        )

    val labelDesc
        @Composable
        get() = TextStyle(
            fontFamily = nunitoFontFamily,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
        )

    val cardTitle
        @Composable
        get() = TextStyle(
            fontFamily = nunitoFontFamily,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
        )

    val cardTitleNormal
        @Composable
        get() = TextStyle(
            fontFamily = nunitoFontFamily,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
        )
}