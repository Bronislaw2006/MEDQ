package com.medq.app.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:%\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003Â¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001%-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQÂ¨\u0006R"},
   d2 = {"Lcom/medq/app/navigation/Screen;", "", "route", "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "Splash", "Onboarding", "RoleSelection", "Login", "SignUp", "ForgotPassword", "PatientHome", "DiagnosticCenters", "DiagnosticCenterDetail", "SelectDateTime", "BookingConfirmation", "PatientBookings", "PatientMeds", "MedicineCalendar", "MedicineReminders", "AddMedicine", "PatientReports", "ReportDetail", "AskMedQ", "PatientProfile", "PatientSettings", "HelpSupport", "Notifications", "HospitalHome", "HospitalAppointments", "HospitalAppointmentDetail", "HospitalPatients", "HospitalPatientProfile", "HospitalTests", "HospitalInventory", "AddInventoryItem", "HospitalAnalytics", "HospitalMore", "HospitalDepartments", "HospitalStaff", "HospitalDetails", "HospitalQrScanner", "Lcom/medq/app/navigation/Screen$AddInventoryItem;", "Lcom/medq/app/navigation/Screen$AddMedicine;", "Lcom/medq/app/navigation/Screen$AskMedQ;", "Lcom/medq/app/navigation/Screen$BookingConfirmation;", "Lcom/medq/app/navigation/Screen$DiagnosticCenterDetail;", "Lcom/medq/app/navigation/Screen$DiagnosticCenters;", "Lcom/medq/app/navigation/Screen$ForgotPassword;", "Lcom/medq/app/navigation/Screen$HelpSupport;", "Lcom/medq/app/navigation/Screen$HospitalAnalytics;", "Lcom/medq/app/navigation/Screen$HospitalAppointmentDetail;", "Lcom/medq/app/navigation/Screen$HospitalAppointments;", "Lcom/medq/app/navigation/Screen$HospitalDepartments;", "Lcom/medq/app/navigation/Screen$HospitalDetails;", "Lcom/medq/app/navigation/Screen$HospitalHome;", "Lcom/medq/app/navigation/Screen$HospitalInventory;", "Lcom/medq/app/navigation/Screen$HospitalMore;", "Lcom/medq/app/navigation/Screen$HospitalPatientProfile;", "Lcom/medq/app/navigation/Screen$HospitalPatients;", "Lcom/medq/app/navigation/Screen$HospitalQrScanner;", "Lcom/medq/app/navigation/Screen$HospitalStaff;", "Lcom/medq/app/navigation/Screen$HospitalTests;", "Lcom/medq/app/navigation/Screen$Login;", "Lcom/medq/app/navigation/Screen$MedicineCalendar;", "Lcom/medq/app/navigation/Screen$MedicineReminders;", "Lcom/medq/app/navigation/Screen$Notifications;", "Lcom/medq/app/navigation/Screen$Onboarding;", "Lcom/medq/app/navigation/Screen$PatientBookings;", "Lcom/medq/app/navigation/Screen$PatientHome;", "Lcom/medq/app/navigation/Screen$PatientMeds;", "Lcom/medq/app/navigation/Screen$PatientProfile;", "Lcom/medq/app/navigation/Screen$PatientReports;", "Lcom/medq/app/navigation/Screen$PatientSettings;", "Lcom/medq/app/navigation/Screen$ReportDetail;", "Lcom/medq/app/navigation/Screen$RoleSelection;", "Lcom/medq/app/navigation/Screen$SelectDateTime;", "Lcom/medq/app/navigation/Screen$SignUp;", "Lcom/medq/app/navigation/Screen$Splash;", "app_release"}
)
@StabilityInferred(
   parameters = 1
)
public abstract sealed class Screen {
   @NotNull
   private final String route;
   public static final int $stable;

   private Screen(String route) {
      this.route = route;
   }

   @NotNull
   public final String getRoute() {
      return this.route;
   }

   // $FF: synthetic method
   public Screen(String route, DefaultConstructorMarker $constructor_marker) {
      this(route);
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class Splash extends Screen {
      @NotNull
      public static final Splash INSTANCE = new Splash();
      public static final int $stable;

      private Splash() {
         super("splash", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "Splash";
      }

      public int hashCode() {
         return -353704200;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Splash)) {
            return false;
         } else {
            Splash var10000 = (Splash)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class Onboarding extends Screen {
      @NotNull
      public static final Onboarding INSTANCE = new Onboarding();
      public static final int $stable;

      private Onboarding() {
         super("onboarding", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "Onboarding";
      }

      public int hashCode() {
         return -623885780;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Onboarding)) {
            return false;
         } else {
            Onboarding var10000 = (Onboarding)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class RoleSelection extends Screen {
      @NotNull
      public static final RoleSelection INSTANCE = new RoleSelection();
      public static final int $stable;

      private RoleSelection() {
         super("role_selection", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "RoleSelection";
      }

      public int hashCode() {
         return -399678459;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof RoleSelection)) {
            return false;
         } else {
            RoleSelection var10000 = (RoleSelection)other;
            return true;
         }
      }
   }

   V", "createRoute", "", "role", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class Login extends Screen {
      @NotNull
      public static final Login INSTANCE = new Login();
      public static final int $stable;

      private Login() {
         super("login/{role}", (DefaultConstructorMarker)null);
      }

      @NotNull
      public final String createRoute(@NotNull String role) {
         Intrinsics.checkNotNullParameter(role, "role");
         return "login/" + role;
      }

      @NotNull
      public String toString() {
         return "Login";
      }

      public int hashCode() {
         return 259185848;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Login)) {
            return false;
         } else {
            Login var10000 = (Login)other;
            return true;
         }
      }
   }

   V", "createRoute", "", "role", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class SignUp extends Screen {
      @NotNull
      public static final SignUp INSTANCE = new SignUp();
      public static final int $stable;

      private SignUp() {
         super("signup/{role}", (DefaultConstructorMarker)null);
      }

      @NotNull
      public final String createRoute(@NotNull String role) {
         Intrinsics.checkNotNullParameter(role, "role");
         return "signup/" + role;
      }

      @NotNull
      public String toString() {
         return "SignUp";
      }

      public int hashCode() {
         return -360306231;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof SignUp)) {
            return false;
         } else {
            SignUp var10000 = (SignUp)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class ForgotPassword extends Screen {
      @NotNull
      public static final ForgotPassword INSTANCE = new ForgotPassword();
      public static final int $stable;

      private ForgotPassword() {
         super("forgot_password", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "ForgotPassword";
      }

      public int hashCode() {
         return 841206383;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ForgotPassword)) {
            return false;
         } else {
            ForgotPassword var10000 = (ForgotPassword)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class PatientHome extends Screen {
      @NotNull
      public static final PatientHome INSTANCE = new PatientHome();
      public static final int $stable;

      private PatientHome() {
         super("patient_home", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "PatientHome";
      }

      public int hashCode() {
         return 2005057427;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof PatientHome)) {
            return false;
         } else {
            PatientHome var10000 = (PatientHome)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class DiagnosticCenters extends Screen {
      @NotNull
      public static final DiagnosticCenters INSTANCE = new DiagnosticCenters();
      public static final int $stable;

      private DiagnosticCenters() {
         super("diagnostic_centers", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "DiagnosticCenters";
      }

      public int hashCode() {
         return 1068158950;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DiagnosticCenters)) {
            return false;
         } else {
            DiagnosticCenters var10000 = (DiagnosticCenters)other;
            return true;
         }
      }
   }

   V", "createRoute", "", "centerId", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class DiagnosticCenterDetail extends Screen {
      @NotNull
      public static final DiagnosticCenterDetail INSTANCE = new DiagnosticCenterDetail();
      public static final int $stable;

      private DiagnosticCenterDetail() {
         super("center_detail/{centerId}", (DefaultConstructorMarker)null);
      }

      @NotNull
      public final String createRoute(@NotNull String centerId) {
         Intrinsics.checkNotNullParameter(centerId, "centerId");
         return "center_detail/" + centerId;
      }

      @NotNull
      public String toString() {
         return "DiagnosticCenterDetail";
      }

      public int hashCode() {
         return 1942676702;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof DiagnosticCenterDetail)) {
            return false;
         } else {
            DiagnosticCenterDetail var10000 = (DiagnosticCenterDetail)other;
            return true;
         }
      }
   }

   V", "createRoute", "", "centerId", "testId", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class SelectDateTime extends Screen {
      @NotNull
      public static final SelectDateTime INSTANCE = new SelectDateTime();
      public static final int $stable;

      private SelectDateTime() {
         super("select_date_time/{centerId}/{testId}", (DefaultConstructorMarker)null);
      }

      @NotNull
      public final String createRoute(@NotNull String centerId, @NotNull String testId) {
         Intrinsics.checkNotNullParameter(centerId, "centerId");
         Intrinsics.checkNotNullParameter(testId, "testId");
         return "select_date_time/" + centerId + "/" + testId;
      }

      @NotNull
      public String toString() {
         return "SelectDateTime";
      }

      public int hashCode() {
         return -1338660792;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof SelectDateTime)) {
            return false;
         } else {
            SelectDateTime var10000 = (SelectDateTime)other;
            return true;
         }
      }
   }

   V", "createRoute", "", "appointmentId", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class BookingConfirmation extends Screen {
      @NotNull
      public static final BookingConfirmation INSTANCE = new BookingConfirmation();
      public static final int $stable;

      private BookingConfirmation() {
         super("booking_confirmation/{appointmentId}", (DefaultConstructorMarker)null);
      }

      @NotNull
      public final String createRoute(@NotNull String appointmentId) {
         Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
         return "booking_confirmation/" + appointmentId;
      }

      @NotNull
      public String toString() {
         return "BookingConfirmation";
      }

      public int hashCode() {
         return 1315316285;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof BookingConfirmation)) {
            return false;
         } else {
            BookingConfirmation var10000 = (BookingConfirmation)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class PatientBookings extends Screen {
      @NotNull
      public static final PatientBookings INSTANCE = new PatientBookings();
      public static final int $stable;

      private PatientBookings() {
         super("patient_bookings", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "PatientBookings";
      }

      public int hashCode() {
         return 113988590;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof PatientBookings)) {
            return false;
         } else {
            PatientBookings var10000 = (PatientBookings)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class PatientMeds extends Screen {
      @NotNull
      public static final PatientMeds INSTANCE = new PatientMeds();
      public static final int $stable;

      private PatientMeds() {
         super("patient_meds", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "PatientMeds";
      }

      public int hashCode() {
         return 2005196507;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof PatientMeds)) {
            return false;
         } else {
            PatientMeds var10000 = (PatientMeds)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class MedicineCalendar extends Screen {
      @NotNull
      public static final MedicineCalendar INSTANCE = new MedicineCalendar();
      public static final int $stable;

      private MedicineCalendar() {
         super("medicine_calendar", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "MedicineCalendar";
      }

      public int hashCode() {
         return 1299437289;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof MedicineCalendar)) {
            return false;
         } else {
            MedicineCalendar var10000 = (MedicineCalendar)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class MedicineReminders extends Screen {
      @NotNull
      public static final MedicineReminders INSTANCE = new MedicineReminders();
      public static final int $stable;

      private MedicineReminders() {
         super("medicine_reminders", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "MedicineReminders";
      }

      public int hashCode() {
         return -330831882;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof MedicineReminders)) {
            return false;
         } else {
            MedicineReminders var10000 = (MedicineReminders)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class AddMedicine extends Screen {
      @NotNull
      public static final AddMedicine INSTANCE = new AddMedicine();
      public static final int $stable;

      private AddMedicine() {
         super("add_medicine", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "AddMedicine";
      }

      public int hashCode() {
         return -395216886;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof AddMedicine)) {
            return false;
         } else {
            AddMedicine var10000 = (AddMedicine)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class PatientReports extends Screen {
      @NotNull
      public static final PatientReports INSTANCE = new PatientReports();
      public static final int $stable;

      private PatientReports() {
         super("patient_reports", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "PatientReports";
      }

      public int hashCode() {
         return -1737352565;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof PatientReports)) {
            return false;
         } else {
            PatientReports var10000 = (PatientReports)other;
            return true;
         }
      }
   }

   V", "createRoute", "", "reportId", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class ReportDetail extends Screen {
      @NotNull
      public static final ReportDetail INSTANCE = new ReportDetail();
      public static final int $stable;

      private ReportDetail() {
         super("report_detail/{reportId}", (DefaultConstructorMarker)null);
      }

      @NotNull
      public final String createRoute(@NotNull String reportId) {
         Intrinsics.checkNotNullParameter(reportId, "reportId");
         return "report_detail/" + reportId;
      }

      @NotNull
      public String toString() {
         return "ReportDetail";
      }

      public int hashCode() {
         return -1211699594;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ReportDetail)) {
            return false;
         } else {
            ReportDetail var10000 = (ReportDetail)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class AskMedQ extends Screen {
      @NotNull
      public static final AskMedQ INSTANCE = new AskMedQ();
      public static final int $stable;

      private AskMedQ() {
         super("ask_medq", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "AskMedQ";
      }

      public int hashCode() {
         return -1085738067;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof AskMedQ)) {
            return false;
         } else {
            AskMedQ var10000 = (AskMedQ)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class PatientProfile extends Screen {
      @NotNull
      public static final PatientProfile INSTANCE = new PatientProfile();
      public static final int $stable;

      private PatientProfile() {
         super("patient_profile", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "PatientProfile";
      }

      public int hashCode() {
         return 1153585781;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof PatientProfile)) {
            return false;
         } else {
            PatientProfile var10000 = (PatientProfile)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class PatientSettings extends Screen {
      @NotNull
      public static final PatientSettings INSTANCE = new PatientSettings();
      public static final int $stable;

      private PatientSettings() {
         super("patient_settings", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "PatientSettings";
      }

      public int hashCode() {
         return -456651561;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof PatientSettings)) {
            return false;
         } else {
            PatientSettings var10000 = (PatientSettings)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HelpSupport extends Screen {
      @NotNull
      public static final HelpSupport INSTANCE = new HelpSupport();
      public static final int $stable;

      private HelpSupport() {
         super("help_support", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HelpSupport";
      }

      public int hashCode() {
         return 706954077;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HelpSupport)) {
            return false;
         } else {
            HelpSupport var10000 = (HelpSupport)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class Notifications extends Screen {
      @NotNull
      public static final Notifications INSTANCE = new Notifications();
      public static final int $stable;

      private Notifications() {
         super("notifications", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "Notifications";
      }

      public int hashCode() {
         return 1694810935;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Notifications)) {
            return false;
         } else {
            Notifications var10000 = (Notifications)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalHome extends Screen {
      @NotNull
      public static final HospitalHome INSTANCE = new HospitalHome();
      public static final int $stable;

      private HospitalHome() {
         super("hospital_home", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HospitalHome";
      }

      public int hashCode() {
         return 935790090;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalHome)) {
            return false;
         } else {
            HospitalHome var10000 = (HospitalHome)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalAppointments extends Screen {
      @NotNull
      public static final HospitalAppointments INSTANCE = new HospitalAppointments();
      public static final int $stable;

      private HospitalAppointments() {
         super("hospital_appointments", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HospitalAppointments";
      }

      public int hashCode() {
         return 252301023;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalAppointments)) {
            return false;
         } else {
            HospitalAppointments var10000 = (HospitalAppointments)other;
            return true;
         }
      }
   }

   V", "createRoute", "", "appointmentId", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalAppointmentDetail extends Screen {
      @NotNull
      public static final HospitalAppointmentDetail INSTANCE = new HospitalAppointmentDetail();
      public static final int $stable;

      private HospitalAppointmentDetail() {
         super("hospital_appointment_detail/{appointmentId}", (DefaultConstructorMarker)null);
      }

      @NotNull
      public final String createRoute(@NotNull String appointmentId) {
         Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
         return "hospital_appointment_detail/" + appointmentId;
      }

      @NotNull
      public String toString() {
         return "HospitalAppointmentDetail";
      }

      public int hashCode() {
         return -1493083771;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalAppointmentDetail)) {
            return false;
         } else {
            HospitalAppointmentDetail var10000 = (HospitalAppointmentDetail)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalPatients extends Screen {
      @NotNull
      public static final HospitalPatients INSTANCE = new HospitalPatients();
      public static final int $stable;

      private HospitalPatients() {
         super("hospital_patients", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HospitalPatients";
      }

      public int hashCode() {
         return -1205012039;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalPatients)) {
            return false;
         } else {
            HospitalPatients var10000 = (HospitalPatients)other;
            return true;
         }
      }
   }

   V", "createRoute", "", "patientId", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalPatientProfile extends Screen {
      @NotNull
      public static final HospitalPatientProfile INSTANCE = new HospitalPatientProfile();
      public static final int $stable;

      private HospitalPatientProfile() {
         super("hospital_patient_profile/{patientId}", (DefaultConstructorMarker)null);
      }

      @NotNull
      public final String createRoute(@NotNull String patientId) {
         Intrinsics.checkNotNullParameter(patientId, "patientId");
         return "hospital_patient_profile/" + patientId;
      }

      @NotNull
      public String toString() {
         return "HospitalPatientProfile";
      }

      public int hashCode() {
         return -1635152305;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalPatientProfile)) {
            return false;
         } else {
            HospitalPatientProfile var10000 = (HospitalPatientProfile)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalTests extends Screen {
      @NotNull
      public static final HospitalTests INSTANCE = new HospitalTests();
      public static final int $stable;

      private HospitalTests() {
         super("hospital_tests", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HospitalTests";
      }

      public int hashCode() {
         return -1044487594;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalTests)) {
            return false;
         } else {
            HospitalTests var10000 = (HospitalTests)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalInventory extends Screen {
      @NotNull
      public static final HospitalInventory INSTANCE = new HospitalInventory();
      public static final int $stable;

      private HospitalInventory() {
         super("hospital_inventory", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HospitalInventory";
      }

      public int hashCode() {
         return -377681135;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalInventory)) {
            return false;
         } else {
            HospitalInventory var10000 = (HospitalInventory)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class AddInventoryItem extends Screen {
      @NotNull
      public static final AddInventoryItem INSTANCE = new AddInventoryItem();
      public static final int $stable;

      private AddInventoryItem() {
         super("add_inventory_item", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "AddInventoryItem";
      }

      public int hashCode() {
         return -429229377;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof AddInventoryItem)) {
            return false;
         } else {
            AddInventoryItem var10000 = (AddInventoryItem)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalAnalytics extends Screen {
      @NotNull
      public static final HospitalAnalytics INSTANCE = new HospitalAnalytics();
      public static final int $stable;

      private HospitalAnalytics() {
         super("hospital_analytics", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HospitalAnalytics";
      }

      public int hashCode() {
         return -50098885;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalAnalytics)) {
            return false;
         } else {
            HospitalAnalytics var10000 = (HospitalAnalytics)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalMore extends Screen {
      @NotNull
      public static final HospitalMore INSTANCE = new HospitalMore();
      public static final int $stable;

      private HospitalMore() {
         super("hospital_more", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HospitalMore";
      }

      public int hashCode() {
         return 935939200;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalMore)) {
            return false;
         } else {
            HospitalMore var10000 = (HospitalMore)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalDepartments extends Screen {
      @NotNull
      public static final HospitalDepartments INSTANCE = new HospitalDepartments();
      public static final int $stable;

      private HospitalDepartments() {
         super("hospital_departments", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HospitalDepartments";
      }

      public int hashCode() {
         return -1179549738;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalDepartments)) {
            return false;
         } else {
            HospitalDepartments var10000 = (HospitalDepartments)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalStaff extends Screen {
      @NotNull
      public static final HospitalStaff INSTANCE = new HospitalStaff();
      public static final int $stable;

      private HospitalStaff() {
         super("hospital_staff", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HospitalStaff";
      }

      public int hashCode() {
         return -1044981995;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalStaff)) {
            return false;
         } else {
            HospitalStaff var10000 = (HospitalStaff)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalDetails extends Screen {
      @NotNull
      public static final HospitalDetails INSTANCE = new HospitalDetails();
      public static final int $stable;

      private HospitalDetails() {
         super("hospital_details", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HospitalDetails";
      }

      public int hashCode() {
         return -45036233;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalDetails)) {
            return false;
         } else {
            HospitalDetails var10000 = (HospitalDetails)other;
            return true;
         }
      }
   }

   V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class HospitalQrScanner extends Screen {
      @NotNull
      public static final HospitalQrScanner INSTANCE = new HospitalQrScanner();
      public static final int $stable;

      private HospitalQrScanner() {
         super("hospital_qr_scanner", (DefaultConstructorMarker)null);
      }

      @NotNull
      public String toString() {
         return "HospitalQrScanner";
      }

      public int hashCode() {
         return -343442862;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof HospitalQrScanner)) {
            return false;
         } else {
            HospitalQrScanner var10000 = (HospitalQrScanner)other;
            return true;
         }
      }
   }
}

