package com.medq.app.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "getId", "()Ljava/lang/String;", "getTitle", "getMessage", "getType", "()Lcom/medq/app/data/model/NotificationType;", "getTimestamp", "()Z", "getActionTarget", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}
)
@Entity(
   tableName = "notifications"
)
@StabilityInferred(
   parameters = 1
)
public final class NotificationItem {
   @PrimaryKey
   @NotNull
   private final String id;
   @NotNull
   private final String title;
   @NotNull
   private final String message;
   @NotNull
   private final NotificationType type;
   @NotNull
   private final String timestamp;
   private final boolean isRead;
   @Nullable
   private final String actionTarget;
   public static final int $stable;

   public NotificationItem(@NotNull String id, @NotNull String title, @NotNull String message, @NotNull NotificationType type, @NotNull String timestamp, boolean isRead, @Nullable String actionTarget) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(message, "message");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(timestamp, "timestamp");
      super();
      this.id = id;
      this.title = title;
      this.message = message;
      this.type = type;
      this.timestamp = timestamp;
      this.isRead = isRead;
      this.actionTarget = actionTarget;
   }

   // $FF: synthetic method
   public NotificationItem(String var1, String var2, String var3, NotificationType var4, String var5, boolean var6, String var7, int var8, DefaultConstructorMarker var9) {
      if ((var8 & 32) != 0) {
         var6 = false;
      }

      if ((var8 & 64) != 0) {
         var7 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @NotNull
   public final String getMessage() {
      return this.message;
   }

   @NotNull
   public final NotificationType getType() {
      return this.type;
   }

   @NotNull
   public final String getTimestamp() {
      return this.timestamp;
   }

   public final boolean isRead() {
      return this.isRead;
   }

   @Nullable
   public final String getActionTarget() {
      return this.actionTarget;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.title;
   }

   @NotNull
   public final String component3() {
      return this.message;
   }

   @NotNull
   public final NotificationType component4() {
      return this.type;
   }

   @NotNull
   public final String component5() {
      return this.timestamp;
   }

   public final boolean component6() {
      return this.isRead;
   }

   @Nullable
   public final String component7() {
      return this.actionTarget;
   }

   @NotNull
   public final NotificationItem copy(@NotNull String id, @NotNull String title, @NotNull String message, @NotNull NotificationType type, @NotNull String timestamp, boolean isRead, @Nullable String actionTarget) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(message, "message");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(timestamp, "timestamp");
      return new NotificationItem(id, title, message, type, timestamp, isRead, actionTarget);
   }

   // $FF: synthetic method
   public static NotificationItem copy$default(NotificationItem var0, String var1, String var2, String var3, NotificationType var4, String var5, boolean var6, String var7, int var8, Object var9) {
      if ((var8 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.title;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.message;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.type;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.timestamp;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.isRead;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.actionTarget;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   @NotNull
   public String toString() {
      return "NotificationItem(id=" + this.id + ", title=" + this.title + ", message=" + this.message + ", type=" + this.type + ", timestamp=" + this.timestamp + ", isRead=" + this.isRead + ", actionTarget=" + this.actionTarget + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.title.hashCode();
      result = result * 31 + this.message.hashCode();
      result = result * 31 + this.type.hashCode();
      result = result * 31 + this.timestamp.hashCode();
      result = result * 31 + Boolean.hashCode(this.isRead);
      result = result * 31 + (this.actionTarget == null ? 0 : this.actionTarget.hashCode());
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof NotificationItem)) {
         return false;
      } else {
         NotificationItem var2 = (NotificationItem)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.title, var2.title)) {
            return false;
         } else if (!Intrinsics.areEqual(this.message, var2.message)) {
            return false;
         } else if (this.type != var2.type) {
            return false;
         } else if (!Intrinsics.areEqual(this.timestamp, var2.timestamp)) {
            return false;
         } else if (this.isRead != var2.isRead) {
            return false;
         } else {
            return Intrinsics.areEqual(this.actionTarget, var2.actionTarget);
         }
      }
   }
}

