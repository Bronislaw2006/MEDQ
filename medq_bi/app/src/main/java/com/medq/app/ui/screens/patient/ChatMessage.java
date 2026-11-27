package com.medq.app.ui.screens.patient;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "getId", "()Ljava/lang/String;", "getText", "()Z", "getTimestamp", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}
)
@StabilityInferred(
   parameters = 1
)
public final class ChatMessage {
   @NotNull
   private final String id;
   @NotNull
   private final String text;
   private final boolean isUser;
   @NotNull
   private final String timestamp;
   public static final int $stable;

   public ChatMessage(@NotNull String id, @NotNull String text, boolean isUser, @NotNull String timestamp) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(timestamp, "timestamp");
      super();
      this.id = id;
      this.text = text;
      this.isUser = isUser;
      this.timestamp = timestamp;
   }

   // $FF: synthetic method
   public ChatMessage(String var1, String var2, boolean var3, String var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = UUID.randomUUID().toString();
      }

      if ((var5 & 8) != 0) {
         var4 = "Now";
      }

      this(var1, var2, var3, var4);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   public final boolean isUser() {
      return this.isUser;
   }

   @NotNull
   public final String getTimestamp() {
      return this.timestamp;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.text;
   }

   public final boolean component3() {
      return this.isUser;
   }

   @NotNull
   public final String component4() {
      return this.timestamp;
   }

   @NotNull
   public final ChatMessage copy(@NotNull String id, @NotNull String text, boolean isUser, @NotNull String timestamp) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(timestamp, "timestamp");
      return new ChatMessage(id, text, isUser, timestamp);
   }

   // $FF: synthetic method
   public static ChatMessage copy$default(ChatMessage var0, String var1, String var2, boolean var3, String var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.text;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.isUser;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.timestamp;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   public String toString() {
      return "ChatMessage(id=" + this.id + ", text=" + this.text + ", isUser=" + this.isUser + ", timestamp=" + this.timestamp + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.text.hashCode();
      result = result * 31 + Boolean.hashCode(this.isUser);
      result = result * 31 + this.timestamp.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ChatMessage)) {
         return false;
      } else {
         ChatMessage var2 = (ChatMessage)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.text, var2.text)) {
            return false;
         } else if (this.isUser != var2.isUser) {
            return false;
         } else {
            return Intrinsics.areEqual(this.timestamp, var2.timestamp);
         }
      }
   }
}

