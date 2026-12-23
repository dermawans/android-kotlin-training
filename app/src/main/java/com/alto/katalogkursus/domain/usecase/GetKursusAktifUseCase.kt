package com.alto.katalogkursus.domain.usecase

import com.alto.katalogkursus.domain.model.FilterKursus
import com.alto.katalogkursus.domain.model.Kursus
import com.alto.katalogkursus.domain.repository.KursusRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

/**
 * Created by IntelliJ IDEA.
 * Project : android-kotlin-training
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Link : s.id/hendisantika
 * Date: 22/12/26
 * Time: 06.17
 */

/** Daftar kursus yang sedang tampil: data repository + filter kategori, pencarian, dan urutan. */
class GetKursusAktifUseCase @Inject constructor(
    private val repository: KursusRepository,
) {
    operator fun invoke(filter: Flow<FilterKursus>): Flow<List<Kursus>> =
        combine(repository.observeAll(), filter) { kursus, f -> f.terapkan(kursus) }
}