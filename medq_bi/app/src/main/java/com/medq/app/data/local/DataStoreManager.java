package com.medq.app.data.local;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "isOnboardingCompleted", "Lkotlinx/coroutines/flow/Flow;", "", "()Lkotlinx/coroutines/flow/Flow;", "setOnboardingCompleted", "", "completed", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentUserId", "", "getCurrentUserId", "currentUserRole", "getCurrentUserRole", "saveUserSession", "userId", "role", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearUserSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isDarkTheme", "setDarkTheme", "enabled", "appointmentReminders", "getAppointmentReminders", "setAppointmentReminders", "medicineReminders", "getMedicineReminders", "setMedicineReminders", "reportNotifications", "getReportNotifications", "setReportNotifications", "Companion", "app_release"}
)
@StabilityInferred(
   parameters = 0
)
@SourceDebugExtension({"SMAP\nDataStoreManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreManager.kt\ncom/medq/app/data/local/DataStoreManager\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,98:1\n49#2:99\n51#2:103\n49#2:104\n51#2:108\n49#2:109\n51#2:113\n49#2:114\n51#2:118\n49#2:119\n51#2:123\n49#2:124\n51#2:128\n49#2:129\n51#2:133\n46#3:100\n51#3:102\n46#3:105\n51#3:107\n46#3:110\n51#3:112\n46#3:115\n51#3:117\n46#3:120\n51#3:122\n46#3:125\n51#3:127\n46#3:130\n51#3:132\n105#4:101\n105#4:106\n105#4:111\n105#4:116\n105#4:121\n105#4:126\n105#4:131\n*S KotlinDebug\n*F\n+ 1 DataStoreManager.kt\ncom/medq/app/data/local/DataStoreManager\n*L\n26#1:99\n26#1:103\n36#1:104\n36#1:108\n40#1:109\n40#1:113\n58#1:114\n58#1:118\n68#1:119\n68#1:123\n78#1:124\n78#1:128\n88#1:129\n88#1:133\n26#1:100\n26#1:102\n36#1:105\n36#1:107\n40#1:110\n40#1:112\n58#1:115\n58#1:117\n68#1:120\n68#1:122\n78#1:125\n78#1:127\n88#1:130\n88#1:132\n26#1:101\n36#1:106\n40#1:111\n58#1:116\n68#1:121\n78#1:126\n88#1:131\n*E\n"})
public final class DataStoreManager {
   @NotNull
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @NotNull
   private final Context context;
   @NotNull
   private final Flow<Boolean> isOnboardingCompleted;
   @NotNull
   private final Flow<String> currentUserId;
   @NotNull
   private final Flow<String> currentUserRole;
   @NotNull
   private final Flow<Boolean> isDarkTheme;
   @NotNull
   private final Flow<Boolean> appointmentReminders;
   @NotNull
   private final Flow<Boolean> medicineReminders;
   @NotNull
   private final Flow<Boolean> reportNotifications;
   public static final int $stable = 8;
   @NotNull
   private static final Preferences.Key<Boolean> ONBOARDING_COMPLETED = PreferencesKeys.booleanKey("onboarding_completed");
   @NotNull
   private static final Preferences.Key<String> CURRENT_USER_ID = PreferencesKeys.stringKey("current_user_id");
   @NotNull
   private static final Preferences.Key<String> CURRENT_USER_ROLE = PreferencesKeys.stringKey("current_user_role");
   @NotNull
   private static final Preferences.Key<Boolean> DARK_THEME = PreferencesKeys.booleanKey("dark_theme");
   @NotNull
   private static final Preferences.Key<Boolean> APPOINTMENT_REMINDERS = PreferencesKeys.booleanKey("appointment_reminders");
   @NotNull
   private static final Preferences.Key<Boolean> MEDICINE_REMINDERS = PreferencesKeys.booleanKey("medicine_reminders");
   @NotNull
   private static final Preferences.Key<Boolean> REPORT_NOTIFICATIONS = PreferencesKeys.booleanKey("report_notifications");
   @NotNull
   private static final Preferences.Key<String> APP_LANGUAGE = PreferencesKeys.stringKey("app_language");

   public DataStoreManager(@NotNull Context context) {
      Intrinsics.checkNotNullParameter(context, "context");
      super();
      this.context = context;
      Flow $this$map$iv = DataStoreManagerKt.access$getDataStore(this.context).getData();
      int $i$f$map = 0;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      this.isOnboardingCompleted = new DataStoreManager$special$$inlined$map$1($this$map$iv);
      $this$map$iv = DataStoreManagerKt.access$getDataStore(this.context).getData();
      $i$f$map = 0;
      $i$f$unsafeTransform = 0;
      $i$f$unsafeFlow = 0;
      this.currentUserId = new DataStoreManager$special$$inlined$map$2($this$map$iv);
      $this$map$iv = DataStoreManagerKt.access$getDataStore(this.context).getData();
      $i$f$map = 0;
      $i$f$unsafeTransform = 0;
      $i$f$unsafeFlow = 0;
      this.currentUserRole = new DataStoreManager$special$$inlined$map$3($this$map$iv);
      $this$map$iv = DataStoreManagerKt.access$getDataStore(this.context).getData();
      $i$f$map = 0;
      $i$f$unsafeTransform = 0;
      $i$f$unsafeFlow = 0;
      this.isDarkTheme = new DataStoreManager$special$$inlined$map$4($this$map$iv);
      $this$map$iv = DataStoreManagerKt.access$getDataStore(this.context).getData();
      $i$f$map = 0;
      $i$f$unsafeTransform = 0;
      $i$f$unsafeFlow = 0;
      this.appointmentReminders = new DataStoreManager$special$$inlined$map$5($this$map$iv);
      $this$map$iv = DataStoreManagerKt.access$getDataStore(this.context).getData();
      $i$f$map = 0;
      $i$f$unsafeTransform = 0;
      $i$f$unsafeFlow = 0;
      this.medicineReminders = new DataStoreManager$special$$inlined$map$6($this$map$iv);
      $this$map$iv = DataStoreManagerKt.access$getDataStore(this.context).getData();
      $i$f$map = 0;
      $i$f$unsafeTransform = 0;
      $i$f$unsafeFlow = 0;
      this.reportNotifications = new DataStoreManager$special$$inlined$map$7($this$map$iv);
   }

   @NotNull
   public final Flow<Boolean> isOnboardingCompleted() {
      return this.isOnboardingCompleted;
   }

   @Nullable
   public final Object setOnboardingCompleted(final boolean completed, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = PreferencesKt.edit(DataStoreManagerKt.access$getDataStore(this.context), new Function2<MutablePreferences, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;
         // $FF: synthetic field
         Object L$0;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MutablePreferences prefs = (MutablePreferences)this.L$0;
                  prefs.set(DataStoreManager.Companion.getONBOARDING_COMPLETED(), Boxing.boxBoolean(completed));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            Function2 var3 = new <anonymous constructor>($completion);
            var3.L$0 = value;
            return (Continuation)var3;
         }

         public final Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<String> getCurrentUserId() {
      return this.currentUserId;
   }

   @NotNull
   public final Flow<String> getCurrentUserRole() {
      return this.currentUserRole;
   }

   @Nullable
   public final Object saveUserSession(@NotNull final String userId, @NotNull final String role, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = PreferencesKt.edit(DataStoreManagerKt.access$getDataStore(this.context), new Function2<MutablePreferences, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;
         // $FF: synthetic field
         Object L$0;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MutablePreferences prefs = (MutablePreferences)this.L$0;
                  prefs.set(DataStoreManager.Companion.getCURRENT_USER_ID(), userId);
                  prefs.set(DataStoreManager.Companion.getCURRENT_USER_ROLE(), role);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            Function2 var3 = new <anonymous constructor>($completion);
            var3.L$0 = value;
            return (Continuation)var3;
         }

         public final Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object clearUserSession(@NotNull Continuation<? super Unit> $completion) {
      Object var10000 = PreferencesKt.edit(DataStoreManagerKt.access$getDataStore(this.context), new Function2<MutablePreferences, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;
         // $FF: synthetic field
         Object L$0;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MutablePreferences prefs = (MutablePreferences)this.L$0;
                  prefs.remove(DataStoreManager.Companion.getCURRENT_USER_ID());
                  prefs.remove(DataStoreManager.Companion.getCURRENT_USER_ROLE());
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            Function2 var3 = new <anonymous constructor>($completion);
            var3.L$0 = value;
            return (Continuation)var3;
         }

         public final Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<Boolean> isDarkTheme() {
      return this.isDarkTheme;
   }

   @Nullable
   public final Object setDarkTheme(final boolean enabled, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = PreferencesKt.edit(DataStoreManagerKt.access$getDataStore(this.context), new Function2<MutablePreferences, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;
         // $FF: synthetic field
         Object L$0;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MutablePreferences prefs = (MutablePreferences)this.L$0;
                  prefs.set(DataStoreManager.Companion.getDARK_THEME(), Boxing.boxBoolean(enabled));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            Function2 var3 = new <anonymous constructor>($completion);
            var3.L$0 = value;
            return (Continuation)var3;
         }

         public final Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<Boolean> getAppointmentReminders() {
      return this.appointmentReminders;
   }

   @Nullable
   public final Object setAppointmentReminders(final boolean enabled, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = PreferencesKt.edit(DataStoreManagerKt.access$getDataStore(this.context), new Function2<MutablePreferences, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;
         // $FF: synthetic field
         Object L$0;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MutablePreferences prefs = (MutablePreferences)this.L$0;
                  prefs.set(DataStoreManager.Companion.getAPPOINTMENT_REMINDERS(), Boxing.boxBoolean(enabled));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            Function2 var3 = new <anonymous constructor>($completion);
            var3.L$0 = value;
            return (Continuation)var3;
         }

         public final Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<Boolean> getMedicineReminders() {
      return this.medicineReminders;
   }

   @Nullable
   public final Object setMedicineReminders(final boolean enabled, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = PreferencesKt.edit(DataStoreManagerKt.access$getDataStore(this.context), new Function2<MutablePreferences, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;
         // $FF: synthetic field
         Object L$0;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MutablePreferences prefs = (MutablePreferences)this.L$0;
                  prefs.set(DataStoreManager.Companion.getMEDICINE_REMINDERS(), Boxing.boxBoolean(enabled));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            Function2 var3 = new <anonymous constructor>($completion);
            var3.L$0 = value;
            return (Continuation)var3;
         }

         public final Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<Boolean> getReportNotifications() {
      return this.reportNotifications;
   }

   @Nullable
   public final Object setReportNotifications(final boolean enabled, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = PreferencesKt.edit(DataStoreManagerKt.access$getDataStore(this.context), new Function2<MutablePreferences, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;
         // $FF: synthetic field
         Object L$0;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MutablePreferences prefs = (MutablePreferences)this.L$0;
                  prefs.set(DataStoreManager.Companion.getREPORT_NOTIFICATIONS(), Boxing.boxBoolean(enabled));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            Function2 var3 = new <anonymous constructor>($completion);
            var3.L$0 = value;
            return (Continuation)var3;
         }

         public final Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   V", "ONBOARDING_COMPLETED", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "getONBOARDING_COMPLETED", "()Landroidx/datastore/preferences/core/Preferences$Key;", "CURRENT_USER_ID", "", "getCURRENT_USER_ID", "CURRENT_USER_ROLE", "getCURRENT_USER_ROLE", "DARK_THEME", "getDARK_THEME", "APPOINTMENT_REMINDERS", "getAPPOINTMENT_REMINDERS", "MEDICINE_REMINDERS", "getMEDICINE_REMINDERS", "REPORT_NOTIFICATIONS", "getREPORT_NOTIFICATIONS", "APP_LANGUAGE", "getAPP_LANGUAGE", "app_release"}
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Preferences.Key<Boolean> getONBOARDING_COMPLETED() {
         return DataStoreManager.ONBOARDING_COMPLETED;
      }

      @NotNull
      public final Preferences.Key<String> getCURRENT_USER_ID() {
         return DataStoreManager.CURRENT_USER_ID;
      }

      @NotNull
      public final Preferences.Key<String> getCURRENT_USER_ROLE() {
         return DataStoreManager.CURRENT_USER_ROLE;
      }

      @NotNull
      public final Preferences.Key<Boolean> getDARK_THEME() {
         return DataStoreManager.DARK_THEME;
      }

      @NotNull
      public final Preferences.Key<Boolean> getAPPOINTMENT_REMINDERS() {
         return DataStoreManager.APPOINTMENT_REMINDERS;
      }

      @NotNull
      public final Preferences.Key<Boolean> getMEDICINE_REMINDERS() {
         return DataStoreManager.MEDICINE_REMINDERS;
      }

      @NotNull
      public final Preferences.Key<Boolean> getREPORT_NOTIFICATIONS() {
         return DataStoreManager.REPORT_NOTIFICATIONS;
      }

      @NotNull
      public final Preferences.Key<String> getAPP_LANGUAGE() {
         return DataStoreManager.APP_LANGUAGE;
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}

