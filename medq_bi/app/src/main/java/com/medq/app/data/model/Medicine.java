package com.medq.app.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u001a\u0004\u0018\u00010\u0001HÃ–\u0003J\t\u0010*\u001a\u00020+HÃ–\u0001J\t\u0010,\u001a\u00020\u0003HÃ–\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004Â¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\rÂ¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\rÂ¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001bÂ¨\u0006-"},
   d2 = {"Lcom/medq/app/data/model/Medicine;", "", "id", "", "patientId", "name", "dosage", "frequency", "timeOfDay", "duration", "startDate", "instructions", "isReminderEnabled", "", "isTakenToday", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getId", "()Ljava/lang/String;", "getPatientId", "getName", "getDosage", "getFrequency", "getTimeOfDay", "getDuration", "getStartDate", "getInstructions", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}
)
@Entity(
   tableName = "medicines"
)
@StabilityInferred(
   parameters = 1
)
public final class Medicine {
   @PrimaryKey
   @NotNull
   private final String id;
   @NotNull
   private final String patientId;
   @NotNull
   private final String name;
   @NotNull
   private final String dosage;
   @NotNull
   private final String frequency;
   @NotNull
   private final String timeOfDay;
   @NotNull
   private final String duration;
   @NotNull
   private final String startDate;
   @NotNull
   private final String instructions;
   private final boolean isReminderEnabled;
   private final boolean isTakenToday;
   public static final int $stable;

   public Medicine(@NotNull String id, @NotNull String patientId, @NotNull String name, @NotNull String dosage, @NotNull String frequency, @NotNull String timeOfDay, @NotNull String duration, @NotNull String startDate, @NotNull String instructions, boolean isReminderEnabled, boolean isTakenToday) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(patientId, "patientId");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(dosage, "dosage");
      Intrinsics.checkNotNullParameter(frequency, "frequency");
      Intrinsics.checkNotNullParameter(timeOfDay, "timeOfDay");
      Intrinsics.checkNotNullParameter(duration, "duration");
      Intrinsics.checkNotNullParameter(startDate, "startDate");
      Intrinsics.checkNotNullParameter(instructions, "instructions");
      super();
      this.id = id;
      this.patientId = patientId;
      this.name = name;
      this.dosage = dosage;
      this.frequency = frequency;
      this.timeOfDay = timeOfDay;
      this.duration = duration;
      this.startDate = startDate;
      this.instructions = instructions;
      this.isReminderEnabled = isReminderEnabled;
      this.isTakenToday = isTakenToday;
   }

   // $FF: synthetic method
   public Medicine(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, boolean var10, boolean var11, int var12, DefaultConstructorMarker var13) {
      if ((var12 & 512) != 0) {
         var10 = true;
      }

      if ((var12 & 1024) != 0) {
         var11 = false;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getPatientId() {
      return this.patientId;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getDosage() {
      return this.dosage;
   }

   @NotNull
   public final String getFrequency() {
      return this.frequency;
   }

   @NotNull
   public final String getTimeOfDay() {
      return this.timeOfDay;
   }

   @NotNull
   public final String getDuration() {
      return this.duration;
   }

   @NotNull
   public final String getStartDate() {
      return this.startDate;
   }

   @NotNull
   public final String getInstructions() {
      return this.instructions;
   }

   public final boolean isReminderEnabled() {
      return this.isReminderEnabled;
   }

   public final boolean isTakenToday() {
      return this.isTakenToday;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.patientId;
   }

   @NotNull
   public final String component3() {
      return this.name;
   }

   @NotNull
   public final String component4() {
      return this.dosage;
   }

   @NotNull
   public final String component5() {
      return this.frequency;
   }

   @NotNull
   public final String component6() {
      return this.timeOfDay;
   }

   @NotNull
   public final String component7() {
      return this.duration;
   }

   @NotNull
   public final String component8() {
      return this.startDate;
   }

   @NotNull
   public final String component9() {
      return this.instructions;
   }

   public final boolean component10() {
      return this.isReminderEnabled;
   }

   public final boolean component11() {
      return this.isTakenToday;
   }

   @NotNull
   public final Medicine copy(@NotNull String id, @NotNull String patientId, @NotNull String name, @NotNull String dosage, @NotNull String frequency, @NotNull String timeOfDay, @NotNull String duration, @NotNull String startDate, @NotNull String instructions, boolean isReminderEnabled, boolean isTakenToday) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(patientId, "patientId");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(dosage, "dosage");
      Intrinsics.checkNotNullParameter(frequency, "frequency");
      Intrinsics.checkNotNullParameter(timeOfDay, "timeOfDay");
      Intrinsics.checkNotNullParameter(duration, "duration");
      Intrinsics.checkNotNullParameter(startDate, "startDate");
      Intrinsics.checkNotNullParameter(instructions, "instructions");
      return new Medicine(id, patientId, name, dosage, frequency, timeOfDay, duration, startDate, instructions, isReminderEnabled, isTakenToday);
   }

   // $FF: synthetic method
   public static Medicine copy$default(Medicine var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, boolean var10, boolean var11, int var12, Object var13) {
      if ((var12 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var12 & 2) != 0) {
         var2 = var0.patientId;
      }

      if ((var12 & 4) != 0) {
         var3 = var0.name;
      }

      if ((var12 & 8) != 0) {
         var4 = var0.dosage;
      }

      if ((var12 & 16) != 0) {
         var5 = var0.frequency;
      }

      if ((var12 & 32) != 0) {
         var6 = var0.timeOfDay;
      }

      if ((var12 & 64) != 0) {
         var7 = var0.duration;
      }

      if ((var12 & 128) != 0) {
         var8 = var0.startDate;
      }

      if ((var12 & 256) != 0) {
         var9 = var0.instructions;
      }

      if ((var12 & 512) != 0) {
         var10 = var0.isReminderEnabled;
      }

      if ((var12 & 1024) != 0) {
         var11 = var0.isTakenToday;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @NotNull
   public String toString() {
      return "Medicine(id=" + this.id + ", patientId=" + this.patientId + ", name=" + this.name + ", dosage=" + this.dosage + ", frequency=" + this.frequency + ", timeOfDay=" + this.timeOfDay + ", duration=" + this.duration + ", startDate=" + this.startDate + ", instructions=" + this.instructions + ", isReminderEnabled=" + this.isReminderEnabled + ", isTakenToday=" + this.isTakenToday + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.patientId.hashCode();
      result = result * 31 + this.name.hashCode();
      result = result * 31 + this.dosage.hashCode();
      result = result * 31 + this.frequency.hashCode();
      result = result * 31 + this.timeOfDay.hashCode();
      result = result * 31 + this.duration.hashCode();
      result = result * 31 + this.startDate.hashCode();
      result = result * 31 + this.instructions.hashCode();
      result = result * 31 + Boolean.hashCode(this.isReminderEnabled);
      result = result * 31 + Boolean.hashCode(this.isTakenToday);
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Medicine)) {
         return false;
      } else {
         Medicine var2 = (Medicine)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.patientId, var2.patientId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.dosage, var2.dosage)) {
            return false;
         } else if (!Intrinsics.areEqual(this.frequency, var2.frequency)) {
            return false;
         } else if (!Intrinsics.areEqual(this.timeOfDay, var2.timeOfDay)) {
            return false;
         } else if (!Intrinsics.areEqual(this.duration, var2.duration)) {
            return false;
         } else if (!Intrinsics.areEqual(this.startDate, var2.startDate)) {
            return false;
         } else if (!Intrinsics.areEqual(this.instructions, var2.instructions)) {
            return false;
         } else if (this.isReminderEnabled != var2.isReminderEnabled) {
            return false;
         } else {
            return this.isTakenToday == var2.isTakenToday;
         }
      }
   }
}

