package com.example.data

import java.text.NumberFormat
import java.util.Calendar
import java.util.Locale
import java.util.concurrent.TimeUnit

data class BillSummary(
    val brandName: String = "DANA CASH",
    val userId: String = "153007737792000",
    val userName: String = "MUHAMMAD ALFIAN ARSYAD",
    val phoneNumber: String = "08117883445",
    val userBank: String = "BRI",
    val maskedAccount: String = "021****021500",
    val disbursementDateLabel: String = "09-12-2026",
    val disbursementDateDisplay: String = "9 Desember 2026",
    val disbursementAmount: Long = 580_000L,
    val serviceAndAdminFee: Long = 320_000L,
    val principalAmount: Long = 900_000L,
    val dueDateDisplay: String = "31 Desember 2026",
    val dueYear: Int = 2026,
    val dueMonthZeroBased: Int = Calendar.DECEMBER,
    val dueDayOfMonth: Int = 31,
    val beneficiaryName: String = "LINKQU PT MITRA TEKNOLOGI",
    val paymentBank: String = "PERMATA",
    val virtualAccountCode: String = "7136201100000135",
    val totalAmount: Long = 900_000L,
) {
    val formattedVaSpaced: String
        get() = virtualAccountCode.chunked(4).joinToString(" ")

    val disbursementRatio: Float
        get() = if (principalAmount > 0) disbursementAmount.toFloat() / principalAmount else 0f

    val feeRatio: Float
        get() = if (principalAmount > 0) serviceAndAdminFee.toFloat() / principalAmount else 0f

    val disbursementPercent: Int
        get() = (disbursementRatio * 100f).toInt()

    val feePercent: Int
        get() = 100 - disbursementPercent

    val tenorDays: Long
        get() {
            val start = calendarMidnight(2026, Calendar.DECEMBER, 9)
            val end = calendarMidnight(dueYear, dueMonthZeroBased, dueDayOfMonth)
            return TimeUnit.MILLISECONDS.toDays(end.timeInMillis - start.timeInMillis)
        }

    fun daysUntilDue(nowMillis: Long = System.currentTimeMillis()): Int {
        val today = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val due = calendarMidnight(dueYear, dueMonthZeroBased, dueDayOfMonth)
        return TimeUnit.MILLISECONDS.toDays(due.timeInMillis - today.timeInMillis).toInt()
    }

    fun formatShareText(): String {
        val statusLine = "Status: Menunggu Pembayaran"

        return buildString {
            appendLine("RINGKASAN TAGIHAN - $brandName")
            appendLine("--------------------------------")
            appendLine()
            appendLine("INFORMASI PENGGUNA")
            appendLine("ID: $userId")
            appendLine("Nama: $userName")
            appendLine("No. HP: $phoneNumber")
            appendLine("Bank: $userBank")
            appendLine("Rekening: $maskedAccount")
            appendLine()
            appendLine("DETAIL TAGIHAN")
            appendLine("Tanggal pencairan: $disbursementDateLabel")
            appendLine("Jumlah pencairan: ${formatRupiah(disbursementAmount)}")
            appendLine("Biaya layanan & administrasi: ${formatRupiah(serviceAndAdminFee)}")
            appendLine("Jumlah pokok: ${formatRupiah(principalAmount)}")
            appendLine("Jatuh Tempo: $dueDateDisplay")
            appendLine()
            appendLine("METODE PELUNASAN")
            appendLine(beneficiaryName)
            appendLine("Bank: $paymentBank")
            appendLine("Kode VA: $virtualAccountCode")
            appendLine("Jumlah total: ${formatRupiah(totalAmount)}")
            appendLine()
            append(statusLine)
        }
    }

    private fun calendarMidnight(year: Int, monthZeroBased: Int, day: Int): Calendar =
        Calendar.getInstance().apply {
            set(year, monthZeroBased, day, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
}

enum class PaymentChannel(
    val id: String,
    val label: String,
    val subtitle: String,
    val steps: List<PaymentStep>,
) {
    PERMATA_MOBILE(
        id = "permata_mobile",
        label = "PermataMobile X",
        subtitle = "Aplikasi mobile banking Bank Permata",
        steps = listOf(
            PaymentStep(
                id = "pmx_1",
                title = "Buka aplikasi PermataMobile X",
                detail = "Masuk ke akun Anda, lalu pilih menu \"Bayar Tagihan\" di halaman utama.",
            ),
            PaymentStep(
                id = "pmx_2",
                title = "Pilih menu \"Virtual Account\"",
                detail = "Tentukan rekening sumber pembayaran yang memiliki saldo cukup.",
            ),
            PaymentStep(
                id = "pmx_3",
                title = "Masukkan Nomor Virtual Account",
                detail = "Tempel kode VA 7136201100000135 tanpa spasi atau tanda baca.",
            ),
            PaymentStep(
                id = "pmx_4",
                title = "Verifikasi Nama & Nominal Tagihan",
                detail = "Pastikan nama penerima tampil sebagai LINKQU PT MITRA TEKNOLOGI dengan nominal tepat Rp 900.000.",
            ),
            PaymentStep(
                id = "pmx_5",
                title = "Konfirmasi & Simpan Bukti Transfer",
                detail = "Selesaikan pembayaran dan simpan resi transaksi digital sebagai bukti pelunasan.",
            ),
        ),
    ),
    ATM(
        id = "atm",
        label = "ATM Permata",
        subtitle = "Mesin ATM Bank Permata terdekat",
        steps = listOf(
            PaymentStep(
                id = "atm_1",
                title = "Masukkan kartu ATM & PIN",
                detail = "Pilih bahasa Indonesia pada layar utama mesin ATM Permata.",
            ),
            PaymentStep(
                id = "atm_2",
                title = "Pilih menu \"Transaksi Lainnya\"",
                detail = "Pilih \"Pembayaran\", lalu pilih \"Pembayaran Lainnya\" dan \"Virtual Account\".",
            ),
            PaymentStep(
                id = "atm_3",
                title = "Masukkan Kode VA Permata",
                detail = "Ketik nomor Virtual Account: 7136201100000135 lalu tekan Benar.",
            ),
            PaymentStep(
                id = "atm_4",
                title = "Periksa Detail Tagihan di Layar",
                detail = "Cocokkan nama LINKQU PT MITRA TEKNOLOGI dan total Rp 900.000 sebelum melanjutkan.",
            ),
            PaymentStep(
                id = "atm_5",
                title = "Konfirmasi & Ambil Struk",
                detail = "Tekan \"Benar\" untuk memproses pembayaran, lalu simpan struk kertas dari mesin ATM.",
            ),
        ),
    ),
    OTHER_BANK(
        id = "other",
        label = "Bank Lain",
        subtitle = "Transfer antarbank ke Permata VA (013)",
        steps = listOf(
            PaymentStep(
                id = "other_1",
                title = "Pilih menu Transfer Antar Bank",
                detail = "Buka mobile banking atau internet banking bank Anda (mis. BRI, BCA, Mandiri, BNI).",
            ),
            PaymentStep(
                id = "other_2",
                title = "Pilih Bank Tujuan: Bank Permata (013)",
                detail = "Gunakan metode Transfer Online jika VA belum didukung lewat BI-Fast.",
            ),
            PaymentStep(
                id = "other_3",
                title = "Masukkan Nomor Tujuan VA",
                detail = "Masukkan nomor rekening tujuan: 7136201100000135.",
            ),
            PaymentStep(
                id = "other_4",
                title = "Masukkan Nominal Tepat",
                detail = "Ketik nominal persis Rp 900.000 dan periksa nama penerima LINKQU PT MITRA TEKNOLOGI.",
            ),
            PaymentStep(
                id = "other_5",
                title = "Selesaikan & Simpan Resi",
                detail = "Konfirmasi transaksi di aplikasi bank Anda dan simpan bukti transfer yang berhasil.",
            ),
        ),
    ),
}

data class PaymentStep(
    val id: String,
    val title: String,
    val detail: String,
)

data class ChecklistItem(
    val id: String,
    val title: String,
    val subtitle: String,
)

val PrePaymentChecklist = listOf(
    ChecklistItem(
        id = "chk_name",
        title = "Nama penerima sesuai",
        subtitle = "Pastikan tertera LINKQU PT MITRA TEKNOLOGI",
    ),
    ChecklistItem(
        id = "chk_amount",
        title = "Nominal tepat Rp 900.000",
        subtitle = "Jangan kurang atau melebihi tagihan pokok",
    ),
    ChecklistItem(
        id = "chk_va",
        title = "Nomor VA Permata benar",
        subtitle = "7136 2011 0000 0135",
    ),
    ChecklistItem(
        id = "chk_receipt",
        title = "Siap simpan bukti bayar",
        subtitle = "Tangkapan layar resi atau struk ATM",
    ),
)

fun formatRupiah(amount: Long): String {
    val formatter = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"))
    formatter.maximumFractionDigits = 0
    return "Rp ${formatter.format(amount)}"
}

fun formatDueCountdownLabel(daysLeft: Int): String = when {
    daysLeft > 1 -> "$daysLeft hari lagi"
    daysLeft == 1 -> "Jatuh tempo besok • H-1"
    daysLeft == 0 -> "Jatuh tempo hari ini"
    else -> "Lewat ${-daysLeft} hari"
}
