package com.medq.app.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u0010\u001aR\u0011\u0010\u0013\u001a\u00020\u0014Â¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0015\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0011\u0010\u0016\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001aÂ¨\u0006G"},
   d2 = {"Lcom/medq/app/data/model/Appointment;", "", "id", "", "bookingReference", "patientId", "patientName", "patientPhone", "centerId", "centerName", "centerAddress", "testId", "testName", "testCategory", "date", "timeSlot", "status", "Lcom/medq/app/data/model/AppointmentStatus;", "paymentStatus", "amount", "", "notes", "qrCodePayload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/medq/app/data/model/AppointmentStatus;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getBookingReference", "getPatientId", "getPatientName", "getPatientPhone", "getCenterId", "getCenterName", "getCenterAddress", "getTestId", "getTestName", "getTestCategory", "getDate", "getTimeSlot", "getStatus", "()Lcom/medq/app/data/model/AppointmentStatus;", "getPaymentStatus", "getAmount", "()D", "getNotes", "getQrCodePayload", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}
)
@Entity(
   tableName = "appointments"
)
@StabilityInferred(
   parameters = 1
)
public final class Appointment {
   @PrimaryKey
   @NotNull
   private final String id;
   @NotNull
   private final String bookingReference;
   @NotNull
   private final String patientId;
   @NotNull
   private final String patientName;
   @NotNull
   private final String patientPhone;
   @NotNull
   private final String centerId;
   @NotNull
   private final String centerName;
   @NotNull
   private final String centerAddress;
   @NotNull
   private final String testId;
   @NotNull
   private final String testName;
   @NotNull
   private final String testCategory;
   @NotNull
   private final String date;
   @NotNull
   private final String timeSlot;
   @NotNull
   private final AppointmentStatus status;
   @NotNull
   private final String paymentStatus;
   private final double amount;
   @NotNull
   private final String notes;
   @NotNull
   private final String qrCodePayload;
   public static final int $stable;

   public Appointment(@NotNull String id, @NotNull String bookingReference, @NotNull String patientId, @NotNull String patientName, @NotNull String patientPhone, @NotNull String centerId, @NotNull String centerName, @NotNull String centerAddress, @NotNull String testId, @NotNull String testName, @NotNull String testCategory, @NotNull String date, @NotNull String timeSlot, @NotNull AppointmentStatus status, @NotNull String paymentStatus, double amount, @NotNull String notes, @NotNull String qrCodePayload) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(bookingReference, "bookingReference");
      Intrinsics.checkNotNullParameter(patientId, "patientId");
      Intrinsics.checkNotNullParameter(patientName, "patientName");
      Intrinsics.checkNotNullParameter(patientPhone, "patientPhone");
      Intrinsics.checkNotNullParameter(centerId, "centerId");
      Intrinsics.checkNotNullParameter(centerName, "centerName");
      Intrinsics.checkNotNullParameter(centerAddress, "centerAddress");
      Intrinsics.checkNotNullParameter(testId, "testId");
      Intrinsics.checkNotNullParameter(testName, "testName");
      Intrinsics.checkNotNullParameter(testCategory, "testCategory");
      Intrinsics.checkNotNullParameter(date, "date");
      Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
      Intrinsics.checkNotNullParameter(status, "status");
      Intrinsics.checkNotNullParameter(paymentStatus, "paymentStatus");
      Intrinsics.checkNotNullParameter(notes, "notes");
      Intrinsics.checkNotNullParameter(qrCodePayload, "qrCodePayload");
      super();
      this.id = id;
      this.bookingReference = bookingReference;
      this.patientId = patientId;
      this.patientName = patientName;
      this.patientPhone = patientPhone;
      this.centerId = centerId;
      this.centerName = centerName;
      this.centerAddress = centerAddress;
      this.testId = testId;
      this.testName = testName;
      this.testCategory = testCategory;
      this.date = date;
      this.timeSlot = timeSlot;
      this.status = status;
      this.paymentStatus = paymentStatus;
      this.amount = amount;
      this.notes = notes;
      this.qrCodePayload = qrCodePayload;
   }

   // $FF: synthetic method
   public Appointment(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12, String var13, AppointmentStatus var14, String var15, double var16, String var18, String var19, int var20, DefaultConstructorMarker var21) {
      if ((var20 & 8192) != 0) {
         var14 = AppointmentStatus.CONFIRMED;
      }

      if ((var20 & 16384) != 0) {
         var15 = "Paid";
      }

      if ((var20 & 65536) != 0) {
         var18 = "No special instructions";
      }

      if ((var20 & 131072) != 0) {
         var19 = var2;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var18, var19);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getBookingReference() {
      return this.bookingReference;
   }

   @NotNull
   public final String getPatientId() {
      return this.patientId;
   }

   @NotNull
   public final String getPatientName() {
      return this.patientName;
   }

   @NotNull
   public final String getPatientPhone() {
      return this.patientPhone;
   }

   @NotNull
   public final String getCenterId() {
      return this.centerId;
   }

   @NotNull
   public final String getCenterName() {
      return this.centerName;
   }

   @NotNull
   public final String getCenterAddress() {
      return this.centerAddress;
   }

   @NotNull
   public final String getTestId() {
      return this.testId;
   }

   @NotNull
   public final String getTestName() {
      return this.testName;
   }

   @NotNull
   public final String getTestCategory() {
      return this.testCategory;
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
   public final AppointmentStatus getStatus() {
      return this.status;
   }

   @NotNull
   public final String getPaymentStatus() {
      return this.paymentStatus;
   }

   public final double getAmount() {
      return this.amount;
   }

   @NotNull
   public final String getNotes() {
      return this.notes;
   }

   @NotNull
   public final String getQrCodePayload() {
      return this.qrCodePayload;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.bookingReference;
   }

   @NotNull
   public final String component3() {
      return this.patientId;
   }

   @NotNull
   public final String component4() {
      return this.patientName;
   }

   @NotNull
   public final String component5() {
      return this.patientPhone;
   }

   @NotNull
   public final String component6() {
      return this.centerId;
   }

   @NotNull
   public final String component7() {
      return this.centerName;
   }

   @NotNull
   public final String component8() {
      return this.centerAddress;
   }

   @NotNull
   public final String component9() {
      return this.testId;
   }

   @NotNull
   public final String component10() {
      return this.testName;
   }

   @NotNull
   public final String component11() {
      return this.testCategory;
   }

   @NotNull
   public final String component12() {
      return this.date;
   }

   @NotNull
   public final String component13() {
      return this.timeSlot;
   }

   @NotNull
   public final AppointmentStatus component14() {
      return this.status;
   }

   @NotNull
   public final String component15() {
      return this.paymentStatus;
   }

   public final double component16() {
      return this.amount;
   }

   @NotNull
   public final String component17() {
      return this.notes;
   }

   @NotNull
   public final String component18() {
      return this.qrCodePayload;
   }

   @NotNull
   public final Appointment copy(@NotNull String id, @NotNull String bookingReference, @NotNull String patientId, @NotNull String patientName, @NotNull String patientPhone, @NotNull String centerId, @NotNull String centerName, @NotNull String centerAddress, @NotNull String testId, @NotNull String testName, @NotNull String testCategory, @NotNull String date, @NotNull String timeSlot, @NotNull AppointmentStatus status, @NotNull String paymentStatus, double amount, @NotNull String notes, @NotNull String qrCodePayload) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(bookingReference, "bookingReference");
      Intrinsics.checkNotNullParameter(patientId, "patientId");
      Intrinsics.checkNotNullParameter(patientName, "patientName");
      Intrinsics.checkNotNullParameter(patientPhone, "patientPhone");
      Intrinsics.checkNotNullParameter(centerId, "centerId");
      Intrinsics.checkNotNullParameter(centerName, "centerName");
      Intrinsics.checkNotNullParameter(centerAddress, "centerAddress");
      Intrinsics.checkNotNullParameter(testId, "testId");
      Intrinsics.checkNotNullParameter(testName, "testName");
      Intrinsics.checkNotNullParameter(testCategory, "testCategory");
      Intrinsics.checkNotNullParameter(date, "date");
      Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
      Intrinsics.checkNotNullParameter(status, "status");
      Intrinsics.checkNotNullParameter(paymentStatus, "paymentStatus");
      Intrinsics.checkNotNullParameter(notes, "notes");
      Intrinsics.checkNotNullParameter(qrCodePayload, "qrCodePayload");
      return new Appointment(id, bookingReference, patientId, patientName, patientPhone, centerId, centerName, centerAddress, testId, testName, testCategory, date, timeSlot, status, paymentStatus, amount, notes, qrCodePayload);
   }

   // $FF: synthetic method
   public static Appointment copy$default(Appointment var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12, String var13, AppointmentStatus var14, String var15, double var16, String var18, String var19, int var20, Object var21) {
      if ((var20 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var20 & 2) != 0) {
         var2 = var0.bookingReference;
      }

      if ((var20 & 4) != 0) {
         var3 = var0.patientId;
      }

      if ((var20 & 8) != 0) {
         var4 = var0.patientName;
      }

      if ((var20 & 16) != 0) {
         var5 = var0.patientPhone;
      }

      if ((var20 & 32) != 0) {
         var6 = var0.centerId;
      }

      if ((var20 & 64) != 0) {
         var7 = var0.centerName;
      }

      if ((var20 & 128) != 0) {
         var8 = var0.centerAddress;
      }

      if ((var20 & 256) != 0) {
         var9 = var0.testId;
      }

      if ((var20 & 512) != 0) {
         var10 = var0.testName;
      }

      if ((var20 & 1024) != 0) {
         var11 = var0.testCategory;
      }

      if ((var20 & 2048) != 0) {
         var12 = var0.date;
      }

      if ((var20 & 4096) != 0) {
         var13 = var0.timeSlot;
      }

      if ((var20 & 8192) != 0) {
         var14 = var0.status;
      }

      if ((var20 & 16384) != 0) {
         var15 = var0.paymentStatus;
      }

      if ((var20 & 'è€€') != 0) {
         var16 = var0.amount;
      }

      if ((var20 & 65536) != 0) {
         var18 = var0.notes;
      }

      if ((var20 & 131072) != 0) {
         var19 = var0.qrCodePayload;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var18, var19);
   }

   @NotNull
   public String toString() {
      return "Appointment(id=" + this.id + ", bookingReference=" + this.bookingReference + ", patientId=" + this.patientId + ", patientName=" + this.patientName + ", patientPhone=" + this.patientPhone + ", centerId=" + this.centerId + ", centerName=" + this.centerName + ", centerAddress=" + this.centerAddress + ", testId=" + this.testId + ", testName=" + this.testName + ", testCategory=" + this.testCategory + ", date=" + this.date + ", timeSlot=" + this.timeSlot + ", status=" + this.status + ", paymentStatus=" + this.paymentStatus + ", amount=" + this.amount + ", notes=" + this.notes + ", qrCodePayload=" + this.qrCodePayload + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.bookingReference.hashCode();
      result = result * 31 + this.patientId.hashCode();
      result = result * 31 + this.patientName.hashCode();
      result = result * 31 + this.patientPhone.hashCode();
      result = result * 31 + this.centerId.hashCode();
      result = result * 31 + this.centerName.hashCode();
      result = result * 31 + this.centerAddress.hashCode();
      result = result * 31 + this.testId.hashCode();
      result = result * 31 + this.testName.hashCode();
      result = result * 31 + this.testCategory.hashCode();
      result = result * 31 + this.date.hashCode();
      result = result * 31 + this.timeSlot.hashCode();
      result = result * 31 + this.status.hashCode();
      result = result * 31 + this.paymentStatus.hashCode();
      result = result * 31 + Double.hashCode(this.amount);
      result = result * 31 + this.notes.hashCode();
      result = result * 31 + this.qrCodePayload.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Appointment)) {
         return false;
      } else {
         Appointment var2 = (Appointment)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bookingReference, var2.bookingReference)) {
            return false;
         } else if (!Intrinsics.areEqual(this.patientId, var2.patientId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.patientName, var2.patientName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.patientPhone, var2.patientPhone)) {
            return false;
         } else if (!Intrinsics.areEqual(this.centerId, var2.centerId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.centerName, var2.centerName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.centerAddress, var2.centerAddress)) {
            return false;
         } else if (!Intrinsics.areEqual(this.testId, var2.testId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.testName, var2.testName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.testCategory, var2.testCategory)) {
            return false;
         } else if (!Intrinsics.areEqual(this.date, var2.date)) {
            return false;
         } else if (!Intrinsics.areEqual(this.timeSlot, var2.timeSlot)) {
            return false;
         } else if (this.status != var2.status) {
            return false;
         } else if (!Intrinsics.areEqual(this.paymentStatus, var2.paymentStatus)) {
            return false;
         } else if (Double.compare(this.amount, var2.amount) != 0) {
            return false;
         } else if (!Intrinsics.areEqual(this.notes, var2.notes)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.qrCodePayload, var2.qrCodePayload);
         }
      }
   }
}

