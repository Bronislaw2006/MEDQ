package com.medq.app.ui.screens.hospital;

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
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material.icons.filled.PhoneKt;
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
import com.medq.app.data.model.User;
import com.medq.app.data.model.UserRole;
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

V", "PatientInfoRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app_release", "patient", "Lcom/medq/app/data/model/User;", "selectedTab", "", "showEditDialog", "", "editBloodGroup", "editAllergies", "editConditions"}
)
@SourceDebugExtension({"SMAP\nHospitalPatientProfileScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalPatientProfileScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalPatientProfileScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,256:1\n1225#2,6:257\n1225#2,6:263\n1225#2,6:269\n1225#2,3:280\n1228#2,3:286\n1225#2,6:290\n1225#2,6:296\n1225#2,6:302\n1225#2,6:308\n1225#2,6:314\n481#3:275\n480#3,4:276\n484#3,2:283\n488#3:289\n480#4:285\n99#5:320\n95#5,7:321\n102#5:356\n106#5:362\n79#6,6:328\n86#6,4:343\n90#6,2:353\n94#6:361\n368#7,9:334\n377#7:355\n378#7,2:359\n4034#8,6:347\n149#9:357\n149#9:358\n81#10:363\n107#10,2:364\n81#10:369\n107#10,2:370\n81#10:372\n107#10,2:373\n81#10:375\n107#10,2:376\n81#10:378\n107#10,2:379\n78#11:366\n111#11,2:367\n*S KotlinDebug\n*F\n+ 1 HospitalPatientProfileScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalPatientProfileScreenKt\n*L\n38#1:257,6\n39#1:263,6\n40#1:269,6\n41#1:280,3\n41#1:286,3\n43#1:290,6\n50#1:296,6\n51#1:302,6\n52#1:308,6\n55#1:314,6\n41#1:275\n41#1:276,4\n41#1:283,2\n41#1:289\n41#1:285\n250#1:320\n250#1:321,7\n250#1:356\n250#1:362\n250#1:328,6\n250#1:343,4\n250#1:353,2\n250#1:361\n250#1:334,9\n250#1:355\n250#1:359,2\n250#1:347,6\n251#1:357\n252#1:358\n38#1:363\n38#1:364,2\n40#1:369\n40#1:370,2\n50#1:372\n50#1:373,2\n51#1:375\n51#1:376,2\n52#1:378\n52#1:379,2\n39#1:366\n39#1:367,2\n*E\n"})
public final class HospitalPatientProfileScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalPatientProfileScreen(@NotNull final String patientId, @NotNull final MedQRepository repository, @NotNull final Function0<Unit> onBack, @NotNull final Function0<Unit> onViewTestHistory, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(patientId, "patientId");
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      Intrinsics.checkNotNullParameter(onViewTestHistory, "onViewTestHistory");
      $composer = $composer.startRestartGroup(-296477148);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(patientId) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= (($changed & 64) == 0 ? $composer.changed(repository) : $composer.changedInstance(repository)) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onViewTestHistory) ? 2048 : 1024;
      }

      if (($dirty & 1171) == 1170 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-296477148, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalPatientProfileScreen (HospitalPatientProfileScreen.kt:36)");
         }

         $composer.startReplaceGroup(-531678866);
         boolean var10 = false;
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

         MutableState var8 = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState patient$delegate = var8;
         $composer.startReplaceGroup(-531676825);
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

         MutableIntState $this$cache$iv = (MutableIntState)var10000;
         $composer.endReplaceGroup();
         final MutableIntState selectedTab$delegate = $this$cache$iv;
         $composer.startReplaceGroup(-531673336);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var51 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState showEditDialog$delegate = $this$cache$iv;
         $i$f$cache = 0;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv$iv = $composer.rememberedValue();
         int var19 = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var20 = 0;
            int var21 = 0;
            CoroutineScope var25 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)EmptyCoroutineContext.INSTANCE, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var25);
            $composer.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         CoroutineScope wrapper$iv = wrapper$iv.getCoroutineScope();
         ComposerKt.sourceInformationMarkerEnd($composer);
         final CoroutineScope scope = wrapper$iv;
         String var89 = patientId;
         $composer.startReplaceGroup(-531669851);
         $i$f$cache = (($dirty & 112) == 32 || ($dirty & 64) != 0 && $composer.changedInstance(repository)) | ($dirty & 14) == 4;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         invalid$iv$iv = (boolean)0;
         Object var97;
         if (!$i$f$cache && it$iv != Composer.Companion.getEmpty()) {
            var97 = it$iv;
         } else {
            $i$f$cache = 0;
            Function2 var10001 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               Object L$0;
               int label;

               public final Object invokeSuspend(Object $result) {
                  MutableState var7;
                  User var10;
                  label26: {
                     MutableState var2;
                     label29: {
                        Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var5;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var2 = patient$delegate;
                              var5 = repository;
                              String var10001 = patientId;
                              Continuation var10002 = (Continuation)this;
                              this.L$0 = var2;
                              this.label = 1;
                              var5 = (MedQRepository)var5.getUserById(var10001, var10002);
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
                        var10000 = var5.getUserById("P00124", var12);
                        if (var10000 == var3) {
                           return var3;
                        }
                     }

                     var10 = (User)var10000;
                     var7 = var2;
                     var10 = var10;
                  }

                  HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$2(var7, var10);
                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation)(new <anonymous constructor>($completion));
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            };
            var89 = patientId;
            it$iv$iv = var10001;
            $composer.updateRememberedValue(it$iv$iv);
            var97 = it$iv$iv;
         }

         Function2 $this$cache$iv = (Function2)var97;
         $composer.endReplaceGroup();
         EffectsKt.LaunchedEffect(var89, $this$cache$iv, $composer, 14 & $dirty);
         User var90 = HospitalPatientProfileScreen$lambda$1(patient$delegate);
         if (var90 == null) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var95 = $composer.endRestartGroup();
            if (var95 != null) {
               var95.updateScope(HospitalPatientProfileScreenKt::HospitalPatientProfileScreen$lambda$10);
            }

            return;
         }

         final User currentPatient = var90;
         $composer.startReplaceGroup(-531663413);
         if (HospitalPatientProfileScreen$lambda$7(showEditDialog$delegate)) {
            $composer.startReplaceGroup(-531663588);
            boolean it$iv = false;
            invalid$iv$iv = (boolean)0;
            Object it$iv = $composer.rememberedValue();
            int var67 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               var19 = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default(currentPatient.getBloodGroup(), (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var90 = (User)value$iv;
            } else {
               var90 = (User)it$iv;
            }

            final MutableState editAllergies$delegate = (MutableState)var90;
            $composer.endReplaceGroup();
            final MutableState editBloodGroup$delegate = editAllergies$delegate;
            $composer.startReplaceGroup(-531660901);
            invalid$iv$iv = (boolean)0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            var19 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var76 = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default(currentPatient.getAllergies(), (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var90 = (User)value$iv;
            } else {
               var90 = (User)it$iv;
            }

            final MutableState editConditions$delegate = (MutableState)var90;
            $composer.endReplaceGroup();
            editAllergies$delegate = editConditions$delegate;
            $composer.startReplaceGroup(-531658205);
            $i$f$cache = 0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var77 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var81 = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default(currentPatient.getChronicConditions(), (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var90 = (User)value$iv;
            } else {
               var90 = (User)it$iv;
            }

            MutableState invalid$iv = (MutableState)var90;
            $composer.endReplaceGroup();
            editConditions$delegate = invalid$iv;
            $composer.startReplaceGroup(-531654560);
            $i$f$cache = 0;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var77 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var82 = 0;
               Object value$iv = HospitalPatientProfileScreenKt::HospitalPatientProfileScreen$lambda$21$lambda$20;
               $composer.updateRememberedValue(value$iv);
               var90 = (User)value$iv;
            } else {
               var90 = (User)it$iv;
            }

            Function0 $this$cache$iv = (Function0)var90;
            $composer.endReplaceGroup();
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0($this$cache$iv, (Function2)ComposableLambdaKt.rememberComposableLambda(420780983, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(420780983, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalPatientProfileScreen.<anonymous> (HospitalPatientProfileScreen.kt:64)");
                     }

                     $composer.startReplaceGroup(1544634141);
                     boolean invalid$iv = $composer.changed(currentPatient) | $composer.changedInstance(scope) | $composer.changedInstance(repository);
                     User var6 = currentPatient;
                     CoroutineScope var7 = scope;
                     MutableState var8 = editBloodGroup$delegate;
                     MutableState var9 = editAllergies$delegate;
                     MutableState var10 = editConditions$delegate;
                     MedQRepository var11 = repository;
                     MutableState var12 = patient$delegate;
                     MutableState var13 = showEditDialog$delegate;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var16 = 0;
                     Object var10000;
                     if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                        var10000 = it$iv;
                     } else {
                        int var17 = 0;
                        Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                        $composer.updateRememberedValue(value$iv);
                        var10000 = value$iv;
                     }

                     Function0 var3 = (Function0)var10000;
                     $composer.endReplaceGroup();
                     ButtonKt.Button(var3, (Modifier)null, false, (Shape)null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, ButtonDefaults.$stable << 12, 14), (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalPatientProfileScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 805306368, 494);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(User $currentPatient, CoroutineScope $scope, MutableState $editBloodGroup$delegate, MutableState $editAllergies$delegate, MutableState $editConditions$delegate, final MedQRepository $repository, final MutableState $patient$delegate, final MutableState $showEditDialog$delegate) {
                  final User updated = User.copy$default($currentPatient, (String)null, (String)null, (String)null, (String)null, (UserRole)null, (String)null, HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$12($editBloodGroup$delegate), HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$15($editAllergies$delegate), HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$18($editConditions$delegate), 0, (String)null, 1599, (Object)null);
                  BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              MedQRepository var10000 = $repository;
                              User var10001 = updated;
                              Continuation var10002 = (Continuation)this;
                              this.label = 1;
                              if (var10000.updateUser(var10001, var10002) == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$2($patient$delegate, updated);
                        HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$8($showEditDialog$delegate, false);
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
            }, $composer, 54), (Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-927352587, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-927352587, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalPatientProfileScreen.<anonymous> (HospitalPatientProfileScreen.kt:83)");
                     }

                     $composer.startReplaceGroup(1544657567);
                     boolean var5 = false;
                     MutableState var6 = showEditDialog$delegate;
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
                     ButtonKt.OutlinedButton(var3, (Modifier)null, false, (Shape)null, (ButtonColors)null, (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalPatientProfileScreenKt.INSTANCE.getLambda-2$app_release(), $composer, 805306374, 510);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(MutableState $showEditDialog$delegate) {
                  HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$8($showEditDialog$delegate, false);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Function2)null, ComposableSingletons$HospitalPatientProfileScreenKt.INSTANCE.getLambda-3$app_release(), (Function2)ComposableLambdaKt.rememberComposableLambda(1345414354, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1345414354, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalPatientProfileScreen.<anonymous> (HospitalPatientProfileScreen.kt:57)");
                     }

                     int $this$dp$iv = 10;
                     int $i$f$getDp = 0;
                     Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                     MutableState var6 = editBloodGroup$delegate;
                     MutableState var7 = editAllergies$delegate;
                     MutableState var8 = editConditions$delegate;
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
                     ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                     int var29 = 6 | 112 & $changed$iv >> 6;
                     ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                     int var32 = 0;
                     String var60 = HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$12(var6);
                     $composer.startReplaceGroup(-1398159493);
                     boolean invalid$iv = false;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var37 = 0;
                     Object var63;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var38 = var60;
                        int var39 = 0;
                        Function1 var10001 = <undefinedtype>::invoke$lambda$6$lambda$1$lambda$0;
                        var60 = var38;
                        Object value$iv = var10001;
                        $composer.updateRememberedValue(value$iv);
                        var63 = value$iv;
                     } else {
                        var63 = it$iv;
                     }

                     Function1 var41 = (Function1)var63;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var60, var41, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalPatientProfileScreenKt.INSTANCE.getLambda-4$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var60 = HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$15(var7);
                     $composer.startReplaceGroup(-1398155174);
                     invalid$iv = false;
                     $i$f$cache = 0;
                     it$iv = $composer.rememberedValue();
                     var37 = 0;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var52 = var60;
                        int var54 = 0;
                        Function1 var64 = <undefinedtype>::invoke$lambda$6$lambda$3$lambda$2;
                        var60 = var52;
                        Object value$iv = var64;
                        $composer.updateRememberedValue(value$iv);
                        var63 = value$iv;
                     } else {
                        var63 = it$iv;
                     }

                     var41 = (Function1)var63;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var60, var41, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalPatientProfileScreenKt.INSTANCE.getLambda-5$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var60 = HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$18(var8);
                     $composer.startReplaceGroup(-1398150917);
                     invalid$iv = false;
                     $i$f$cache = 0;
                     it$iv = $composer.rememberedValue();
                     var37 = 0;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var53 = var60;
                        int var55 = 0;
                        Function1 var66 = <undefinedtype>::invoke$lambda$6$lambda$5$lambda$4;
                        var60 = var53;
                        Object value$iv = var66;
                        $composer.updateRememberedValue(value$iv);
                        var63 = value$iv;
                     } else {
                        var63 = it$iv;
                     }

                     var41 = (Function1)var63;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var60, var41, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalPatientProfileScreenKt.INSTANCE.getLambda-6$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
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

               private static final Unit invoke$lambda$6$lambda$1$lambda$0(MutableState $editBloodGroup$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$13($editBloodGroup$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$6$lambda$3$lambda$2(MutableState $editAllergies$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$16($editAllergies$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState $editConditions$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$19($editConditions$delegate, it);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Shape)null, 0L, 0L, 0L, 0L, 0.0F, (DialogProperties)null, $composer, 1772598, 0, 16276);
         }

         $composer.endReplaceGroup();
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1648531736, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1648531736, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalPatientProfileScreen.<anonymous> (HospitalPatientProfileScreen.kt:90)");
                  }

                  MedQTopBarsKt.MedQTopBar("Patient Profile", onBack, (Function2)null, (Modifier)null, $composer, 6, 12);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-648325965, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(-648325965, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalPatientProfileScreen.<anonymous> (HospitalPatientProfileScreen.kt:97)");
                  }

                  Modifier var10000 = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior)null, false, 14, (Object)null);
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 8;
                  $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  Function0 var8 = onViewTestHistory;
                  final User var9 = currentPatient;
                  final MutableIntState var10 = selectedTab$delegate;
                  final MutableState var11 = showEditDialog$delegate;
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
                  int var24 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var26 = 0;
                  int var28 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var29 = 14 & $changed$iv$iv$iv >> 6;
                  int var31 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var32 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var70 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var35 = 0;
                  Modifier var36 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 18;
                  int $i$f$getDp = 0;
                  RoundedCornerShape var39 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  long var40 = Color.Companion.getWhite-0d7_KjU();
                  int $this$dp$iv = 1;
                  int $i$f$getDp = 0;
                  BorderStroke var44 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
                  $i$f$getDp = 2;
                  int $i$f$getDp = 0;
                  float var68 = Dp.constructor-impl((float)$i$f$getDp);
                  SurfaceKt.Surface-T9BRK9s(var36, (Shape)var39, var40, 0L, 0.0F, var68, var44, (Function2)ComposableLambdaKt.rememberComposableLambda(-617811326, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-617811326, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalPatientProfileScreen.<anonymous>.<anonymous>.<anonymous> (HospitalPatientProfileScreen.kt:112)");
                           }

                           Modifier var10000 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 18;
                           int $i$f$getDp = 0;
                           Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                           User var6 = var9;
                           int $changed$iv = 390;
                           int $i$f$Column = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                           Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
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
                           int var27x = 6 | 112 & $changed$iv >> 6;
                           ColumnScope var51 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                           int var30 = 0;
                           Painter var52 = PainterResources_androidKt.painterResource(drawable.ic_patient_avatar, $composer, 0);
                           String var10001 = var6.getName();
                           Modifier var10002 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 70;
                           int $i$f$getDp = 0;
                           ImageKt.Image(var52, var10001, ClipKt.clip(SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), (Alignment)null, (ContentScale)null, 0.0F, (ColorFilter)null, $composer, 0, 120);
                           Modifier var53 = (Modifier)Modifier.Companion;
                           $this$dp$iv = 10;
                           $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.height-3ABfNKs(var53, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           String $this$dp$ivxxx = var6.getName();
                           TextStyle $i$f$getDpx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                           long var33 = ColorKt.getSlate900();
                           TextKt.Text--4IGK_g($this$dp$ivxxx, (Modifier)null, var33, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $i$f$getDpx, $composer, 0, 0, 65530);
                           var53 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 2;
                           int $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.height-3ABfNKs(var53, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           String var55 = var6.getId();
                           String var40 = var55 + " | " + var6.getAge() + " yrs | " + var6.getGender();
                           TextStyle var46 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                           var33 = ColorKt.getSlate500();
                           TextKt.Text--4IGK_g(var40, (Modifier)null, var33, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var46, $composer, 0, 0, 65530);
                           Modifier var56 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 4;
                           int $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.height-3ABfNKs(var56, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           String var42 = var6.getPhone();
                           TextStyle var48 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                           var33 = ColorKt.getBlueAccent();
                           TextKt.Text--4IGK_g(var42, (Modifier)null, var33, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var48, $composer, 0, 0, 65530);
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
                  }, $composer, 54), $composer, 12779910, 24);
                  Modifier var71 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var71, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TabRowKt.TabRow-pAZo6Ak(HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$4(var10), (Modifier)null, Color.Companion.getWhite-0d7_KjU(), ColorKt.getBlueAccent(), (Function3)null, (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-756623899, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-756623899, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalPatientProfileScreen.<anonymous>.<anonymous>.<anonymous> (HospitalPatientProfileScreen.kt:158)");
                           }

                           String[] var3 = new String[]{"Overview", "Tests", "Reports", "History"};
                           Iterable var23 = (Iterable)CollectionsKt.listOf(var3);
                           MutableIntState var4 = var10;
                           int $i$f$forEachIndexed = 0;
                           int index$iv = 0;

                           for(Object item$iv : var23) {
                              int index = index$iv++;
                              if (index < 0) {
                                 CollectionsKt.throwIndexOverflow();
                              }

                              final String title = (String)item$iv;
                              int var12 = 0;
                              boolean var24 = HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$4(var4) == index;
                              $composer.startReplaceGroup(-1373982311);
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
                              TabKt.Tab-wqdebIU(var24, var22, (Modifier)null, false, (Function2)ComposableLambdaKt.rememberComposableLambda(1977380121, true, new Function2<Composer, Integer, Unit>() {
                                 @Composable
                                 @ComposableTarget(
                                    applier = "androidx.compose.ui.UiComposable"
                                 )
                                 public final void invoke(Composer $composer, int $changed) {
                                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                                       $composer.skipToGroupEnd();
                                    } else {
                                       if (ComposerKt.isTraceInProgress()) {
                                          ComposerKt.traceEventStart(1977380121, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalPatientProfileScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HospitalPatientProfileScreen.kt:162)");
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
                        HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$5($selectedTab$delegate, $index);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 1573248, 50);
                  var71 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 14;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var71, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var71 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $this$dp$iv = 16;
                  $i$f$getDp = 0;
                  Shape var78 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  long var10002 = Color.Companion.getWhite-0d7_KjU();
                  $this$dp$iv = 1;
                  $i$f$getDp = 0;
                  SurfaceKt.Surface-T9BRK9s(var71, var78, var10002, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200()), (Function2)ComposableLambdaKt.rememberComposableLambda(-1316145109, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-1316145109, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalPatientProfileScreen.<anonymous>.<anonymous>.<anonymous> (HospitalPatientProfileScreen.kt:176)");
                           }

                           Modifier var10000 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 16;
                           int $i$f$getDp = 0;
                           Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           User var6 = var9;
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
                           int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$iv << 6;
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
                           int var24 = 14 & $changed$iv$iv$ivx >> 6;
                           int var26 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                           int var27x = 6 | 112 & $changed$iv >> 6;
                           ColumnScope var69 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                           int var30 = 0;
                           Modifier modifier$ivx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                           Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                           short $changed$ivx = 438;
                           int $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3);
                           int $changed$iv$ivx = 112 & $changed$ivx << 3;
                           int $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
                           Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
                           int $changed$iv$iv$iv = 6 | 896 & $changed$iv$ivx << 6;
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
                           int var46 = 0;
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                           Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                           int var48 = 0;
                           int var50 = 0;
                           if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                              $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                              $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                           }

                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                           int var51 = 14 & $changed$iv$iv$iv >> 6;
                           int var53 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int var54 = 6 | 112 & $changed$ivx >> 6;
                           RowScope var70 = (RowScope)RowScopeInstance.INSTANCE;
                           int var57 = 0;
                           TextStyle var58 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                           long var59 = ColorKt.getSlate900();
                           TextKt.Text--4IGK_g("Personal Information", (Modifier)null, var59, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var58, $composer, 6, 0, 65530);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           Modifier var71 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 12;
                           int $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.height-3ABfNKs(var71, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           HospitalPatientProfileScreenKt.PatientInfoRow(PhoneKt.getPhone(Filled.INSTANCE), var6.getPhone(), $composer, 0);
                           var71 = (Modifier)Modifier.Companion;
                           $this$dp$iv = 8;
                           $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.height-3ABfNKs(var71, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           HospitalPatientProfileScreenKt.PatientInfoRow(EmailKt.getEmail(Filled.INSTANCE), var6.getEmail(), $composer, 0);
                           var71 = (Modifier)Modifier.Companion;
                           $this$dp$iv = 8;
                           $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.height-3ABfNKs(var71, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           HospitalPatientProfileScreenKt.PatientInfoRow(LocationOnKt.getLocationOn(Filled.INSTANCE), var6.getAddress(), $composer, 0);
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
                  var71 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 14;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var71, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var71 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $this$dp$iv = 16;
                  $i$f$getDp = 0;
                  var78 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  var10002 = Color.Companion.getWhite-0d7_KjU();
                  $this$dp$iv = 1;
                  $i$f$getDp = 0;
                  SurfaceKt.Surface-T9BRK9s(var71, var78, var10002, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200()), (Function2)ComposableLambdaKt.rememberComposableLambda(-831508278, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-831508278, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalPatientProfileScreen.<anonymous>.<anonymous>.<anonymous> (HospitalPatientProfileScreen.kt:204)");
                           }

                           Modifier var10000 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 16;
                           int $i$f$getDp = 0;
                           Modifier modifier$ivx = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           MutableState var6 = var11;
                           User var7 = var9;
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
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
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
                           int var27x = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                           int var28 = 6 | 112 & $changed$iv >> 6;
                           ColumnScope var164 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                           int var31 = 0;
                           Modifier modifier$iv = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                           Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                           int $changed$iv = 438;
                           int $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           int $changed$iv$ivxxxx = 112 & $changed$iv << 3;
                           int $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                           Function0 factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                           int $changed$iv$iv$ivxxxx = 6 | 896 & $changed$iv$ivxxxx << 6;
                           int $i$f$ReusableComposeNode = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                           if (!($composer.getApplier() instanceof Applier)) {
                              ComposablesKt.invalidApplier();
                           }

                           $composer.startReusableNode();
                           if ($composer.getInserting()) {
                              $composer.createNode(factory$iv$iv$ivxxxx);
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
                           int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxxxx >> 6;
                           int var54 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int $changedx = 6 | 112 & $changed$iv >> 6;
                           RowScope var165 = (RowScope)RowScopeInstance.INSTANCE;
                           int var58 = 0;
                           TextStyle var59 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                           long var60 = ColorKt.getSlate900();
                           TextKt.Text--4IGK_g("Medical Information", (Modifier)null, var60, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var59, $composer, 6, 0, 65530);
                           $composer.startReplaceGroup(-2126673382);
                           boolean var63 = false;
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var66 = 0;
                           Object var166;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              int var67 = 0;
                              Object value$iv = <undefinedtype>::invoke$lambda$6$lambda$2$lambda$1$lambda$0;
                              $composer.updateRememberedValue(value$iv);
                              var166 = value$iv;
                           } else {
                              var166 = it$iv;
                           }

                           Function0 var153 = (Function0)var166;
                           $composer.endReplaceGroup();
                           IconButtonKt.IconButton(var153, (Modifier)null, false, (IconButtonColors)null, (MutableInteractionSource)null, ComposableSingletons$HospitalPatientProfileScreenKt.INSTANCE.getLambda-7$app_release(), $composer, 196614, 30);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           Modifier var167 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 8;
                           int $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.height-3ABfNKs(var167, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           Modifier modifier$ivxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           Arrangement.Horizontal horizontalArrangement$ivx = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                           $changed$iv = 54;
                           $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           verticalAlignment$iv = Alignment.Companion.getTop();
                           measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           $changed$iv$ivxxxx = 112 & $changed$iv << 3;
                           $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxx);
                           factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                           $changed$iv$iv$ivxxxx = 6 | 896 & $changed$iv$ivxxxx << 6;
                           $i$f$ReusableComposeNode = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                           if (!($composer.getApplier() instanceof Applier)) {
                              ComposablesKt.invalidApplier();
                           }

                           $composer.startReusableNode();
                           if ($composer.getInserting()) {
                              $composer.createNode(factory$iv$iv$ivxxxx);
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
                           $changed$ivxxxxx = 14 & $changed$iv$iv$ivxxxx >> 6;
                           var54 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           $changedx = 6 | 112 & $changed$iv >> 6;
                           RowScope var168 = (RowScope)RowScopeInstance.INSTANCE;
                           var58 = 0;
                           TextKt.Text--4IGK_g("Blood Group", (Modifier)null, ColorKt.getSlate500(), TextUnitKt.getSp(13), (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 3078, 0, 131058);
                           String var154 = var7.getBloodGroup();
                           FontWeight var69 = FontWeight.Companion.getBold();
                           long var70 = ColorKt.getSlate900();
                           long var72 = TextUnitKt.getSp(13);
                           TextKt.Text--4IGK_g(var154, (Modifier)null, var70, var72, (FontStyle)null, var69, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 199680, 0, 131026);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           long var74 = ColorKt.getSlate100();
                           Modifier var169 = (Modifier)Modifier.Companion;
                           $changed$iv = 8;
                           $i$f$Row = 0;
                           DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(var169, 0.0F, Dp.constructor-impl((float)$changed$iv), 1, (Object)null), 0.0F, var74, $composer, 6, 2);
                           modifier$ivxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           horizontalArrangement$ivx = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                           $changed$iv = 54;
                           $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           verticalAlignment$iv = Alignment.Companion.getTop();
                           measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           $changed$iv$ivxxxx = 112 & $changed$iv << 3;
                           $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxx);
                           factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                           $changed$iv$iv$ivxxxx = 6 | 896 & $changed$iv$ivxxxx << 6;
                           $i$f$ReusableComposeNode = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                           if (!($composer.getApplier() instanceof Applier)) {
                              ComposablesKt.invalidApplier();
                           }

                           $composer.startReusableNode();
                           if ($composer.getInserting()) {
                              $composer.createNode(factory$iv$iv$ivxxxx);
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
                           $changed$ivxxxxx = 14 & $changed$iv$iv$ivxxxx >> 6;
                           var54 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           $changedx = 6 | 112 & $changed$iv >> 6;
                           RowScope var170 = (RowScope)RowScopeInstance.INSTANCE;
                           var58 = 0;
                           TextKt.Text--4IGK_g("Allergies", (Modifier)null, ColorKt.getSlate500(), TextUnitKt.getSp(13), (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 3078, 0, 131058);
                           var154 = var7.getAllergies();
                           var69 = FontWeight.Companion.getBold();
                           var70 = ColorKt.getSlate900();
                           var72 = TextUnitKt.getSp(13);
                           TextKt.Text--4IGK_g(var154, (Modifier)null, var70, var72, (FontStyle)null, var69, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 199680, 0, 131026);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           var74 = ColorKt.getSlate100();
                           Modifier var171 = (Modifier)Modifier.Companion;
                           $changed$iv = 8;
                           $i$f$Row = 0;
                           DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(var171, 0.0F, Dp.constructor-impl((float)$changed$iv), 1, (Object)null), 0.0F, var74, $composer, 6, 2);
                           modifier$ivxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           horizontalArrangement$ivx = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                           $changed$iv = 54;
                           $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           verticalAlignment$iv = Alignment.Companion.getTop();
                           measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           $changed$iv$ivxxxx = 112 & $changed$iv << 3;
                           $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxx);
                           factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                           $changed$iv$iv$ivxxxx = 6 | 896 & $changed$iv$ivxxxx << 6;
                           $i$f$ReusableComposeNode = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                           if (!($composer.getApplier() instanceof Applier)) {
                              ComposablesKt.invalidApplier();
                           }

                           $composer.startReusableNode();
                           if ($composer.getInserting()) {
                              $composer.createNode(factory$iv$iv$ivxxxx);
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
                           $changed$ivxxxxx = 14 & $changed$iv$iv$ivxxxx >> 6;
                           var54 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           $changedx = 6 | 112 & $changed$iv >> 6;
                           RowScope var172 = (RowScope)RowScopeInstance.INSTANCE;
                           var58 = 0;
                           TextKt.Text--4IGK_g("Chronic Conditions", (Modifier)null, ColorKt.getSlate500(), TextUnitKt.getSp(13), (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 3078, 0, 131058);
                           var154 = var7.getChronicConditions();
                           var69 = FontWeight.Companion.getBold();
                           var70 = ColorKt.getSlate900();
                           var72 = TextUnitKt.getSp(13);
                           TextKt.Text--4IGK_g(var154, (Modifier)null, var70, var72, (FontStyle)null, var69, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 199680, 0, 131026);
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

                     private static final Unit invoke$lambda$6$lambda$2$lambda$1$lambda$0(MutableState $showEditDialog$delegate) {
                        HospitalPatientProfileScreenKt.HospitalPatientProfileScreen$lambda$8($showEditDialog$delegate, true);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 12583302, 56);
                  var71 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var71, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  MedQButtonsKt.MedQPrimaryButton-SxpAMN0("View All Test History â†’", var8, (Modifier)null, false, false, (ImageVector)null, 0L, 0L, $composer, 6, 252);
                  var71 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var71, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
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
         }, $composer, 54), $composer, 805306416, 445);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var96 = $composer.endRestartGroup();
      if (var96 != null) {
         var96.updateScope(HospitalPatientProfileScreenKt::HospitalPatientProfileScreen$lambda$22);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void PatientInfoRow(@NotNull ImageVector icon, @NotNull String label, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(icon, "icon");
      Intrinsics.checkNotNullParameter(label, "label");
      $composer = $composer.startRestartGroup(827261988);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(icon) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changed(label) ? 32 : 16;
      }

      if (($dirty & 19) == 18 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(827261988, $dirty, -1, "com.medq.app.ui.screens.hospital.PatientInfoRow (HospitalPatientProfileScreen.kt:248)");
         }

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
         RowScope var10000 = (RowScope)RowScopeInstance.INSTANCE;
         int var31 = 0;
         long var32 = ColorKt.getSlate400();
         Modifier var43 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         Modifier var36 = SizeKt.size-3ABfNKs(var43, Dp.constructor-impl((float)$this$dp$iv));
         IconKt.Icon-ww6aTOc(icon, (String)null, var36, var32, $composer, 432 | 14 & $dirty, 0);
         var43 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(var43, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextStyle var42 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
         long var39 = ColorKt.getSlate700();
         TextKt.Text--4IGK_g(label, (Modifier)null, var39, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var42, $composer, 14 & $dirty >> 3, 0, 65530);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var45 = $composer.endRestartGroup();
      if (var45 != null) {
         var45.updateScope(HospitalPatientProfileScreenKt::PatientInfoRow$lambda$24);
      }

   }

   private static final User HospitalPatientProfileScreen$lambda$1(MutableState<User> $patient$delegate) {
      State $this$getValue$iv = (State)$patient$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (User)$this$getValue$iv.getValue();
   }

   private static final void HospitalPatientProfileScreen$lambda$2(MutableState<User> $patient$delegate, User var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $patient$delegate.setValue(var1);
   }

   private static final int HospitalPatientProfileScreen$lambda$4(MutableIntState $selectedTab$delegate) {
      IntState $this$getValue$iv = (IntState)$selectedTab$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void HospitalPatientProfileScreen$lambda$5(MutableIntState $selectedTab$delegate, int var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedTab$delegate.setIntValue(var1);
   }

   private static final boolean HospitalPatientProfileScreen$lambda$7(MutableState<Boolean> $showEditDialog$delegate) {
      State $this$getValue$iv = (State)$showEditDialog$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void HospitalPatientProfileScreen$lambda$8(MutableState<Boolean> $showEditDialog$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $showEditDialog$delegate.setValue(value$iv);
   }

   private static final Unit HospitalPatientProfileScreen$lambda$10(String $patientId, MedQRepository $repository, Function0 $onBack, Function0 $onViewTestHistory, int $$changed, Composer $composer, int $force) {
      HospitalPatientProfileScreen($patientId, $repository, $onBack, $onViewTestHistory, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final String HospitalPatientProfileScreen$lambda$12(MutableState<String> $editBloodGroup$delegate) {
      State $this$getValue$iv = (State)$editBloodGroup$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalPatientProfileScreen$lambda$13(MutableState<String> $editBloodGroup$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $editBloodGroup$delegate.setValue(var1);
   }

   private static final String HospitalPatientProfileScreen$lambda$15(MutableState<String> $editAllergies$delegate) {
      State $this$getValue$iv = (State)$editAllergies$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalPatientProfileScreen$lambda$16(MutableState<String> $editAllergies$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $editAllergies$delegate.setValue(var1);
   }

   private static final String HospitalPatientProfileScreen$lambda$18(MutableState<String> $editConditions$delegate) {
      State $this$getValue$iv = (State)$editConditions$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalPatientProfileScreen$lambda$19(MutableState<String> $editConditions$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $editConditions$delegate.setValue(var1);
   }

   private static final Unit HospitalPatientProfileScreen$lambda$21$lambda$20(MutableState $showEditDialog$delegate) {
      HospitalPatientProfileScreen$lambda$8($showEditDialog$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit HospitalPatientProfileScreen$lambda$22(String $patientId, MedQRepository $repository, Function0 $onBack, Function0 $onViewTestHistory, int $$changed, Composer $composer, int $force) {
      HospitalPatientProfileScreen($patientId, $repository, $onBack, $onViewTestHistory, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit PatientInfoRow$lambda$24(ImageVector $icon, String $label, int $$changed, Composer $composer, int $force) {
      PatientInfoRow($icon, $label, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

