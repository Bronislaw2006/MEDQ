package com.medq.app.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "getId", "()Ljava/lang/String;", "getName", "getStaffCount", "()I", "getServices", "getHeadDoctor", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}
)
@Entity(
   tableName = "departments"
)
@StabilityInferred(
   parameters = 1
)
public final class Department {
   @PrimaryKey
   @NotNull
   private final String id;
   @NotNull
   private final String name;
   private final int staffCount;
   @NotNull
   private final String services;
   @NotNull
   private final String headDoctor;
   public static final int $stable;

   public Department(@NotNull String id, @NotNull String name, int staffCount, @NotNull String services, @NotNull String headDoctor) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(services, "services");
      Intrinsics.checkNotNullParameter(headDoctor, "headDoctor");
      super();
      this.id = id;
      this.name = name;
      this.staffCount = staffCount;
      this.services = services;
      this.headDoctor = headDoctor;
   }

   // $FF: synthetic method
   public Department(String var1, String var2, int var3, String var4, String var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 16) != 0) {
         var5 = "Dr. Mehta";
      }

      this(var1, var2, var3, var4, var5);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   public final int getStaffCount() {
      return this.staffCount;
   }

   @NotNull
   public final String getServices() {
      return this.services;
   }

   @NotNull
   public final String getHeadDoctor() {
      return this.headDoctor;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   public final int component3() {
      return this.staffCount;
   }

   @NotNull
   public final String component4() {
      return this.services;
   }

   @NotNull
   public final String component5() {
      return this.headDoctor;
   }

   @NotNull
   public final Department copy(@NotNull String id, @NotNull String name, int staffCount, @NotNull String services, @NotNull String headDoctor) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(services, "services");
      Intrinsics.checkNotNullParameter(headDoctor, "headDoctor");
      return new Department(id, name, staffCount, services, headDoctor);
   }

   // $FF: synthetic method
   public static Department copy$default(Department var0, String var1, String var2, int var3, String var4, String var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.name;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.staffCount;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.services;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.headDoctor;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   public String toString() {
      return "Department(id=" + this.id + ", name=" + this.name + ", staffCount=" + this.staffCount + ", services=" + this.services + ", headDoctor=" + this.headDoctor + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.name.hashCode();
      result = result * 31 + Integer.hashCode(this.staffCount);
      result = result * 31 + this.services.hashCode();
      result = result * 31 + this.headDoctor.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Department)) {
         return false;
      } else {
         Department var2 = (Department)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else if (this.staffCount != var2.staffCount) {
            return false;
         } else if (!Intrinsics.areEqual(this.services, var2.services)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.headDoctor, var2.headDoctor);
         }
      }
   }
}

