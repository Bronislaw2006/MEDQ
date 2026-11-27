# MedQ — Your Health, Connected

**MedQ** is a native Android application built with **Kotlin** and modern **Jetpack Compose (Material 3)**. It implements an integrated healthcare ecosystem with two unified portals:
1. **Patient Portal**: Test booking, live prescription camera scanning, medicine calendar & dosage reminders, diagnostic reports with valid PDF generation & sharing, AI Health Assistant ("Ask MedQ"), and personal health management.
2. **Hospital Portal**: Comprehensive management for diagnostic centres & hospitals, including operational dashboards, appointment scheduling, patient clinical records, hospital test catalogues, real-time inventory tracking with low-stock alerts, administrative analytics with custom Canvas charts, department & staff management, and reception QR check-ins.

---

## 🚀 Quick Start: Running in Android Studio (Windows)

This project is pre-configured with a Gradle wrapper, valid Android toolchains, and offline sample data for immediate execution.

1. **Open Android Studio** on your Windows computer.
2. Select **File → Open...** and select the project root directory:
   ```
   C:\MEDQ Antigravity
   ```
3. Allow Android Studio to sync the Gradle project (Gradle 8.12 + Android Gradle Plugin 8.7.3 + Kotlin 2.0.21).
4. Select the **`app`** run configuration from the top toolbar dropdown.
5. Select an available Android Emulator (API 26+) or connect your physical Android device.
6. Press the green **Run ▶** button (`Shift + F10`).
7. The application will launch with the MedQ splash screen, onboarding, role selection, and instant demo accounts!

### Command-Line Build & Test

To build the debug APK directly via PowerShell / Command Prompt:
```powershell
.\gradlew.bat assembleDebug
```
Output APK location:
```
app/build/outputs/apk/debug/app-debug.apk
```

## 🤖 Connect Ask MedQ to the Gemini API

Ask MedQ sends chat messages to Google's `generateContent` API using `gemini-3.8-flash`, and automatically retries temporary high-demand errors with `gemini-3.5-flash`. Chat history is sent with each request. Google AI Studio may offer a free usage tier, but availability, quotas, supported regions, and pricing can change. Check the current limits in Google AI Studio before using the feature.

### Setup steps

1. Open [Google AI Studio](https://aistudio.google.com/) and sign in with your Google account.
2. Create or select a project, then open **Get API key** and create a Gemini API key.
3. In the project root (`C:\MEDQ Antigravity`), open `local.properties` and add this line, replacing the placeholder with your key:
   ```properties
   GEMINI_API_KEY=your_gemini_api_key
   ```
   Keep the key on one line. Do not add it to Kotlin source, `gradle.properties`, screenshots, or version control. The root `.gitignore` excludes `local.properties`.
4. In Android Studio, sync Gradle, then rebuild and run the app on a device or emulator with internet access.
5. Open **Ask MedQ**, send a message, and wait for the Gemini response. API, quota, and network errors appear in the chat.

The app reads the key from root `local.properties` (or the `GEMINI_API_KEY` environment variable) and passes it to the debug/release app build. **This direct mobile integration is for development/testing only:** a key packaged in an APK can be extracted. For production, move Gemini calls behind a backend you control, protect that endpoint with user authentication and rate limits, and do not send identifiable or sensitive medical information unless your privacy and compliance requirements allow it.

To run all unit tests:
```powershell
.\gradlew.bat test
```

---

## 🔑 Demo Accounts & First-Run Experience

The app includes offline demonstration credentials and convenient **⚡ Quick Demo Sign In** buttons so you can explore all features immediately without configuring external servers:

| Portal / Role | Demo Account Email | Default Password | Profile Name / Facility |
| :--- | :--- | :--- | :--- |
| **Patient Portal** | `patient@medq.com` | `medq123` | Aarav Dmello (27 yrs, Male, Mumbai) |
| **Hospital Portal** | `hospital@medq.com` | `medq123` | Dr. Mehta, HarborView Imaging Centre |
| **Administrator** | `admin@medq.com` | `medq123` | System Administrator |

*Note: On the login screen, tapping the **"⚡ Quick Demo Sign In"** button automatically populates and logs into the selected role immediately.*

---

## 🔥 Firebase Setup — Step by Step

> All Firebase code is **already fully implemented** in this project. You only need to configure the Firebase Console. See the detailed guide: [`FIREBASE_SETUP.md`](FIREBASE_SETUP.md)

### Quick Summary (5 Steps)

**Step 1 — Enable Authentication**
1. Go to [Firebase Console](https://console.firebase.google.com) → open project `medq-57396` (already in `google-services.json`).
2. Click **Build → Authentication → Get started → Sign-in method**.
3. Enable **Email/Password** → click **Save**.

**Step 2 — Enable Firestore**
1. Click **Build → Firestore Database → Create database**.
2. Select **"Start in production mode"** → choose location `asia-south1` (India) or `us-central`.
3. Click **Firestore → Rules** tab → delete all text → paste the entire contents of `firestore.rules` (project root) → click **Publish**.

**Step 3 — Enable Storage** *(optional — requires Blaze billing plan)*
1. Click **Build → Storage → Get started** → choose a location → Done.
2. Click **Storage → Rules** tab → delete all text → paste the entire contents of `storage.rules` (project root) → click **Publish**.

**Step 4 — Run in Android Studio**
1. Open the project at `C:\MEDQ Antigravity` in Android Studio.
2. Wait for Gradle sync to complete.
3. Select a **Pixel emulator (API 26+)** and press **▶ Run**.

**Step 5 — Test**
1. Complete onboarding → choose **Patient** → tap **"Sign Up"**.
2. Enter name, email, phone, and password (≥ 6 characters) → tap **"Create Account"**.
3. Verify user appears in Firebase Console → **Authentication → Users**.
4. Sign out, sign back in with the same credentials.
5. Book a diagnostic test → verify the `appointments` document in **Firestore → Data**.

> ⚠️ If you see **PERMISSION_DENIED** errors, you forgot to publish the `firestore.rules` in Step 2. The Quick Demo Sign In buttons are local-only and do not use Firebase.

📖 **For detailed instructions including troubleshooting**, see [`FIREBASE_SETUP.md`](FIREBASE_SETUP.md).

---

### PART 1 — Create the Firebase Project

**Step 1.1 — Open the Firebase Console**

1. Go to [https://console.firebase.google.com](https://console.firebase.google.com)
2. Sign in with your Google account.
3. Click **"Add project"**.

**Step 1.2 — Configure the Project**

1. Enter the project name: `MedQ` (or any name you prefer).
2. **Disable** Google Analytics if you don't need it (you can enable it later).
3. Click **"Create project"** and wait for it to be provisioned.
4. Click **"Continue"** when ready.

---

### PART 2 — Register the Android App in Firebase

**Step 2.1 — Add Android App**

1. In the Firebase Console, on the Project Overview page, click the **Android icon** (🤖).
2. Fill in the fields:
   - **Android package name**: `com.medq.app` *(must match exactly)*
   - **App nickname**: `MedQ Android`
   - **Debug signing certificate SHA-1**: not required for Email/Password sign-in.
3. Click **"Register app"**.

**Step 2.2 — Download `google-services.json`**

1. After registering, Firebase will prompt you to download **`google-services.json`**.
2. Click **"Download google-services.json"**.
3. Move this file to:
   ```
   C:\MEDQ Antigravity\app\google-services.json
   ```
   > ⚠️ This file MUST be placed directly inside the `app/` folder — not the root project folder.

4. Click **"Next"** through the remaining Firebase Console steps. The Android Firebase code/dependencies are already present in this project.

---

### PART 3 — Android Firebase Code (Already Configured)

The root and app Gradle files already apply Google Services and include Firebase Authentication, Firestore, Storage, Messaging, and the Firebase BOM. `MedQApplication.kt` initializes Firebase. The only Android Studio action is to sync Gradle after placing/replacing `app/google-services.json`; do not duplicate dependencies or initialization code.

---

### PART 4 — Set Up Firebase Authentication

**Step 4.1 — Enable Authentication in the Console**

1. In the Firebase Console, go to **Build → Authentication** in the left sidebar.
2. Click **"Get started"**.
3. Click the **"Sign-in method"** tab.
4. Enable **Email/Password**, then click **Save**. No other provider is needed for the required sign-up/login flow.

**Step 4.2 — Sign-up, login, and sign-out are already implemented**

The app calls Firebase Authentication's email/password APIs, creates a UID-keyed Firestore profile during signup, restores an existing Firebase session on startup, and signs out from the patient settings/profile screens. Do not replace these flows with the sample snippets from older tutorials. Patient signup requires a name, email, phone, and password of at least 6 characters.

---

### PART 5 — Set Up Cloud Firestore

**Step 5.1 — Enable Firestore in the Console**

1. In the Firebase Console, go to **Build → Firestore Database**.
2. Click **"Create database"**.
3. Select **"Start in production mode"**.
4. Choose a location closest to your users (e.g., `asia-south1` for India).
5. Click **"Enable"**, then publish the root `firestore.rules` before testing app data access.

**Step 5.2 — Firestore Data Structure**

MedQ uses the following Firestore collection structure. Each collection mirrors a Room entity:

```
firestore/
├── users/
│   └── {userId}/                   ← Firebase Auth UID as document ID
│       ├── name: "Aarav Dmello"
│       ├── email: "patient@medq.com"
│       ├── phone: "+91 98765 43210"
│       ├── role: "PATIENT"
│       ├── bloodGroup: "B+"
│       ├── allergies: "None"
│       └── age: 27
│
├── appointments/
│   └── {appointmentId}/
│       ├── bookingReference: "MQT25N110930"
│       ├── patientId: "{Firebase Auth UID}"
│       ├── patientName: "Aarav Dmello"
│       ├── centerId: "c1"
│       ├── centerName: "HarborView Imaging Centre"
│       ├── testName: "MRI Brain"
│       ├── date: "15 Nov 2025"
│       ├── timeSlot: "10:00 AM"
│       ├── status: "CONFIRMED"
│       └── amount: 5200.0
│
├── medicines/
│   └── {medicineId}/
│       ├── patientId: "{Firebase Auth UID}"
│       ├── name: "Metformin"
│       ├── dosage: "500mg"
│       ├── frequency: "Twice a day"
│       ├── timeOfDay: "8:00 AM"
│       └── isTakenToday: false
│
├── notifications/
│   └── {notificationId}/
│       ├── userId: "{Firebase Auth UID}"
│       ├── title: "Appointment Reminder"
│       ├── message: "Your MRI Brain is scheduled for tomorrow."
│       ├── type: "APPOINTMENT"
│       ├── timestamp: "2025-11-14T08:00:00Z"
│       └── isRead: false
│
├── reports/
│   └── {reportId}/
│       ├── patientId: "{Firebase Auth UID}"
│       ├── testName: "MRI Brain"
│       ├── findings: "Normal study..."
│       └── date: "15 Nov 2025"
│
└── diagnostic_centers/
    └── {centerId}/
        ├── name: "HarborView Imaging Centre"
        ├── address: "Bandra West, Mumbai"
        ├── rating: 4.3
        └── services: "MRI, CT Scan, X-Ray"
```

**Step 5.3 — Bookings, profiles, and live reads (already implemented)**

The app saves a new booking and its notification together in Firestore. A patient booking is keyed to the signed-in Firebase UID and appears in `appointments`; the patient profile is saved at `users/{Firebase UID}`. Current repository and Firestore serialization code is in `app/src/main/java/com/medq/app/data/remote/FirestoreDataSource.kt` and `app/src/main/java/com/medq/app/data/repository/MedQRepository.kt`. No extra code is needed.

**Step 5.6 — Set Firestore Security Rules (Before Going Live)**

In the Firebase Console, go to **Firestore → Rules** and replace the rules with the contents of the repository's root `firestore.rules` file. These rules scope patient data to its Firebase UID and reserve hospital inventory, staff, and report writes for provisioned hospital/admin accounts. Never use open test-mode rules for this app.

---

### PART 6 — Firebase Cloud Messaging (Optional)

Push notifications are separate from the email/password, Firestore booking, and Storage flows described above. The project contains an FCM service and dependency, but the service is not registered in the current Android manifest; no FCM setup is needed to sign up, log in, or save bookings.

---

### PART 7 — Firebase Storage

Storage must be created in the same Firebase project as Auth and Firestore. In **Build → Storage → Get started**, create a bucket, then publish the repository's root `storage.rules` under **Storage → Rules**. Never use test-mode rules. Firebase may require Blaze billing for Storage; check the project's current plan and billing before proceeding.

The app uploads a selected or camera-captured prescription image when a signed-in patient saves a medicine. The file is stored at `prescriptions/{Firebase UID}/{medicine ID}/source`, and that Storage path is written to the medicine's Firestore document. The rules allow only the owning UID to access images and cap uploads at 10 MB with an image content type. Generated report PDFs are currently created/shared locally; they are not uploaded to Firebase Storage.

---

### PART 8 — Google Maps API Key Setup

The app uses Google Maps for displaying nearby diagnostic centres. Add your Maps API key:

1. Go to [https://console.cloud.google.com](https://console.cloud.google.com).
2. Select your Firebase project from the top dropdown.
3. Go to **APIs & Services → Credentials**.
4. Click **"Create Credentials" → "API Key"**.
5. Restrict the key: **Application restrictions → Android apps** → add your package name `com.medq.app` and SHA-1 certificate.
6. Enable the required APIs: **Maps SDK for Android**, **Places API**, **Geocoding API**.
7. Copy the API key.

Open `app/local.properties` and add:
```properties
MAPS_API_KEY=YOUR_ACTUAL_API_KEY_HERE
```

> ⚠️ Never commit `local.properties` to version control. It is already in `.gitignore`.

---

## 🗄️ Database Inspector — View Local Room Database in Android Studio

The **Database Inspector** built into Android Studio lets you view, query, and edit the live Room SQLite database while your app is running on an emulator or connected device.

### Prerequisites
- Android Studio **Hedgehog (2023.1.1)** or newer *(any recent version works)*
- App running on **Android Emulator API 26+** or a physical device with USB debugging enabled
- The app must be **currently running** (not just installed)

---

### Step-by-Step: Opening Database Inspector

**Step 1 — Run the App**

Press **Shift + F10** (or click the green ▶ Run button) to launch MedQ on your emulator or device. Wait for the app to fully start and reach the home screen.

**Step 2 — Open the App Inspection Tool Window**

In Android Studio, go to the menu bar:
```
View → Tool Windows → App Inspection
```

Or use the keyboard shortcut. The **App Inspection** panel will appear — usually at the bottom of the IDE.

**Step 3 — Select the Database Inspector Tab**

Inside the App Inspection panel, click the **"Database Inspector"** tab.

**Step 4 — Connect to the Running App**

In the Database Inspector panel:
1. Click the **device/emulator dropdown** at the top of the panel.
2. Select your running emulator (e.g., `Pixel_6_API_34`).
3. Select the **process**: `com.medq.app`.

**Step 5 — Browse the MedQ Database**

You will see the database listed as **`medq_database`**. Expand it to see all tables:

| Table Name | Contents |
| :--- | :--- |
| `users` | Patient and hospital user accounts |
| `appointments` | All booked diagnostic test appointments |
| `medicines` | Patient medicine prescriptions |
| `medicine_doses` | Individual dose records with taken/missed status |
| `reports` | Diagnostic test reports |
| `diagnostic_centers` | Nearby centre catalogue |
| `diagnostic_tests` | Available tests per centre |
| `inventory_items` | Hospital inventory stock |
| `departments` | Hospital departments |
| `staff_members` | Hospital staff roster |
| `notifications` | In-app notification records |

**Step 6 — View Table Data**

Click any table name (e.g., `appointments`) to see all rows displayed in a spreadsheet-like view. You can:
- **Scroll** through all records
- **Edit** any cell value by double-clicking it (changes are applied live to the running app)
- **Export** query results

**Step 7 — Run Custom SQL Queries**

At the top of the Database Inspector panel, click the **"Open New Query Tab"** button (looks like a terminal/query icon).

Type any SQL query and press **Run**:
```sql
-- View all confirmed appointments
SELECT * FROM appointments WHERE status = 'CONFIRMED';

-- Find all medicines for a specific patient
SELECT name, dosage, timeOfDay, isTakenToday 
FROM medicines 
WHERE patientId = 'P00124';

-- Count appointments by status
SELECT status, COUNT(*) as count 
FROM appointments 
GROUP BY status;

-- View all unread notifications
SELECT title, message, timestamp 
FROM notifications 
WHERE isRead = 0;

-- View inventory items below reorder level
SELECT name, quantity, reorderLevel 
FROM inventory_items 
WHERE quantity <= reorderLevel;
```

**Step 8 — Enable Live Updates**

Toggle **"Live updates"** in the Database Inspector toolbar. When enabled, the table view automatically refreshes as data changes in real-time (e.g., when you mark a medicine as taken in the app, the `isTakenToday` column updates immediately in the inspector).

---

### Troubleshooting the Database Inspector

| Problem | Solution |
| :--- | :--- |
| "No debuggable processes" | Make sure the app is running and USB debugging is enabled |
| Database not visible | Check that `Room.databaseBuilder(...)` uses database name `"medq_database"` (it does) |
| "Database is locked" error | The app holds a write lock — wait briefly and retry |
| Can't see tables after upgrade | Room uses `fallbackToDestructiveMigration()` — uninstall and reinstall the app |
| Inspector tab missing | Go to **Help → Check for Updates** and update Android Studio |

---

## 📱 Implemented Feature & Screen Overview

### 1. Splash & Onboarding
- **Splash Screen**: MedQ medical cross logo, app title, tagline (*"Your Health, Connected"*), subtle flowing blue wave background, and *"Better Care. A Healthier Tomorrow."*
- **Onboarding Flow**:
  - Slide 1: *"Your Health Our Priority"* with stethoscope illustration, progress indicator, and *"Next →"*.
  - Slide 2: *"Book with Ease"* with diagnostic phone booking illustration and completion button.
- **Persistence**: Onboarding completion is saved in **DataStore** so returning users proceed directly to their active session or role selection.

### 2. Role Selection & Authentication
- **Role Selection Screen**: Visual cards for **Patient**, **Hospital**, and **Admin** with checkmark selection and *"Continue →"*.
- **Login Screen**: Email address/password sign-in through Firebase Authentication, *"Forgot password?"*, deep navy primary button, and a local-only demo sign-in option.
- **Forgot Password Screen**: Email-based password reset.
- **Sign Up Screen**: Patient account creation in Firebase Authentication with a UID-keyed patient profile in Firestore; hospital/admin accounts are provisioned by an administrator.

### 3. Patient Portal
- **Patient Home Dashboard**:
  - Greeting (*"Good morning, Aarav ☀️"*), Notification bell, and **"Ask MedQ"** AI pill button.
  - Search bar for diagnostic tests and hospitals with filter dialog.
  - Category filter chips (*All, MRI, CT Scan, X-Ray, Ultrasound, Blood Test*).
  - Quick Actions 2x2 grid: *MRI Brain (From ₹5,200), CT Scan (From ₹2,800), X-Ray (From ₹1,200), Ultrasound (From ₹1,200)*.
  - Promotional Banner: *"Book Diagnostic Tests Near You"* with hospital artwork and *"Book Now →"*.
  - Today's Medicine summary card with interactive linear progress indicator and next dose preview.
  - Upcoming appointments section.
  - Fixed 5-tab Bottom Navigation: **Home | Bookings | Meds | Reports | Profile**.
- **Nearby Diagnostic Centres**:
  - Interactive map preview card with HarborView Imaging Centre location pin.
  - Filter chips (*All, Pathology, Imaging, Radiology, Cardiac*).
  - Diagnostic centre cards showing ratings (4.3 ★), distances (1.2 km), NABL accreditation badges, addresses, and *"Book Now"* buttons.
- **Diagnostic Centre Details**:
  - Hospital banner photo, review counts, accreditation badges (*NABL Accredited, Home Sample, Reports in 24h*).
  - Tabs: *Diagnostic Tests, About, Reviews*.
  - Catalogue of available tests with prices (*Complete Blood Count ₹499, Lipid Profile ₹699, Thyroid Profile ₹799, Liver Function Test ₹699, MRI Brain ₹5,200*).
- **Date & Time Selection**:
  - Selected centre & test recap.
  - Interactive calendar month view (November 2025) with past-date validation.
  - Available time slots (*9:00 AM, 10:00 AM, 11:00 AM, 12:00 PM, 2:00 PM, 4:00 PM*).
- **Booking Confirmation**:
  - Success checkmark icon and confirmation text.
  - Appointment details (*MRI Brain, 15 Nov 2025 • 10:00 AM, HarborView Imaging Centre*).
  - **Dynamic QR Code Ticket**: Generated in real-time from the booking reference (`MQT25N110930`) using ZXing.
  - **Add to Calendar**: Integrates directly with Android device calendar (`CalendarContract.Events`).
  - View Bookings action.
- **My Bookings**:
  - Filter tabs: *All, Upcoming, Completed, Cancelled*.
  - Booking cards with test name, date, time, and status badge.
  - Reschedule dialog and Cancel booking with confirmation dialog.
- **My Medicines**:
  - Today's Progress bar (taken vs total).
  - Next Dose card (*Vitamin D3, 8:00 PM*) with *"Mark as Taken"* and *"Snooze"* actions.
  - Medicine list with interactive status toggles (*Taken ✓ / Pending*).
  - Shortcuts to Medicine Calendar, Medicine Reminders, and Add Medicine.
- **Medicine Calendar**:
  - Monthly calendar grid (November 2025) with color-coded dots: **Taken (Green)**, **Missed (Red)**, **Scheduled (Blue)**.
  - Day selector displaying scheduled medicines for any chosen date with direct mark-as-taken checkboxes.
- **Medicine Reminders**:
  - Grouped timeline: *Today, Tomorrow, Later*.
  - Status indicators (*Taken, Due Now, Upcoming*).
- **Add Medicine**:
  - Mode 1: **Scan Prescription**:
    - Live CameraX camera preview and image capture.
    - Gallery photo picker.
    - Simulated on-device OCR engine (`PrescriptionOcrHelper`) extracting medicine name, dosage, frequency, and instructions into form fields for user verification.
  - Mode 2: **Add Manually**:
    - Medicine name, dosage, frequency, time of day, duration, start date, instructions, and reminder toggle.
    - Saves directly to Room database.
- **Patient Reports & Clinical PDF Export**:
  - List of completed diagnostic tests.
  - Report details view with clinical findings, impression, and doctor notes.
  - **Download PDF**: Generates a valid standard PDF document using Android's native `android.graphics.pdf.PdfDocument` with official hospital letterhead, clinical tables, and doctor signature.
  - **Share Report**: Native Android share sheet using `FileProvider` (`content://com.medq.app.fileprovider/...`).
- **Ask MedQ AI Health Assistant**:
  - Natural conversation interface with preset prompts (*Explain my test report, Medicine reminders, Book a test, General health tips*).
  - Health guidance and navigation assistance with appropriate medical disclaimers.
- **Patient Profile**:
  - Personal Information, Medical Details (*Blood Group B+, Allergies None, Chronic Conditions None*), Saved Addresses, Emergency Contacts.
  - Interactive edit dialog to update profile information in Room.
  - Dark mode toggle, notification preferences, and logout.

### 4. Hospital Portal
- **Hospital Operations Dashboard**:
  - HarborView Imaging Centre branding, Dr. Mehta greeting, and doctor avatar.
  - Operations banner with schedule shortcut.
  - Quick actions: *Add Appointment, View Patients, Manage Tests, Inventory, QR Scan*.
  - Live KPI cards: *32 Today's Appointments (+12%), 126 Total Patients (+8%), 58 Tests Booked, 24 Reports Ready*.
  - Today's appointment schedule with status pills (*Checked In, Arrived, Scheduled, Waiting*).
  - Equipment status overview (*MRI Machine, CT Scanner, X-Ray, Ultrasound*).
  - Fixed 5-tab Bottom Navigation: **Home | Appointments | Patients | Tests | More**.
- **Hospital Appointments**:
  - Filter tabs: *All, Upcoming, Completed, Cancelled*.
  - Patient cards showing test, time, and status.
  - Tapping opens Appointment Details.
- **Hospital Appointment Details**:
  - Patient identity: *Aarav Dmello (P00124 | +91 98765 43210)* with direct Call and SMS intent buttons.
  - Tabs: *Details, Test, History, Reports*.
  - Working actions: *"Mark as Completed"*, *"Reschedule"*, and *"Cancel Appointment"*.
- **Patients List & Medical Profiles**:
  - Searchable patient registry (*Aarav Dmello, Priya Shah, Karan Mehta, Sneha Roy, Rohan Patil, Meera Iyer*).
  - Clinical patient profile with editable medical history, blood group, allergies, and chronic conditions.
- **Tests Catalogue Management**:
  - Test list with prices, categories, and durations.
  - Add Test dialog, Edit Test dialog, and Delete test with confirmation.
- **Hospital Inventory Management**:
  - Filter tabs: *All, Low Stock, Consumables, Equipment*.
  - Automatic calculation of stock status against reorder thresholds.
  - Live quantity adjustment controls (`+` / `-`) directly on items.
  - **Add Inventory Item**: Name, category, quantity, unit, reorder level, low stock alert switch, notes.
- **Reports & Analytics Dashboard**:
  - Date filter (*Last 30 Days*).
  - KPI cards (*320 Appointments, 286 Reports Generated, 126 New Patients*).
  - **Appointments Trend Chart**: Custom Jetpack Compose Canvas line chart with cubic bezier smoothing, data points, and blue area gradient fill.
  - **Tests Distribution Chart**: Custom Jetpack Compose Canvas donut chart with percentages (*MRI 35%, CT Scan 25%, X-Ray 20%, Ultrasound 15%, Others 5%*) and color legend.
- **Administration & More**:
  - **Hospital Details**: Editable facility profile, address, operating hours, and equipment listings.
  - **Department Management**: Radiology, Pathology, Cardiology, Neurology, Orthopaedics with staff counts and service listings. Add department dialog.
  - **Staff Management**: Doctors and technicians directory with status (*Active, On Leave*). Add staff dialog.
  - **Reception QR Scanner**: CameraX QR code scanner with viewfinder frame allowing hospital staff to scan patient appointment tickets and perform instant 1-tap patient check-in.

---

## 🛠 Technology Stack & Architecture

- **Language**: Kotlin 2.0.21 (JVM 17)
- **UI Framework**: Android Jetpack Compose (Material 3) with custom design components
- **Navigation**: Navigation Compose 2.8.3 with state preservation and type-safe routing
- **Local Persistence**: Room 2.6.1 with KSP annotation processing
- **Cloud Database**: Firebase Firestore (NoSQL real-time sync)
- **Authentication**: Firebase Auth (Email/Password)
- **Push Notifications**: Firebase Cloud Messaging dependency/service (optional; not registered in the app manifest)
- **Cloud Storage**: Firebase Storage (prescription image uploads)
- **Preferences**: Jetpack DataStore Preferences 1.1.1
- **Camera**: CameraX 1.4.0 (`camera-core`, `camera-camera2`, `camera-lifecycle`, `camera-view`)
- **QR Code**: ZXing Core 3.5.3 (bitmap encoding & matrix analysis)
- **PDF Generation**: Android Native `android.graphics.pdf.PdfDocument` + `FileProvider`
- **Maps**: Google Maps Compose 4.3.3 + Play Services Location 21.3.0
- **Charts**: Custom Jetpack Compose Canvas charts (Line & Donut charts)
- **Build System**: Android Gradle Plugin 8.7.3 & Gradle 8.12

---

## 📂 Project Architecture

```
app/src/main/
├── AndroidManifest.xml
├── java/com/medq/app/
│   ├── MedQApplication.kt             # Application setup, Firebase init, notification channels
│   ├── MainActivity.kt                # Root activity, edge-to-edge Compose entry point
│   ├── data/
│   │   ├── model/Models.kt            # Room entities (User, Appointment, Medicine, etc.)
│   │   ├── local/
│   │   │   ├── Daos.kt                # DAOs with Flow and suspend functions
│   │   │   ├── MedQDatabase.kt        # Room database class (visible in DB Inspector)
│   │   │   └── DataStoreManager.kt    # User preferences & session persistence
│   │   ├── remote/
│   │   │   ├── FirebaseAuthManager.kt # Firebase email/password auth
│   │   │   ├── FirestoreDataSource.kt # Firestore reads/writes
│   │   │   ├── FirebaseStorageDataSource.kt # Prescription uploads
│   │   │   └── GooglePlacesService.kt # Google Places nearby search integration
│   │   └── repository/
│   │       ├── MedQRepository.kt      # Single repository — Room + Firestore
│   │       └── SampleDataSeeder.kt    # Offline seed data matching reference screens
│   ├── navigation/
│   │   ├── Screen.kt                  # Destination sealed class
│   │   └── MedQNavGraph.kt            # NavHost graph connecting all screens
│   ├── ui/
│   │   ├── theme/                     # Color palette, Typography, Material3 Theme
│   │   ├── components/                # Buttons, TextFields, Cards, Badges, Charts, Top/Bottom Bars
│   │   └── screens/
│   │       ├── auth/                  # Splash, Onboarding, Role Selection, Login, SignUp, ForgotPassword
│   │       ├── patient/               # Home, Discovery, Details, DateTime, Booking, Meds, Calendar, Reports, AI
│   │       └── hospital/              # Dashboard, Appointments, Patients, Tests, Inventory, Analytics, QR
│   └── util/
│       ├── QrCodeGenerator.kt         # Real ZXing QR bitmap generation
│       ├── PdfReportGenerator.kt      # Real Android PDF document generation and sharing
│       ├── PrescriptionOcrHelper.kt   # Prescription text parsing
│       ├── CalendarHelper.kt          # Device calendar integration via Intent
│       ├── NotificationHelper.kt      # Android notification channels and builder
│       └── MedQFirebaseMessagingService.kt  # Optional FCM service (not registered in manifest)
└── res/                               # Vector drawables, themes, colors, XML rules
```

Firebase project config is stored at `app/google-services.json`; Firebase Console security rules are maintained in the repository-root `firestore.rules` and `storage.rules`.

---

## ✅ Verification & Build Status

The application has been fully assembled and verified:
- **Gradle Task `assembleDebug`**: Succeeded (`app-debug.apk` generated, ~21.8 MB).
- **Gradle Task `test`**: All unit tests passed (OCR parsing, inventory logic, QR matrix generation, and role integrity).
