package com.medq.app.data.local;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.medq.app.data.model.Appointment;
import com.medq.app.data.model.Department;
import com.medq.app.data.model.DiagnosticCenter;
import com.medq.app.data.model.DiagnosticTest;
import com.medq.app.data.model.InventoryItem;
import com.medq.app.data.model.Medicine;
import com.medq.app.data.model.MedicineDose;
import com.medq.app.data.model.NotificationItem;
import com.medq.app.data.model.Report;
import com.medq.app.data.model.StaffMember;
import com.medq.app.data.model.User;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "userDao", "Lcom/medq/app/data/local/UserDao;", "diagnosticDao", "Lcom/medq/app/data/local/DiagnosticDao;", "appointmentDao", "Lcom/medq/app/data/local/AppointmentDao;", "medicineDao", "Lcom/medq/app/data/local/MedicineDao;", "reportDao", "Lcom/medq/app/data/local/ReportDao;", "inventoryDao", "Lcom/medq/app/data/local/InventoryDao;", "hospitalAdminDao", "Lcom/medq/app/data/local/HospitalAdminDao;", "notificationDao", "Lcom/medq/app/data/local/NotificationDao;", "Companion", "app_release"}
)
@Database(
   entities = {User.class, DiagnosticCenter.class, DiagnosticTest.class, Appointment.class, Medicine.class, MedicineDose.class, Report.class, InventoryItem.class, Department.class, StaffMember.class, NotificationItem.class},
   version = 2,
   exportSchema = false
)
@StabilityInferred(
   parameters = 1
)
public abstract class MedQDatabase extends RoomDatabase {
   @NotNull
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final int $stable;
   @Nullable
   private static volatile MedQDatabase INSTANCE;

   public MedQDatabase() {
   }

   @NotNull
   public abstract UserDao userDao();

   @NotNull
   public abstract DiagnosticDao diagnosticDao();

   @NotNull
   public abstract AppointmentDao appointmentDao();

   @NotNull
   public abstract MedicineDao medicineDao();

   @NotNull
   public abstract ReportDao reportDao();

   @NotNull
   public abstract InventoryDao inventoryDao();

   @NotNull
   public abstract HospitalAdminDao hospitalAdminDao();

   @NotNull
   public abstract NotificationDao notificationDao();

   // $FF: synthetic method
   public static final MedQDatabase access$getINSTANCE$cp() {
      return INSTANCE;
   }

   // $FF: synthetic method
   public static final void access$setINSTANCE$cp(MedQDatabase var0) {
      INSTANCE = var0;
   }

   V", "INSTANCE", "Lcom/medq/app/data/local/MedQDatabase;", "getDatabase", "context", "Landroid/content/Context;", "app_release"}
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final MedQDatabase getDatabase(@NotNull Context param1) {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}

