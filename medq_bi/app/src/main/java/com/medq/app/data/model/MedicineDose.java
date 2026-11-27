package com.medq.app.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "getId", "()Ljava/lang/String;", "getMedicineId", "getMedicineName", "getDosage", "getInstructions", "getDate", "getTimeSlot", "getStatus", "()Lcom/medq/app/data/model/DoseStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}
)
@Entity(
   tableName = "medicine_doses"
)
@StabilityInferred(
   parameters = 1
)
public final class MedicineDose {
   @PrimaryKey
   @NotNull
   private final String id;
   @NotNull
   private final String medicineId;
   @NotNull
   private final String medicineName;
   @NotNull
   private final String dosage;
   @NotNull
   private final String instructions;
   @NotNull
   private final String date;
   @NotNull
   private final String timeSlot;
   @NotNull
   private final DoseStatus status;
   public static final int $stable;

   public MedicineDose(@NotNull String id, @NotNull String medicineId, @NotNull String medicineName, @NotNull String dosage, @NotNull String instructions, @NotNull String date, @NotNull String timeSlot, @NotNull DoseStatus status) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(medicineId, "medicineId");
      Intrinsics.checkNotNullParameter(medicineName, "medicineName");
      Intrinsics.checkNotNullParameter(dosage, "dosage");
      Intrinsics.checkNotNullParameter(instructions, "instructions");
      Intrinsics.checkNotNullParameter(date, "date");
      Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
      Intrinsics.checkNotNullParameter(status, "status");
      super();
      this.id = id;
      this.medicineId = medicineId;
      this.medicineName = medicineName;
      this.dosage = dosage;
      this.instructions = instructions;
      this.date = date;
      this.timeSlot = timeSlot;
      this.status = status;
   }

   // $FF: synthetic method
   public MedicineDose(String var1, String var2, String var3, String var4, String var5, String var6, String var7, DoseStatus var8, int var9, DefaultConstructorMarker var10) {
      if ((var9 & 128) != 0) {
         var8 = DoseStatus.PENDING;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getMedicineId() {
      return this.medicineId;
   }

   @NotNull
   public final String getMedicineName() {
      return this.medicineName;
   }

   @NotNull
   public final String getDosage() {
      return this.dosage;
   }

   @NotNull
   public final String getInstructions() {
      return this.instructions;
   }

   @NotNull
   public final String getDate() {
      return this.date;
   }

   @NotNull
   public final String getTimeSlot() {
      return this.timeSlot;
   }

   @NotNull
   public final DoseStatus getStatus() {
      return this.status;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.medicineId;
   }

   @NotNull
   public final String component3() {
      return this.medicineName;
   }

   @NotNull
   public final String component4() {
      return this.dosage;
   }

   @NotNull
   public final String component5() {
      return this.instructions;
   }

   @NotNull
   public final String component6() {
      return this.date;
   }

   @NotNull
   public final String component7() {
      return this.timeSlot;
   }

   @NotNull
   public final DoseStatus component8() {
      return this.status;
   }

   @NotNull
   public final MedicineDose copy(@NotNull String id, @NotNull String medicineId, @NotNull String medicineName, @NotNull String dosage, @NotNull String instructions, @NotNull String date, @NotNull String timeSlot, @NotNull DoseStatus status) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(medicineId, "medicineId");
      Intrinsics.checkNotNullParameter(medicineName, "medicineName");
      Intrinsics.checkNotNullParameter(dosage, "dosage");
      Intrinsics.checkNotNullParameter(instructions, "instructions");
      Intrinsics.checkNotNullParameter(date, "date");
      Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
      Intrinsics.checkNotNullParameter(status, "status");
      return new MedicineDose(id, medicineId, medicineName, dosage, instructions, date, timeSlot, status);
   }

   // $FF: synthetic method
   public static MedicineDose copy$default(MedicineDose var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, DoseStatus var8, int var9, Object var10) {
      if ((var9 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var9 & 2) != 0) {
         var2 = var0.medicineId;
      }

      if ((var9 & 4) != 0) {
         var3 = var0.medicineName;
      }

      if ((var9 & 8) != 0) {
         var4 = var0.dosage;
      }

      if ((var9 & 16) != 0) {
         var5 = var0.instructions;
      }

      if ((var9 & 32) != 0) {
         var6 = var0.date;
      }

      if ((var9 & 64) != 0) {
         var7 = var0.timeSlot;
      }

      if ((var9 & 128) != 0) {
         var8 = var0.status;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @NotNull
   public String toString() {
      return "MedicineDose(id=" + this.id + ", medicineId=" + this.medicineId + ", medicineName=" + this.medicineName + ", dosage=" + this.dosage + ", instructions=" + this.instructions + ", date=" + this.date + ", timeSlot=" + this.timeSlot + ", status=" + this.status + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.medicineId.hashCode();
      result = result * 31 + this.medicineName.hashCode();
      result = result * 31 + this.dosage.hashCode();
      result = result * 31 + this.instructions.hashCode();
      result = result * 31 + this.date.hashCode();
      result = result * 31 + this.timeSlot.hashCode();
      result = result * 31 + this.status.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof MedicineDose)) {
         return false;
      } else {
         MedicineDose var2 = (MedicineDose)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.medicineId, var2.medicineId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.medicineName, var2.medicineName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.dosage, var2.dosage)) {
            return false;
         } else if (!Intrinsics.areEqual(this.instructions, var2.instructions)) {
            return false;
         } else if (!Intrinsics.areEqual(this.date, var2.date)) {
            return false;
         } else if (!Intrinsics.areEqual(this.timeSlot, var2.timeSlot)) {
            return false;
         } else {
            return this.status == var2.status;
         }
      }
   }
}

