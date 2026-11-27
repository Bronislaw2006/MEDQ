package com.medq.app.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "getRoute", "()Ljava/lang/String;", "getLabel", "getSelectedIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getUnselectedIcon", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}
)
@StabilityInferred(
   parameters = 1
)
public final class BottomNavItem {
   @NotNull
   private final String route;
   @NotNull
   private final String label;
   @NotNull
   private final ImageVector selectedIcon;
   @NotNull
   private final ImageVector unselectedIcon;
   public static final int $stable;

   public BottomNavItem(@NotNull String route, @NotNull String label, @NotNull ImageVector selectedIcon, @NotNull ImageVector unselectedIcon) {
      Intrinsics.checkNotNullParameter(route, "route");
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(selectedIcon, "selectedIcon");
      Intrinsics.checkNotNullParameter(unselectedIcon, "unselectedIcon");
      super();
      this.route = route;
      this.label = label;
      this.selectedIcon = selectedIcon;
      this.unselectedIcon = unselectedIcon;
   }

   @NotNull
   public final String getRoute() {
      return this.route;
   }

   @NotNull
   public final String getLabel() {
      return this.label;
   }

   @NotNull
   public final ImageVector getSelectedIcon() {
      return this.selectedIcon;
   }

   @NotNull
   public final ImageVector getUnselectedIcon() {
      return this.unselectedIcon;
   }

   @NotNull
   public final String component1() {
      return this.route;
   }

   @NotNull
   public final String component2() {
      return this.label;
   }

   @NotNull
   public final ImageVector component3() {
      return this.selectedIcon;
   }

   @NotNull
   public final ImageVector component4() {
      return this.unselectedIcon;
   }

   @NotNull
   public final BottomNavItem copy(@NotNull String route, @NotNull String label, @NotNull ImageVector selectedIcon, @NotNull ImageVector unselectedIcon) {
      Intrinsics.checkNotNullParameter(route, "route");
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(selectedIcon, "selectedIcon");
      Intrinsics.checkNotNullParameter(unselectedIcon, "unselectedIcon");
      return new BottomNavItem(route, label, selectedIcon, unselectedIcon);
   }

   // $FF: synthetic method
   public static BottomNavItem copy$default(BottomNavItem var0, String var1, String var2, ImageVector var3, ImageVector var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.route;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.label;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.selectedIcon;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.unselectedIcon;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   public String toString() {
      return "BottomNavItem(route=" + this.route + ", label=" + this.label + ", selectedIcon=" + this.selectedIcon + ", unselectedIcon=" + this.unselectedIcon + ")";
   }

   public int hashCode() {
      int result = this.route.hashCode();
      result = result * 31 + this.label.hashCode();
      result = result * 31 + this.selectedIcon.hashCode();
      result = result * 31 + this.unselectedIcon.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BottomNavItem)) {
         return false;
      } else {
         BottomNavItem var2 = (BottomNavItem)other;
         if (!Intrinsics.areEqual(this.route, var2.route)) {
            return false;
         } else if (!Intrinsics.areEqual(this.label, var2.label)) {
            return false;
         } else if (!Intrinsics.areEqual(this.selectedIcon, var2.selectedIcon)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.unselectedIcon, var2.unselectedIcon);
         }
      }
   }
}

