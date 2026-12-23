package com.alto.katalogkursus.domain.usecase

import com.alto.katalogkursus.domain.model.AppError
import com.alto.katalogkursus.domain.model.AppResult
import com.alto.katalogkursus.domain.model.Pendaftaran
import com.alto.katalogkursus.domain.repository.KursusRepository
import com.alto.katalogkursus.domain.validation.ValidasiPendaftaran
import javax.inject.Inject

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

/** Satu aksi bisnis: mendaftarkan peserta ke kursus setelah datanya divalidasi. */
class DaftarKursusUseCase @Inject constructor(
    private val repository: KursusRepository,
) {
    suspend operator fun invoke(pendaftaran: Pendaftaran): AppResult<Unit> {
        val bersih = pendaftaran.copy(nama = pendaftaran.nama.trim(), email = pendaftaran.email.trim())
        if (!ValidasiPendaftaran.valid(bersih)) return AppResult.Err(AppError.DATA_TIDAK_VALID)
        return repository.daftar(bersih)
    }
}