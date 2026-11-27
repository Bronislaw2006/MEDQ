package com.medq.app.ui.screens.hospital;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.filled.CalendarMonthKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.DescriptionKt;
import androidx.compose.material.icons.filled.NotesKt;
import androidx.compose.material.icons.filled.PaymentKt;
import androidx.compose.material.icons.filled.ScheduleKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TabRowKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.DialogProperties;
import com.medq.app.R.drawable;
import com.medq.app.data.model.Appointment;
import com.medq.app.data.model.AppointmentStatus;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQButtonsKt;
import com.medq.app.ui.components.MedQTopBarsKt;
import com.medq.app.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "DetailRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "value", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app_release", "appointment", "Lcom/medq/app/data/model/Appointment;", "selectedTab", "", "showCancelDialog", "", "showRescheduleDialog", "newDate", "newTime"}
)
@SourceDebugExtension({"SMAP\nHospitalAppointmentDetailScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalAppointmentDetailScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalAppointmentDetailScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,310:1\n77#2:311\n1225#3,6:312\n1225#3,6:318\n1225#3,6:324\n1225#3,6:330\n1225#3,3:341\n1228#3,3:347\n1225#3,6:351\n1225#3,6:357\n1225#3,6:363\n1225#3,6:369\n1225#3,6:375\n481#4:336\n480#4,4:337\n484#4,2:344\n488#4:350\n480#5:346\n99#6,3:381\n102#6:412\n99#6:413\n95#6,7:414\n102#6:449\n106#6:455\n106#6:459\n79#7,6:384\n86#7,4:399\n90#7,2:409\n79#7,6:421\n86#7,4:436\n90#7,2:446\n94#7:454\n94#7:458\n368#8,9:390\n377#8:411\n368#8,9:427\n377#8:448\n378#8,2:452\n378#8,2:456\n4034#9,6:403\n4034#9,6:440\n149#10:450\n149#10:451\n81#11:460\n107#11,2:461\n81#11:466\n107#11,2:467\n81#11:469\n107#11,2:470\n81#11:472\n107#11,2:473\n81#11:475\n107#11,2:476\n78#12:463\n111#12,2:464\n*S KotlinDebug\n*F\n+ 1 HospitalAppointmentDetailScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalAppointmentDetailScreenKt\n*L\n39#1:311\n40#1:312,6\n41#1:318,6\n42#1:324,6\n43#1:330,6\n44#1:341,3\n44#1:347,3\n46#1:351,6\n56#1:357,6\n83#1:363,6\n84#1:369,6\n87#1:375,6\n44#1:336\n44#1:337,4\n44#1:344,2\n44#1:350\n44#1:346\n293#1:381,3\n293#1:412\n298#1:413\n298#1:414,7\n298#1:449\n298#1:455\n293#1:459\n293#1:384,6\n293#1:399,4\n293#1:409,2\n298#1:421,6\n298#1:436,4\n298#1:446,2\n298#1:454\n293#1:458\n293#1:390,9\n293#1:411\n298#1:427,9\n298#1:448\n298#1:452,2\n293#1:456,2\n293#1:403,6\n298#1:440,6\n299#1:450\n300#1:451\n40#1:460\n40#1:461,2\n42#1:466\n42#1:467,2\n43#1:469\n43#1:470,2\n83#1:472\n83#1:473,2\n84#1:475\n84#1:476,2\n41#1:463\n41#1:464,2\n*E\n"})
public final class HospitalAppointmentDetailScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalAppointmentDetailScreen(@NotNull final String appointmentId, @NotNull final MedQRepository repository, @NotNull final Function0<Unit> onBack, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      $composer = $composer.startRestartGroup(991280238);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(appointmentId) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= (($changed & 64) == 0 ? $composer.changed(repository) : $composer.changedInstance(repository)) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
      }

      if (($dirty & 147) == 146 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(991280238, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen (HospitalAppointmentDetailScreen.kt:37)");
         }

         CompositionLocal this_$iv = (CompositionLocal)AndroidCompositionLocals_androidKt.getLocalContext();
         int $changed$iv = 0;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
         Object var10 = $composer.consume(this_$iv);
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Context context = (Context)var10;
         $composer.startReplaceGroup(1085580277);
         boolean var30 = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var13 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default((Object)null, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState selectedTab$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1085582535);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var45 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15 = 0;
            Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableIntState $this$cache$iv = (MutableIntState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1085586024);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var53 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState showRescheduleDialog$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1085588168);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var60 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $i$f$cache = 0;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv$iv = $composer.rememberedValue();
         int var20 = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var21 = 0;
            int var22 = 0;
            CoroutineScope var26 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)EmptyCoroutineContext.INSTANCE, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var26);
            $composer.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final CoroutineScope wrapper$iv = wrapper$iv.getCoroutineScope();
         ComposerKt.sourceInformationMarkerEnd($composer);
         String var96 = appointmentId;
         $composer.startReplaceGroup(1085591828);
         $i$f$cache = (($dirty & 112) == 32 || ($dirty & 64) != 0 && $composer.changedInstance(repository)) | ($dirty & 14) == 4;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         invalid$iv$iv = (boolean)0;
         Object var104;
         if (!$i$f$cache && it$iv != Composer.Companion.getEmpty()) {
            var104 = it$iv;
         } else {
            $i$f$cache = 0;
            Function2 var10001 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               Object L$0;
               int label;

               public final Object invokeSuspend(Object $result) {
                  MutableState var7;
                  Appointment var10;
                  label26: {
                     MutableState var2;
                     label29: {
                        Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var5;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var2 = selectedTab$delegate;
                              var5 = repository;
                              String var10001 = appointmentId;
                              Continuation var10002 = (Continuation)this;
                              this.L$0 = var2;
                              this.label = 1;
                              var5 = (MedQRepository)var5.getAppointmentById(var10001, var10002);
                              if (var5 == var3) {
                                 return var3;
                              }
                              break;
                           case 1:
                              var2 = (MutableState)this.L$0;
                              ResultKt.throwOnFailure($result);
                              var5 = (MedQRepository)$result;
                              break;
                           case 2:
                              var2 = (MutableState)this.L$0;
                              ResultKt.throwOnFailure($result);
                              var10000 = $result;
                              break label29;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var10 = var5;
                        var7 = var2;
                        var10 = var10;
                        if (var10 != null) {
                           break label26;
                        }

                        var2 = var2;
                        var5 = repository;
                        Continuation var12 = (Continuation)this;
                        this.L$0 = var2;
                        this.label = 2;
                        var10000 = var5.getAppointmentByReference("MQT25N110930", var12);
                        if (var10000 == var3) {
                           return var3;
                        }
                     }

                     var10 = (Appointment)var10000;
                     var7 = var2;
                     var10 = var10;
                  }

                  HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$2(var7, var10);
                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation)(new <anonymous constructor>($completion));
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            };
            var96 = appointmentId;
            it$iv$iv = var10001;
            $composer.updateRememberedValue(it$iv$iv);
            var104 = it$iv$iv;
         }

         Function2 $this$cache$iv = (Function2)var104;
         $composer.endReplaceGroup();
         EffectsKt.LaunchedEffect(var96, $this$cache$iv, $composer, 14 & $dirty);
         Appointment var97 = HospitalAppointmentDetailScreen$lambda$1(selectedTab$delegate);
         if (var97 == null) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var102 = $composer.endRestartGroup();
            if (var102 != null) {
               var102.updateScope(HospitalAppointmentDetailScreenKt::HospitalAppointmentDetailScreen$lambda$13);
            }

            return;
         }

         final Appointment currentApt = var97;
         $composer.startReplaceGroup(1085599597);
         if (HospitalAppointmentDetailScreen$lambda$7(showRescheduleDialog$delegate)) {
            $composer.startReplaceGroup(1085600962);
            $i$f$cache = 0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            $i$f$cache = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var77 = 0;
               Object value$iv = HospitalAppointmentDetailScreenKt::HospitalAppointmentDetailScreen$lambda$15$lambda$14;
               $composer.updateRememberedValue(value$iv);
               var97 = (Appointment)value$iv;
            } else {
               var97 = (Appointment)it$iv;
            }

            Function0 $this$cache$iv = (Function0)var97;
            $composer.endReplaceGroup();
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0($this$cache$iv, (Function2)ComposableLambdaKt.rememberComposableLambda(-1023280255, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1023280255, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous> (HospitalAppointmentDetailScreen.kt:59)");
                     }

                     $composer.startReplaceGroup(1074406589);
                     boolean invalid$iv = $composer.changedInstance(wrapper$iv) | $composer.changedInstance(repository) | $composer.changed(currentApt);
                     CoroutineScope var6 = wrapper$iv;
                     MedQRepository var7 = repository;
                     Appointment var8 = currentApt;
                     MutableState var9 = selectedTab$delegate;
                     MutableState var10 = showRescheduleDialog$delegate;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var13 = 0;
                     Object var10000;
                     if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                        var10000 = it$iv;
                     } else {
                        int var14 = 0;
                        Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                        $composer.updateRememberedValue(value$iv);
                        var10000 = value$iv;
                     }

                     Function0 var3 = (Function0)var10000;
                     $composer.endReplaceGroup();
                     ButtonKt.Button(var3, (Modifier)null, false, (Shape)null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getDangerRed(), 0L, 0L, 0L, $composer, ButtonDefaults.$stable << 12, 14), (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalAppointmentDetailScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 805306368, 494);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, final MedQRepository $repository, final Appointment $currentApt, final MutableState $appointment$delegate, final MutableState $showCancelDialog$delegate) {
                  BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              MedQRepository var10000 = $repository;
                              String var10001 = $currentApt.getId();
                              AppointmentStatus var10002 = AppointmentStatus.CANCELLED;
                              Continuation var10003 = (Continuation)this;
                              this.label = 1;
                              if (var10000.updateAppointmentStatus(var10001, var10002, var10003) == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$2($appointment$delegate, Appointment.copy$default($currentApt, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, AppointmentStatus.CANCELLED, (String)null, (double)0.0F, (String)null, (String)null, 253951, (Object)null));
                        HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$8($showCancelDialog$delegate, false);
                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)(new <anonymous constructor>($completion));
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                     }
                  }, 3, (Object)null);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1305700287, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1305700287, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous> (HospitalAppointmentDetailScreen.kt:73)");
                     }

                     $composer.startReplaceGroup(1074425537);
                     boolean var5 = false;
                     MutableState var6 = showRescheduleDialog$delegate;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var9 = 0;
                     Object var10000;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        int var10 = 0;
                        Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                        $composer.updateRememberedValue(value$iv);
                        var10000 = value$iv;
                     } else {
                        var10000 = it$iv;
                     }

                     Function0 var3 = (Function0)var10000;
                     $composer.endReplaceGroup();
                     ButtonKt.OutlinedButton(var3, (Modifier)null, false, (Shape)null, (ButtonColors)null, (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalAppointmentDetailScreenKt.INSTANCE.getLambda-2$app_release(), $composer, 805306374, 510);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(MutableState $showCancelDialog$delegate) {
                  HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$8($showCancelDialog$delegate, false);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Function2)null, ComposableSingletons$HospitalAppointmentDetailScreenKt.INSTANCE.getLambda-3$app_release(), (Function2)ComposableLambdaKt.rememberComposableLambda(-1643279844, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1643279844, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous> (HospitalAppointmentDetailScreen.kt:57)");
                     }

                     TextKt.Text--4IGK_g("Are you sure you want to cancel " + currentApt.getPatientName() + "'s appointment?", (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 0, 0, 131070);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }
            }, $composer, 54), (Shape)null, 0L, 0L, 0L, 0L, 0.0F, (DialogProperties)null, $composer, 1772598, 0, 16276);
         }

         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1085636022);
         if (HospitalAppointmentDetailScreen$lambda$10($this$cache$iv)) {
            $composer.startReplaceGroup(1085636208);
            boolean $i$f$cache = false;
            invalid$iv$iv = (boolean)0;
            Object it$iv = $composer.rememberedValue();
            int var78 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               var20 = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default("16 Nov 2025", (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var97 = (Appointment)value$iv;
            } else {
               var97 = (Appointment)it$iv;
            }

            final MutableState newTime$delegate = (MutableState)var97;
            $composer.endReplaceGroup();
            final MutableState newDate$delegate = newTime$delegate;
            $composer.startReplaceGroup(1085638317);
            invalid$iv$iv = (boolean)0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            var20 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var86 = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default("11:00 AM", (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var97 = (Appointment)value$iv;
            } else {
               var97 = (Appointment)it$iv;
            }

            MutableState invalid$iv = (MutableState)var97;
            $composer.endReplaceGroup();
            newTime$delegate = invalid$iv;
            $composer.startReplaceGroup(1085641286);
            invalid$iv$iv = (boolean)0;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var20 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var88 = 0;
               Object value$iv = HospitalAppointmentDetailScreenKt::HospitalAppointmentDetailScreen$lambda$23$lambda$22;
               $composer.updateRememberedValue(value$iv);
               var97 = (Appointment)value$iv;
            } else {
               var97 = (Appointment)it$iv;
            }

            Function0 $this$cache$iv = (Function0)var97;
            $composer.endReplaceGroup();
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0($this$cache$iv, (Function2)ComposableLambdaKt.rememberComposableLambda(-1722757384, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1722757384, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous> (HospitalAppointmentDetailScreen.kt:95)");
                     }

                     $composer.startReplaceGroup(1074455442);
                     boolean invalid$iv = $composer.changedInstance(wrapper$iv) | $composer.changedInstance(repository) | $composer.changed(currentApt);
                     CoroutineScope var6 = wrapper$iv;
                     MedQRepository var7 = repository;
                     Appointment var8 = currentApt;
                     MutableState var9 = newDate$delegate;
                     MutableState var10 = newTime$delegate;
                     MutableState var11 = selectedTab$delegate;
                     MutableState var12 = $this$cache$iv;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var15 = 0;
                     Object var10000;
                     if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                        var10000 = it$iv;
                     } else {
                        int var16 = 0;
                        Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                        $composer.updateRememberedValue(value$iv);
                        var10000 = value$iv;
                     }

                     Function0 var3 = (Function0)var10000;
                     $composer.endReplaceGroup();
                     ButtonKt.Button(var3, (Modifier)null, false, (Shape)null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, ButtonDefaults.$stable << 12, 14), (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalAppointmentDetailScreenKt.INSTANCE.getLambda-4$app_release(), $composer, 805306368, 494);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, final MedQRepository $repository, final Appointment $currentApt, final MutableState $newDate$delegate, final MutableState $newTime$delegate, final MutableState $appointment$delegate, final MutableState $showRescheduleDialog$delegate) {
                  BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              MedQRepository var10000 = $repository;
                              String var10001 = $currentApt.getId();
                              String var10002 = HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$17($newDate$delegate);
                              String var10003 = HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$20($newTime$delegate);
                              Continuation var10004 = (Continuation)this;
                              this.label = 1;
                              if (var10000.rescheduleAppointment(var10001, var10002, var10003, var10004) == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$2($appointment$delegate, Appointment.copy$default($currentApt, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$17($newDate$delegate), HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$20($newTime$delegate), (AppointmentStatus)null, (String)null, (double)0.0F, (String)null, (String)null, 255999, (Object)null));
                        HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$11($showRescheduleDialog$delegate, false);
                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)(new <anonymous constructor>($completion));
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                     }
                  }, 3, (Object)null);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1250417738, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1250417738, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous> (HospitalAppointmentDetailScreen.kt:109)");
                     }

                     $composer.startReplaceGroup(1074474021);
                     boolean var5 = false;
                     MutableState var6 = $this$cache$iv;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var9 = 0;
                     Object var10000;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        int var10 = 0;
                        Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                        $composer.updateRememberedValue(value$iv);
                        var10000 = value$iv;
                     } else {
                        var10000 = it$iv;
                     }

                     Function0 var3 = (Function0)var10000;
                     $composer.endReplaceGroup();
                     ButtonKt.OutlinedButton(var3, (Modifier)null, false, (Shape)null, (ButtonColors)null, (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalAppointmentDetailScreenKt.INSTANCE.getLambda-5$app_release(), $composer, 805306374, 510);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(MutableState $showRescheduleDialog$delegate) {
                  HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$11($showRescheduleDialog$delegate, false);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Function2)null, ComposableSingletons$HospitalAppointmentDetailScreenKt.INSTANCE.getLambda-6$app_release(), (Function2)ComposableLambdaKt.rememberComposableLambda(-541908269, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-541908269, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous> (HospitalAppointmentDetailScreen.kt:89)");
                     }

                     int $this$dp$iv = 10;
                     int $i$f$getDp = 0;
                     Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                     MutableState var6 = newDate$delegate;
                     MutableState var7 = newTime$delegate;
                     int $changed$iv = 48;
                     int $i$f$Column = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                     Modifier modifier$iv = (Modifier)Modifier.Companion;
                     Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                     MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                     int $changed$iv$iv = 112 & $changed$iv << 3;
                     int $i$f$Layout = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                     int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                     CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                     Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                     Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                     int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
                     int $i$f$ReusableComposeNode = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                     if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                     }

                     $composer.startReusableNode();
                     if ($composer.getInserting()) {
                        $composer.createNode(factory$iv$iv$iv);
                     } else {
                        $composer.useNode();
                     }

                     Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                     int var20 = 0;
                     Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                     Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                     Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                     int var22 = 0;
                     int var24 = 0;
                     if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                        $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                     }

                     Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                     int var25 = 14 & $changed$iv$iv$iv >> 6;
                     int var27 = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                     int var28 = 6 | 112 & $changed$iv >> 6;
                     ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                     int var31 = 0;
                     String var51 = HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$17(var6);
                     $composer.startReplaceGroup(-1802026572);
                     boolean invalid$iv = false;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var36 = 0;
                     Object var53;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var37 = var51;
                        int var38 = 0;
                        Function1 var10001 = <undefinedtype>::invoke$lambda$4$lambda$1$lambda$0;
                        var51 = var37;
                        Object value$iv = var10001;
                        $composer.updateRememberedValue(value$iv);
                        var53 = value$iv;
                     } else {
                        var53 = it$iv;
                     }

                     Function1 var40 = (Function1)var53;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var51, var40, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalAppointmentDetailScreenKt.INSTANCE.getLambda-7$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var51 = HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$20(var7);
                     $composer.startReplaceGroup(-1802022892);
                     invalid$iv = false;
                     $i$f$cache = 0;
                     it$iv = $composer.rememberedValue();
                     var36 = 0;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var47 = var51;
                        int var48 = 0;
                        Function1 var54 = <undefinedtype>::invoke$lambda$4$lambda$3$lambda$2;
                        var51 = var47;
                        Object value$iv = var54;
                        $composer.updateRememberedValue(value$iv);
                        var53 = value$iv;
                     } else {
                        var53 = it$iv;
                     }

                     var40 = (Function1)var53;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var51, var40, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalAppointmentDetailScreenKt.INSTANCE.getLambda-8$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     $composer.endNode();
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState $newDate$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$18($newDate$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $newTime$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$21($newTime$delegate, it);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Shape)null, 0L, 0L, 0L, 0L, 0.0F, (DialogProperties)null, $composer, 1772598, 0, 16276);
         }

         $composer.endReplaceGroup();
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-689305806, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-689305806, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous> (HospitalAppointmentDetailScreen.kt:118)");
                  }

                  MedQTopBarsKt.MedQTopBar("Appointment Details", onBack, (Function2)null, (Modifier)null, $composer, 6, 12);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-727412099, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(PaddingValues paddingValues, Composer $composer, int $changed) {
               Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
               int $dirty = $changed;
               if (($changed & 6) == 0) {
                  $dirty = $changed | ($composer.changed(paddingValues) ? 4 : 2);
               }

               if (($dirty & 19) == 18 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-727412099, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous> (HospitalAppointmentDetailScreen.kt:125)");
                  }

                  Modifier var10000 = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior)null, false, 14, (Object)null);
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 8;
                  $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  CoroutineScope var8 = wrapper$iv;
                  MedQRepository var9 = repository;
                  final Appointment var10 = currentApt;
                  final Context var11 = context;
                  final MutableIntState var12 = $this$cache$iv;
                  MutableState var13 = selectedTab$delegate;
                  MutableState var14 = $this$cache$iv;
                  MutableState var15 = showRescheduleDialog$delegate;
                  int $changed$iv = 0;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  int $changed$iv$iv = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$iv);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var28 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var30 = 0;
                  int var32 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var33 = 14 & $changed$iv$iv$iv >> 6;
                  int var35 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var36 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var136 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var39 = 0;
                  Modifier var40 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  RoundedCornerShape var43 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  long var44 = Color.Companion.getWhite-0d7_KjU();
                  int $this$dp$iv = 1;
                  int $i$f$getDp = 0;
                  BorderStroke var48 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
                  $i$f$getDp = 2;
                  int $i$f$getDp = 0;
                  float it$iv = Dp.constructor-impl((float)$i$f$getDp);
                  SurfaceKt.Surface-T9BRK9s(var40, (Shape)var43, var44, 0L, 0.0F, it$iv, var48, (Function2)ComposableLambdaKt.rememberComposableLambda(1859350476, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(1859350476, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous>.<anonymous>.<anonymous> (HospitalAppointmentDetailScreen.kt:140)");
                           }

                           Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           int $this$dp$iv = 16;
                           int $i$f$getDp = 0;
                           Modifier var3 = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           Alignment.Vertical var90 = Alignment.Companion.getCenterVertically();
                           Arrangement.HorizontalOrVertical var91 = Arrangement.INSTANCE.getSpaceBetween();
                           Appointment var6 = var10;
                           Context var7 = var11;
                           int $changed$iv = 438;
                           int $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var91, var90, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           int $changed$iv$iv = 112 & $changed$iv << 3;
                           int $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var3);
                           Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                           int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
                           int $i$f$ReusableComposeNode = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                           if (!($composer.getApplier() instanceof Applier)) {
                              ComposablesKt.invalidApplier();
                           }

                           $composer.startReusableNode();
                           if ($composer.getInserting()) {
                              $composer.createNode(factory$iv$iv$iv);
                           } else {
                              $composer.useNode();
                           }

                           Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                           int var20 = 0;
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                           Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                           int var22 = 0;
                           int var24 = 0;
                           if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                              $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                              $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                           }

                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                           int var25 = 14 & $changed$iv$iv$iv >> 6;
                           int var27 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int var28 = 6 | 112 & $changed$iv >> 6;
                           RowScope var142 = (RowScope)RowScopeInstance.INSTANCE;
                           int var31 = 0;
                           Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getCenterVertically();
                           int $changed$iv = 384;
                           int $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           Modifier modifier$iv = (Modifier)Modifier.Companion;
                           Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                           MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$ivx, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           int $changed$iv$ivxx = 112 & $changed$iv << 3;
                           int $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                           Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                           int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
                           int $i$f$ReusableComposeNode = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                           if (!($composer.getApplier() instanceof Applier)) {
                              ComposablesKt.invalidApplier();
                           }

                           $composer.startReusableNode();
                           if ($composer.getInserting()) {
                              $composer.createNode(factory$iv$iv$ivxx);
                           } else {
                              $composer.useNode();
                           }

                           Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                           int var47 = 0;
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                           Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                           int var49 = 0;
                           int var51 = 0;
                           if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                              $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                              $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                           }

                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                           int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                           int var54 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int $changedxx = 6 | 112 & $changed$iv >> 6;
                           var142 = (RowScope)RowScopeInstance.INSTANCE;
                           int var58 = 0;
                           Painter var144 = PainterResources_androidKt.painterResource(drawable.ic_patient_avatar, $composer, 0);
                           String var10001 = var6.getPatientName();
                           Modifier var10002 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 50;
                           int $i$f$getDp = 0;
                           ImageKt.Image(var144, var10001, ClipKt.clip(SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), (Alignment)null, (ContentScale)null, 0.0F, (ColorFilter)null, $composer, 0, 120);
                           Modifier var145 = (Modifier)Modifier.Companion;
                           $this$dp$iv = 12;
                           $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.width-3ABfNKs(var145, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           int $i$f$cache = 0;
                           int $i$f$Column = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                           Modifier modifier$iv = (Modifier)Modifier.Companion;
                           Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                           Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                           MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
                           int $changed$iv$ivxxx = 112 & $i$f$cache << 3;
                           int $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                           Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
                           int $changed$iv$iv$ivxxx = 6 | 896 & $changed$iv$ivxxx << 6;
                           int $i$f$ReusableComposeNode = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                           if (!($composer.getApplier() instanceof Applier)) {
                              ComposablesKt.invalidApplier();
                           }

                           $composer.startReusableNode();
                           if ($composer.getInserting()) {
                              $composer.createNode(factory$iv$iv$ivxxx);
                           } else {
                              $composer.useNode();
                           }

                           Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                           int var74 = 0;
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                           Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                           int var76 = 0;
                           int var78 = 0;
                           if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                              $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                              $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                           }

                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                           int var79 = 14 & $changed$iv$iv$ivxxx >> 6;
                           int var81 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                           int var82 = 6 | 112 & $i$f$cache >> 6;
                           ColumnScope var146 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                           int var85 = 0;
                           String var86 = var6.getPatientName();
                           TextStyle var87 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                           long var88 = ColorKt.getSlate900();
                           TextKt.Text--4IGK_g(var86, (Modifier)null, var88, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var87, $composer, 0, 0, 65530);
                           String var147 = var6.getPatientId();
                           var86 = "ID: " + var147 + " | " + var6.getPatientPhone();
                           var87 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                           var88 = ColorKt.getSlate500();
                           TextKt.Text--4IGK_g(var86, (Modifier)null, var88, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var87, $composer, 0, 0, 65530);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           int $this$dp$iv = 8;
                           int $i$f$getDp = 0;
                           Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                           $changed$iv = 48;
                           $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           modifier$iv = (Modifier)Modifier.Companion;
                           Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                           measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           $changed$iv$ivxx = 112 & $changed$iv << 3;
                           $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                           factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                           $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
                           $i$f$ReusableComposeNode = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                           if (!($composer.getApplier() instanceof Applier)) {
                              ComposablesKt.invalidApplier();
                           }

                           $composer.startReusableNode();
                           if ($composer.getInserting()) {
                              $composer.createNode(factory$iv$iv$ivxx);
                           } else {
                              $composer.useNode();
                           }

                           $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                           var47 = 0;
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                           block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                           var49 = 0;
                           var51 = 0;
                           if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                              $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                              $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                           }

                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                           $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                           var54 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           $changedxx = 6 | 112 & $changed$iv >> 6;
                           RowScope var148 = (RowScope)RowScopeInstance.INSTANCE;
                           var58 = 0;
                           $composer.startReplaceGroup(-683356677);
                           boolean invalid$iv = $composer.changed(var6) | $composer.changedInstance(var7);
                           $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var129 = 0;
                           Object var149;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var149 = it$iv;
                           } else {
                              int var131 = 0;
                              Object value$iv = <undefinedtype>::invoke$lambda$7$lambda$6$lambda$3$lambda$2;
                              $composer.updateRememberedValue(value$iv);
                              var149 = value$iv;
                           }

                           Function0 $this$dp$ivxxx = (Function0)var149;
                           $composer.endReplaceGroup();
                           Function0 var150 = $this$dp$ivxxx;
                           Modifier var153 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 36;
                           int $i$f$getDp = 0;
                           IconButtonKt.IconButton(var150, BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(var153, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), ColorKt.getBluePastel(), (Shape)null, 2, (Object)null), false, (IconButtonColors)null, (MutableInteractionSource)null, ComposableSingletons$HospitalAppointmentDetailScreenKt.INSTANCE.getLambda-9$app_release(), $composer, 196608, 28);
                           $composer.startReplaceGroup(-683334851);
                           invalid$iv = $composer.changed(var6) | $composer.changedInstance(var7);
                           $i$f$cache = 0;
                           it$iv = $composer.rememberedValue();
                           var129 = 0;
                           Object var151;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var151 = it$iv;
                           } else {
                              int var132 = 0;
                              Object value$iv = <undefinedtype>::invoke$lambda$7$lambda$6$lambda$5$lambda$4;
                              $composer.updateRememberedValue(value$iv);
                              var151 = value$iv;
                           }

                           Function0 var137 = (Function0)var151;
                           $composer.endReplaceGroup();
                           Function0 var152 = var137;
                           var153 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 36;
                           $i$f$getDp = 0;
                           IconButtonKt.IconButton(var152, BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(var153, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), ColorKt.getBluePastel(), (Shape)null, 2, (Object)null), false, (IconButtonColors)null, (MutableInteractionSource)null, ComposableSingletons$HospitalAppointmentDetailScreenKt.INSTANCE.getLambda-10$app_release(), $composer, 196608, 28);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }

                     private static final Unit invoke$lambda$7$lambda$6$lambda$3$lambda$2(Appointment $currentApt, Context $context) {
                        Intent callIntent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + $currentApt.getPatientPhone()));
                        $context.startActivity(callIntent);
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4(Appointment $currentApt, Context $context) {
                        Intent smsIntent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + $currentApt.getPatientPhone()));
                        $context.startActivity(smsIntent);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 12779910, 24);
                  Modifier var137 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var137, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TabRowKt.TabRow-pAZo6Ak(HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$4(var12), (Modifier)null, Color.Companion.getWhite-0d7_KjU(), ColorKt.getBlueAccent(), (Function3)null, (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-378241873, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-378241873, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous>.<anonymous>.<anonymous> (HospitalAppointmentDetailScreen.kt:208)");
                           }

                           String[] var3 = new String[]{"Details", "Test", "History", "Reports"};
                           Iterable var23 = (Iterable)CollectionsKt.listOf(var3);
                           MutableIntState var4 = var12;
                           int $i$f$forEachIndexed = 0;
                           int index$iv = 0;

                           for(Object item$iv : var23) {
                              int index = index$iv++;
                              if (index < 0) {
                                 CollectionsKt.throwIndexOverflow();
                              }

                              final String title = (String)item$iv;
                              int var12x = 0;
                              boolean var24 = HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$4(var4) == index;
                              $composer.startReplaceGroup(-552582055);
                              boolean invalid$iv = $composer.changed(index);
                              int $i$f$cache = 0;
                              Object it$iv = $composer.rememberedValue();
                              int var17 = 0;
                              Object var10001;
                              if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                                 var10001 = it$iv;
                              } else {
                                 boolean var18 = var24;
                                 int var19 = 0;
                                 Function0 value$iv = <undefinedtype>::invoke$lambda$2$lambda$1$lambda$0;
                                 var24 = var18;
                                 $composer.updateRememberedValue(value$iv);
                                 var10001 = value$iv;
                              }

                              Function0 var22 = (Function0)var10001;
                              $composer.endReplaceGroup();
                              TabKt.Tab-wqdebIU(var24, var22, (Modifier)null, false, (Function2)ComposableLambdaKt.rememberComposableLambda(-794964509, true, new Function2<Composer, Integer, Unit>() {
                                 @Composable
                                 @ComposableTarget(
                                    applier = "androidx.compose.ui.UiComposable"
                                 )
                                 public final void invoke(Composer $composer, int $changed) {
                                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                                       $composer.skipToGroupEnd();
                                    } else {
                                       if (ComposerKt.isTraceInProgress()) {
                                          ComposerKt.traceEventStart(-794964509, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HospitalAppointmentDetailScreen.kt:212)");
                                       }

                                       FontWeight var3 = FontWeight.Companion.getSemiBold();
                                       long var4 = TextUnitKt.getSp(13);
                                       TextKt.Text--4IGK_g(title, (Modifier)null, 0L, var4, (FontStyle)null, var3, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 199680, 0, 131030);
                                       if (ComposerKt.isTraceInProgress()) {
                                          ComposerKt.traceEventEnd();
                                       }
                                    }

                                 }
                              }, $composer, 54), (Function2)null, 0L, 0L, (MutableInteractionSource)null, $composer, 24576, 492);
                           }

                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }

                     private static final Unit invoke$lambda$2$lambda$1$lambda$0(int $index, MutableIntState $selectedTab$delegate) {
                        HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$5($selectedTab$delegate, $index);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 1573248, 50);
                  var137 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 14;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var137, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var137 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $this$dp$iv = 16;
                  $i$f$getDp = 0;
                  Shape var147 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  long var10002 = Color.Companion.getWhite-0d7_KjU();
                  $this$dp$iv = 1;
                  $i$f$getDp = 0;
                  SurfaceKt.Surface-T9BRK9s(var137, var147, var10002, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200()), (Function2)ComposableLambdaKt.rememberComposableLambda(-1971129867, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-1971129867, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentDetailScreen.<anonymous>.<anonymous>.<anonymous> (HospitalAppointmentDetailScreen.kt:226)");
                           }

                           Modifier var10000 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 16;
                           int $i$f$getDp = 0;
                           Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           Appointment var6 = var10;
                           int $changed$iv = 6;
                           int $i$f$Column = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                           Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                           Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                           MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           int $changed$iv$iv = 112 & $changed$iv << 3;
                           int $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                           Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                           int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
                           int $i$f$ReusableComposeNode = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                           if (!($composer.getApplier() instanceof Applier)) {
                              ComposablesKt.invalidApplier();
                           }

                           $composer.startReusableNode();
                           if ($composer.getInserting()) {
                              $composer.createNode(factory$iv$iv$iv);
                           } else {
                              $composer.useNode();
                           }

                           Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                           int var19 = 0;
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                           Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                           int var21 = 0;
                           int var23 = 0;
                           if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                              $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                              $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                           }

                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                           int var24 = 14 & $changed$iv$iv$iv >> 6;
                           int var26 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                           int var27 = 6 | 112 & $changed$iv >> 6;
                           ColumnScope var46 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                           int var30 = 0;
                           HospitalAppointmentDetailScreenKt.DetailRow(DescriptionKt.getDescription(Filled.INSTANCE), "Test", var6.getTestName(), $composer, 48);
                           long var31 = ColorKt.getSlate100();
                           Modifier var47 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 10;
                           int $i$f$getDp = 0;
                           DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(var47, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 1, (Object)null), 0.0F, var31, $composer, 6, 2);
                           HospitalAppointmentDetailScreenKt.DetailRow(ScheduleKt.getSchedule(Filled.INSTANCE), "Date & Time", var6.getDate() + " | " + var6.getTimeSlot(), $composer, 48);
                           var31 = ColorKt.getSlate100();
                           var47 = (Modifier)Modifier.Companion;
                           $this$dp$iv = 10;
                           $i$f$getDp = 0;
                           DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(var47, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 1, (Object)null), 0.0F, var31, $composer, 6, 2);
                           HospitalAppointmentDetailScreenKt.DetailRow(CheckCircleKt.getCheckCircle(Filled.INSTANCE), "Status", var6.getStatus().name(), $composer, 48);
                           var31 = ColorKt.getSlate100();
                           var47 = (Modifier)Modifier.Companion;
                           $this$dp$iv = 10;
                           $i$f$getDp = 0;
                           DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(var47, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 1, (Object)null), 0.0F, var31, $composer, 6, 2);
                           HospitalAppointmentDetailScreenKt.DetailRow(PaymentKt.getPayment(Filled.INSTANCE), "Payment", var6.getPaymentStatus(), $composer, 48);
                           var31 = ColorKt.getSlate100();
                           var47 = (Modifier)Modifier.Companion;
                           $this$dp$iv = 10;
                           $i$f$getDp = 0;
                           DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(var47, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 1, (Object)null), 0.0F, var31, $composer, 6, 2);
                           HospitalAppointmentDetailScreenKt.DetailRow(NotesKt.getNotes(Filled.INSTANCE), "Notes", var6.getNotes(), $composer, 48);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }
                  }, $composer, 54), $composer, 12583302, 56);
                  var137 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 24;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var137, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  ImageVector modifier$ivx = CheckKt.getCheck(Filled.INSTANCE);
                  String var141 = "Mark as Completed";
                  $composer.startReplaceGroup(-1801798317);
                  $i$f$getDp = $composer.changedInstance(var8) | $composer.changedInstance(var9) | $composer.changed(var10);
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  $i$f$getDp = 0;
                  Object var149;
                  if (!$i$f$getDp && it$iv != Composer.Companion.getEmpty()) {
                     var149 = it$iv;
                  } else {
                     String var50 = "Mark as Completed";
                     $i$f$getDp = 0;
                     Function0 var148 = <undefinedtype>::invoke$lambda$7$lambda$1$lambda$0;
                     var141 = var50;
                     Object value$iv = var148;
                     $composer.updateRememberedValue(value$iv);
                     var149 = value$iv;
                  }

                  Function0 $this$dp$ivxxxxxxx = (Function0)var149;
                  $composer.endReplaceGroup();
                  MedQButtonsKt.MedQPrimaryButton-SxpAMN0(var141, $this$dp$ivxxxxxxx, (Modifier)null, false, false, modifier$ivx, 0L, 0L, $composer, 6, 220);
                  Modifier var142 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var142, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier var96 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $i$f$getDp = 10;
                  $this$dp$iv = 0;
                  Arrangement.Horizontal var110 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  $i$f$getDp = 54;
                  $i$f$cache = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var110, verticalAlignment$iv, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
                  $i$f$getDp = 112 & $i$f$getDp << 3;
                  $i$f$getDp = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var96);
                  Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivx = 6 | 896 & $i$f$getDp << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivx);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var58 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var60 = 0;
                  int var62 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var63 = 14 & $changed$iv$iv$ivx >> 6;
                  int var65 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var66 = 6 | 112 & $i$f$getDp >> 6;
                  RowScope $this$invoke_u24lambda_u247_u24lambda_u246 = (RowScope)RowScopeInstance.INSTANCE;
                  int var69 = 0;
                  ImageVector var70 = CalendarMonthKt.getCalendarMonth(Filled.INSTANCE);
                  Modifier var71 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u246, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  String var143 = "Reschedule";
                  $composer.startReplaceGroup(1400162978);
                  boolean var73 = false;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var76 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var77 = "Reschedule";
                     int var78 = 0;
                     Function0 var150 = <undefinedtype>::invoke$lambda$7$lambda$6$lambda$3$lambda$2;
                     var143 = var77;
                     Object value$iv = var150;
                     $composer.updateRememberedValue(value$iv);
                     var149 = value$iv;
                  } else {
                     var149 = it$iv;
                  }

                  Function0 var80 = (Function0)var149;
                  $composer.endReplaceGroup();
                  MedQButtonsKt.MedQSecondaryButton-WMdw5o4(var143, var80, var71, false, var70, 0L, 0L, $composer, 54, 104);
                  Modifier var144 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u246, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  int $this$dp$iv = 52;
                  int $i$f$getDp = 0;
                  Modifier var123 = SizeKt.height-3ABfNKs(var144, Dp.constructor-impl((float)$this$dp$iv));
                  $i$f$getDp = 14;
                  int $i$f$getDp = 0;
                  RoundedCornerShape var125 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  double $this$dp$iv = (double)1.5F;
                  $i$f$cache = 0;
                  BorderStroke var135 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getDangerRed());
                  ButtonColors $i$f$getDpxxxxxxxxx = ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, ColorKt.getDangerRed(), 0L, 0L, $composer, ButtonDefaults.$stable << 12, 13);
                  $composer.startReplaceGroup(1400168254);
                  boolean invalid$ivx = false;
                  var76 = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var132 = 0;
                  Object var145;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     int var83 = 0;
                     Object value$iv = <undefinedtype>::invoke$lambda$7$lambda$6$lambda$5$lambda$4;
                     $composer.updateRememberedValue(value$iv);
                     var145 = value$iv;
                  } else {
                     var145 = it$iv;
                  }

                  Function0 var127 = (Function0)var145;
                  $composer.endReplaceGroup();
                  ButtonKt.OutlinedButton(var127, var123, false, (Shape)var125, $i$f$getDpxxxxxxxxx, (ButtonElevation)null, var135, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalAppointmentDetailScreenKt.INSTANCE.getLambda-11$app_release(), $composer, 805306374, 420);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var146 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var146, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }

            private static final Unit invoke$lambda$7$lambda$1$lambda$0(CoroutineScope $scope, final MedQRepository $repository, final Appointment $currentApt, final MutableState $appointment$delegate) {
               BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           MedQRepository var10000 = $repository;
                           String var10001 = $currentApt.getId();
                           AppointmentStatus var10002 = AppointmentStatus.COMPLETED;
                           Continuation var10003 = (Continuation)this;
                           this.label = 1;
                           if (var10000.updateAppointmentStatus(var10001, var10002, var10003) == var2) {
                              return var2;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$2($appointment$delegate, Appointment.copy$default($currentApt, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, AppointmentStatus.COMPLETED, (String)null, (double)0.0F, (String)null, (String)null, 253951, (Object)null));
                     return Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (Continuation)(new <anonymous constructor>($completion));
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                  }
               }, 3, (Object)null);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$7$lambda$6$lambda$3$lambda$2(MutableState $showRescheduleDialog$delegate) {
               HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$11($showRescheduleDialog$delegate, true);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4(MutableState $showCancelDialog$delegate) {
               HospitalAppointmentDetailScreenKt.HospitalAppointmentDetailScreen$lambda$8($showCancelDialog$delegate, true);
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 805306416, 445);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var103 = $composer.endRestartGroup();
      if (var103 != null) {
         var103.updateScope(HospitalAppointmentDetailScreenKt::HospitalAppointmentDetailScreen$lambda$24);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void DetailRow(@NotNull ImageVector icon, @NotNull String label, @NotNull String value, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(icon, "icon");
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(value, "value");
      $composer = $composer.startRestartGroup(-1167056003);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(icon) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(label) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changed(value) ? 256 : 128;
      }

      if (($dirty & 147) == 146 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1167056003, $dirty, -1, "com.medq.app.ui.screens.hospital.DetailRow (HospitalAppointmentDetailScreen.kt:291)");
         }

         Modifier modifier$iv = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         short $changed$iv = 438;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
         if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer.startReusableNode();
         if ($composer.getInserting()) {
            $composer.createNode(factory$iv$iv$iv);
         } else {
            $composer.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
         int var21 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var23 = 0;
         int var25 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var26 = 14 & $changed$iv$iv$iv >> 6;
         int var28 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int var29 = 6 | 112 & $changed$iv >> 6;
         RowScope var10000 = (RowScope)RowScopeInstance.INSTANCE;
         int var32 = 0;
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         int $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         Modifier modifier$iv = (Modifier)Modifier.Companion;
         Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
         if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer.startReusableNode();
         if ($composer.getInserting()) {
            $composer.createNode(factory$iv$iv$iv);
         } else {
            $composer.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
         int var48 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var50 = 0;
         int var52 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var53 = 14 & $changed$iv$iv$iv >> 6;
         int var55 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int var56 = 6 | 112 & $changed$iv >> 6;
         var10000 = (RowScope)RowScopeInstance.INSTANCE;
         int var59 = 0;
         long var60 = ColorKt.getSlate400();
         Modifier var75 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         Modifier var64 = SizeKt.size-3ABfNKs(var75, Dp.constructor-impl((float)$this$dp$iv));
         IconKt.Icon-ww6aTOc(icon, (String)null, var64, var60, $composer, 432 | 14 & $dirty, 0);
         var75 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(var75, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextStyle var73 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
         long var67 = ColorKt.getSlate500();
         TextKt.Text--4IGK_g(label, (Modifier)null, var67, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var73, $composer, 14 & $dirty >> 3, 0, 65530);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         TextStyle var72 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
         long var69 = ColorKt.getSlate900();
         TextKt.Text--4IGK_g(value, (Modifier)null, var69, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var72, $composer, 14 & $dirty >> 6, 0, 65530);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var77 = $composer.endRestartGroup();
      if (var77 != null) {
         var77.updateScope(HospitalAppointmentDetailScreenKt::DetailRow$lambda$27);
      }

   }

   private static final Appointment HospitalAppointmentDetailScreen$lambda$1(MutableState<Appointment> $appointment$delegate) {
      State $this$getValue$iv = (State)$appointment$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Appointment)$this$getValue$iv.getValue();
   }

   private static final void HospitalAppointmentDetailScreen$lambda$2(MutableState<Appointment> $appointment$delegate, Appointment var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $appointment$delegate.setValue(var1);
   }

   private static final int HospitalAppointmentDetailScreen$lambda$4(MutableIntState $selectedTab$delegate) {
      IntState $this$getValue$iv = (IntState)$selectedTab$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void HospitalAppointmentDetailScreen$lambda$5(MutableIntState $selectedTab$delegate, int var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedTab$delegate.setIntValue(var1);
   }

   private static final boolean HospitalAppointmentDetailScreen$lambda$7(MutableState<Boolean> $showCancelDialog$delegate) {
      State $this$getValue$iv = (State)$showCancelDialog$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void HospitalAppointmentDetailScreen$lambda$8(MutableState<Boolean> $showCancelDialog$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $showCancelDialog$delegate.setValue(value$iv);
   }

   private static final boolean HospitalAppointmentDetailScreen$lambda$10(MutableState<Boolean> $showRescheduleDialog$delegate) {
      State $this$getValue$iv = (State)$showRescheduleDialog$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void HospitalAppointmentDetailScreen$lambda$11(MutableState<Boolean> $showRescheduleDialog$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $showRescheduleDialog$delegate.setValue(value$iv);
   }

   private static final Unit HospitalAppointmentDetailScreen$lambda$13(String $appointmentId, MedQRepository $repository, Function0 $onBack, int $$changed, Composer $composer, int $force) {
      HospitalAppointmentDetailScreen($appointmentId, $repository, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit HospitalAppointmentDetailScreen$lambda$15$lambda$14(MutableState $showCancelDialog$delegate) {
      HospitalAppointmentDetailScreen$lambda$8($showCancelDialog$delegate, false);
      return Unit.INSTANCE;
   }

   private static final String HospitalAppointmentDetailScreen$lambda$17(MutableState<String> $newDate$delegate) {
      State $this$getValue$iv = (State)$newDate$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalAppointmentDetailScreen$lambda$18(MutableState<String> $newDate$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $newDate$delegate.setValue(var1);
   }

   private static final String HospitalAppointmentDetailScreen$lambda$20(MutableState<String> $newTime$delegate) {
      State $this$getValue$iv = (State)$newTime$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalAppointmentDetailScreen$lambda$21(MutableState<String> $newTime$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $newTime$delegate.setValue(var1);
   }

   private static final Unit HospitalAppointmentDetailScreen$lambda$23$lambda$22(MutableState $showRescheduleDialog$delegate) {
      HospitalAppointmentDetailScreen$lambda$11($showRescheduleDialog$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit HospitalAppointmentDetailScreen$lambda$24(String $appointmentId, MedQRepository $repository, Function0 $onBack, int $$changed, Composer $composer, int $force) {
      HospitalAppointmentDetailScreen($appointmentId, $repository, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DetailRow$lambda$27(ImageVector $icon, String $label, String $value, int $$changed, Composer $composer, int $force) {
      DetailRow($icon, $label, $value, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

