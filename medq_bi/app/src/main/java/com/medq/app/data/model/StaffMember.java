package com.medq.app.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "getId", "()Ljava/lang/String;", "getName", "getRole", "getDepartment", "getStatus", "()Lcom/medq/app/data/model/StaffStatus;", "getPhone", "getEmail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}
)
@Entity(
   tableName = "staff_members"
)
@StabilityInferred(
   parameters = 1
)
public final class StaffMember {
   @PrimaryKey
   @NotNull
   private final String id;
   @NotNull
   private final String name;
   @NotNull
   private final String role;
   @NotNull
   private final String department;
   @NotNull
   private final StaffStatus status;
   @NotNull
   private final String phone;
   @NotNull
   private final String email;
   public static final int $stable;

   public StaffMember(@NotNull String id, @NotNull String name, @NotNull String role, @NotNull String department, @NotNull StaffStatus status, @NotNull String phone, @NotNull String email) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(role, "role");
      Intrinsics.checkNotNullParameter(department, "department");
      Intrinsics.checkNotNullParameter(status, "status");
      Intrinsics.checkNotNullParameter(phone, "phone");
      Intrinsics.checkNotNullParameter(email, "email");
      super();
      this.id = id;
      this.name = name;
      this.role = role;
      this.department = department;
      this.status = status;
      this.phone = phone;
      this.email = email;
   }

   // $FF: synthetic method
   public StaffMember(String var1, String var2, String var3, String var4, StaffStatus var5, String var6, String var7, int var8, DefaultConstructorMarker var9) {
      if ((var8 & 16) != 0) {
         var5 = StaffStatus.ACTIVE;
      }

      if ((var8 & 32) != 0) {
         var6 = "+91 98765 00000";
      }

      if ((var8 & 64) != 0) {
         var7 = "staff@medq.com";
      }

      this(var1, var2, var3, var4, var5, var6, var7);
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
   public final String getRole() {
      return this.role;
   }

   @NotNull
   public final String getDepartment() {
      return this.department;
   }

   @NotNull
   public final StaffStatus getStatus() {
      return this.status;
   }

   @NotNull
   public final String getPhone() {
      return this.phone;
   }

   @NotNull
   public final String getEmail() {
      return this.email;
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
      return this.role;
   }

   @NotNull
   public final String component4() {
      return this.department;
   }

   @NotNull
   public final StaffStatus component5() {
      return this.status;
   }

   @NotNull
   public final String component6() {
      return this.phone;
   }

   @NotNull
   public final String component7() {
      return this.email;
   }

   @NotNull
   public final StaffMember copy(@NotNull String id, @NotNull String name, @NotNull String role, @NotNull String department, @NotNull StaffStatus status, @NotNull String phone, @NotNull String email) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(role, "role");
      Intrinsics.checkNotNullParameter(department, "department");
      Intrinsics.checkNotNullParameter(status, "status");
      Intrinsics.checkNotNullParameter(phone, "phone");
      Intrinsics.checkNotNullParameter(email, "email");
      return new StaffMember(id, name, role, department, status, phone, email);
   }

   // $FF: synthetic method
   public static StaffMember copy$default(StaffMember var0, String var1, String var2, String var3, String var4, StaffStatus var5, String var6, String var7, int var8, Object var9) {
      if ((var8 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.name;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.role;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.department;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.status;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.phone;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.email;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   @NotNull
   public String toString() {
      return "StaffMember(id=" + this.id + ", name=" + this.name + ", role=" + this.role + ", department=" + this.department + ", status=" + this.status + ", phone=" + this.phone + ", email=" + this.email + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.name.hashCode();
      result = result * 31 + this.role.hashCode();
      result = result * 31 + this.department.hashCode();
      result = result * 31 + this.status.hashCode();
      result = result * 31 + this.phone.hashCode();
      result = result * 31 + this.email.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof StaffMember)) {
         return false;
      } else {
         StaffMember var2 = (StaffMember)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.role, var2.role)) {
            return false;
         } else if (!Intrinsics.areEqual(this.department, var2.department)) {
            return false;
         } else if (this.status != var2.status) {
            return false;
         } else if (!Intrinsics.areEqual(this.phone, var2.phone)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.email, var2.email);
         }
      }
   }
}

