package com.medq.app.navigation;

import android.os.Bundle;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.navigation.NamedNavArgument;
import androidx.navigation.NamedNavArgumentKt;
import androidx.navigation.NavArgumentBuilder;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.PopUpToBuilder;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostKt;
import com.medq.app.data.model.UserRole;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.screens.auth.ForgotPasswordScreenKt;
import com.medq.app.ui.screens.auth.LoginScreenKt;
import com.medq.app.ui.screens.auth.OnboardingScreenKt;
import com.medq.app.ui.screens.auth.RoleSelectionScreenKt;
import com.medq.app.ui.screens.auth.SignUpScreenKt;
import com.medq.app.ui.screens.auth.SplashScreenKt;
import com.medq.app.ui.screens.hospital.AddInventoryItemScreenKt;
import com.medq.app.ui.screens.hospital.HospitalAnalyticsScreenKt;
import com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreenKt;
import com.medq.app.ui.screens.hospital.HospitalAppointmentsScreenKt;
import com.medq.app.ui.screens.hospital.HospitalDashboardScreenKt;
import com.medq.app.ui.screens.hospital.HospitalDepartmentsScreenKt;
import com.medq.app.ui.screens.hospital.HospitalDetailsScreenKt;
import com.medq.app.ui.screens.hospital.HospitalInventoryScreenKt;
import com.medq.app.ui.screens.hospital.HospitalMoreScreenKt;
import com.medq.app.ui.screens.hospital.HospitalPatientProfileScreenKt;
import com.medq.app.ui.screens.hospital.HospitalPatientsScreenKt;
import com.medq.app.ui.screens.hospital.HospitalQrScannerScreenKt;
import com.medq.app.ui.screens.hospital.HospitalStaffScreenKt;
import com.medq.app.ui.screens.hospital.HospitalTestsScreenKt;
import com.medq.app.ui.screens.patient.AddMedicineScreenKt;
import com.medq.app.ui.screens.patient.AskMedQScreenKt;
import com.medq.app.ui.screens.patient.BookingConfirmationScreenKt;
import com.medq.app.ui.screens.patient.DiagnosticCenterDetailScreenKt;
import com.medq.app.ui.screens.patient.DiagnosticCentersScreenKt;
import com.medq.app.ui.screens.patient.HelpSupportScreenKt;
import com.medq.app.ui.screens.patient.MedicineCalendarScreenKt;
import com.medq.app.ui.screens.patient.MedicineRemindersScreenKt;
import com.medq.app.ui.screens.patient.MedicinesScreenKt;
import com.medq.app.ui.screens.patient.NotificationsScreenKt;
import com.medq.app.ui.screens.patient.PatientBookingsScreenKt;
import com.medq.app.ui.screens.patient.PatientHomeScreenKt;
import com.medq.app.ui.screens.patient.PatientProfileScreenKt;
import com.medq.app.ui.screens.patient.PatientReportsScreenKt;
import com.medq.app.ui.screens.patient.PatientSettingsScreenKt;
import com.medq.app.ui.screens.patient.ReportDetailScreenKt;
import com.medq.app.ui.screens.patient.SelectDateTimeScreenKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "app_release"}
)
@SourceDebugExtension({"SMAP\nMedQNavGraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MedQNavGraph.kt\ncom/medq/app/navigation/MedQNavGraphKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n1225#2,6:399\n*S KotlinDebug\n*F\n+ 1 MedQNavGraph.kt\ncom/medq/app/navigation/MedQNavGraphKt\n*L\n26#1:399,6\n*E\n"})
public final class MedQNavGraphKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void MedQNavGraph(@NotNull NavHostController navController, @NotNull MedQRepository repository, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var5) {
      Intrinsics.checkNotNullParameter(navController, "navController");
      Intrinsics.checkNotNullParameter(repository, "repository");
      $composer = $composer.startRestartGroup(1708087536);
      int $dirty = $changed;
      if ((var5 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changedInstance(navController) ? 4 : 2);
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(repository) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if (($dirty & 147) == 146 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var5 & 4) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1708087536, $dirty, -1, "com.medq.app.navigation.MedQNavGraph (MedQNavGraph.kt:20)");
         }

         NavHostController var10000 = navController;
         String var10001 = Screen.Splash.INSTANCE.getRoute();
         Modifier var10002 = modifier;
         Object var10003 = null;
         Object var10004 = null;
         Object var10005 = null;
         Object var10006 = null;
         Object var10007 = null;
         Object var10008 = null;
         Object var10009 = null;
         $composer.startReplaceGroup(1006450633);
         boolean invalid$iv = $composer.changedInstance(repository) | $composer.changedInstance(navController);
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var12 = 0;
         Object var10010;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10010 = it$iv;
         } else {
            Object var24 = null;
            Object var23 = null;
            Object var22 = null;
            Object var21 = null;
            Object var20 = null;
            Object var19 = null;
            Object var18 = null;
            String var16 = var10001;
            int var13 = 0;
            Function1 value$iv = MedQNavGraphKt::MedQNavGraph$lambda$10$lambda$9;
            var10000 = navController;
            var10001 = var16;
            var10002 = modifier;
            var10003 = var18;
            var10004 = var19;
            var10005 = var20;
            var10006 = var21;
            var10007 = var22;
            var10008 = var23;
            var10009 = var24;
            $composer.updateRememberedValue(value$iv);
            var10010 = value$iv;
         }

         Function1 var7 = (Function1)var10010;
         $composer.endReplaceGroup();
         NavHostKt.NavHost(var10000, var10001, var10002, (Alignment)var10003, (String)var10004, (Function1)var10005, (Function1)var10006, (Function1)var10007, (Function1)var10008, (Function1)var10009, var7, $composer, 14 & $dirty | 896 & $dirty, 0, 1016);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var27 = $composer.endRestartGroup();
      if (var27 != null) {
         var27.updateScope(MedQNavGraphKt::MedQNavGraph$lambda$11);
      }

   }

   private static final Unit MedQNavGraph$lambda$10$lambda$9$lambda$0(NavArgumentBuilder $this$navArgument) {
      Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
      $this$navArgument.setType(NavType.StringType);
      return Unit.INSTANCE;
   }

   private static final Unit MedQNavGraph$lambda$10$lambda$9$lambda$1(NavArgumentBuilder $this$navArgument) {
      Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
      $this$navArgument.setType(NavType.StringType);
      return Unit.INSTANCE;
   }

   private static final Unit MedQNavGraph$lambda$10$lambda$9$lambda$2(NavArgumentBuilder $this$navArgument) {
      Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
      $this$navArgument.setType(NavType.StringType);
      return Unit.INSTANCE;
   }

   private static final Unit MedQNavGraph$lambda$10$lambda$9$lambda$3(NavArgumentBuilder $this$navArgument) {
      Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
      $this$navArgument.setType(NavType.StringType);
      return Unit.INSTANCE;
   }

   private static final Unit MedQNavGraph$lambda$10$lambda$9$lambda$4(NavArgumentBuilder $this$navArgument) {
      Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
      $this$navArgument.setType(NavType.StringType);
      return Unit.INSTANCE;
   }

   private static final Unit MedQNavGraph$lambda$10$lambda$9$lambda$5(NavArgumentBuilder $this$navArgument) {
      Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
      $this$navArgument.setType(NavType.StringType);
      return Unit.INSTANCE;
   }

   private static final Unit MedQNavGraph$lambda$10$lambda$9$lambda$6(NavArgumentBuilder $this$navArgument) {
      Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
      $this$navArgument.setType(NavType.StringType);
      return Unit.INSTANCE;
   }

   private static final Unit MedQNavGraph$lambda$10$lambda$9$lambda$7(NavArgumentBuilder $this$navArgument) {
      Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
      $this$navArgument.setType(NavType.StringType);
      return Unit.INSTANCE;
   }

   private static final Unit MedQNavGraph$lambda$10$lambda$9$lambda$8(NavArgumentBuilder $this$navArgument) {
      Intrinsics.checkNotNullParameter($this$navArgument, "$this$navArgument");
      $this$navArgument.setType(NavType.StringType);
      return Unit.INSTANCE;
   }

   private static final Unit MedQNavGraph$lambda$10$lambda$9(final MedQRepository $repository, final NavHostController $navController, NavGraphBuilder $this$NavHost) {
      Intrinsics.checkNotNullParameter($this$NavHost, "$this$NavHost");
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.Splash.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-160391699, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-160391699, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:28)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97370054);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$3$lambda$2;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function1 var5 = (Function1)var15;
            $composer.endReplaceGroup();
            SplashScreenKt.SplashScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(PopUpToBuilder $this$popUpTo) {
            Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
            $this$popUpTo.setInclusive(true);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2$lambda$1(NavOptionsBuilder $this$navigate) {
            Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
            $this$navigate.popUpTo(Screen.Splash.INSTANCE.getRoute(), <undefinedtype>::invoke$lambda$3$lambda$2$lambda$1$lambda$0);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2(NavHostController $navControllerx, String destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            $navController.navigate(destination, <undefinedtype>::invoke$lambda$3$lambda$2$lambda$1);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.Onboarding.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(942991382, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(942991382, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:39)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97358594);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$3$lambda$2;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function0 var5 = (Function0)var15;
            $composer.endReplaceGroup();
            OnboardingScreenKt.OnboardingScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(PopUpToBuilder $this$popUpTo) {
            Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
            $this$popUpTo.setInclusive(true);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2$lambda$1(NavOptionsBuilder $this$navigate) {
            Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
            $this$navigate.popUpTo(Screen.Onboarding.INSTANCE.getRoute(), <undefinedtype>::invoke$lambda$3$lambda$2$lambda$1$lambda$0);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2(NavHostController $navControllerx) {
            $navController.navigate(Screen.RoleSelection.INSTANCE.getRoute(), <undefinedtype>::invoke$lambda$3$lambda$2$lambda$1);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.RoleSelection.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(258761077, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(258761077, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:50)");
            }

            $composer.startReplaceGroup(-97348023);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var10000;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10000 = it$iv;
            } else {
               int var12 = 0;
               Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            }

            Function1 var5 = (Function1)var10000;
            $composer.endReplaceGroup();
            RoleSelectionScreenKt.RoleSelectionScreen(var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, UserRole role) {
            Intrinsics.checkNotNullParameter(role, "role");
            NavController.navigate$default((NavController)$navController, Screen.Login.INSTANCE.createRoute(role.name()), (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.Login.INSTANCE.getRoute(), CollectionsKt.listOf(NamedNavArgumentKt.navArgument("role", MedQNavGraphKt::MedQNavGraph$lambda$10$lambda$9$lambda$0)), (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-425469228, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-425469228, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:61)");
            }

            String var53;
            label63: {
               Bundle var10000 = backStackEntry.getArguments();
               if (var10000 != null) {
                  var53 = var10000.getString("role");
                  if (var53 != null) {
                     break label63;
                  }
               }

               var53 = "PATIENT";
            }

            String roleStr = var53;

            UserRole var7;
            try {
               var7 = UserRole.valueOf(roleStr);
            } catch (Exception var22) {
               var7 = UserRole.PATIENT;
            }

            UserRole role = var7;
            UserRole var54 = var7;
            MedQRepository var10001 = $repository;
            $composer.startReplaceGroup(-97328642);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var10 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var13 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var17 = var10001;
               int var14 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               var54 = var7;
               var10001 = var17;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 var23 = (Function0)var10002;
            $composer.endReplaceGroup();
            Function0 var55 = var23;
            $composer.startReplaceGroup(-97326411);
            invalid$iv = $composer.changedInstance($navController);
            var10 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var13 = 0;
            Object var10003;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               MedQRepository var47 = var10001;
               UserRole var16 = var54;
               int var42 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$3$lambda$2;
               var54 = var16;
               var10001 = var47;
               var55 = var23;
               $composer.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            var23 = (Function0)var10003;
            $composer.endReplaceGroup();
            Function0 var56 = var23;
            $composer.startReplaceGroup(-97323714);
            invalid$iv = $composer.changedInstance($navController) | $composer.changed(role);
            var10 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var13 = 0;
            Object var10004;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10004 = it$iv;
            } else {
               Function0 value$iv = var55;
               MedQRepository var48 = var10001;
               UserRole var45 = var54;
               int var43 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$5$lambda$4;
               var54 = var45;
               var10001 = var48;
               var55 = value$iv;
               var56 = var23;
               $composer.updateRememberedValue(value$iv);
               var10004 = value$iv;
            }

            var23 = (Function0)var10004;
            $composer.endReplaceGroup();
            Function0 var57 = var23;
            $composer.startReplaceGroup(-97320184);
            invalid$iv = $composer.changedInstance($navController);
            var10 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var13 = 0;
            Object var10005;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10005 = it$iv;
            } else {
               Function0 value$iv = var56;
               Function0 value$iv = var55;
               MedQRepository var49 = var10001;
               UserRole var46 = var54;
               int var44 = 0;
               Function1 value$iv = <undefinedtype>::invoke$lambda$9$lambda$8;
               var54 = var46;
               var10001 = var49;
               var55 = value$iv;
               var56 = value$iv;
               var57 = var23;
               $composer.updateRememberedValue(value$iv);
               var10005 = value$iv;
            }

            Function1 var26 = (Function1)var10005;
            $composer.endReplaceGroup();
            LoginScreenKt.LoginScreen(var54, var10001, var55, var56, var57, var26, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2(NavHostController $navControllerx) {
            NavController.navigate$default((NavController)$navController, Screen.ForgotPassword.INSTANCE.getRoute(), (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4(NavHostController $navControllerx, UserRole $role) {
            NavController.navigate$default((NavController)$navController, Screen.SignUp.INSTANCE.createRoute($role.name()), (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(PopUpToBuilder $this$popUpTo) {
            Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
            $this$popUpTo.setInclusive(true);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$9$lambda$8$lambda$7(NavOptionsBuilder $this$navigate) {
            Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
            $this$navigate.popUpTo(Screen.RoleSelection.INSTANCE.getRoute(), <undefinedtype>::invoke$lambda$9$lambda$8$lambda$7$lambda$6);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$9$lambda$8(NavHostController $navControllerx, UserRole userRole) {
            Intrinsics.checkNotNullParameter(userRole, "userRole");
            String var10000;
            switch (null.WhenMappings.$EnumSwitchMapping$0[userRole.ordinal()]) {
               case 1:
                  var10000 = Screen.PatientHome.INSTANCE.getRoute();
                  break;
               case 2:
               case 3:
                  var10000 = Screen.HospitalHome.INSTANCE.getRoute();
                  break;
               default:
                  throw new NoWhenBranchMatchedException();
            }

            String destination = var10000;
            $navController.navigate(destination, <undefinedtype>::invoke$lambda$9$lambda$8$lambda$7);
            return Unit.INSTANCE;
         }

         // $FF: synthetic class
         
         public class WhenMappings {
            // $FF: synthetic field
            public static final int[] $EnumSwitchMapping$0;

            static {
               int[] var0 = new int[UserRole.values().length];

               try {
                  var0[UserRole.PATIENT.ordinal()] = 1;
               } catch (NoSuchFieldError var4) {
               }

               try {
                  var0[UserRole.HOSPITAL.ordinal()] = 2;
               } catch (NoSuchFieldError var3) {
               }

               try {
                  var0[UserRole.ADMIN.ordinal()] = 3;
               } catch (NoSuchFieldError var2) {
               }

               $EnumSwitchMapping$0 = var0;
            }
         }
      }), 252, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.SignUp.INSTANCE.getRoute(), CollectionsKt.listOf(NamedNavArgumentKt.navArgument("role", MedQNavGraphKt::MedQNavGraph$lambda$10$lambda$9$lambda$1)), (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-1109699533, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-1109699533, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:86)");
            }

            String var30;
            label45: {
               Bundle var10000 = backStackEntry.getArguments();
               if (var10000 != null) {
                  var30 = var10000.getString("role");
                  if (var30 != null) {
                     break label45;
                  }
               }

               var30 = "PATIENT";
            }

            String roleStr = var30;

            UserRole role;
            try {
               role = UserRole.valueOf(roleStr);
            } catch (Exception var20) {
               role = UserRole.PATIENT;
            }

            UserRole var31 = role;
            MedQRepository var10001 = $repository;
            $composer.startReplaceGroup(-97290850);
            boolean invalid$ivx = $composer.changedInstance($navController);
            NavHostController var10 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var13 = 0;
            Object var10002;
            if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var17 = var10001;
               int var14 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               var31 = role;
               var10001 = var17;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 role = (Function0)var10002;
            $composer.endReplaceGroup();
            Function0 var32 = role;
            $composer.startReplaceGroup(-97288386);
            invalid$ivx = $composer.changedInstance($navController);
            var10 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var13 = 0;
            Object var10003;
            if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               MedQRepository var29 = var10001;
               UserRole var16 = var31;
               int var28 = 0;
               Function1 value$iv = <undefinedtype>::invoke$lambda$5$lambda$4;
               var31 = var16;
               var10001 = var29;
               var32 = role;
               $composer.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            Function1 role = (Function1)var10003;
            $composer.endReplaceGroup();
            SignUpScreenKt.SignUpScreen(var31, var10001, var32, role, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(PopUpToBuilder $this$popUpTo) {
            Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
            $this$popUpTo.setInclusive(true);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4$lambda$3(NavOptionsBuilder $this$navigate) {
            Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
            $this$navigate.popUpTo(Screen.RoleSelection.INSTANCE.getRoute(), <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3$lambda$2);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4(NavHostController $navControllerx, UserRole userRole) {
            Intrinsics.checkNotNullParameter(userRole, "userRole");
            String destination = userRole == UserRole.PATIENT ? Screen.PatientHome.INSTANCE.getRoute() : Screen.HospitalHome.INSTANCE.getRoute();
            $navController.navigate(destination, <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3);
            return Unit.INSTANCE;
         }
      }), 252, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.ForgotPassword.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-1793929838, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-1793929838, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:103)");
            }

            $composer.startReplaceGroup(-97274114);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var10000;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10000 = it$iv;
            } else {
               int var12 = 0;
               Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            }

            Function0 var5 = (Function0)var10000;
            $composer.endReplaceGroup();
            ForgotPasswordScreenKt.ForgotPasswordScreen(var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.PatientHome.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(1816807153, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(1816807153, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:110)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97266424);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function1 var5 = (Function1)var15;
            $composer.endReplaceGroup();
            PatientHomeScreenKt.PatientHomeScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.DiagnosticCenters.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(1132576848, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(1132576848, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:117)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97259266);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var25;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var25 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var25 = value$iv;
            }

            Function0 var5 = (Function0)var25;
            $composer.endReplaceGroup();
            Function0 var26 = var5;
            $composer.startReplaceGroup(-97256963);
            invalid$iv = $composer.changedInstance($navController);
            var8 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var11 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var24 = var10000;
               int var23 = 0;
               Function1 value$iv = <undefinedtype>::invoke$lambda$3$lambda$2;
               var10000 = var24;
               var26 = var5;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function1 var17 = (Function1)var10002;
            $composer.endReplaceGroup();
            DiagnosticCentersScreenKt.DiagnosticCentersScreen(var10000, var26, var17, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2(NavHostController $navControllerx, String centerId) {
            Intrinsics.checkNotNullParameter(centerId, "centerId");
            NavController.navigate$default((NavController)$navController, Screen.DiagnosticCenterDetail.INSTANCE.createRoute(centerId), (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.DiagnosticCenterDetail.INSTANCE.getRoute(), CollectionsKt.listOf(NamedNavArgumentKt.navArgument("centerId", MedQNavGraphKt::MedQNavGraph$lambda$10$lambda$9$lambda$2)), (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(448346543, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(448346543, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:130)");
            }

            String var27;
            label36: {
               Bundle var10000 = backStackEntry.getArguments();
               if (var10000 != null) {
                  var27 = var10000.getString("centerId");
                  if (var27 != null) {
                     break label36;
                  }
               }

               var27 = "c1";
            }

            String centerId = var27;
            var27 = centerId;
            MedQRepository var10001 = $repository;
            $composer.startReplaceGroup(-97238690);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var9 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var12 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var16 = var10001;
               int var13 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               var27 = centerId;
               var10001 = var16;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 var6 = (Function0)var10002;
            $composer.endReplaceGroup();
            Function0 var29 = var6;
            $composer.startReplaceGroup(-97236453);
            invalid$iv = $composer.changedInstance($navController) | $composer.changed(centerId);
            var9 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var12 = 0;
            Object var10003;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               MedQRepository var26 = var10001;
               String var15 = var27;
               int var25 = 0;
               Function1 value$iv = <undefinedtype>::invoke$lambda$3$lambda$2;
               var27 = var15;
               var10001 = var26;
               var29 = var6;
               $composer.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            Function1 var19 = (Function1)var10003;
            $composer.endReplaceGroup();
            DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen(var27, var10001, var29, var19, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2(NavHostController $navControllerx, String $centerId, String testId) {
            Intrinsics.checkNotNullParameter(testId, "testId");
            NavController.navigate$default((NavController)$navController, Screen.SelectDateTime.INSTANCE.createRoute($centerId, testId), (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 252, (Object)null);
      String var10001 = Screen.SelectDateTime.INSTANCE.getRoute();
      NamedNavArgument[] var3 = new NamedNavArgument[]{NamedNavArgumentKt.navArgument("centerId", MedQNavGraphKt::MedQNavGraph$lambda$10$lambda$9$lambda$3), NamedNavArgumentKt.navArgument("testId", MedQNavGraphKt::MedQNavGraph$lambda$10$lambda$9$lambda$4)};
      NavGraphBuilderKt.composable$default($this$NavHost, var10001, CollectionsKt.listOf(var3), (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-235883762, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-235883762, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:148)");
            }

            String var29;
            label44: {
               Bundle var10000 = backStackEntry.getArguments();
               if (var10000 != null) {
                  var29 = var10000.getString("centerId");
                  if (var29 != null) {
                     break label44;
                  }
               }

               var29 = "c1";
            }

            String centerId;
            label39: {
               centerId = var29;
               Bundle var30 = backStackEntry.getArguments();
               if (var30 != null) {
                  var29 = var30.getString("testId");
                  if (var29 != null) {
                     break label39;
                  }
               }

               var29 = "t1";
            }

            String testId = var29;
            var29 = centerId;
            String var10001 = testId;
            MedQRepository var10002 = $repository;
            $composer.startReplaceGroup(-97212002);
            boolean invalid$ivx = $composer.changedInstance($navController);
            NavHostController var10 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var13 = 0;
            Object var10003;
            if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               MedQRepository var18 = var10002;
               int var14 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               var29 = centerId;
               var10001 = testId;
               var10002 = var18;
               $composer.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            Function0 var7 = (Function0)var10003;
            $composer.endReplaceGroup();
            Function0 var33 = var7;
            $composer.startReplaceGroup(-97209628);
            invalid$ivx = $composer.changedInstance($navController);
            var10 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var13 = 0;
            Object var10004;
            if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
               var10004 = it$iv;
            } else {
               MedQRepository var28 = var10002;
               String var17 = var10001;
               String var16 = var29;
               int var27 = 0;
               Function1 value$iv = <undefinedtype>::invoke$lambda$3$lambda$2;
               var29 = var16;
               var10001 = var17;
               var10002 = var28;
               var33 = var7;
               $composer.updateRememberedValue(value$iv);
               var10004 = value$iv;
            }

            Function1 var21 = (Function1)var10004;
            $composer.endReplaceGroup();
            SelectDateTimeScreenKt.SelectDateTimeScreen(var29, var10001, var10002, var33, var21, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2(NavHostController $navControllerx, String appointmentId) {
            Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
            NavController.navigate$default((NavController)$navController, Screen.BookingConfirmation.INSTANCE.createRoute(appointmentId), (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 252, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.BookingConfirmation.INSTANCE.getRoute(), CollectionsKt.listOf(NamedNavArgumentKt.navArgument("appointmentId", MedQNavGraphKt::MedQNavGraph$lambda$10$lambda$9$lambda$5)), (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(60856226, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(60856226, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:165)");
            }

            String var27;
            label36: {
               Bundle var10000 = backStackEntry.getArguments();
               if (var10000 != null) {
                  var27 = var10000.getString("appointmentId");
                  if (var27 != null) {
                     break label36;
                  }
               }

               var27 = "";
            }

            String appointmentId = var27;
            var27 = appointmentId;
            MedQRepository var10001 = $repository;
            $composer.startReplaceGroup(-97190314);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var9 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var12 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var16 = var10001;
               int var13 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               var27 = appointmentId;
               var10001 = var16;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 var6 = (Function0)var10002;
            $composer.endReplaceGroup();
            Function0 var29 = var6;
            $composer.startReplaceGroup(-97187459);
            invalid$iv = $composer.changedInstance($navController);
            var9 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var12 = 0;
            Object var10003;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               MedQRepository var26 = var10001;
               String var15 = var27;
               int var25 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$5$lambda$4;
               var27 = var15;
               var10001 = var26;
               var29 = var6;
               $composer.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            var6 = (Function0)var10003;
            $composer.endReplaceGroup();
            BookingConfirmationScreenKt.BookingConfirmationScreen(var27, var10001, var29, var6, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            NavController.navigate$default((NavController)$navController, Screen.PatientBookings.INSTANCE.getRoute(), (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(PopUpToBuilder $this$popUpTo) {
            Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
            $this$popUpTo.setInclusive(true);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4$lambda$3(NavOptionsBuilder $this$navigate) {
            Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
            $this$navigate.popUpTo(Screen.PatientHome.INSTANCE.getRoute(), <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3$lambda$2);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4(NavHostController $navControllerx) {
            $navController.navigate(Screen.PatientHome.INSTANCE.getRoute(), <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3);
            return Unit.INSTANCE;
         }
      }), 252, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.PatientBookings.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-623374079, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-623374079, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:179)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97175672);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function1 var5 = (Function1)var15;
            $composer.endReplaceGroup();
            PatientBookingsScreenKt.PatientBookingsScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.PatientMeds.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-1307604384, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-1307604384, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:186)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97168824);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function1 var5 = (Function1)var15;
            $composer.endReplaceGroup();
            MedicinesScreenKt.MedicinesScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.MedicineCalendar.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-1991834689, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-1991834689, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:193)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97161730);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function0 var5 = (Function0)var15;
            $composer.endReplaceGroup();
            MedicineCalendarScreenKt.MedicineCalendarScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.MedicineReminders.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(1618902302, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(1618902302, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:200)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97154882);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function0 var5 = (Function0)var15;
            $composer.endReplaceGroup();
            MedicineRemindersScreenKt.MedicineRemindersScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.AddMedicine.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(934671997, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(934671997, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:207)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97148418);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function0 var5 = (Function0)var15;
            $composer.endReplaceGroup();
            AddMedicineScreenKt.AddMedicineScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.PatientReports.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(250441692, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(250441692, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:214)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97141624);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function1 var5 = (Function1)var15;
            $composer.endReplaceGroup();
            PatientReportsScreenKt.PatientReportsScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.ReportDetail.INSTANCE.getRoute(), CollectionsKt.listOf(NamedNavArgumentKt.navArgument("reportId", MedQNavGraphKt::MedQNavGraph$lambda$10$lambda$9$lambda$6)), (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-433788613, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-433788613, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:224)");
            }

            String var18;
            label27: {
               Bundle var10000 = backStackEntry.getArguments();
               if (var10000 != null) {
                  var18 = var10000.getString("reportId");
                  if (var18 != null) {
                     break label27;
                  }
               }

               var18 = "rep1";
            }

            String reportId = var18;
            var18 = reportId;
            MedQRepository var10001 = $repository;
            $composer.startReplaceGroup(-97126562);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var9 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var12 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var16 = var10001;
               int var13 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               var18 = reportId;
               var10001 = var16;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 var6 = (Function0)var10002;
            $composer.endReplaceGroup();
            ReportDetailScreenKt.ReportDetailScreen(var18, var10001, var6, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }
      }), 252, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.AskMedQ.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-1118018918, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-1118018918, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:233)");
            }

            $composer.startReplaceGroup(-97121666);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var10000;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10000 = it$iv;
            } else {
               int var12 = 0;
               Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            }

            Function0 var5 = (Function0)var10000;
            $composer.endReplaceGroup();
            Function0 var23 = var5;
            $composer.startReplaceGroup(-97119640);
            invalid$iv = $composer.changedInstance($navController);
            var8 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var11 = 0;
            Object var24;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var24 = it$iv;
            } else {
               int var21 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$3$lambda$2;
               var23 = var5;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var24 = value$iv;
            }

            Function1 var15 = (Function1)var24;
            $composer.endReplaceGroup();
            AskMedQScreenKt.AskMedQScreen(var23, var15, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.PatientProfile.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-1802249223, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-1802249223, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:240)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97112536);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var25;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var25 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var25 = value$iv;
            }

            Function1 var5 = (Function1)var25;
            $composer.endReplaceGroup();
            Function1 var26 = var5;
            $composer.startReplaceGroup(-97110136);
            invalid$iv = $composer.changedInstance($navController);
            var8 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var11 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var24 = var10000;
               int var23 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$5$lambda$4;
               var10000 = var24;
               var26 = var5;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 var17 = (Function0)var10002;
            $composer.endReplaceGroup();
            PatientProfileScreenKt.PatientProfileScreen(var10000, var26, var17, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(PopUpToBuilder $this$popUpTo) {
            Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
            $this$popUpTo.setInclusive(true);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4$lambda$3(NavOptionsBuilder $this$navigate) {
            Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
            $this$navigate.popUpTo(0, <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3$lambda$2);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4(NavHostController $navControllerx) {
            $navController.navigate(Screen.RoleSelection.INSTANCE.getRoute(), <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.PatientSettings.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(324553251, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(324553251, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:252)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97099138);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var25;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var25 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var25 = value$iv;
            }

            Function0 var5 = (Function0)var25;
            $composer.endReplaceGroup();
            Function0 var26 = var5;
            $composer.startReplaceGroup(-97097048);
            invalid$iv = $composer.changedInstance($navController);
            var8 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var11 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var24 = var10000;
               int var23 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$5$lambda$4;
               var10000 = var24;
               var26 = var5;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            var5 = (Function0)var10002;
            $composer.endReplaceGroup();
            PatientSettingsScreenKt.PatientSettingsScreen(var10000, var26, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(PopUpToBuilder $this$popUpTo) {
            Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
            $this$popUpTo.setInclusive(true);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4$lambda$3(NavOptionsBuilder $this$navigate) {
            Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
            $this$navigate.popUpTo(0, <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3$lambda$2);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4(NavHostController $navControllerx) {
            $navController.navigate(Screen.RoleSelection.INSTANCE.getRoute(), <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HelpSupport.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-359677054, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-359677054, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:264)");
            }

            $composer.startReplaceGroup(-97087618);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var10000;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10000 = it$iv;
            } else {
               int var12 = 0;
               Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            }

            Function0 var5 = (Function0)var10000;
            $composer.endReplaceGroup();
            Function0 var23 = var5;
            $composer.startReplaceGroup(-97085458);
            invalid$iv = $composer.changedInstance($navController);
            var8 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var11 = 0;
            Object var24;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var24 = it$iv;
            } else {
               int var21 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$3$lambda$2;
               var23 = var5;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var24 = value$iv;
            }

            var5 = (Function0)var24;
            $composer.endReplaceGroup();
            HelpSupportScreenKt.HelpSupportScreen(var23, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2(NavHostController $navControllerx) {
            NavController.navigate$default((NavController)$navController, Screen.AskMedQ.INSTANCE.getRoute(), (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.Notifications.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-1043907359, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-1043907359, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:271)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97078370);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var25;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var25 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var25 = value$iv;
            }

            Function0 var5 = (Function0)var25;
            $composer.endReplaceGroup();
            Function0 var26 = var5;
            $composer.startReplaceGroup(-97076344);
            invalid$iv = $composer.changedInstance($navController);
            var8 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var11 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var24 = var10000;
               int var23 = 0;
               Function1 value$iv = <undefinedtype>::invoke$lambda$3$lambda$2;
               var10000 = var24;
               var26 = var5;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function1 var17 = (Function1)var10002;
            $composer.endReplaceGroup();
            NotificationsScreenKt.NotificationsScreen(var10000, var26, var17, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalHome.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-1728137664, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-1728137664, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:280)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97068088);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function1 var5 = (Function1)var15;
            $composer.endReplaceGroup();
            HospitalDashboardScreenKt.HospitalDashboardScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalAppointments.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(1882599327, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(1882599327, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:287)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97060600);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function1 var5 = (Function1)var15;
            $composer.endReplaceGroup();
            HospitalAppointmentsScreenKt.HospitalAppointmentsScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalAppointmentDetail.INSTANCE.getRoute(), CollectionsKt.listOf(NamedNavArgumentKt.navArgument("appointmentId", MedQNavGraphKt::MedQNavGraph$lambda$10$lambda$9$lambda$7)), (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(1198369022, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(1198369022, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:297)");
            }

            String var18;
            label27: {
               Bundle var10000 = backStackEntry.getArguments();
               if (var10000 != null) {
                  var18 = var10000.getString("appointmentId");
                  if (var18 != null) {
                     break label27;
                  }
               }

               var18 = "";
            }

            String appointmentId = var18;
            var18 = appointmentId;
            MedQRepository var10001 = $repository;
            $composer.startReplaceGroup(-97044034);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var9 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var12 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var16 = var10001;
               int var13 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               var18 = appointmentId;
               var10001 = var16;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 var6 = (Function0)var10002;
            $composer.endReplaceGroup();
            HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen(var18, var10001, var6, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }
      }), 252, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalPatients.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(514138717, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(514138717, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:306)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97037112);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function1 var5 = (Function1)var15;
            $composer.endReplaceGroup();
            HospitalPatientsScreenKt.HospitalPatientsScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalPatientProfile.INSTANCE.getRoute(), CollectionsKt.listOf(NamedNavArgumentKt.navArgument("patientId", MedQNavGraphKt::MedQNavGraph$lambda$10$lambda$9$lambda$8)), (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-170091588, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-170091588, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:316)");
            }

            String var27;
            label36: {
               Bundle var10000 = backStackEntry.getArguments();
               if (var10000 != null) {
                  var27 = var10000.getString("patientId");
                  if (var27 != null) {
                     break label36;
                  }
               }

               var27 = "P00124";
            }

            String patientId = var27;
            var27 = patientId;
            MedQRepository var10001 = $repository;
            $composer.startReplaceGroup(-97021186);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var9 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var12 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var16 = var10001;
               int var13 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
               var27 = patientId;
               var10001 = var16;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 var6 = (Function0)var10002;
            $composer.endReplaceGroup();
            Function0 var29 = var6;
            $composer.startReplaceGroup(-97018917);
            invalid$iv = $composer.changedInstance($navController);
            var9 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var12 = 0;
            Object var10003;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10003 = it$iv;
            } else {
               MedQRepository var26 = var10001;
               String var15 = var27;
               int var25 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$3$lambda$2;
               var27 = var15;
               var10001 = var26;
               var29 = var6;
               $composer.updateRememberedValue(value$iv);
               var10003 = value$iv;
            }

            var6 = (Function0)var10003;
            $composer.endReplaceGroup();
            HospitalPatientProfileScreenKt.HospitalPatientProfileScreen(var27, var10001, var29, var6, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2(NavHostController $navControllerx) {
            NavController.navigate$default((NavController)$navController, Screen.HospitalAppointments.INSTANCE.getRoute(), (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 252, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalTests.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-854321893, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-854321893, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:326)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97011288);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function1 var5 = (Function1)var15;
            $composer.endReplaceGroup();
            HospitalTestsScreenKt.HospitalTestsScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalInventory.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-1538552198, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-1538552198, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:333)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-97003992);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function1 var5 = (Function1)var15;
            $composer.endReplaceGroup();
            HospitalInventoryScreenKt.HospitalInventoryScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.AddInventoryItem.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(588250276, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(588250276, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:340)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-96996898);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function0 var5 = (Function0)var15;
            $composer.endReplaceGroup();
            AddInventoryItemScreenKt.AddInventoryItemScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalAnalytics.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-95980029, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-95980029, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:347)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-96990050);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function0 var5 = (Function0)var15;
            $composer.endReplaceGroup();
            HospitalAnalyticsScreenKt.HospitalAnalyticsScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalMore.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-780210334, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-780210334, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:354)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-96983384);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var25;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var25 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function1 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var25 = value$iv;
            }

            Function1 var5 = (Function1)var25;
            $composer.endReplaceGroup();
            Function1 var26 = var5;
            $composer.startReplaceGroup(-96980984);
            invalid$iv = $composer.changedInstance($navController);
            var8 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var11 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var24 = var10000;
               int var23 = 0;
               Function0 value$iv = <undefinedtype>::invoke$lambda$5$lambda$4;
               var10000 = var24;
               var26 = var5;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function0 var17 = (Function0)var10002;
            $composer.endReplaceGroup();
            HospitalMoreScreenKt.HospitalMoreScreen(var10000, var26, var17, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx, String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            NavController.navigate$default((NavController)$navController, route, (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(PopUpToBuilder $this$popUpTo) {
            Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
            $this$popUpTo.setInclusive(true);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4$lambda$3(NavOptionsBuilder $this$navigate) {
            Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
            $this$navigate.popUpTo(0, <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3$lambda$2);
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$5$lambda$4(NavHostController $navControllerx) {
            $navController.navigate(Screen.RoleSelection.INSTANCE.getRoute(), <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalDepartments.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(-1464440639, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(-1464440639, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:366)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-96969730);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function0 var5 = (Function0)var15;
            $composer.endReplaceGroup();
            HospitalDepartmentsScreenKt.HospitalDepartmentsScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalStaff.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(2146296352, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(2146296352, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:373)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-96963138);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function0 var5 = (Function0)var15;
            $composer.endReplaceGroup();
            HospitalStaffScreenKt.HospitalStaffScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalDetails.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(1462066047, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(1462066047, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:380)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-96956418);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var15;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var15 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var15 = value$iv;
            }

            Function0 var5 = (Function0)var15;
            $composer.endReplaceGroup();
            HospitalDetailsScreenKt.HospitalDetailsScreen(var10000, var5, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      NavGraphBuilderKt.composable$default($this$NavHost, Screen.HospitalQrScanner.INSTANCE.getRoute(), (List)null, (List)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function1)null, (Function4)ComposableLambdaKt.composableLambdaInstance(777835742, true, new Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit>() {
         @Composable
         @ComposableTarget(
            applier = "androidx.compose.ui.UiComposable"
         )
         public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
            Intrinsics.checkNotNullParameter(it, "it");
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventStart(777835742, $changed, -1, "com.medq.app.navigation.MedQNavGraph.<anonymous>.<anonymous>.<anonymous> (MedQNavGraph.kt:387)");
            }

            MedQRepository var10000 = $repository;
            $composer.startReplaceGroup(-96949570);
            boolean invalid$iv = $composer.changedInstance($navController);
            NavHostController var8 = $navController;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var11 = 0;
            Object var25;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var25 = it$iv;
            } else {
               MedQRepository var14 = var10000;
               int var12 = 0;
               Function0 var10001 = <undefinedtype>::invoke$lambda$1$lambda$0;
               var10000 = var14;
               Object value$iv = var10001;
               $composer.updateRememberedValue(value$iv);
               var25 = value$iv;
            }

            Function0 var5 = (Function0)var25;
            $composer.endReplaceGroup();
            Function0 var26 = var5;
            $composer.startReplaceGroup(-96947244);
            invalid$iv = $composer.changedInstance($navController);
            var8 = $navController;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var11 = 0;
            Object var10002;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10002 = it$iv;
            } else {
               MedQRepository var24 = var10000;
               int var23 = 0;
               Function1 value$iv = <undefinedtype>::invoke$lambda$3$lambda$2;
               var10000 = var24;
               var26 = var5;
               $composer.updateRememberedValue(value$iv);
               var10002 = value$iv;
            }

            Function1 var17 = (Function1)var10002;
            $composer.endReplaceGroup();
            HospitalQrScannerScreenKt.HospitalQrScannerScreen(var10000, var26, var17, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

         }

         private static final Unit invoke$lambda$1$lambda$0(NavHostController $navControllerx) {
            $navController.popBackStack();
            return Unit.INSTANCE;
         }

         private static final Unit invoke$lambda$3$lambda$2(NavHostController $navControllerx, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            NavController.navigate$default((NavController)$navController, Screen.HospitalAppointmentDetail.INSTANCE.createRoute(id), (NavOptions)null, (Navigator.Extras)null, 6, (Object)null);
            return Unit.INSTANCE;
         }
      }), 254, (Object)null);
      return Unit.INSTANCE;
   }

   private static final Unit MedQNavGraph$lambda$11(NavHostController $navController, MedQRepository $repository, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      MedQNavGraph($navController, $repository, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }
}

