package com.medq.app.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u001a\u00020\u0003HÃ†\u0003J\t\u0010*\u001a\u00020\u0003HÃ†\u0003J\t\u0010+\u001a\u00020\u0003HÃ†\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÃ†\u0003J\u008d\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÃ†\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÃ–\u0003J\t\u00101\u001a\u000202HÃ–\u0001J\t\u00103\u001a\u00020\u0003HÃ–\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004Â¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013Â¨\u00064"},
   d2 = {"Lcom/medq/app/data/model/Report;", "", "id", "", "appointmentId", "patientId", "patientName", "centerId", "centerName", "testName", "date", "findings", "impression", "doctorNotes", "radiologistName", "pdfFilePath", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getAppointmentId", "getPatientId", "getPatientName", "getCenterId", "getCenterName", "getTestName", "getDate", "getFindings", "getImpression", "getDoctorNotes", "getRadiologistName", "getPdfFilePath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}
)
@Entity(
   tableName = "reports"
)
@StabilityInferred(
   parameters = 1
)
public final class Report {
   @PrimaryKey
   @NotNull
   private final String id;
   @NotNull
   private final String appointmentId;
   @NotNull
   private final String patientId;
   @NotNull
   private final String patientName;
   @NotNull
   private final String centerId;
   @NotNull
   private final String centerName;
   @NotNull
   private final String testName;
   @NotNull
   private final String date;
   @NotNull
   private final String findings;
   @NotNull
   private final String impression;
   @NotNull
   private final String doctorNotes;
   @NotNull
   private final String radiologistName;
   @Nullable
   private final String pdfFilePath;
   public static final int $stable;

   public Report(@NotNull String id, @NotNull String appointmentId, @NotNull String patientId, @NotNull String patientName, @NotNull String centerId, @NotNull String centerName, @NotNull String testName, @NotNull String date, @NotNull String findings, @NotNull String impression, @NotNull String doctorNotes, @NotNull String radiologistName, @Nullable String pdfFilePath) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
      Intrinsics.checkNotNullParameter(patientId, "patientId");
      Intrinsics.checkNotNullParameter(patientName, "patientName");
      Intrinsics.checkNotNullParameter(centerId, "centerId");
      Intrinsics.checkNotNullParameter(centerName, "centerName");
      Intrinsics.checkNotNullParameter(testName, "testName");
      Intrinsics.checkNotNullParameter(date, "date");
      Intrinsics.checkNotNullParameter(findings, "findings");
      Intrinsics.checkNotNullParameter(impression, "impression");
      Intrinsics.checkNotNullParameter(doctorNotes, "doctorNotes");
      Intrinsics.checkNotNullParameter(radiologistName, "radiologistName");
      super();
      this.id = id;
      this.appointmentId = appointmentId;
      this.patientId = patientId;
      this.patientName = patientName;
      this.centerId = centerId;
      this.centerName = centerName;
      this.testName = testName;
      this.date = date;
      this.findings = findings;
      this.impression = impression;
      this.doctorNotes = doctorNotes;
      this.radiologistName = radiologistName;
      this.pdfFilePath = pdfFilePath;
   }

   // $FF: synthetic method
   public Report(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12, String var13, int var14, DefaultConstructorMarker var15) {
      if ((var14 & 1024) != 0) {
         var11 = "Follow up with consulting physician within 7 days.";
      }

      if ((var14 & 2048) != 0) {
         var12 = "Dr. Mehta (MD Radiologist)";
      }

      if ((var14 & 4096) != 0) {
         var13 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getAppointmentId() {
      return this.appointmentId;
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
   public final String getCenterId() {
      return this.centerId;
   }

   @NotNull
   public final String getCenterName() {
      return this.centerName;
   }

   @NotNull
   public final String getTestName() {
      return this.testName;
   }

   @NotNull
   public final String getDate() {
      return this.date;
   }

   @NotNull
   public final String getFindings() {
      return this.findings;
   }

   @NotNull
   public final String getImpression() {
      return this.impression;
   }

   @NotNull
   public final String getDoctorNotes() {
      return this.doctorNotes;
   }

   @NotNull
   public final String getRadiologistName() {
      return this.radiologistName;
   }

   @Nullable
   public final String getPdfFilePath() {
      return this.pdfFilePath;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.appointmentId;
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
      return this.centerId;
   }

   @NotNull
   public final String component6() {
      return this.centerName;
   }

   @NotNull
   public final String component7() {
      return this.testName;
   }

   @NotNull
   public final String component8() {
      return this.date;
   }

   @NotNull
   public final String component9() {
      return this.findings;
   }

   @NotNull
   public final String component10() {
      return this.impression;
   }

   @NotNull
   public final String component11() {
      return this.doctorNotes;
   }

   @NotNull
   public final String component12() {
      return this.radiologistName;
   }

   @Nullable
   public final String component13() {
      return this.pdfFilePath;
   }

   @NotNull
   public final Report copy(@NotNull String id, @NotNull String appointmentId, @NotNull String patientId, @NotNull String patientName, @NotNull String centerId, @NotNull String centerName, @NotNull String testName, @NotNull String date, @NotNull String findings, @NotNull String impression, @NotNull String doctorNotes, @NotNull String radiologistName, @Nullable String pdfFilePath) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
      Intrinsics.checkNotNullParameter(patientId, "patientId");
      Intrinsics.checkNotNullParameter(patientName, "patientName");
      Intrinsics.checkNotNullParameter(centerId, "centerId");
      Intrinsics.checkNotNullParameter(centerName, "centerName");
      Intrinsics.checkNotNullParameter(testName, "testName");
      Intrinsics.checkNotNullParameter(date, "date");
      Intrinsics.checkNotNullParameter(findings, "findings");
      Intrinsics.checkNotNullParameter(impression, "impression");
      Intrinsics.checkNotNullParameter(doctorNotes, "doctorNotes");
      Intrinsics.checkNotNullParameter(radiologistName, "radiologistName");
      return new Report(id, appointmentId, patientId, patientName, centerId, centerName, testName, date, findings, impression, doctorNotes, radiologistName, pdfFilePath);
   }

   // $FF: synthetic method
   public static Report copy$default(Report var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12, String var13, int var14, Object var15) {
      if ((var14 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var14 & 2) != 0) {
         var2 = var0.appointmentId;
      }

      if ((var14 & 4) != 0) {
         var3 = var0.patientId;
      }

      if ((var14 & 8) != 0) {
         var4 = var0.patientName;
      }

      if ((var14 & 16) != 0) {
         var5 = var0.centerId;
      }

      if ((var14 & 32) != 0) {
         var6 = var0.centerName;
      }

      if ((var14 & 64) != 0) {
         var7 = var0.testName;
      }

      if ((var14 & 128) != 0) {
         var8 = var0.date;
      }

      if ((var14 & 256) != 0) {
         var9 = var0.findings;
      }

      if ((var14 & 512) != 0) {
         var10 = var0.impression;
      }

      if ((var14 & 1024) != 0) {
         var11 = var0.doctorNotes;
      }

      if ((var14 & 2048) != 0) {
         var12 = var0.radiologistName;
      }

      if ((var14 & 4096) != 0) {
         var13 = var0.pdfFilePath;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   @NotNull
   public String toString() {
      return "Report(id=" + this.id + ", appointmentId=" + this.appointmentId + ", patientId=" + this.patientId + ", patientName=" + this.patientName + ", centerId=" + this.centerId + ", centerName=" + this.centerName + ", testName=" + this.testName + ", date=" + this.date + ", findings=" + this.findings + ", impression=" + this.impression + ", doctorNotes=" + this.doctorNotes + ", radiologistName=" + this.radiologistName + ", pdfFilePath=" + this.pdfFilePath + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.appointmentId.hashCode();
      result = result * 31 + this.patientId.hashCode();
      result = result * 31 + this.patientName.hashCode();
      result = result * 31 + this.centerId.hashCode();
      result = result * 31 + this.centerName.hashCode();
      result = result * 31 + this.testName.hashCode();
      result = result * 31 + this.date.hashCode();
      result = result * 31 + this.findings.hashCode();
      result = result * 31 + this.impression.hashCode();
      result = result * 31 + this.doctorNotes.hashCode();
      result = result * 31 + this.radiologistName.hashCode();
      result = result * 31 + (this.pdfFilePath == null ? 0 : this.pdfFilePath.hashCode());
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Report)) {
         return false;
      } else {
         Report var2 = (Report)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.appointmentId, var2.appointmentId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.patientId, var2.patientId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.patientName, var2.patientName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.centerId, var2.centerId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.centerName, var2.centerName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.testName, var2.testName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.date, var2.date)) {
            return false;
         } else if (!Intrinsics.areEqual(this.findings, var2.findings)) {
            return false;
         } else if (!Intrinsics.areEqual(this.impression, var2.impression)) {
            return false;
         } else if (!Intrinsics.areEqual(this.doctorNotes, var2.doctorNotes)) {
            return false;
         } else if (!Intrinsics.areEqual(this.radiologistName, var2.radiologistName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.pdfFilePath, var2.pdfFilePath);
         }
      }
   }
}

