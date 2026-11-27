package com.medq.app.data.remote;

import androidx.compose.runtime.internal.StabilityInferred;
import com.medq.app.data.model.DiagnosticCenter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "Success", "Error", "ApiKeyNotConfigured", "Lcom/medq/app/data/remote/PlacesResult$ApiKeyNotConfigured;", "Lcom/medq/app/data/remote/PlacesResult$Error;", "Lcom/medq/app/data/remote/PlacesResult$Success;", "app_release"}
)
@StabilityInferred(
   parameters = 1
)
public abstract sealed class PlacesResult {
   public static final int $stable;

   private PlacesResult() {
   }

   // $FF: synthetic method
   public PlacesResult(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   V", "getCenters", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}
   )
   @StabilityInferred(
      parameters = 0
   )
   public static final class Success extends PlacesResult {
      @NotNull
      private final List<DiagnosticCenter> centers;
      public static final int $stable = 8;

      public Success(@NotNull List<DiagnosticCenter> centers) {
         Intrinsics.checkNotNullParameter(centers, "centers");
         super((DefaultConstructorMarker)null);
         this.centers = centers;
      }

      @NotNull
      public final List<DiagnosticCenter> getCenters() {
         return this.centers;
      }

      @NotNull
      public final List<DiagnosticCenter> component1() {
         return this.centers;
      }

      @NotNull
      public final Success copy(@NotNull List<DiagnosticCenter> centers) {
         Intrinsics.checkNotNullParameter(centers, "centers");
         return new Success(centers);
      }

      // $FF: synthetic method
      public static Success copy$default(Success var0, List var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.centers;
         }

         return var0.copy(var1);
      }

      @NotNull
      public String toString() {
         return "Success(centers=" + this.centers + ")";
      }

      public int hashCode() {
         return this.centers.hashCode();
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Success)) {
            return false;
         } else {
            Success var2 = (Success)other;
            return Intrinsics.areEqual(this.centers, var2.centers);
         }
      }
   }

   V", "getMessage", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class Error extends PlacesResult {
      @NotNull
      private final String message;
      private final boolean isQuotaOrAuthError;
      public static final int $stable;

      public Error(@NotNull String message, boolean isQuotaOrAuthError) {
         Intrinsics.checkNotNullParameter(message, "message");
         super((DefaultConstructorMarker)null);
         this.message = message;
         this.isQuotaOrAuthError = isQuotaOrAuthError;
      }

      // $FF: synthetic method
      public Error(String var1, boolean var2, int var3, DefaultConstructorMarker var4) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         this(var1, var2);
      }

      @NotNull
      public final String getMessage() {
         return this.message;
      }

      public final boolean isQuotaOrAuthError() {
         return this.isQuotaOrAuthError;
      }

      @NotNull
      public final String component1() {
         return this.message;
      }

      public final boolean component2() {
         return this.isQuotaOrAuthError;
      }

      @NotNull
      public final Error copy(@NotNull String message, boolean isQuotaOrAuthError) {
         Intrinsics.checkNotNullParameter(message, "message");
         return new Error(message, isQuotaOrAuthError);
      }

      // $FF: synthetic method
      public static Error copy$default(Error var0, String var1, boolean var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.message;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.isQuotaOrAuthError;
         }

         return var0.copy(var1, var2);
      }

      @NotNull
      public String toString() {
         return "Error(message=" + this.message + ", isQuotaOrAuthError=" + this.isQuotaOrAuthError + ")";
      }

      public int hashCode() {
         int result = this.message.hashCode();
         result = result * 31 + Boolean.hashCode(this.isQuotaOrAuthError);
         return result;
      }

      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Error)) {
            return false;
         } else {
            Error var2 = (Error)other;
            if (!Intrinsics.areEqual(this.message, var2.message)) {
               return false;
            } else {
               return this.isQuotaOrAuthError == var2.isQuotaOrAuthError;
            }
         }
      }
   }

   V", "app_release"}
   )
   @StabilityInferred(
      parameters = 1
   )
   public static final class ApiKeyNotConfigured extends PlacesResult {
      @NotNull
      public static final ApiKeyNotConfigured INSTANCE = new ApiKeyNotConfigured();
      public static final int $stable;

      private ApiKeyNotConfigured() {
         super((DefaultConstructorMarker)null);
      }
   }
}

