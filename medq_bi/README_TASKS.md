# MEDQ — Technical Task Documentation

> **MedQ** is a full-stack Android health-tech application built with **Kotlin + Jetpack Compose**. It serves two user roles — **Patient** and **Hospital Admin** — and integrates Firebase, Room (SQLite), Google Maps & Places, Gemini AI, and native PDF generation.

---

## Table of Contents

- [Task 1 — Design of Pages & Navigation](#task-1--design-of-pages--navigation)
- [Task 2 — Local DB & Firebase](#task-2--local-db--firebase)
- [Task 3 — Multimedia (PDF) & Google Maps](#task-3--multimedia-pdf--google-maps)
- [Task 4 — AIML: Chatbot (Gemini AI)](#task-4--aiml-chatbot-gemini-ai)

---

## Project Architecture — Quick Reference

```
com.medq.app/
├── MainActivity.kt              <- Single Activity entry point
├── MedQApplication.kt           <- App-level init (Firebase, Room, Repo)
├── navigation/
│   ├── Screen.kt                <- All route definitions (sealed class)
│   └── MedQNavGraph.kt          <- NavHost + composable() registrations
├── data/
│   ├── local/
│   │   ├── MedQDatabase.kt      <- Room database (v3)
│   │   ├── Daos.kt              <- All Room DAOs
│   │   └── DataStoreManager.kt  <- Preferences DataStore
│   ├── model/
│   │   └── Models.kt            <- All Entity/Enum data classes
│   ├── remote/
│   │   ├── FirebaseAuthManager.kt
│   │   ├── FirestoreDataSource.kt
│   │   ├── FirebaseStorageDataSource.kt
│   │   ├── GeminiChatService.kt
│   │   └── GooglePlacesService.kt
│   └── repository/
│       ├── MedQRepository.kt    <- Single unified data source
│       └── SampleDataSeeder.kt  <- Seeds demo data into Room
├── ui/
│   ├── screens/
│   │   ├── auth/   (6 screens)
│   │   ├── patient/ (17 screens)
│   │   └── hospital/ (14 screens)
│   ├── components/  (7 shared component files)
│   └── theme/       (Color, Type, Theme)
└── util/
    ├── PdfReportGenerator.kt
    ├── PdfBookingReceiptGenerator.kt
    ├── QrCodeGenerator.kt
    ├── CalendarHelper.kt
    ├── NotificationHelper.kt
    └── MedQFirebaseMessagingService.kt
```

---

# Task 1 — Design of Pages & Navigation

## Overview

MedQ uses **Jetpack Compose Navigation** with a single-activity architecture. All screens are composable functions wired through a central `NavHost`. There are **37 total screens** divided across three user portals: Auth/Onboarding (6), Patient (17), and Hospital (14).

---

## Step-by-Step: How Pages Are Designed

### STEP 1 — App Theme & Design System

**What happens:** Before any screen renders, the entire app is wrapped in a `MedQTheme` that applies a consistent colour palette, typography, and shape system.

**File:** `app/src/main/java/com/medq/app/ui/theme/Color.kt`

```kotlin
// All custom brand colours are defined here and used globally across every screen
val NavyDark       = Color(0xFF0F2C59)
val BlueAccent     = Color(0xFF2563EB)
val BluePastel     = Color(0xFFBFDBFE)
val BlueBackground = Color(0xFFF0F6FF)
val SuccessGreen   = Color(0xFF16A34A)
val Slate900       = Color(0xFF0F172A)
// (lines 1-40 of Color.kt)
```

**File:** `app/src/main/java/com/medq/app/ui/theme/Theme.kt`

```kotlin
// MedQTheme wraps the entire app with dark/light mode support
@Composable
fun MedQTheme(darkTheme: Boolean = false, content: @Composable () -> Unit) {
    // MaterialTheme with custom colorScheme, typography, shapes
}
```

**File:** `app/src/main/java/com/medq/app/ui/theme/Type.kt`

```kotlin
// Google Fonts Inter loaded via Typography — premium modern typeface
val Typography = Typography(
    bodyLarge = TextStyle(fontFamily = Inter, fontWeight = FontWeight.Normal, ...)
)
```

---

### STEP 2 — Shared Component Design Library

**What happens:** Reusable UI components are built in the `components/` folder. Every page assembles itself using these building blocks.

**File:** `app/src/main/java/com/medq/app/ui/components/MedQTopBars.kt`
- Defines `MedQTopBar()` — the standard back-button navigation bar used on all non-home screens.

**File:** `app/src/main/java/com/medq/app/ui/components/MedQCards.kt`
- Defines `DiagnosticCenterCard`, `AppointmentCard`, `MedicineCard`, `ReportCard`, `StatsCard` etc. (~17 card composables, 17,929 bytes)

**File:** `app/src/main/java/com/medq/app/ui/components/MedQButtons.kt`
- `MedQPrimaryButton`, `MedQSecondaryButton`, `MedQOutlinedButton`

**File:** `app/src/main/java/com/medq/app/ui/components/MedQTextFields.kt`
- `MedQTextField`, `MedQSearchBar`, `MedQPasswordField`

**File:** `app/src/main/java/com/medq/app/ui/components/MedQCharts.kt`
- Custom bar chart and line chart composables used in the Hospital Analytics screen.

**File:** `app/src/main/java/com/medq/app/ui/components/MedQBadges.kt`
- Status badge composables: `AppointmentStatusBadge`, `StockStatusBadge`

---

### STEP 3 — Screen Design (Auth & Onboarding — 6 Screens)

| Screen | File | Route |
|--------|------|-------|
| Splash Screen | `ui/screens/auth/SplashScreen.kt` | `splash` |
| Onboarding | `ui/screens/auth/OnboardingScreen.kt` | `onboarding` |
| Role Selection | `ui/screens/auth/RoleSelectionScreen.kt` | `role_selection` |
| Login | `ui/screens/auth/LoginScreen.kt` | `login/{role}` |
| Sign Up | `ui/screens/auth/SignUpScreen.kt` | `signup/{role}` |
| Forgot Password | `ui/screens/auth/ForgotPasswordScreen.kt` | `forgot_password` |

**SplashScreen.kt — Key Code (lines 26–81):**
```kotlin
@Composable
fun SplashScreen(repository: MedQRepository, onNavigateNext: (String) -> Unit) {
    LaunchedEffect(Unit) {
        delay(1200)
        repository.ensureInitialized()                   // Line 33: Seed Room if empty
        val firebaseUser = FirebaseAuthManager.currentUser  // Line 34: Check Firebase session
        val onboardingDone = repository.dataStore.isOnboardingCompleted.first() // Line 35

        if (!onboardingDone) {
            onNavigateNext("onboarding")                 // Line 38: First launch
        } else if (firebaseUser != null) {
            val user = repository.getAuthenticatedUser(firebaseUser.uid)  // Line 40: Load from Firestore
            repository.prepareAuthenticatedAccount()     // Line 42: Sync reference data
            repository.dataStore.saveUserSession(user.id, user.role.name)  // Line 43: Persist session
            onNavigateNext(if (user.role == PATIENT) "patient_home" else "hospital_home") // Line 45
        } else {
            onNavigateNext("role_selection")             // Line 59: Not logged in
        }
    }
    // Lines 68–80: Full-screen hospital photograph via R.drawable.bg_splash
    Image(painter = painterResource(id = R.drawable.bg_splash), contentScale = ContentScale.Crop)
}
```

---

### STEP 4 — Screen Design (Patient Portal — 17 Screens)

| Screen | File | Route |
|--------|------|-------|
| Patient Home Dashboard | `ui/screens/patient/PatientHomeScreen.kt` | `patient_home` |
| Diagnostic Centres (Maps) | `ui/screens/patient/DiagnosticCentersScreen.kt` | `diagnostic_centers` |
| Centre Detail | `ui/screens/patient/DiagnosticCenterDetailScreen.kt` | `center_detail/{centerId}` |
| Select Date & Time | `ui/screens/patient/SelectDateTimeScreen.kt` | `select_date_time/{centerId}/{testId}` |
| Booking Confirmation | `ui/screens/patient/BookingConfirmationScreen.kt` | `booking_confirmation/{appointmentId}` |
| My Bookings | `ui/screens/patient/PatientBookingsScreen.kt` | `patient_bookings` |
| Medicines | `ui/screens/patient/MedicinesScreen.kt` | `patient_meds` |
| Medicine Calendar | `ui/screens/patient/MedicineCalendarScreen.kt` | `medicine_calendar` |
| Medicine Reminders | `ui/screens/patient/MedicineRemindersScreen.kt` | `medicine_reminders` |
| Add Medicine | `ui/screens/patient/AddMedicineScreen.kt` | `add_medicine` |
| My Reports | `ui/screens/patient/PatientReportsScreen.kt` | `patient_reports` |
| Report Detail + PDF | `ui/screens/patient/ReportDetailScreen.kt` | `report_detail/{reportId}` |
| Ask MedQ (AI Chat) | `ui/screens/patient/AskMedQScreen.kt` | `ask_medq` |
| My Profile | `ui/screens/patient/PatientProfileScreen.kt` | `patient_profile` |
| Settings | `ui/screens/patient/PatientSettingsScreen.kt` | `patient_settings` |
| Help & Support | `ui/screens/patient/HelpSupportScreen.kt` | `help_support` |
| Notifications | `ui/screens/patient/NotificationsScreen.kt` | `notifications` |

**PatientHomeScreen.kt — Key Code (lines 56–80):**
```kotlin
@Composable
fun PatientHomeScreen(repository: MedQRepository, onNavigate: (String) -> Unit) {
    val appointments by repository.getAllAppointments().collectAsState(initial = emptyList())  // Line 65
    val medicines by repository.getMedicinesForPatient("P00124").collectAsState(initial = emptyList()) // Line 66

    val allQuickActions = listOf(
        QuickActionItem("MRI Brain",   "From Rs.5,200", "MRI",       R.drawable.ic_brain,     "select_date_time/c1/t1"),
        QuickActionItem("CT Scan",     "From Rs.2,800", "CT Scan",   R.drawable.ic_ct_scan,   "select_date_time/c1/t2"),
        QuickActionItem("X-Ray",       "From Rs.1,200", "X-Ray",     R.drawable.ic_xray_lungs,"select_date_time/c1/t3"),
        QuickActionItem("Ultrasound",  "From Rs.1,200", "Ultrasound",R.drawable.ic_ultrasound,"select_date_time/c1/t4")
    )
    // Screen: Scaffold + MedQBottomNavBar + LazyColumn with greeting, categories, quick-actions grid,
    //         booking banner, medicine progress, upcoming appointments
}
```

---

### STEP 5 — Screen Design (Hospital Portal — 14 Screens)

| Screen | File | Route |
|--------|------|-------|
| Hospital Dashboard | `ui/screens/hospital/HospitalDashboardScreen.kt` | `hospital_home` |
| Appointments List | `ui/screens/hospital/HospitalAppointmentsScreen.kt` | `hospital_appointments` |
| Appointment Detail | `ui/screens/hospital/HospitalAppointmentDetailScreen.kt` | `hospital_appointment_detail/{id}` |
| Patients List | `ui/screens/hospital/HospitalPatientsScreen.kt` | `hospital_patients` |
| Patient Profile | `ui/screens/hospital/HospitalPatientProfileScreen.kt` | `hospital_patient_profile/{id}` |
| Tests Manager | `ui/screens/hospital/HospitalTestsScreen.kt` | `hospital_tests` |
| Inventory | `ui/screens/hospital/HospitalInventoryScreen.kt` | `hospital_inventory` |
| Add Inventory Item | `ui/screens/hospital/AddInventoryItemScreen.kt` | `add_inventory_item` |
| Analytics | `ui/screens/hospital/HospitalAnalyticsScreen.kt` | `hospital_analytics` |
| More Options | `ui/screens/hospital/HospitalMoreScreen.kt` | `hospital_more` |
| Departments | `ui/screens/hospital/HospitalDepartmentsScreen.kt` | `hospital_departments` |
| Staff Manager | `ui/screens/hospital/HospitalStaffScreen.kt` | `hospital_staff` |
| Hospital Details | `ui/screens/hospital/HospitalDetailsScreen.kt` | `hospital_details` |
| QR Scanner | `ui/screens/hospital/HospitalQrScannerScreen.kt` | `hospital_qr_scanner` |

---

## Step-by-Step: How Navigation Works

### STEP 1 — App Starts: MainActivity Creates NavController

**File:** `app/src/main/java/com/medq/app/MainActivity.kt`

```kotlin
// Lines 23–58: The single activity entry point
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()                               // Line 27: Full-screen modern layout
        val repository = (application as MedQApplication).repository  // Line 30

        setContent {
            val isDarkTheme by repository.dataStore.isDarkTheme.collectAsState(initial = false)  // Line 33
            MedQTheme(darkTheme = isDarkTheme) {
                // Global snackbar for Firebase errors (lines 36–41)
                Scaffold(...) {
                    val navController = rememberNavController()   // Line 47
                    MedQNavGraph(navController, repository)       // Line 48: Entire nav wired here
                }
            }
        }
    }
}
```

### STEP 2 — All Routes Are Defined as Sealed Objects

**File:** `app/src/main/java/com/medq/app/navigation/Screen.kt`

```kotlin
// Line 3: Type-safe route container
sealed class Screen(val route: String) {
    // Lines 5–14: Auth routes
    data object Splash       : Screen("splash")
    data object Onboarding   : Screen("onboarding")
    data object RoleSelection: Screen("role_selection")
    data object Login        : Screen("login/{role}") {
        fun createRoute(role: String) = "login/$role"    // Line 9: Dynamic route builder
    }

    // Lines 17–41: Patient routes (with parameterized helpers)
    data object DiagnosticCenterDetail : Screen("center_detail/{centerId}") {
        fun createRoute(centerId: String) = "center_detail/$centerId"  // Line 20
    }
    data object SelectDateTime : Screen("select_date_time/{centerId}/{testId}") {
        fun createRoute(centerId: String, testId: String) = "select_date_time/$centerId/$testId"  // Line 23
    }
    data object BookingConfirmation : Screen("booking_confirmation/{appointmentId}") {
        fun createRoute(appointmentId: String) = "booking_confirmation/$appointmentId"  // Line 26
    }

    // Lines 44–61: Hospital routes
    data object HospitalAppointmentDetail : Screen("hospital_appointment_detail/{appointmentId}") {
        fun createRoute(appointmentId: String) = "hospital_appointment_detail/$appointmentId"  // Line 47
    }
    data object HospitalQrScanner : Screen("hospital_qr_scanner")  // Line 61
}
```

### STEP 3 — NavHost Registers All Composables

**File:** `app/src/main/java/com/medq/app/navigation/MedQNavGraph.kt`

```kotlin
// Lines 17–398: All 37 screens registered in one NavHost
@Composable
fun MedQNavGraph(navController: NavHostController, repository: MedQRepository, modifier: Modifier) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,     // Line 24: App always starts at Splash
        modifier = modifier
    ) {
        // Line 28: Splash screen
        composable(Screen.Splash.route) {
            SplashScreen(repository, onNavigateNext = { destination ->
                navController.navigate(destination) { popUpTo(Screen.Splash.route) { inclusive = true } }
            })
        }

        // Lines 58–81: Role-parameterized Login (extracts role from URL argument)
        composable(
            route = Screen.Login.route,
            arguments = listOf(navArgument("role") { type = NavType.StringType })
        ) { backStackEntry ->
            val roleStr = backStackEntry.arguments?.getString("role") ?: "PATIENT"  // Line 62
            val role = try { UserRole.valueOf(roleStr) } catch (e: Exception) { UserRole.PATIENT }

            LoginScreen(
                role = role,
                onLoginSuccess = { userRole ->
                    val destination = when (userRole) {                 // Line 72: Role-based routing
                        UserRole.PATIENT              -> Screen.PatientHome.route
                        UserRole.HOSPITAL, UserRole.ADMIN -> Screen.HospitalHome.route
                    }
                    navController.navigate(destination) {
                        popUpTo(Screen.RoleSelection.route) { inclusive = true }  // Clear back stack
                    }
                }
            )
        }

        // Lines 109–115: Patient home — receives onNavigate lambda for internal routing
        composable(Screen.PatientHome.route) {
            PatientHomeScreen(repository, onNavigate = { route -> navController.navigate(route) })
        }

        // Lines 280–286: Hospital portal entry
        composable(Screen.HospitalHome.route) {
            HospitalDashboardScreen(repository, onNavigate = { route -> navController.navigate(route) })
        }

        // Lines 388–396: QR Scanner → goes to Appointment Detail
        composable(Screen.HospitalQrScanner.route) {
            HospitalQrScannerScreen(
                repository,
                onBack = { navController.popBackStack() },
                onViewAppointment = { id -> navController.navigate(Screen.HospitalAppointmentDetail.createRoute(id)) }
            )
        }
    }
}
```

### STEP 4 — Bottom Navigation Bar (5 Tabs Each)

**File:** `app/src/main/java/com/medq/app/ui/components/MedQBottomNav.kt`

```kotlin
// Lines 29–35: Patient bottom nav items
val PatientNavItems = listOf(
    BottomNavItem("patient_home",     "Home",     Icons.Filled.Home,         Icons.Outlined.Home),
    BottomNavItem("patient_bookings", "Bookings", Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth),
    BottomNavItem("patient_meds",     "Meds",     Icons.Filled.Medication,    Icons.Outlined.Medication),
    BottomNavItem("patient_reports",  "Reports",  Icons.Filled.Description,   Icons.Outlined.Description),
    BottomNavItem("patient_profile",  "Profile",  Icons.Filled.Person,        Icons.Outlined.Person)
)

// Lines 37–43: Hospital bottom nav items
val HospitalNavItems = listOf(
    BottomNavItem("hospital_home",         "Home",         Icons.Filled.Home, ...),
    BottomNavItem("hospital_appointments", "Appointments", Icons.Filled.CalendarMonth, ...),
    BottomNavItem("hospital_patients",     "Patients",     Icons.Filled.PeopleAlt, ...),
    BottomNavItem("hospital_tests",        "Tests",        Icons.Filled.MedicalServices, ...),
    BottomNavItem("hospital_more",         "More",         Icons.Filled.GridView, ...)
)

// Lines 66–93: Rendering — each tab is a Column(Icon + Text) with clickable
for (item in items) {
    val isSelected = currentRoute == item.route         // Line 67
    val tint = if (isSelected) BlueAccent else Slate400 // Line 69: Blue = selected, grey = inactive
    Column(modifier = Modifier.clickable { onNavigate(item.route) }) {
        Icon(imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon, tint = tint)
        Text(text = item.label, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
    }
}
```

---

# Task 2 — Local DB & Firebase

## Overview

MedQ uses a **dual-storage strategy**:
- **Room (SQLite)** — offline/local/demo data, fast startup, available without login
- **Firebase Firestore** — real-time cloud persistence for authenticated users
- **Firebase Auth** — secure email/password authentication
- **Firebase Storage** — prescription image uploads
- **DataStore Preferences** — lightweight key-value for session/settings

The `MedQRepository` acts as the **single data source** and transparently routes reads/writes to either Room or Firestore based on authentication state.

---

## LOCAL DB (Room) — Step by Step

### STEP 1 — Data Models (Entities)

**File:** `app/src/main/java/com/medq/app/data/model/Models.kt`

Every Room table is defined as a `@Entity` data class. There are **11 entities total**:

```kotlin
// Lines 12–25: User entity — stores patient and hospital admin profiles
@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: String,
    val name: String, val email: String, val phone: String, val role: UserRole,
    val address: String, val bloodGroup: String, val allergies: String,
    val chronicConditions: String, val age: Int, val gender: String
)

// Lines 27–47: DiagnosticCenter — clinic/lab info + GPS coordinates
@Entity(tableName = "diagnostic_centers")
data class DiagnosticCenter(
    @PrimaryKey val id: String, val name: String, val address: String,
    val latitude: Double, val longitude: Double, val rating: Double, ...
)

// Lines 49–60: DiagnosticTest — available tests at each center
// Lines 71–91: Appointment — full booking record with QR payload
// Lines 93–107: Medicine — patient medication with prescriptionStoragePath (added in migration v2->v3)
// Lines 116–126: MedicineDose — individual dose tracking with DoseStatus enum
// Lines 128–143: Report — lab report with findings, impression, pdfFilePath
// Lines 150–163: InventoryItem — hospital supply stock with auto-computed status
// Lines 165–172: Department — hospital department with headDoctor
// Lines 180–189: StaffMember — staff records with StaffStatus enum
// Lines 198–207: NotificationItem — in-app notification with actionTarget for navigation
```

### STEP 2 — Room Database Singleton

**File:** `app/src/main/java/com/medq/app/data/local/MedQDatabase.kt`

```kotlin
// Lines 11–27: @Database annotation registers ALL 11 entities, version = 3
@Database(
    entities = [User::class, DiagnosticCenter::class, DiagnosticTest::class,
                Appointment::class, Medicine::class, MedicineDose::class,
                Report::class, InventoryItem::class, Department::class,
                StaffMember::class, NotificationItem::class],
    version = 3, exportSchema = false
)
abstract class MedQDatabase : RoomDatabase() {
    // Lines 29–36: 8 DAO accessor methods
    abstract fun userDao(): UserDao
    abstract fun diagnosticDao(): DiagnosticDao
    abstract fun appointmentDao(): AppointmentDao
    abstract fun medicineDao(): MedicineDao
    abstract fun reportDao(): ReportDao
    abstract fun inventoryDao(): InventoryDao
    abstract fun hospitalAdminDao(): HospitalAdminDao
    abstract fun notificationDao(): NotificationDao
}

// Lines 42–46: Migration v2 -> v3 (adds prescriptionStoragePath column)
private val MIGRATION_2_3 = object : Migration(2, 3) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("ALTER TABLE medicines ADD COLUMN prescriptionStoragePath TEXT")
    }
}

// Lines 48–60: Thread-safe singleton constructor
fun getDatabase(context: Context): MedQDatabase {
    return INSTANCE ?: synchronized(this) {
        Room.databaseBuilder(context.applicationContext, MedQDatabase::class.java, "medq_database")
            .addMigrations(MIGRATION_2_3).fallbackToDestructiveMigration().build()
    }
}
```

### STEP 3 — Data Access Objects (DAOs)

**File:** `app/src/main/java/com/medq/app/data/local/Daos.kt`

**7 DAOs, 231 lines of SQL queries:**

```kotlin
// UserDao (lines 7–23)
@Query("SELECT * FROM users WHERE email = :email LIMIT 1")
suspend fun getUserByEmail(email: String): User?

@Query("SELECT * FROM users WHERE role = 'PATIENT'")
fun getAllPatients(): Flow<List<User>>   // Flow = live updates whenever data changes

// AppointmentDao (lines 64–92)
@Query("UPDATE appointments SET status = :newStatus WHERE id = :id")
suspend fun updateStatus(id: String, newStatus: AppointmentStatus)

@Query("UPDATE appointments SET date = :newDate, timeSlot = :newTime WHERE id = :id")
suspend fun rescheduleAppointment(id: String, newDate: String, newTime: String)

// MedicineDao (lines 94–131)
@Query("SELECT * FROM medicine_doses WHERE date = :date")
fun getDosesForDate(date: String): Flow<List<MedicineDose>>   // Calendar dose view

@Query("UPDATE medicine_doses SET status = :status WHERE id = :doseId")
suspend fun updateDoseStatus(doseId: String, status: DoseStatus)  // Mark dose taken/missed

@Query("UPDATE medicines SET isTakenToday = :taken WHERE id = :medicineId")
suspend fun setMedicineTakenToday(medicineId: String, taken: Boolean)

// InventoryDao (lines 154–176)
@Query("UPDATE inventory_items SET quantity = :quantity WHERE id = :id")
suspend fun updateQuantity(id: String, quantity: Int)

// NotificationDao (lines 217–230)
@Query("UPDATE notifications SET isRead = 1 WHERE id = :id")
suspend fun markAsRead(id: String)
```

### STEP 4 — DataStore Preferences (Session & Settings)

**File:** `app/src/main/java/com/medq/app/data/local/DataStoreManager.kt`

```kotlin
// Lines 15–24: All stored preference keys
companion object {
    val ONBOARDING_COMPLETED  = booleanPreferencesKey("onboarding_completed")
    val CURRENT_USER_ID       = stringPreferencesKey("current_user_id")
    val CURRENT_USER_ROLE     = stringPreferencesKey("current_user_role")
    val DARK_THEME            = booleanPreferencesKey("dark_theme")
    val APPOINTMENT_REMINDERS = booleanPreferencesKey("appointment_reminders")
    val MEDICINE_REMINDERS    = booleanPreferencesKey("medicine_reminders")
    val REPORT_NOTIFICATIONS  = booleanPreferencesKey("report_notifications")
    val APP_LANGUAGE          = stringPreferencesKey("app_language")
}

// Lines 44–49: Save login session (called after successful login/signup)
suspend fun saveUserSession(userId: String, role: String) {
    context.dataStore.edit { prefs ->
        prefs[CURRENT_USER_ID]   = userId
        prefs[CURRENT_USER_ROLE] = role
    }
}

// Lines 51–56: Clear on logout
suspend fun clearUserSession() {
    context.dataStore.edit { prefs ->
        prefs.remove(CURRENT_USER_ID)
        prefs.remove(CURRENT_USER_ROLE)
    }
}

// Lines 58–60: Dark theme — read reactively by MainActivity.kt (line 33)
val isDarkTheme: Flow<Boolean> = context.dataStore.data.map { prefs -> prefs[DARK_THEME] ?: false }
```

### STEP 5 — Sample Data Seeder

**File:** `app/src/main/java/com/medq/app/data/repository/SampleDataSeeder.kt`

```kotlin
// Called from MedQRepository.ensureInitialized() (line 37) when Room is empty
// Seeds demo data:
//   - Patient: Aarav Shah (ID: P00124)
//   - Hospital Admin (ID: H001)
//   - 6 diagnostic centres (HarborView, Medlife, SRL, etc.)
//   - Tests: MRI Brain, CT Scan, X-Ray, Ultrasound per centre
//   - 3 appointments with various statuses
//   - 4 medicines with dose records
//   - 2 lab reports
//   - Inventory items, departments, staff members
//   - 4 notifications
```

---

## FIREBASE — Step by Step

### STEP 1 — App Initialization

**File:** `app/src/main/java/com/medq/app/MedQApplication.kt`

```kotlin
// Lines 14–22: Firebase initialized FIRST before any other service
override fun onCreate() {
    super.onCreate()
    Firebase.initialize(this)                     // Line 18: Must be called first
    NotificationHelper.createNotificationChannels(this)
    repository = MedQRepository.getInstance(this)
}
```

**Config file:** `app/google-services.json` — Firebase project credentials (package_name, project_id, api_key)

### STEP 2 — Firebase Authentication

**File:** `app/src/main/java/com/medq/app/data/remote/FirebaseAuthManager.kt`

```kotlin
// Line 15: Singleton — one auth manager for entire app
object FirebaseAuthManager {
    private val auth: FirebaseAuth get() = Firebase.auth

    val isLoggedIn: Boolean get() = auth.currentUser != null  // Line 23: Guards all Firestore calls

    // Lines 29–32: Email + Password sign-in
    suspend fun signIn(email: String, password: String): FirebaseUser {
        val result = auth.signInWithEmailAndPassword(email, password).await()
        return result.user ?: error("Firebase sign-in succeeded but user is null")
    }

    // Lines 38–47: Register new account with display name
    suspend fun signUp(email: String, password: String, displayName: String): FirebaseUser {
        val result = auth.createUserWithEmailAndPassword(email, password).await()
        val user = result.user!!
        user.updateProfile(UserProfileChangeRequest.Builder().setDisplayName(displayName).build()).await()
        return user
    }

    // Lines 52–54: Password reset email
    suspend fun sendPasswordResetEmail(email: String) { auth.sendPasswordResetEmail(email).await() }

    fun signOut() { auth.signOut() }                          // Line 60

    val currentUid: String? get() = auth.currentUser?.uid    // Line 67: UID used as Firestore document key
}
```

### STEP 3 — Firestore Data Source (Cloud Database)

**File:** `app/src/main/java/com/medq/app/data/remote/FirestoreDataSource.kt`

**Live Listener Pattern — Real-time Flows (lines 20–39):**
```kotlin
// Converts Firestore snapshot listeners into Kotlin Flows
private fun <T> observe(query: Query, decode: (Map<String, Any?>) -> T): Flow<List<T>> = callbackFlow {
    val listener = query.addSnapshotListener { snapshot, error ->
        if (error != null) { FirebaseErrorNotifier.report("Firestore", error); close(); return }
        trySend(snapshot.documents.mapNotNull { it.data?.let(decode) })  // Line 36: Decode & emit
    }
    awaitClose { listener.remove() }   // Line 38: Remove listener when Flow is cancelled
}
```

**Key Firestore Collections and Operations:**

```kotlin
// USERS (lines 41–54)
suspend fun saveUser(user: User, uid: String) { db.collection("users").document(uid).set(user.toFirestore()).await() }
suspend fun getUserByEmail(email: String): User? {
    return db.collection("users").whereEqualTo("email", email).limit(1).get().await()
           .documents.firstOrNull()?.data?.toUser()
}
fun getAllPatients(): Flow<List<User>> = observe(db.collection("users").whereEqualTo("role", "PATIENT")) { it.toUser() }

// APPOINTMENTS (lines 56–93) — Atomic batch write for booking + notification
suspend fun saveBookingAndNotification(appointment: Appointment, notification: NotificationItem, userId: String) {
    val batch = db.batch()
    batch.set(db.collection("appointments").document(appointment.id), appointment.toFirestore())
    batch.set(db.collection("notifications").document(notification.id), notification.toFirestore(userId))
    batch.commit().await()   // Line 67: Both succeed or neither does (atomicity)
}
fun getAppointmentsForPatient(patientId: String): Flow<List<Appointment>> =
    observe(db.collection("appointments").whereEqualTo("patientId", patientId)) { it.toAppointment() }

// MEDICINES + DOSES (lines 95–131) — Scoped per patientId
fun getMedicinesForPatient(patientId: String): Flow<List<Medicine>> =
    observe(db.collection("medicines").whereEqualTo("patientId", patientId)) { it.toMedicine() }
fun getDosesForDate(date: String, patientId: String): Flow<List<MedicineDose>> =
    observe(db.collection("medicine_doses").whereEqualTo("date", date).whereEqualTo("patientId", patientId)) { ... }

// NOTIFICATIONS (lines 146–156) — User-scoped
fun getNotificationsForUser(userId: String): Flow<List<NotificationItem>> =
    observe(db.collection("notifications").whereEqualTo("userId", userId)) { it.toNotification() }

// SERIALIZATION (lines 245–408)
// Every entity has a .toFirestore() extension that converts to Map<String, Any?>
// Every Map<String, Any?> has a .toEntity() extension to reconstruct the domain object
private fun User.toFirestore() = mapOf("id" to id, "name" to name, "email" to email, "role" to role.name, ...)
private fun Map<String, Any?>.toUser() = User(id = string("id"), name = string("name"), ...)
```

### STEP 4 — Repository Routes Between Room & Firestore

**File:** `app/src/main/java/com/medq/app/data/repository/MedQRepository.kt`

```kotlin
// THE DUAL-STORAGE PATTERN (repeated for every data type):
// Lines 147–148: Firestore if authenticated, Room otherwise
fun getAllCenters(): Flow<List<DiagnosticCenter>> =
    if (FirebaseAuthManager.isLoggedIn) FirestoreDataSource.getAllCenters()
    else db.diagnosticDao().getAllCenters()

// Lines 233–280: Booking = creates appointment + notification in one atomic Firestore transaction
suspend fun bookAppointment(patient, center, test, date, timeSlot): Appointment {
    val bookingRef = "MQT" + (100000..999999).random().toString()  // Line 244: e.g. "MQT473920"
    val apt = Appointment(
        id = "apt_" + UUID.randomUUID().toString().take(8),
        bookingReference = bookingRef, patientId = patient.id,
        status = AppointmentStatus.CONFIRMED,
        paymentStatus = "Paid (Rs.${test.price.toInt()})", amount = test.price
    )
    val notification = NotificationItem(id = "notif_" + System.currentTimeMillis(), ...)
    if (FirebaseAuthManager.isLoggedIn) {
        FirestoreDataSource.saveBookingAndNotification(apt, notification, authenticatedUid)  // Line 274
    }
    db.appointmentDao().insertAppointment(apt)         // Line 276: Also saved locally
    db.notificationDao().insertNotification(notification)
    return apt
}

// Lines 300–334: addMedicine() handles prescription image upload
suspend fun addMedicine(medicine: Medicine, prescriptionUri: Uri? = null) {
    if (uid != null && prescriptionUri != null) {
        uploadedPath = FirebaseStorageDataSource.uploadPrescription(uid, medicine.id, prescriptionUri) // Line 317
        medicineToSave = ownedMedicine.copy(prescriptionStoragePath = uploadedPath)
    }
    FirestoreDataSource.saveMedicineAndDose(medicineToSave, dose1, uid)  // Line 321
    db.medicineDao().insertMedicine(medicineToSave)   // Line 333: Local backup
}
```

### STEP 5 — Firebase Cloud Messaging (Push Notifications)

**File:** `app/src/main/java/com/medq/app/util/MedQFirebaseMessagingService.kt`

```kotlin
// Handles FCM token refresh + incoming push messages
// Creates system notifications via NotificationHelper
// Stores notification record in Room for in-app notification centre
```

**File:** `app/src/main/java/com/medq/app/util/NotificationHelper.kt`

```kotlin
// createNotificationChannels(): Creates 4 Android channels:
//   APPOINTMENT_CHANNEL, MEDICINE_CHANNEL, REPORT_CHANNEL, GENERAL_CHANNEL
// showNotification(): Posts system notification with PendingIntent to open correct screen
```

---

# Task 3 — Multimedia (PDF Download) & Google Maps

## Overview

MedQ supports two PDF document types generated natively using Android's `PdfDocument` API (zero external library dependency):
1. **Medical Report PDF** — Clinical findings, impressions, doctor signature
2. **Booking Receipt PDF** — Appointment details, patient info, embedded QR code ticket

Google Maps integration provides an **interactive map** in the Diagnostic Centres screen with custom healthcare styling, live marker placement, and real-time location detection via Google Places API.

---

## PDF FEATURE — Step by Step

### STEP 1 — Report PDF Generation

**File:** `app/src/main/java/com/medq/app/util/PdfReportGenerator.kt`

```kotlin
object PdfReportGenerator {

    // Lines 17–144: Generate A4 report PDF
    fun generateAndSavePdf(context: Context, report: Report): File {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()  // A4 in points (595x842)
        val page = pdfDocument.startPage(pageInfo)
        val canvas = page.canvas
        val paint = Paint().apply { isAntiAlias = true }

        // Lines 28–29: Navy header rectangle (#0F2C59)
        paint.color = Color.parseColor("#0F2C59")
        canvas.drawRect(0f, 0f, 595f, 90f, paint)

        // Lines 31–35: Hospital name in white bold — report.centerName
        paint.color = Color.WHITE; paint.textSize = 20f; paint.typeface = BOLD
        canvas.drawText(report.centerName, 40f, 45f, paint)

        // Lines 53–63: Patient info box — name, ID, date, test name
        canvas.drawText("Patient Name: ${report.patientName}", 55f, 175f, paint)
        canvas.drawText("Patient ID: ${report.patientId}", 55f, 195f, paint)
        canvas.drawText("Test: ${report.testName}", 340f, 195f, paint)

        // Lines 66–92: Clinical Findings with word-wrap algorithm
        val findingsWords = report.findings.split(" ")
        for (word in findingsWords) {
            if (paint.measureText(line.toString() + word) < 500f) { line.append(word) }
            else { canvas.drawText(line, 40f, y, paint); y += 16f; line = "$word " }
        }

        // Lines 94–105: Impression section
        canvas.drawText("IMPRESSION", 40f, y, paint)
        canvas.drawText(report.impression, 40f, y + 20f, paint)

        // Lines 107–118: Doctor notes + recommendation
        canvas.drawText(report.doctorNotes, 40f, y, paint)

        // Lines 120–132: Footer — divider line + radiologist signature + record ID
        canvas.drawLine(40f, 740f, 555f, 740f, paint)
        canvas.drawText(report.radiologistName, 360f, 770f, paint)  // Right-aligned signature
        canvas.drawText("MedQ Health Record ID: ${report.id}", 40f, 785f, paint)

        pdfDocument.finishPage(page)

        // Lines 136–144: Write to app cache directory
        val reportsDir = File(context.cacheDir, "reports").apply { mkdirs() }
        val file = File(reportsDir, "${report.testName.replace(" ", "_")}_${report.patientId}.pdf")
        pdfDocument.writeTo(FileOutputStream(file))
        pdfDocument.close()
        return file
    }

    // Lines 147–159: Share PDF via Android system share sheet
    fun sharePdf(context: Context, file: File) {
        val uri = FileProvider.getUriForFile(context, "com.medq.app.fileprovider", file)
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(shareIntent, "Share Medical Report"))
    }
}
```

### STEP 2 — Report PDF Triggered from Screen

**File:** `app/src/main/java/com/medq/app/ui/screens/patient/ReportDetailScreen.kt`

```kotlin
// Lines 69–79: Download PDF button
MedQPrimaryButton(
    text = "Download PDF",
    icon = Icons.Filled.Download,
    onClick = {
        scope.launch {
            val file = PdfReportGenerator.generateAndSavePdf(context, currentReport)  // Line 74
            Toast.makeText(context, "PDF saved to ${file.name}", Toast.LENGTH_LONG).show()
        }
    }
)

// Lines 81–91: Share button — generates PDF then opens share sheet
MedQSecondaryButton(
    text = "Share",
    onClick = {
        scope.launch {
            val file = PdfReportGenerator.generateAndSavePdf(context, currentReport)
            PdfReportGenerator.sharePdf(context, file)  // Line 87
        }
    }
)
```

### STEP 3 — Booking Receipt PDF (with QR Code Embedded)

**File:** `app/src/main/java/com/medq/app/util/PdfBookingReceiptGenerator.kt`

```kotlin
object PdfBookingReceiptGenerator {

    // Lines 19–218: Full A4 booking receipt PDF with embedded QR ticket
    fun generateAndSaveReceipt(context: Context, appointment: Appointment): File {
        // Lines 30–42: Navy header (#0F2C59) with "MedQ Health" branding
        // Lines 54–75: Booking reference banner (#1E40AF) + payment status in green
        canvas.drawText(appointment.bookingReference, 55f, 202f, paint)  // Line 65: e.g. "MQT473920"
        canvas.drawText("PAID (Rs.${appointment.amount})", 340f, 202f, paint)  // Line 74: Green text

        // Lines 77–138: Patient details + test/appointment details grid

        // Lines 141–169: QR Code ticket embedded in PDF
        val qrBitmap = QrCodeGenerator.generateQrBitmap(appointment.qrCodePayload, 120)  // Line 147
        canvas.drawBitmap(qrBitmap, 60f, y + 15f, null)                                  // Line 149
        canvas.drawText("CHECK-IN QR TICKET", 200f, y + 35f, paint)
        canvas.drawText("Scan this QR code at the clinic reception scanner", 200f, y + 55f, paint)

        // Lines 183–194: 5 patient instructions
        val instructions = listOf(
            "1. Please arrive at least 15 minutes prior to your scheduled time slot.",
            "2. Carry a valid government photo ID (Aadhaar, Passport, Driving License).",
            "3. If fasting is required for your test, refrain from food intake 8-10 hours prior.",
            "4. Show this receipt or the QR ticket code on your smartphone at reception.",
            "5. For cancellations, notify via MedQ App at least 2 hours in advance."
        )

        // Lines 196–204: Footer with digital verification stamp + appointment.id

        // Lines 209–216: Save to cache/receipts/
        val receiptsDir = File(context.cacheDir, "receipts").apply { mkdirs() }
        val fileName = "MedQ_Receipt_${appointment.bookingReference}.pdf"
        val file = File(receiptsDir, fileName)
        pdfDocument.writeTo(FileOutputStream(file))
        return file
    }

    // Lines 220–235: viewReceiptPdf() — Opens PDF in device's PDF viewer app
    fun viewReceiptPdf(context: Context, file: File) {
        val uri = FileProvider.getUriForFile(context, "com.medq.app.fileprovider", file)
        val viewIntent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/pdf")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(Intent.createChooser(viewIntent, "Open Booking Receipt"))
    }

    // Lines 238–255: shareReceiptPdf() — Android share sheet
}
```

### STEP 4 — Receipt PDF Triggered from Booking Confirmation Screen

**File:** `app/src/main/java/com/medq/app/ui/screens/patient/BookingConfirmationScreen.kt`

```kotlin
// Lines 218–228: Download receipt button
MedQPrimaryButton(
    text = "Download PDF Receipt",
    icon = Icons.Filled.Download,
    onClick = {
        scope.launch {
            val file = PdfBookingReceiptGenerator.generateAndSaveReceipt(context, currentApt)  // Line 223
            Toast.makeText(context, "Receipt downloaded: ${file.name}", Toast.LENGTH_LONG).show()
            PdfBookingReceiptGenerator.viewReceiptPdf(context, file)  // Line 225: Opens PDF viewer
        }
    }
)

// Lines 236–246: Share receipt
// Lines 248–254: Add to Calendar (CalendarHelper.addAppointmentToCalendar)
```

### STEP 5 — FileProvider (Required for Secure PDF Sharing)

**File:** `app/src/main/AndroidManifest.xml`

```xml
<!-- Lines 35–43: FileProvider declared to share PDFs without exposing internal file paths -->
<provider
    android:name="androidx.core.content.FileProvider"
    android:authorities="com.medq.app.fileprovider"
    android:exported="false"
    android:grantUriPermissions="true">
    <meta-data
        android:name="android.support.FILE_PROVIDER_PATHS"
        android:resource="@xml/file_paths" />
</provider>
```

### STEP 6 — QR Code Generation

**File:** `app/src/main/java/com/medq/app/util/QrCodeGenerator.kt`

```kotlin
// Generates a Bitmap QR code from a booking reference string
// Used in:
//   BookingConfirmationScreen.kt (line 57) — displayed on screen as image
//   PdfBookingReceiptGenerator.kt (line 147) — embedded inside the PDF
//   HospitalQrScannerScreen.kt — scanned at hospital reception
object QrCodeGenerator {
    fun generateQrBitmap(content: String, size: Int = 200): Bitmap?
}
```

---

## GOOGLE MAPS — Step by Step

### STEP 1 — Maps API Key Setup

**File:** `app/src/main/AndroidManifest.xml`

```xml
<!-- Lines 31–33: Google Maps API key injected from local.properties at build time -->
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="${MAPS_API_KEY}" />
```

**Required in** `app/local.properties`:
```
MAPS_API_KEY=YOUR_GOOGLE_MAPS_KEY_HERE
GEMINI_API_KEY=YOUR_GEMINI_KEY_HERE
```

**Permissions in Manifest (lines 8–9):**
```xml
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
```

### STEP 2 — Custom Healthcare Map Styling

**File:** `app/src/main/java/com/medq/app/ui/screens/patient/DiagnosticCentersScreen.kt`

```kotlin
// Lines 53–64: Custom JSON map style — MedQ blue & white healthcare theme
private const val HEALTHCARE_MAP_STYLE = """
[
  {"featureType": "water",      "elementType": "geometry", "stylers": [{"color": "#cce1ff"}]},
  {"featureType": "landscape",  "elementType": "geometry", "stylers": [{"color": "#f4f8fd"}]},
  {"featureType": "road",       "elementType": "geometry", "stylers": [{"color": "#ffffff"}]},
  {"featureType": "road.highway","elementType": "geometry","stylers": [{"color": "#e0ecff"}]},
  {"featureType": "poi",        "elementType": "all",      "stylers": [{"visibility": "off"}]},
  {"featureType": "poi.medical","elementType": "all",      "stylers": [{"visibility": "on"}]},
  {"featureType": "poi.medical","elementType": "geometry.fill","stylers": [{"color": "#dbeafe"}]},
  {"featureType": "transit",    "elementType": "all",      "stylers": [{"visibility": "off"}]}
]
"""
// Shows only medical POIs (blue-tinted), hides all transit/retail clutter
```

### STEP 3 — Location Permission Request

**File:** `DiagnosticCentersScreen.kt` (lines 92–133)

```kotlin
// Lines 92–99: Check current location permission
var hasLocationPermission by remember {
    mutableStateOf(ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION)
                   == PackageManager.PERMISSION_GRANTED)
}

// Lines 101–103: Fused location provider for precise GPS
val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

// Lines 105–120: Permission launcher — pops Android system permission dialog
val locationPermissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestMultiplePermissions()
) { permissions ->
    if (permissions[ACCESS_FINE_LOCATION] == true || permissions[ACCESS_COARSE_LOCATION] == true) {
        hasLocationPermission = true
        fusedLocationClient.lastLocation.addOnSuccessListener { loc -> userLocation = loc }
    }
}

// Lines 123–133: Auto-fetch last known location once permission granted
LaunchedEffect(hasLocationPermission) {
    if (hasLocationPermission) {
        fusedLocationClient.lastLocation.addOnSuccessListener { loc -> if (loc != null) userLocation = loc }
    }
}
```

### STEP 4 — Live Google Places API Search

**File:** `app/src/main/java/com/medq/app/data/remote/GooglePlacesService.kt`

```kotlin
class GooglePlacesService {
    val apiKey: String = BuildConfig.MAPS_API_KEY
    fun isConfigured(): Boolean = apiKey.isNotBlank() && !apiKey.contains("YOUR_API_KEY")

    // Lines 25–199: Discover real nearby diagnostic centres via Places Text Search v1
    suspend fun searchNearbyDiagnosticCentres(query: String, userLocation: Location?, categoryFilter: String): PlacesResult {
        // Line 35: Google Places New API endpoint
        val endpoint = URL("https://places.googleapis.com/v1/places:searchText")

        // Lines 41–46: Required headers including field mask for selective field fetching
        setRequestProperty("X-Goog-Api-Key", apiKey)
        setRequestProperty("X-Goog-FieldMask",
            "places.id,places.displayName,places.formattedAddress," +
            "places.location,places.rating,places.userRatingCount,places.photos,places.nationalPhoneNumber")

        // Lines 49–54: Smart query building
        val effectiveQuery = when {
            query.isNotBlank() && categoryFilter != "All" -> "$query $categoryFilter diagnostic centre laboratory"
            query.isNotBlank() -> "$query diagnostic centre laboratory hospital"
            else -> "diagnostic centre laboratory hospital"
        }

        // Lines 56–71: Location bias — search within 15km radius of user/default Mumbai coords
        val requestJson = JSONObject().apply {
            put("textQuery", effectiveQuery)
            put("pageSize", 10)
            put("locationBias", JSONObject().put("circle", JSONObject().apply {
                put("center", JSONObject().put("latitude", lat).put("longitude", lng))
                put("radius", 15000.0)
            }))
        }

        // Lines 93–183: Parse JSON response
        for (i in 0 until placesArray.length()) {
            // Extract: id, name, address, lat/lng, rating, reviewsCount, phone
            // Lines 108–124: Type filtering — only hospital/lab/health/pharmacy types
            val allowedTypes = setOf("hospital", "medical_lab", "health", "doctor", "pharmacy")

            // Lines 128–136: Calculate distance from user using Location.distanceBetween()
            val distanceKm = Location.distanceBetween(userLat, userLng, lat, lng, result)
                             .let { Math.round((result[0] / 1000.0) * 10.0) / 10.0 }

            // Lines 138–154: Extract Google Places photo URL
            val photoUrl = "https://places.googleapis.com/v1/$photoName/media?key=$apiKey&maxWidthPx=600"

            centers.add(DiagnosticCenter(id, name, address, distanceKm, rating, ..., isLiveResult = true))
        }
        centers.sortBy { it.distanceKm }  // Line 186: Nearest first
        return PlacesResult.Success(centers)
    }
}
```

### STEP 5 — Map Rendering with Markers

**File:** `DiagnosticCentersScreen.kt` (lines 200–411)

```kotlin
// Lines 201–220: Map configuration
val mapProperties = remember(hasLocationPermission) {
    MapProperties(
        isMyLocationEnabled = hasLocationPermission,
        mapType = MapType.NORMAL,
        mapStyleOptions = MapStyleOptions(HEALTHCARE_MAP_STYLE)  // Custom blue healthcare style
    )
}

// Lines 255–291: GoogleMap composable with Markers for every centre
GoogleMap(cameraPositionState = cameraPositionState, properties = mapProperties) {
    filteredCenters.forEach { center ->
        val isSelected = center.id == currentlySelectedCenter?.id
        Marker(
            state = rememberMarkerState(position = LatLng(center.latitude, center.longitude)),
            title = center.name,
            snippet = "${center.rating}* * ${center.distanceKm} km",
            icon = if (isSelected)
                BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)  // Selected = Azure
            else
                BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE),  // Normal = Blue
            onClick = {
                selectedCenterId = center.id
                cameraPositionState.animate(CameraUpdateFactory.newLatLng(markerPosition))
                listState.animateScrollToItem(indexInList + 3)  // Sync list scroll to marker
                true
            }
        )
    }
}

// Lines 182–198: Auto-fit camera to show all markers
LaunchedEffect(filteredCenters.size) {
    if (filteredCenters.size > 1) {
        val builder = LatLngBounds.builder()
        filteredCenters.forEach { builder.include(LatLng(it.latitude, it.longitude)) }
        cameraPositionState.animate(CameraUpdateFactory.newLatLngBounds(bounds, 80))
    }
}

// Lines 334–377: Floating "Locate Me" button — triggers location fetch + camera pan
// Lines 380–408: Bottom status chip — shows "Live Places" or "Offline Catalog"
```

### STEP 6 — Merge Live & Offline Centre Data

**File:** `DiagnosticCentersScreen.kt` (lines 136–173)

```kotlin
// Lines 136–151: LaunchedEffect triggers Google Places search on query change
LaunchedEffect(searchQuery, selectedCategory) {
    if (searchQuery.isNotBlank() && placesService.isConfigured()) {
        isSearchingPlaces = true
        val result = placesService.searchNearbyDiagnosticCentres(query, userLocation, selectedCategory)
        isSearchingPlaces = false
        if (result is PlacesResult.Success) livePlacesResults = result.centers
    } else { livePlacesResults = emptyList() }
}

// Lines 156–160: Merge — live results appended without duplicating Room centres
val allAvailableCenters = remember(centers, livePlacesResults) {
    val existingIds = centers.map { it.id }.toSet()
    val uniqueLive = livePlacesResults.filter { it.id !in existingIds }
    centers + uniqueLive                  // Offline catalog + Live Google Places results
}
```

---

# Task 4 — AIML: Chatbot (Gemini AI)

## Overview

MedQ features a **Gemini AI-powered conversational health assistant** called "Ask MedQ". It uses the **Gemini REST API** directly via `HttpURLConnection` (no third-party SDK) with a carefully crafted system instruction to keep responses medically responsible. The chatbot maintains full multi-turn conversation history, supports quick-prompt suggestion chips, auto-scrolls to the latest message, and handles all error cases as graceful bot messages.

---

### STEP 1 — API Key Configuration

**File:** `app/local.properties`
```
GEMINI_API_KEY=YOUR_GEMINI_API_KEY_HERE
```

**File:** `app/build.gradle.kts`
```kotlin
// API key exposed to code via BuildConfig at compile time
buildConfigField("String", "GEMINI_API_KEY", "\"${localProperties["GEMINI_API_KEY"] ?: ""}\"")
```

### STEP 2 — Gemini Chat Service (AI Backend Client)

**File:** `app/src/main/java/com/medq/app/data/remote/GeminiChatService.kt`

```kotlin
// Lines 12–15: One turn in a Gemini conversation
data class GeminiChatTurn(val role: String, val text: String)  // role = "user" or "model"

// Lines 17–21: Typed exception enabling automatic model fallback
class GeminiApiException(
    message: String,
    val isTemporaryOverload: Boolean = false,  // true triggers FALLBACK_MODEL retry
    cause: Throwable? = null
) : Exception(message, cause)

object GeminiChatService {
    private const val MODEL          = "gemini-3.8-flash"          // Line 24: Primary model
    private const val FALLBACK_MODEL = "gemini-3.5-flash"          // Line 25: Auto-fallback
    private const val ENDPOINT       = "https://generativelanguage.googleapis.com/v1beta/models/%s:generateContent"

    // Lines 28–35: Medical safety system instruction baked into EVERY API call
    private const val MEDICAL_INSTRUCTIONS =
        "You are MedQ, a general health information assistant. Do not diagnose, prescribe, " +
        "or tell users to start, stop, or change medication. Do not claim access to the " +
        "user's reports, medicines, bookings, or other app data unless they provide it " +
        "in this conversation. Encourage users to consult a qualified healthcare " +
        "professional for personal medical decisions. For possible emergencies, tell " +
        "the user to contact local emergency services or seek urgent medical care. " +
        "Give clear, concise, cautious answers."

    // Lines 37–50: Entry point — primary model with automatic overload fallback
    suspend fun generateReply(history: List<GeminiChatTurn>): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY.takeIf(String::isNotBlank)
            ?: throw GeminiApiException("Gemini API key is not configured.")
        try {
            requestReply(apiKey, MODEL, history)
        } catch (exception: GeminiApiException) {
            if (!exception.isTemporaryOverload) throw exception
            requestReply(apiKey, FALLBACK_MODEL, history)  // Line 48: Retry with fallback
        }
    }

    // Lines 52–151: HTTP POST to Gemini REST API
    private fun requestReply(apiKey: String, model: String, history: List<GeminiChatTurn>): String {

        // Lines 57–85: Build JSON request body
        val requestBody = JSONObject()
            .put("systemInstruction",                              // Medical safety instruction
                JSONObject().put("parts", JSONArray().put(JSONObject().put("text", MEDICAL_INSTRUCTIONS))))
            .put("contents",                                       // Conversation history
                JSONArray().apply {
                    history.forEach { turn ->
                        put(JSONObject().put("role", turn.role)
                                       .put("parts", JSONArray().put(JSONObject().put("text", turn.text))))
                    }
                })
            .put("generationConfig",
                JSONObject()
                    .put("temperature", 0.5)                       // Line 83: Balanced, not hallucination-prone
                    .put("maxOutputTokens", 768))                  // Line 84: Concise responses

        // Lines 87–94: HTTP connection setup with Gemini API key header
        val connection = URL(ENDPOINT.format(model)).openConnection() as HttpURLConnection
        connection.requestMethod = "POST"
        connection.connectTimeout = 15_000
        connection.readTimeout = 30_000
        connection.setRequestProperty("Content-Type", "application/json; charset=utf-8")
        connection.setRequestProperty("x-goog-api-key", apiKey)

        // Lines 109–124: Overload detection for fallback logic
        val isTemporaryOverload = statusCode == HTTP_UNAVAILABLE ||
                                  apiStatus == "UNAVAILABLE" ||
                                  apiMessage?.contains("overloaded", ignoreCase = true) == true

        // Lines 127–144: Parse response — extract text from candidates[0].content.parts
        val parts = response.optJSONArray("candidates")?.optJSONObject(0)
                            ?.optJSONObject("content")?.optJSONArray("parts")
        val reply = buildString {
            for (index in 0 until parts.length()) {
                val text = parts.optJSONObject(index)?.optString("text").orEmpty()
                if (text.isNotBlank()) { if (isNotEmpty()) append('\n'); append(text) }
            }
        }
        return reply.takeIf(String::isNotBlank)
            ?: throw GeminiApiException("Gemini returned an empty answer. Please try again.")
    }
}
```

### STEP 3 — Chat Screen State Setup

**File:** `app/src/main/java/com/medq/app/ui/screens/patient/AskMedQScreen.kt`

```kotlin
// Lines 34–39: Two separate message lists (UI display vs API history)
data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val isUser: Boolean,  // true = right-aligned navy; false = left-aligned white + robot icon
    val timestamp: String = "Now"
)

// Lines 46–65: Screen state initialization
@Composable
fun AskMedQScreen(onBack: () -> Unit, onNavigate: (String) -> Unit) {
    val messages = remember { mutableStateListOf(
        ChatMessage(text = "Hi! I'm MedQ, your health assistant. How can I help you today?", isUser = false)
    )}
    val conversationHistory = remember { mutableStateListOf<GeminiChatTurn>() }  // Line 54: Full API history
    var inputText by remember { mutableStateOf("") }
    var isSending by remember { mutableStateOf(false) }     // Locks input while API call is in-flight
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    // Lines 60–65: Quick suggestion chips
    val suggestions = listOf("Explain my test report", "Medicine reminders", "Book a test", "General health tips")
```

### STEP 4 — Message Send & AI Reply Logic

**File:** `AskMedQScreen.kt` (lines 67–103)

```kotlin
fun sendUserMessage(msg: String) {
    val question = msg.trim()
    if (question.isBlank() || isSending) return

    messages.add(ChatMessage(text = question, isUser = true))  // Line 71: Show in UI immediately
    inputText = ""

    scope.launch {
        isSending = true
        try {
            val userTurn = GeminiChatTurn(role = "user", text = question)        // Line 76
            val requestHistory = conversationHistory.takeLast(20) + userTurn     // Line 77: Context window limit
            val reply = GeminiChatService.generateReply(requestHistory)          // Line 78: GEMINI API CALL

            // Lines 79–81: Update both API history and UI on success
            conversationHistory.add(userTurn)
            conversationHistory.add(GeminiChatTurn(role = "model", text = reply))
            messages.add(ChatMessage(text = reply, isUser = false))

        } catch (exception: GeminiApiException) {
            // Lines 82–88: Gemini errors shown as bot message — never crash the app
            messages.add(ChatMessage(text = "Gemini error: ${exception.message}", isUser = false))
        } catch (exception: IOException) {
            // Lines 89–95: Network errors handled gracefully
            messages.add(ChatMessage(text = "Could not connect to Gemini. Check your internet.", isUser = false))
        } finally {
            isSending = false                                                     // Re-enable input
        }
        listState.animateScrollToItem(messages.lastIndex)  // Line 100: Auto-scroll to bottom
    }
}
```

### STEP 5 — Chat UI Rendering (Message Bubbles)

**File:** `AskMedQScreen.kt` (lines 215–302)

```kotlin
// Lines 216–302: LazyColumn renders all chat messages
LazyColumn(state = listState) {
    items(messages) { message ->
        if (message.isUser) {
            // Lines 226–244: User message — RIGHT aligned, navy (#0F2C59) rounded bubble
            Row(horizontalArrangement = Arrangement.End) {
                Box(modifier = Modifier
                    .widthIn(max = 280.dp)
                    .clip(RoundedCornerShape(16.dp).copy(bottomEnd = CornerSize(4.dp)))
                    .background(NavyDark).padding(14.dp)
                ) { Text(text = message.text, color = Color.White) }
            }
        } else {
            // Lines 246–280: Bot message — LEFT aligned, white bubble + SmartToy robot icon
            Row(horizontalArrangement = Arrangement.Start) {
                Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(BluePastel)) {
                    Icon(imageVector = Icons.Filled.SmartToy, tint = BlueAccent)  // Robot avatar
                }
                Box(modifier = Modifier
                    .widthIn(max = 280.dp)
                    .clip(RoundedCornerShape(16.dp).copy(bottomStart = CornerSize(4.dp)))
                    .background(Color.White).border(1.dp, Slate200)
                ) { Text(text = message.text, color = Slate800) }
            }
        }
    }

    // Lines 283–301: Typing indicator — shown while isSending = true
    item {
        if (isSending) {
            Row {
                CircularProgressIndicator(modifier = Modifier.size(18.dp), color = BlueAccent, strokeWidth = 2.dp)
                Text(text = "MedQ is thinking...", color = Slate600)
            }
        }
    }
}
```

### STEP 6 — Quick Prompt Chips

**File:** `AskMedQScreen.kt` (lines 189–213)

```kotlin
// Lines 189–213: Horizontal scrollable row of quick-prompt buttons
LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    items(suggestions) { prompt ->
        Surface(
            onClick = { sendUserMessage(prompt) },   // Tapping chip = same as typing and sending
            shape = RoundedCornerShape(18.dp),
            color = Color.White,
            border = BorderStroke(1.dp, BluePastel)
        ) {
            Text(
                text = prompt,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium, color = NavyDark),
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
            )
        }
    }
}
```

### STEP 7 — Input Bar & Medical Disclaimer

**File:** `AskMedQScreen.kt` (lines 129–179)

```kotlin
// Lines 136–141: Medical disclaimer text above input box
Text(
    text = "MedQ AI provides general health information and does not replace medical diagnosis.",
    style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp),
    color = Slate400
)

// Lines 146–160: Message input — rounded 24dp, locked during API call
OutlinedTextField(
    value = inputText, onValueChange = { inputText = it },
    enabled = !isSending,
    shape = RoundedCornerShape(24.dp),
    placeholder = { Text("Type your message...") }
)

// Lines 162–176: Circular send button — disabled when blank or sending
IconButton(
    onClick = { sendUserMessage(inputText) },
    enabled = !isSending && inputText.isNotBlank(),
    modifier = Modifier.clip(CircleShape).background(NavyDark)
) { Icon(Icons.AutoMirrored.Filled.Send, tint = Color.White) }
```

### STEP 8 — Chat History Reset

**File:** `AskMedQScreen.kt` (lines 110–127)

```kotlin
// Top-bar Refresh icon clears everything — both UI messages AND full Gemini API context
IconButton(onClick = {
    messages.clear()
    conversationHistory.clear()   // Resets Gemini's conversation context completely
    messages.add(ChatMessage(text = "Hi! I'm MedQ, your health assistant. How can I help you today?", isUser = false))
}) {
    Icon(Icons.Filled.Refresh, contentDescription = "Clear Chat", tint = Slate600)
}
```

---

## Summary Table

| Task | Technology | Key Files |
|------|-----------|-----------|
| **Task 1: Design** | Jetpack Compose, Material 3, Google Fonts | `Color.kt`, `Theme.kt`, `Type.kt`, `MedQCards.kt`, `MedQButtons.kt`, all 37 screen files |
| **Task 1: Navigation** | Jetpack Navigation Component, sealed class routes | `Screen.kt`, `MedQNavGraph.kt`, `MainActivity.kt`, `MedQBottomNav.kt` |
| **Task 2: Local DB** | Room (SQLite), DataStore Preferences | `MedQDatabase.kt`, `Daos.kt`, `DataStoreManager.kt`, `Models.kt`, `SampleDataSeeder.kt` |
| **Task 2: Firebase** | Firebase Auth, Firestore, Storage, FCM | `FirebaseAuthManager.kt`, `FirestoreDataSource.kt`, `FirebaseStorageDataSource.kt`, `MedQFirebaseMessagingService.kt`, `MedQRepository.kt` |
| **Task 3: PDF** | Android PdfDocument API, FileProvider, ZXing QR | `PdfReportGenerator.kt`, `PdfBookingReceiptGenerator.kt`, `QrCodeGenerator.kt`, `ReportDetailScreen.kt`, `BookingConfirmationScreen.kt` |
| **Task 3: Google Maps** | Google Maps Compose SDK, Places API v1, FusedLocation | `DiagnosticCentersScreen.kt`, `GooglePlacesService.kt`, `AndroidManifest.xml` |
| **Task 4: AIML Chatbot** | Gemini REST API (generateContent), Kotlin Coroutines | `GeminiChatService.kt`, `AskMedQScreen.kt` |

---

*MEDQ Android Project — Technical Documentation*
*All paths relative to project root `c:\MEDQ\`*
