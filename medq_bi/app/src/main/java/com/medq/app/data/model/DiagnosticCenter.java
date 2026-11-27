package com.medq.app.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u0010\u001bR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0011\u0010\u0017\u001a\u00020\fÂ¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010#Â¨\u0006E"},
   d2 = {"Lcom/medq/app/data/model/DiagnosticCenter;", "", "id", "", "name", "address", "distanceKm", "", "rating", "reviewsCount", "", "isNablAccredited", "", "hasHomeCollection", "hasQuickReports", "phone", "latitude", "longitude", "imageResName", "photoUrl", "placeId", "services", "photoAttribution", "isLiveResult", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDIZZZLjava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getName", "getAddress", "getDistanceKm", "()D", "getRating", "getReviewsCount", "()I", "()Z", "getHasHomeCollection", "getHasQuickReports", "getPhone", "getLatitude", "getLongitude", "getImageResName", "getPhotoUrl", "getPlaceId", "getServices", "getPhotoAttribution", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "toString", "app_release"}
)
@Entity(
   tableName = "diagnostic_centers"
)
@StabilityInferred(
   parameters = 1
)
public final class DiagnosticCenter {
   @PrimaryKey
   @NotNull
   private final String id;
   @NotNull
   private final String name;
   @NotNull
   private final String address;
   private final double distanceKm;
   private final double rating;
   private final int reviewsCount;
   private final boolean isNablAccredited;
   private final boolean hasHomeCollection;
   private final boolean hasQuickReports;
   @NotNull
   private final String phone;
   private final double latitude;
   private final double longitude;
   @Nullable
   private final String imageResName;
   @Nullable
   private final String photoUrl;
   @Nullable
   private final String placeId;
   @NotNull
   private final String services;
   @Nullable
   private final String photoAttribution;
   private final boolean isLiveResult;
   public static final int $stable;

   public DiagnosticCenter(@NotNull String id, @NotNull String name, @NotNull String address, double distanceKm, double rating, int reviewsCount, boolean isNablAccredited, boolean hasHomeCollection, boolean hasQuickReports, @NotNull String phone, double latitude, double longitude, @Nullable String imageResName, @Nullable String photoUrl, @Nullable String placeId, @NotNull String services, @Nullable String photoAttribution, boolean isLiveResult) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(address, "address");
      Intrinsics.checkNotNullParameter(phone, "phone");
      Intrinsics.checkNotNullParameter(services, "services");
      super();
      this.id = id;
      this.name = name;
      this.address = address;
      this.distanceKm = distanceKm;
      this.rating = rating;
      this.reviewsCount = reviewsCount;
      this.isNablAccredited = isNablAccredited;
      this.hasHomeCollection = hasHomeCollection;
      this.hasQuickReports = hasQuickReports;
      this.phone = phone;
      this.latitude = latitude;
      this.longitude = longitude;
      this.imageResName = imageResName;
      this.photoUrl = photoUrl;
      this.placeId = placeId;
      this.services = services;
      this.photoAttribution = photoAttribution;
      this.isLiveResult = isLiveResult;
   }

   // $FF: synthetic method
   public DiagnosticCenter(String var1, String var2, String var3, double var4, double var6, int var8, boolean var9, boolean var10, boolean var11, String var12, double var13, double var15, String var17, String var18, String var19, String var20, String var21, boolean var22, int var23, DefaultConstructorMarker var24) {
      if ((var23 & 64) != 0) {
         var9 = true;
      }

      if ((var23 & 128) != 0) {
         var10 = true;
      }

      if ((var23 & 256) != 0) {
         var11 = true;
      }

      if ((var23 & 512) != 0) {
         var12 = "+91 22 4567 8900";
      }

      if ((var23 & 1024) != 0) {
         var13 = 19.076;
      }

      if ((var23 & 2048) != 0) {
         var15 = 72.8777;
      }

      if ((var23 & 4096) != 0) {
         var17 = null;
      }

      if ((var23 & 8192) != 0) {
         var18 = null;
      }

      if ((var23 & 16384) != 0) {
         var19 = null;
      }

      if ((var23 & 'è€€') != 0) {
         var20 = "All, Pathology, Imaging, Radiology, Cardiac";
      }

      if ((var23 & 65536) != 0) {
         var21 = null;
      }

      if ((var23 & 131072) != 0) {
         var22 = false;
      }

      this(var1, var2, var3, var4, var6, var8, var9, var10, var11, var12, var13, var15, var17, var18, var19, var20, var21, var22);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getAddress() {
      return this.address;
   }

   public final double getDistanceKm() {
      return this.distanceKm;
   }

   public final double getRating() {
      return this.rating;
   }

   public final int getReviewsCount() {
      return this.reviewsCount;
   }

   public final boolean isNablAccredited() {
      return this.isNablAccredited;
   }

   public final boolean getHasHomeCollection() {
      return this.hasHomeCollection;
   }

   public final boolean getHasQuickReports() {
      return this.hasQuickReports;
   }

   @NotNull
   public final String getPhone() {
      return this.phone;
   }

   public final double getLatitude() {
      return this.latitude;
   }

   public final double getLongitude() {
      return this.longitude;
   }

   @Nullable
   public final String getImageResName() {
      return this.imageResName;
   }

   @Nullable
   public final String getPhotoUrl() {
      return this.photoUrl;
   }

   @Nullable
   public final String getPlaceId() {
      return this.placeId;
   }

   @NotNull
   public final String getServices() {
      return this.services;
   }

   @Nullable
   public final String getPhotoAttribution() {
      return this.photoAttribution;
   }

   public final boolean isLiveResult() {
      return this.isLiveResult;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   @NotNull
   public final String component3() {
      return this.address;
   }

   public final double component4() {
      return this.distanceKm;
   }

   public final double component5() {
      return this.rating;
   }

   public final int component6() {
      return this.reviewsCount;
   }

   public final boolean component7() {
      return this.isNablAccredited;
   }

   public final boolean component8() {
      return this.hasHomeCollection;
   }

   public final boolean component9() {
      return this.hasQuickReports;
   }

   @NotNull
   public final String component10() {
      return this.phone;
   }

   public final double component11() {
      return this.latitude;
   }

   public final double component12() {
      return this.longitude;
   }

   @Nullable
   public final String component13() {
      return this.imageResName;
   }

   @Nullable
   public final String component14() {
      return this.photoUrl;
   }

   @Nullable
   public final String component15() {
      return this.placeId;
   }

   @NotNull
   public final String component16() {
      return this.services;
   }

   @Nullable
   public final String component17() {
      return this.photoAttribution;
   }

   public final boolean component18() {
      return this.isLiveResult;
   }

   @NotNull
   public final DiagnosticCenter copy(@NotNull String id, @NotNull String name, @NotNull String address, double distanceKm, double rating, int reviewsCount, boolean isNablAccredited, boolean hasHomeCollection, boolean hasQuickReports, @NotNull String phone, double latitude, double longitude, @Nullable String imageResName, @Nullable String photoUrl, @Nullable String placeId, @NotNull String services, @Nullable String photoAttribution, boolean isLiveResult) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(address, "address");
      Intrinsics.checkNotNullParameter(phone, "phone");
      Intrinsics.checkNotNullParameter(services, "services");
      return new DiagnosticCenter(id, name, address, distanceKm, rating, reviewsCount, isNablAccredited, hasHomeCollection, hasQuickReports, phone, latitude, longitude, imageResName, photoUrl, placeId, services, photoAttribution, isLiveResult);
   }

   // $FF: synthetic method
   public static DiagnosticCenter copy$default(DiagnosticCenter var0, String var1, String var2, String var3, double var4, double var6, int var8, boolean var9, boolean var10, boolean var11, String var12, double var13, double var15, String var17, String var18, String var19, String var20, String var21, boolean var22, int var23, Object var24) {
      if ((var23 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var23 & 2) != 0) {
         var2 = var0.name;
      }

      if ((var23 & 4) != 0) {
         var3 = var0.address;
      }

      if ((var23 & 8) != 0) {
         var4 = var0.distanceKm;
      }

      if ((var23 & 16) != 0) {
         var6 = var0.rating;
      }

      if ((var23 & 32) != 0) {
         var8 = var0.reviewsCount;
      }

      if ((var23 & 64) != 0) {
         var9 = var0.isNablAccredited;
      }

      if ((var23 & 128) != 0) {
         var10 = var0.hasHomeCollection;
      }

      if ((var23 & 256) != 0) {
         var11 = var0.hasQuickReports;
      }

      if ((var23 & 512) != 0) {
         var12 = var0.phone;
      }

      if ((var23 & 1024) != 0) {
         var13 = var0.latitude;
      }

      if ((var23 & 2048) != 0) {
         var15 = var0.longitude;
      }

      if ((var23 & 4096) != 0) {
         var17 = var0.imageResName;
      }

      if ((var23 & 8192) != 0) {
         var18 = var0.photoUrl;
      }

      if ((var23 & 16384) != 0) {
         var19 = var0.placeId;
      }

      if ((var23 & 'è€€') != 0) {
         var20 = var0.services;
      }

      if ((var23 & 65536) != 0) {
         var21 = var0.photoAttribution;
      }

      if ((var23 & 131072) != 0) {
         var22 = var0.isLiveResult;
      }

      return var0.copy(var1, var2, var3, var4, var6, var8, var9, var10, var11, var12, var13, var15, var17, var18, var19, var20, var21, var22);
   }

   @NotNull
   public String toString() {
      return "DiagnosticCenter(id=" + this.id + ", name=" + this.name + ", address=" + this.address + ", distanceKm=" + this.distanceKm + ", rating=" + this.rating + ", reviewsCount=" + this.reviewsCount + ", isNablAccredited=" + this.isNablAccredited + ", hasHomeCollection=" + this.hasHomeCollection + ", hasQuickReports=" + this.hasQuickReports + ", phone=" + this.phone + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", imageResName=" + this.imageResName + ", photoUrl=" + this.photoUrl + ", placeId=" + this.placeId + ", services=" + this.services + ", photoAttribution=" + this.photoAttribution + ", isLiveResult=" + this.isLiveResult + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.name.hashCode();
      result = result * 31 + this.address.hashCode();
      result = result * 31 + Double.hashCode(this.distanceKm);
      result = result * 31 + Double.hashCode(this.rating);
      result = result * 31 + Integer.hashCode(this.reviewsCount);
      result = result * 31 + Boolean.hashCode(this.isNablAccredited);
      result = result * 31 + Boolean.hashCode(this.hasHomeCollection);
      result = result * 31 + Boolean.hashCode(this.hasQuickReports);
      result = result * 31 + this.phone.hashCode();
      result = result * 31 + Double.hashCode(this.latitude);
      result = result * 31 + Double.hashCode(this.longitude);
      result = result * 31 + (this.imageResName == null ? 0 : this.imageResName.hashCode());
      result = result * 31 + (this.photoUrl == null ? 0 : this.photoUrl.hashCode());
      result = result * 31 + (this.placeId == null ? 0 : this.placeId.hashCode());
      result = result * 31 + this.services.hashCode();
      result = result * 31 + (this.photoAttribution == null ? 0 : this.photoAttribution.hashCode());
      result = result * 31 + Boolean.hashCode(this.isLiveResult);
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DiagnosticCenter)) {
         return false;
      } else {
         DiagnosticCenter var2 = (DiagnosticCenter)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.address, var2.address)) {
            return false;
         } else if (Double.compare(this.distanceKm, var2.distanceKm) != 0) {
            return false;
         } else if (Double.compare(this.rating, var2.rating) != 0) {
            return false;
         } else if (this.reviewsCount != var2.reviewsCount) {
            return false;
         } else if (this.isNablAccredited != var2.isNablAccredited) {
            return false;
         } else if (this.hasHomeCollection != var2.hasHomeCollection) {
            return false;
         } else if (this.hasQuickReports != var2.hasQuickReports) {
            return false;
         } else if (!Intrinsics.areEqual(this.phone, var2.phone)) {
            return false;
         } else if (Double.compare(this.latitude, var2.latitude) != 0) {
            return false;
         } else if (Double.compare(this.longitude, var2.longitude) != 0) {
            return false;
         } else if (!Intrinsics.areEqual(this.imageResName, var2.imageResName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.photoUrl, var2.photoUrl)) {
            return false;
         } else if (!Intrinsics.areEqual(this.placeId, var2.placeId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.services, var2.services)) {
            return false;
         } else if (!Intrinsics.areEqual(this.photoAttribution, var2.photoAttribution)) {
            return false;
         } else {
            return this.isLiveResult == var2.isLiveResult;
         }
      }
   }
}

