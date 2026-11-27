package com.medq.app.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.medq.app.data.local.AppointmentDao;
import com.medq.app.data.local.DiagnosticDao;
import com.medq.app.data.local.HospitalAdminDao;
import com.medq.app.data.local.InventoryDao;
import com.medq.app.data.local.MedQDatabase;
import com.medq.app.data.local.MedicineDao;
import com.medq.app.data.local.NotificationDao;
import com.medq.app.data.local.ReportDao;
import com.medq.app.data.local.UserDao;
import com.medq.app.data.model.Appointment;
import com.medq.app.data.model.AppointmentStatus;
import com.medq.app.data.model.Department;
import com.medq.app.data.model.DiagnosticCenter;
import com.medq.app.data.model.DiagnosticTest;
import com.medq.app.data.model.DoseStatus;
import com.medq.app.data.model.InventoryItem;
import com.medq.app.data.model.Medicine;
import com.medq.app.data.model.MedicineDose;
import com.medq.app.data.model.NotificationItem;
import com.medq.app.data.model.NotificationType;
import com.medq.app.data.model.Report;
import com.medq.app.data.model.StaffMember;
import com.medq.app.data.model.StaffStatus;
import com.medq.app.data.model.User;
import com.medq.app.data.model.UserRole;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "seedSampleData", "", "db", "Lcom/medq/app/data/local/MedQDatabase;", "(Lcom/medq/app/data/local/MedQDatabase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}
)
@StabilityInferred(
   parameters = 1
)
public final class SampleDataSeeder {
   @NotNull
   public static final SampleDataSeeder INSTANCE = new SampleDataSeeder();
   public static final int $stable;

   private SampleDataSeeder() {
   }

   @Nullable
   public final Object seedSampleData(@NotNull final MedQDatabase db, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         Object L$0;
         Object L$1;
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var14;
            label177: {
               label178: {
                  label179: {
                     label163: {
                        var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        MedQDatabase var17;
                        Iterator var24;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              User[] var3 = new User[]{new User("P00124", "Bronislaw Britto", "patient@medq.com", "+91 98765 43210", UserRole.PATIENT, "12, Palm Grove Road, Mumbai", "B+", "None", "None", 27, "Male"), new User("P00125", "Priya Shah", "priya.shah@email.com", "+91 98123 12345", UserRole.PATIENT, (String)null, (String)null, (String)null, (String)null, 32, "Female", 480, (DefaultConstructorMarker)null), new User("P00126", "Karan Mehta", "karan.m@email.com", "+91 98760 45678", UserRole.PATIENT, (String)null, (String)null, (String)null, (String)null, 45, "Male", 480, (DefaultConstructorMarker)null), new User("P00127", "Sneha Roy", "sneha.r@email.com", "+91 98745 67890", UserRole.PATIENT, (String)null, (String)null, (String)null, (String)null, 29, "Female", 480, (DefaultConstructorMarker)null), new User("P00128", "Rohan Patil", "rohan.p@email.com", "+91 98876 54321", UserRole.PATIENT, (String)null, (String)null, (String)null, (String)null, 38, "Male", 480, (DefaultConstructorMarker)null), new User("P00129", "Meera Iyer", "meera.i@email.com", "+91 91234 56789", UserRole.PATIENT, (String)null, (String)null, (String)null, (String)null, 34, "Female", 480, (DefaultConstructorMarker)null), new User("H001", "Dr. Mehta", "hospital@medq.com", "+91 22 4567 8900", UserRole.HOSPITAL, "HarborView Imaging Centre, 12, Palm Grove Road, Mumbai", (String)null, (String)null, (String)null, 0, (String)null, 1984, (DefaultConstructorMarker)null), new User("A001", "System Admin", "admin@medq.com", "+91 22 4567 9999", UserRole.ADMIN, "MedQ Corporate Headquarters", (String)null, (String)null, (String)null, 0, (String)null, 1984, (DefaultConstructorMarker)null)};
                              List users = CollectionsKt.listOf(var3);
                              Iterable centers = (Iterable)users;
                              var17 = db;
                              int $i$f$forEach = 0;
                              var24 = centers.iterator();
                              break;
                           case 1:
                              int $i$f$forEach = 0;
                              int var33 = 0;
                              var24 = (Iterator)this.L$1;
                              var17 = (MedQDatabase)this.L$0;
                              ResultKt.throwOnFailure($result);
                              break;
                           case 2:
                              ResultKt.throwOnFailure($result);
                              DiagnosticTest[] var5 = new DiagnosticTest[]{new DiagnosticTest("t1", "c1", "MRI Brain", "Imaging", "High-resolution multi-planar MRI scanning of the brain to detect anomalies, ischemia, or structural lesions.", (double)5200.0F, 45, "Remove all metallic objects, jewelry, and watches. Inform the staff if you have cardiac pacemakers.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t2", "c1", "CT Scan", "Imaging", "Computed Tomography cross-sectional imaging for detailed bone, tissue and organ visualization.", (double)2800.0F, 30, "4 hours of fasting prior to scan if IV contrast is scheduled.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t3", "c1", "X-Ray Chest", "Radiology", "Standard PA view chest radiograph evaluating lungs, heart shadow, and thoracic cage.", (double)1200.0F, 15, "No special dietary preparation required. Wear loose clothing.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t4", "c1", "Ultrasound Abdomen", "Radiology", "Real-time sonographic evaluation of abdominal visceral organs including liver, kidneys, pancreas, and spleen.", (double)1200.0F, 30, "Drink 1 liter of water 1 hour before test; maintain a comfortably full bladder.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t5", "c1", "Complete Blood Count (CBC)", "Pathology", "Detects infection, anaemia, platelet disorders, and overall hematological profile.", (double)499.0F, 10, "Standard venipuncture. No strict fasting required.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t6", "c1", "Lipid Profile", "Blood Tests", "Cholesterol & heart health check including Total Cholesterol, HDL, LDL, VLDL, and Triglycerides.", (double)699.0F, 10, "10 to 12 hours of overnight fasting required.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t7", "c1", "Thyroid Profile (T3, T4, TSH)", "Wellness", "Evaluates thyroid gland function, endocrine balance, and metabolic activity.", (double)799.0F, 10, "Morning blood sample collection recommended.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t8", "c1", "Liver Function Test (LFT)", "Wellness", "Evaluates liver enzymes (SGOT, SGPT, ALP), bilirubin levels, and total protein.", (double)699.0F, 10, "Overnight fasting for 8 hours required.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t9", "c1", "ECG (12-Lead)", "Cardiology", "Electrocardiogram recording electrical rhythm and conduction of cardiac muscle.", (double)550.0F, 15, "Avoid cold drinks or caffeine right before testing.", false, 256, (DefaultConstructorMarker)null)};
                              List var4 = CollectionsKt.listOf(var5);
                              DiagnosticDao var47 = db.diagnosticDao();
                              Continuation var62 = (Continuation)this;
                              this.label = 3;
                              if (var47.insertTests(var4, var62) == var14) {
                                 return var14;
                              }
                              break label163;
                           case 3:
                              ResultKt.throwOnFailure($result);
                              break label163;
                           case 4:
                              ResultKt.throwOnFailure($result);
                              Medicine[] var7 = new Medicine[]{new Medicine("m1", "P00124", "Metformin 500mg", "1 tablet", "Once a day", "8:00 AM", "30 days", "1 Nov 2025", "After food", true, true), new Medicine("m2", "P00124", "Vitamin D3", "1 tablet", "Daily", "8:00 PM", "60 days", "5 Nov 2025", "With milk / water", true, false), new Medicine("m3", "P00124", "Atorvastatin 10mg", "1 tablet", "Once a day", "9:00 PM", "30 days", "10 Nov 2025", "After dinner", true, false), new Medicine("m4", "P00124", "Pantoprazole 40mg", "1 tablet", "Once a day", "7:30 AM", "14 days", "12 Nov 2025", "Before breakfast", true, false)};
                              List var6 = CollectionsKt.listOf(var7);
                              MedicineDao var46 = db.medicineDao();
                              Continuation var61 = (Continuation)this;
                              this.label = 5;
                              if (var46.insertMedicines(var6, var61) == var14) {
                                 return var14;
                              }
                              break label179;
                           case 5:
                              ResultKt.throwOnFailure($result);
                              break label179;
                           case 6:
                              ResultKt.throwOnFailure($result);
                              Report[] var9 = new Report[]{new Report("rep1", "apt1", "P00124", "Bronislaw Britto", "c1", "HarborView Imaging Centre", "MRI Brain Report", "15 Nov 2025", "Multi-sequence MRI of the brain demonstrates normal ventricular size and configuration. No intra- or extra-axial mass lesions, acute territorial ischemia, or intracranial hemorrhage. White matter tracks appear preserved with no abnormal signal intensity on T2/FLAIR sequences. Normal vascular flow voids seen.", "Normal Magnetic Resonance Imaging study of the brain. No acute intracranial pathology.", "Clinical correlation advised. Advised follow-up with consulting neurologist if headaches persist.", "Dr. Mehta, MD Radiologist", (String)null, 4096, (DefaultConstructorMarker)null), new Report("rep2", "apt-cbc", "P00124", "Bronislaw Britto", "c1", "HarborView Imaging Centre", "Complete Blood Count (CBC)", "10 Nov 2025", "Hemoglobin: 14.8 g/dL (Normal). Total WBC Count: 6,800 /mcL (Normal). Platelets: 240,000 /mcL (Normal). RBC Indices: Normal normocytic normochromic morphology.", "Normal complete hematological profile within physiological limits.", "All values within healthy reference ranges.", "Dr. Shah, MD Pathologist", (String)null, 4096, (DefaultConstructorMarker)null)};
                              List var8 = CollectionsKt.listOf(var9);
                              ReportDao var45 = db.reportDao();
                              Continuation var60 = (Continuation)this;
                              this.label = 7;
                              if (var45.insertReports(var8, var60) == var14) {
                                 return var14;
                              }
                              break label178;
                           case 7:
                              ResultKt.throwOnFailure($result);
                              break label178;
                           case 8:
                              ResultKt.throwOnFailure($result);
                              Department[] var11 = new Department[]{new Department("dep1", "Radiology", 12, "MRI, CT Scan, X-Ray, Ultrasound", "Dr. Mehta"), new Department("dep2", "Pathology", 8, "Blood Tests, Biochemistry, Histopathology", "Dr. Shah"), new Department("dep3", "Cardiology", 6, "ECG, Echo, TMT, Cardiac Imaging", "Dr. Anita"), new Department("dep4", "Neurology", 5, "EEG, Nerve Conduction, Neuro Imaging", "Dr. Verma"), new Department("dep5", "Orthopaedics", 4, "X-Ray, CT, Bone Density, Arthroscopy", "Dr. Rao")};
                              List var10 = CollectionsKt.listOf(var11);
                              HospitalAdminDao var44 = db.hospitalAdminDao();
                              Continuation var59 = (Continuation)this;
                              this.label = 9;
                              if (var44.insertDepartments(var10, var59) == var14) {
                                 return var14;
                              }
                              break label177;
                           case 9:
                              ResultKt.throwOnFailure($result);
                              break label177;
                           case 10:
                              ResultKt.throwOnFailure($result);
                              NotificationItem[] var13 = new NotificationItem[]{new NotificationItem("n1", "Upcoming MRI Brain Test", "Your appointment at HarborView Imaging Centre is confirmed for 15 Nov 2025 at 10:00 AM.", NotificationType.APPOINTMENT, "10 mins ago", false, "apt1"), new NotificationItem("n2", "Time for Vitamin D3", "Scheduled dose at 8:00 PM. Take 1 tablet with water.", NotificationType.MEDICINE, "1 hour ago", false, "m2"), new NotificationItem("n3", "MRI Brain Report is Ready", "Dr. Mehta has verified your MRI Brain report. Tap to view and download PDF.", NotificationType.REPORT, "Yesterday", true, "rep1")};
                              List var12 = CollectionsKt.listOf(var13);
                              NotificationDao var10000 = db.notificationDao();
                              Continuation var10002 = (Continuation)this;
                              this.label = 11;
                              if (var10000.insertNotifications(var12, var10002) == var14) {
                                 return var14;
                              }

                              return Unit.INSTANCE;
                           case 11:
                              ResultKt.throwOnFailure($result);
                              return Unit.INSTANCE;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        while(var24.hasNext()) {
                           Object element$iv = var24.next();
                           User it = (User)element$iv;
                           int inventory = 0;
                           UserDao var48 = var17.userDao();
                           this.L$0 = var17;
                           this.L$1 = var24;
                           this.label = 1;
                           if (var48.insertUser(it, this) == var14) {
                              return var14;
                           }
                        }

                        DiagnosticCenter[] var18 = new DiagnosticCenter[]{new DiagnosticCenter("c1", "HarborView Imaging Centre", "12, Palm Grove Road, Mumbai", 1.2, 4.3, 642, true, true, true, "+91 22 4567 8900", 19.0988, 72.8267, "center_harborview", (String)null, (String)null, "All, Pathology, Imaging, Radiology", "Photo: CT & MRI Facility, Navi Mumbai (Wikimedia Commons CC BY-SA)", false, 155648, (DefaultConstructorMarker)null), new DiagnosticCenter("c2", "Medanta Diagnostics", "Plot 45, Central Avenue, Mumbai", 2.3, (double)4.5F, 217, true, true, true, "+91 22 4567 8901", 19.0596, 72.8295, "center_medanta", (String)null, (String)null, "All, Cardiac, Pathology, Imaging", "Photo: Care Healthcare Diagnostic Center (Wikimedia Commons CC BY-SA)", false, 155648, (DefaultConstructorMarker)null), new DiagnosticCenter("c3", "LifeCare Hospital", "Sector 18, Link Road, Mumbai", 3.1, 4.6, 289, true, false, true, "+91 22 4567 8902", 19.135, 72.8315, "center_lifecare", (String)null, (String)null, "All, Pathology, Radiology, Cardiac", "Photo: Life Care Hospital (Wikimedia Commons CC BY-SA)", false, 155648, (DefaultConstructorMarker)null), new DiagnosticCenter("c4", "CityScan Diagnostic Centre", "Station Road, Andheri, Mumbai", 3.8, 4.2, 198, false, true, false, "+91 22 4567 8903", 19.1197, 72.8464, "center_cityscan", (String)null, (String)null, "All, Imaging, Radiology", "Photo: Diagnostic Centre (Wikimedia Commons CC BY-SA)", false, 155648, (DefaultConstructorMarker)null), new DiagnosticCenter("c5", "Hinduja Healthcare Diagnostics", "11th Road, Khar West, Mumbai", 4.2, 4.7, 512, true, true, true, "+91 22 4567 8904", 19.0728, 72.8335, "center_fallback", (String)null, (String)null, "All, Pathology, Cardiac, Radiology", "Photo: Healthcare Diagnostic Facility (Wikimedia Commons CC BY-SA)", false, 155648, (DefaultConstructorMarker)null), new DiagnosticCenter("c6", "Nanavati Max Diagnostics", "SV Road, Vile Parle West, Mumbai", 4.9, 4.8, 834, true, true, true, "+91 22 4567 8905", 19.0968, 72.8415, "center_harborview", (String)null, (String)null, "All, Imaging, Radiology, Cardiac", "Photo: Diagnostic Imaging Facility (Wikimedia Commons CC BY-SA)", false, 155648, (DefaultConstructorMarker)null)};
                        List centers = CollectionsKt.listOf(var18);
                        DiagnosticDao var49 = db.diagnosticDao();
                        Continuation var63 = (Continuation)this;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        if (var49.insertCenters(centers, var63) == var14) {
                           return var14;
                        }

                        DiagnosticTest[] var22 = new DiagnosticTest[]{new DiagnosticTest("t1", "c1", "MRI Brain", "Imaging", "High-resolution multi-planar MRI scanning of the brain to detect anomalies, ischemia, or structural lesions.", (double)5200.0F, 45, "Remove all metallic objects, jewelry, and watches. Inform the staff if you have cardiac pacemakers.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t2", "c1", "CT Scan", "Imaging", "Computed Tomography cross-sectional imaging for detailed bone, tissue and organ visualization.", (double)2800.0F, 30, "4 hours of fasting prior to scan if IV contrast is scheduled.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t3", "c1", "X-Ray Chest", "Radiology", "Standard PA view chest radiograph evaluating lungs, heart shadow, and thoracic cage.", (double)1200.0F, 15, "No special dietary preparation required. Wear loose clothing.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t4", "c1", "Ultrasound Abdomen", "Radiology", "Real-time sonographic evaluation of abdominal visceral organs including liver, kidneys, pancreas, and spleen.", (double)1200.0F, 30, "Drink 1 liter of water 1 hour before test; maintain a comfortably full bladder.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t5", "c1", "Complete Blood Count (CBC)", "Pathology", "Detects infection, anaemia, platelet disorders, and overall hematological profile.", (double)499.0F, 10, "Standard venipuncture. No strict fasting required.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t6", "c1", "Lipid Profile", "Blood Tests", "Cholesterol & heart health check including Total Cholesterol, HDL, LDL, VLDL, and Triglycerides.", (double)699.0F, 10, "10 to 12 hours of overnight fasting required.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t7", "c1", "Thyroid Profile (T3, T4, TSH)", "Wellness", "Evaluates thyroid gland function, endocrine balance, and metabolic activity.", (double)799.0F, 10, "Morning blood sample collection recommended.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t8", "c1", "Liver Function Test (LFT)", "Wellness", "Evaluates liver enzymes (SGOT, SGPT, ALP), bilirubin levels, and total protein.", (double)699.0F, 10, "Overnight fasting for 8 hours required.", false, 256, (DefaultConstructorMarker)null), new DiagnosticTest("t9", "c1", "ECG (12-Lead)", "Cardiology", "Electrocardiogram recording electrical rhythm and conduction of cardiac muscle.", (double)550.0F, 15, "Avoid cold drinks or caffeine right before testing.", false, 256, (DefaultConstructorMarker)null)};
                        List tests = CollectionsKt.listOf(var22);
                        var49 = db.diagnosticDao();
                        var63 = (Continuation)this;
                        this.label = 3;
                        if (var49.insertTests(tests, var63) == var14) {
                           return var14;
                        }
                     }

                     Appointment[] var25 = new Appointment[]{new Appointment("apt1", "MQT25N110930", "P00124", "Bronislaw Britto", "+91 98765 43210", "c1", "HarborView Imaging Centre", "12, Palm Grove Road, Mumbai", "t1", "MRI Brain", "Imaging", "5 Nov 2025", "09:30 AM", AppointmentStatus.CANCELLED, "Paid (â‚¹5,200)", (double)5200.0F, "Patient reports mild tension headaches. Non-contrast MRI requested.", (String)null, 131072, (DefaultConstructorMarker)null), new Appointment("apt2", "MQT25N110931", "P00125", "Priya Shah", "+91 98123 12345", "c1", "HarborView Imaging Centre", "12, Palm Grove Road, Mumbai", "t2", "CT Scan", "Imaging", "15 Nov 2025", "11:30 AM", AppointmentStatus.WAITING, "Paid (â‚¹2,800)", (double)2800.0F, "Abdominal CT scan.", (String)null, 131072, (DefaultConstructorMarker)null), new Appointment("apt3", "MQT25N110932", "P00126", "Karan Mehta", "+91 98760 45678", "c1", "HarborView Imaging Centre", "12, Palm Grove Road, Mumbai", "t3", "X-Ray Chest", "Radiology", "15 Nov 2025", "02:00 PM", AppointmentStatus.CONFIRMED, "Paid (â‚¹1,200)", (double)1200.0F, "Routine pre-employment screening.", (String)null, 131072, (DefaultConstructorMarker)null), new Appointment("apt4", "MQT25N110933", "P00127", "Sneha Roy", "+91 98745 67890", "c1", "HarborView Imaging Centre", "12, Palm Grove Road, Mumbai", "t4", "Ultrasound Abdomen", "Radiology", "15 Nov 2025", "03:30 PM", AppointmentStatus.CONFIRMED, "Paid (â‚¹1,200)", (double)1200.0F, "Routine pelvic and abdominal ultrasound.", (String)null, 131072, (DefaultConstructorMarker)null), new Appointment("apt5", "MQT25N110934", "P00128", "Rohan Patil", "+91 98876 54321", "c1", "HarborView Imaging Centre", "12, Palm Grove Road, Mumbai", "t5", "Blood Test (CBC)", "Pathology", "15 Nov 2025", "04:00 PM", AppointmentStatus.CHECKED_IN, "Paid (â‚¹499)", (double)499.0F, "Complete blood count analysis.", (String)null, 131072, (DefaultConstructorMarker)null)};
                     List appointments = CollectionsKt.listOf(var25);
                     AppointmentDao var51 = db.appointmentDao();
                     Continuation var65 = (Continuation)this;
                     this.label = 4;
                     if (var51.insertAppointments(appointments, var65) == var14) {
                        return var14;
                     }

                     Medicine[] var28 = new Medicine[]{new Medicine("m1", "P00124", "Metformin 500mg", "1 tablet", "Once a day", "8:00 AM", "30 days", "1 Nov 2025", "After food", true, true), new Medicine("m2", "P00124", "Vitamin D3", "1 tablet", "Daily", "8:00 PM", "60 days", "5 Nov 2025", "With milk / water", true, false), new Medicine("m3", "P00124", "Atorvastatin 10mg", "1 tablet", "Once a day", "9:00 PM", "30 days", "10 Nov 2025", "After dinner", true, false), new Medicine("m4", "P00124", "Pantoprazole 40mg", "1 tablet", "Once a day", "7:30 AM", "14 days", "12 Nov 2025", "Before breakfast", true, false)};
                     List meds = CollectionsKt.listOf(var28);
                     MedicineDao var52 = db.medicineDao();
                     var65 = (Continuation)this;
                     this.label = 5;
                     if (var52.insertMedicines(meds, var65) == var14) {
                        return var14;
                     }
                  }

                  MedicineDose[] var31 = new MedicineDose[]{new MedicineDose("d1", "m1", "Metformin 500mg", "1 tablet", "After food", "15 Nov 2025", "8:00 AM", DoseStatus.TAKEN), new MedicineDose("d2", "m2", "Vitamin D3", "1 tablet", "Daily", "15 Nov 2025", "8:00 PM", DoseStatus.PENDING), new MedicineDose("d3", "m1", "Metformin 500mg", "1 tablet", "After food", "16 Nov 2025", "8:00 AM", DoseStatus.SCHEDULED), new MedicineDose("d4", "m2", "Vitamin D3", "1 tablet", "Daily", "16 Nov 2025", "8:00 PM", DoseStatus.SCHEDULED), new MedicineDose("d5", "m3", "Atorvastatin 10mg", "1 tablet", "After dinner", "20 Nov 2025", "8:00 AM", DoseStatus.SCHEDULED), new MedicineDose("d6", "m2", "Vitamin D3", "1 tablet", "Daily", "20 Nov 2025", "8:00 PM", DoseStatus.SCHEDULED), new MedicineDose("d7", "m1", "Metformin 500mg", "1 tablet", "After food", "14 Nov 2025", "8:00 AM", DoseStatus.TAKEN), new MedicineDose("d8", "m2", "Vitamin D3", "1 tablet", "Daily", "14 Nov 2025", "8:00 PM", DoseStatus.TAKEN), new MedicineDose("d9", "m1", "Metformin 500mg", "1 tablet", "After food", "13 Nov 2025", "8:00 AM", DoseStatus.TAKEN), new MedicineDose("d10", "m2", "Vitamin D3", "1 tablet", "Daily", "13 Nov 2025", "8:00 PM", DoseStatus.MISSED)};
                  List doses = CollectionsKt.listOf(var31);
                  MedicineDao var53 = db.medicineDao();
                  Continuation var67 = (Continuation)this;
                  this.label = 6;
                  if (var53.insertDoses(doses, var67) == var14) {
                     return var14;
                  }

                  Report[] var35 = new Report[]{new Report("rep1", "apt1", "P00124", "Bronislaw Britto", "c1", "HarborView Imaging Centre", "MRI Brain Report", "15 Nov 2025", "Multi-sequence MRI of the brain demonstrates normal ventricular size and configuration. No intra- or extra-axial mass lesions, acute territorial ischemia, or intracranial hemorrhage. White matter tracks appear preserved with no abnormal signal intensity on T2/FLAIR sequences. Normal vascular flow voids seen.", "Normal Magnetic Resonance Imaging study of the brain. No acute intracranial pathology.", "Clinical correlation advised. Advised follow-up with consulting neurologist if headaches persist.", "Dr. Mehta, MD Radiologist", (String)null, 4096, (DefaultConstructorMarker)null), new Report("rep2", "apt-cbc", "P00124", "Bronislaw Britto", "c1", "HarborView Imaging Centre", "Complete Blood Count (CBC)", "10 Nov 2025", "Hemoglobin: 14.8 g/dL (Normal). Total WBC Count: 6,800 /mcL (Normal). Platelets: 240,000 /mcL (Normal). RBC Indices: Normal normocytic normochromic morphology.", "Normal complete hematological profile within physiological limits.", "All values within healthy reference ranges.", "Dr. Shah, MD Pathologist", (String)null, 4096, (DefaultConstructorMarker)null)};
                  List reports = CollectionsKt.listOf(var35);
                  ReportDao var54 = db.reportDao();
                  var67 = (Continuation)this;
                  this.label = 7;
                  if (var54.insertReports(reports, var67) == var14) {
                     return var14;
                  }
               }

               InventoryItem[] var37 = new InventoryItem[]{new InventoryItem("inv1", "MRI Contrast Dye", "Consumables", 5, "units", 10, true, "Gadolinium-based contrast vials. Critical stock."), new InventoryItem("inv2", "Syringes", "Consumables", 120, "units", 50, true, "5ml sterile disposable syringes"), new InventoryItem("inv3", "Gloves", "Consumables", 500, "units", 100, true, "Nitrile powder-free examination gloves, Medium"), new InventoryItem("inv4", "Blood Collection Tubes", "Consumables", 50, "units", 60, true, "EDTA purple top tubes"), new InventoryItem("inv5", "Disinfectant", "Consumables", 12, "units", 5, true, "Hospital grade surface disinfectant solution"), new InventoryItem("inv6", "Gel (Ultrasound)", "Consumables", 20, "units", 10, true, "Acoustic transmission gel 250ml bottles")};
               List inventory = CollectionsKt.listOf(var37);
               InventoryDao var55 = db.inventoryDao();
               Continuation var69 = (Continuation)this;
               this.label = 8;
               if (var55.insertItems(inventory, var69) == var14) {
                  return var14;
               }

               Department[] var39 = new Department[]{new Department("dep1", "Radiology", 12, "MRI, CT Scan, X-Ray, Ultrasound", "Dr. Mehta"), new Department("dep2", "Pathology", 8, "Blood Tests, Biochemistry, Histopathology", "Dr. Shah"), new Department("dep3", "Cardiology", 6, "ECG, Echo, TMT, Cardiac Imaging", "Dr. Anita"), new Department("dep4", "Neurology", 5, "EEG, Nerve Conduction, Neuro Imaging", "Dr. Verma"), new Department("dep5", "Orthopaedics", 4, "X-Ray, CT, Bone Density, Arthroscopy", "Dr. Rao")};
               List departments = CollectionsKt.listOf(var39);
               HospitalAdminDao var56 = db.hospitalAdminDao();
               var69 = (Continuation)this;
               this.label = 9;
               if (var56.insertDepartments(departments, var69) == var14) {
                  return var14;
               }
            }

            StaffMember[] var41 = new StaffMember[]{new StaffMember("st1", "Dr. Mehta", "Radiologist", "Radiology", StaffStatus.ACTIVE, "+91 98765 11001", "dr.mehta@harborview.com"), new StaffMember("st2", "Dr. Shah", "Radiologist", "Radiology", StaffStatus.ACTIVE, "+91 98765 11002", "dr.shah@harborview.com"), new StaffMember("st3", "Anita Nair", "Lab Technician", "Pathology", StaffStatus.ACTIVE, "+91 98765 11003", "anita@harborview.com"), new StaffMember("st4", "Rohit Verma", "Receptionist", "Administration", StaffStatus.ON_LEAVE, "+91 98765 11004", "rohit@harborview.com"), new StaffMember("st5", "Kavita Rao", "Lab Technician", "Pathology", StaffStatus.ACTIVE, "+91 98765 11005", "kavita@harborview.com")};
            List staff = CollectionsKt.listOf(var41);
            HospitalAdminDao var57 = db.hospitalAdminDao();
            Continuation var71 = (Continuation)this;
            this.label = 10;
            if (var57.insertStaffMembers(staff, var71) == var14) {
               return var14;
            } else {
               NotificationItem[] var43 = new NotificationItem[]{new NotificationItem("n1", "Upcoming MRI Brain Test", "Your appointment at HarborView Imaging Centre is confirmed for 15 Nov 2025 at 10:00 AM.", NotificationType.APPOINTMENT, "10 mins ago", false, "apt1"), new NotificationItem("n2", "Time for Vitamin D3", "Scheduled dose at 8:00 PM. Take 1 tablet with water.", NotificationType.MEDICINE, "1 hour ago", false, "m2"), new NotificationItem("n3", "MRI Brain Report is Ready", "Dr. Mehta has verified your MRI Brain report. Tap to view and download PDF.", NotificationType.REPORT, "Yesterday", true, "rep1")};
               List notifications = CollectionsKt.listOf(var43);
               NotificationDao var58 = db.notificationDao();
               var71 = (Continuation)this;
               this.label = 11;
               if (var58.insertNotifications(notifications, var71) == var14) {
                  return var14;
               } else {
                  return Unit.INSTANCE;
               }
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }
}

