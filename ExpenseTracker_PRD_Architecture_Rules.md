# Product Requirement Document (PRD), Architecture & Guidelines: Personal Expense Tracker

Aplikasi **Personal Expense Tracker** berbasis Android Kotlin dengan arsitektur modern (*Clean Architecture + MVVM*), antarmuka Jetpack Compose Material 3, dan penyimpanan lokal *offline-first* menggunakan Room Database.

---

## 1. Product Requirement Document (PRD)

### 1.1 Visi & Tujuan Produk
Membangun aplikasi pencatatan keuangan pribadi yang cepat, beroperasi secara 100% *offline-first*, tanpa iklan, serta intuitif untuk membantu pengguna mencatat dan memantau pemasukan maupun pengeluaran harian secara rinci.

### 1.2 Target Pengguna
* Pengguna yang ingin memantau pengeluaran harian secara praktis dan cepat.
* Pengguna yang mengutamakan privasi data keuangan (tersimpan lokal di perangkat).

### 1.3 Fitur Utama (MVP)
1. **Manajemen Transaksi (CRUD)**
   * Menambah, mengedit, menghapus, dan melihat detail transaksi.
   * Setiap transaksi memiliki: Nominal, Tipe (*Expense/Income*), Kategori, Tanggal/Waktu, dan Catatan Opsional.
2. **Manajemen Kategori**
   * Kategori bawaan (Makanan, Transportasi, Belanja, Tagihan, Gaji, dll.).
   * Kustomisasi kategori baru beserta pemilihan warna dan ikon.
3. **Ringkasan Financial & Analytics (Dashboard)**
   * Tampilan Saldo Total (*Net Balance*), Total Pemasukan, dan Total Pengeluaran bulanan.
   * Visualisasi Distribusi Pengeluaran per Kategori (*Pie/Donut Chart*).
   * Daftar transaksi terbaru (*Recent Transactions*).
4. **Riwayat & Pencarian Transaksi**
   * Pencarian transaksi berdasarkan nama/catatan.
   * Filter transaksi berdasarkan Rentang Tanggal dan Kategori.
5. **Offline-First Data Storage**
   * Seluruh data disimpan secara lokal menggunakan **Room Database**.

---

## 2. Rancangan Desain & Alur Pengguna (UI/UX)

**Tema Desain:** Clean, Minimalist Material 3 Design, Focus on Speed & Clarity.

### 2.1 Alur Pengguna Utama (User Flow)
```text
[Dashboard Screen]
    ├── Click (+) FAB ──> [Add/Edit Transaction Screen] ──> Save ──> [Dashboard Updated]
    ├── Click "See All" ──> [Transaction History Screen] ──> Filter/Search
    └── Click "Categories" ──> [Category Management Screen] ──> Add New Category
```

### 2.2 Deskripsi Layar (Screens)

| Layar (*Screen*) | Komponen UI Utama | Fungsi & Fitur |
| :--- | :--- | :--- |
| **Dashboard** | • Header Saldo Total & Monthly Overview<br>• Donut Chart Pengeluaran<br>• List Transaksi Terakhir<br>• Floating Action Button (FAB) `+` | Menampilkan ringkasan finansial dan navigasi cepat untuk menambah transaksi. |
| **Tambah / Edit Transaksi** | • Segmented Button (*Expense / Income*)<br>• Input Field Nominal (Auto Numeric Format)<br>• Category Selector (Grid/Dropdown)<br>• Date & Time Picker<br>• Input Field Catatan | Form pengisian data transaksi yang efisien dan tervalidasi. |
| **Riwayat Transaksi** | • Search Bar<br>• Filter Chips (Bulan, Kategori)<br>• LazyColumn Transaksi Dikelompokkan Tanggal | Mencari dan melihat riwayat keuangan lengkap beserta detail per transaksi. |
| **Kelola Kategori** | • Grid List Kategori (Color + Icon)<br>• Modal Bottom Sheet (Tambah Kategori) | Mengelola kategori kustom pengguna. |

---

## 3. Arsitektur Aplikasi

Aplikasi menerapkan **Clean Architecture** dikombinasikan dengan **MVVM (Model-View-ViewModel)** dan **Unidirectional Data Flow (UDF)**.

### 3.1 Diagram Arsitektur
```text
┌─────────────────────────────────────────────────────────────┐
│                      PRESENTATION LAYER                     │
│  ┌────────────────────────┐     ┌────────────────────────┐  │
│  │   UI (Jetpack Compose) │ <── │       ViewModel        │  │
│  └────────────────────────┘     └────────────────────────┘  │
└──────────────────────────────┬──────────────────────────────┘
                               │ (Flow / State)
┌──────────────────────────────▼──────────────────────────────┐
│                        DOMAIN LAYER                         │
│  ┌────────────────────────┐     ┌────────────────────────┐  │
│  │        UseCases        │ ──> │   Repository Interface │  │
│  └────────────────────────┘     └────────────────────────┘  │
└──────────────────────────────▲──────────────────────────────┘
                               │ (Implements)
┌──────────────────────────────┴──────────────────────────────┐
│                         DATA LAYER                          │
│  ┌────────────────────────┐     ┌────────────────────────┐  │
│  │ Repository Impl        │ ──> │   Room Database (DAO)  │  │
│  └────────────────────────┘     └────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

### 3.2 Struktur Folder / Paket Project
```text
com.example.expensetracker/
├── data/
│   ├── local/
│   │   ├── dao/
│   │   │   ├── TransactionDao.kt
│   │   │   └── CategoryDao.kt
│   │   ├── entity/
│   │   │   ├── TransactionEntity.kt
│   │   │   └── CategoryEntity.kt
│   │   └── AppDatabase.kt
│   ├── mapper/
│   │   ├── TransactionMapper.kt
│   │   └── CategoryMapper.kt
│   └── repository/
│       ├── TransactionRepositoryImpl.kt
│       └── CategoryRepositoryImpl.kt
├── domain/
│   ├── model/
│   │   ├── Transaction.kt
│   │   ├── Category.kt
│   │   └── TransactionType.kt
│   ├── repository/
│   │   ├── TransactionRepository.kt
│   │   └── CategoryRepository.kt
│   └── usecase/
│       ├── GetDashboardSummaryUseCase.kt
│       ├── GetTransactionsUseCase.kt
│       ├── AddTransactionUseCase.kt
│       └── ManageCategoryUseCase.kt
├── presentation/
│   ├── dashboard/
│   │   ├── DashboardScreen.kt
│   │   ├── DashboardViewModel.kt
│   │   └── DashboardState.kt
│   ├── transaction/
│   │   ├── AddEditTransactionScreen.kt
│   │   ├── TransactionHistoryScreen.kt
│   │   └── TransactionViewModel.kt
│   ├── category/
│   │   ├── CategoryScreen.kt
│   │   └── CategoryViewModel.kt
│   ├── components/
│   │   ├── ExpenseChart.kt
│   │   └── TransactionItem.kt
│   └── ui/theme/
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
└── di/
    ├── DatabaseModule.kt
    └── RepositoryModule.kt
```

---

## 4. Skema Database (Room SQLite)

### 4.1 Tabel `categories`
Tabel untuk menyimpan daftar kategori transaksi.

| Kolom | Tipe Data SQLite | Constraint | Description |
| :--- | :--- | :--- | :--- |
| `id` | `INTEGER` | PRIMARY KEY, AUTOINCREMENT | ID Unik Kategori |
| `name` | `TEXT` | NOT NULL | Nama Kategori (mis. "Makanan") |
| `type` | `TEXT` | NOT NULL | `EXPENSE` atau `INCOME` |
| `icon_name` | `TEXT` | NOT NULL | Nama identifier ikon Compose Material |
| `color_hex` | `TEXT` | NOT NULL | Kode Hex Warna UI (mis. `"#FF5722"`) |
| `is_default` | `INTEGER` | NOT NULL DEFAULT 0 | 1 = Kategori bawaan sistem, 0 = Custom |

### 4.2 Tabel `transactions`
Tabel untuk menyimpan riwayat transaksi pengeluaran dan pemasukan.

| Kolom | Tipe Data SQLite | Constraint | Description |
| :--- | :--- | :--- | :--- |
| `id` | `INTEGER` | PRIMARY KEY, AUTOINCREMENT | ID Unik Transaksi |
| `title` | `TEXT` | NOT NULL | Judul / Deskripsi Singkat Transaksi |
| `amount` | `REAL` | NOT NULL | Jumlah Nominal Uang (Double) |
| `type` | `TEXT` | NOT NULL | `EXPENSE` atau `INCOME` |
| `category_id` | `INTEGER` | FOREIGN KEY -> `categories(id)` ON DELETE SET NULL | Reference ke Kategori |
| `timestamp` | `INTEGER` | NOT NULL | Epoch Milliseconds Waktu Transaksi |
| `note` | `TEXT` | NULLABLE | Catatan Tambahan (Opsional) |

---

## 5. Development Rules & Antigravity Instructions

File aturan ini dapat langsung digunakan sebagai instruksi agent (*.cursorrules* / Antigravity AI rules) untuk mengawal pembuatan kode agar tetap rapi dan konsisten.

### 5.1 Tech Stack Standard
1. **Language:** 100% Kotlin dengan Strict Type Safety.
2. **UI Framework:** Jetpack Compose (Material 3). No XML Layouts.
3. **Architecture:** Clean Architecture + MVVM + UDF (Unidirectional Data Flow).
4. **Dependency Injection:** Dagger Hilt (`@HiltViewModel`, `@Inject`).
5. **Database:** Room Database dengan Coroutines Flow untuk Reaktif Streaming.
6. **Asynchronous:** Kotlin Coroutines & `StateFlow` / `SharedFlow`.

### 5.2 Coding Guidelines & Best Practices

#### A. UI & Jetpack Compose
* Hanya gunakan **Material 3** components (`androidx.compose.material3`).
* Komposisi UI bersifat **Stateless**: UI menerima `State` dan memicu `Event` callback ke ViewModel.
* Hindari meletakkan logika bisnis di Composable Function.
* Semua warna dan tipografi harus menggunakan `MaterialTheme.colorScheme` dan `MaterialTheme.typography`.

#### B. State Management & ViewModel
* Menggunakan `StateFlow` untuk UI State.
* Jangan mengekspos `MutableStateFlow` ke luar ViewModel. Gunakan `.asStateFlow()`.
* Selalu bungkus UI State dalam data class tunggal (misal `DashboardState`).

```kotlin
// Contoh Pattern UI State
data class DashboardState(
    val isLoading: Boolean = false,
    val totalBalance: Double = 0.0,
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0,
    val recentTransactions: List<Transaction> = emptyList(),
    val error: String? = null
)
```

#### C. Database & Data Layer
* Semua query Room yang menghasilkan data beruntun harus mengembalikan `Flow<List<T>>`.
* Wajib menggunakan Data Mapper untuk mengonversi `Entity` (Data Layer) ke `Domain Model` (Domain Layer).

#### D. Error Handling & Resource State
* Gunakan sealed class `Resource<T>` untuk pembungkusan status data dari Repository:
```kotlin
sealed class Resource<out T> {
    data class Success<out T>(val data: T) : Resource<T>()
    data class Error(val message: String, val cause: Throwable? = null) : Resource<Nothing>()
    object Loading : Resource<Nothing>()
}
```
