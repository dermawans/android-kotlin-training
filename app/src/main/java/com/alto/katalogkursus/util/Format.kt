package com.alto.katalogkursus.util


import java.text.NumberFormat
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Created by IntelliJ IDEA.
 * Project : android-kotlin-training
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Link : s.id/hendisantika
 * Date: 22/12/26
 * Time: 06.10
 */

private val idLocale: Locale = Locale.forLanguageTag("id-ID")

private val rupiah: NumberFormat = NumberFormat.getCurrencyInstance(idLocale).apply {
    maximumFractionDigits = 0
}

private val formatTanggal: DateTimeFormatter = DateTimeFormatter.ofPattern("d MMM yyyy", idLocale)

fun Long.toRupiah(): String = rupiah.format(this)

fun Instant.keTanggalLokal(zone: ZoneId = ZoneId.systemDefault()): String =
    atZone(zone).format(formatTanggal)