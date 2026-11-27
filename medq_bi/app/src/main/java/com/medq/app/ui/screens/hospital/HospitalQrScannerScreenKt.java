package com.medq.app.ui.screens.hospital;

import android.content.Context;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.content.ContextCompat;
import com.medq.app.data.model.Appointment;
import com.medq.app.data.model.AppointmentStatus;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQTopBarsKt;
import com.medq.app.ui.screens.patient.AddMedicineScreenKt;
import com.medq.app.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "app_release", "hasCameraPermission", "", "scannedAppointment", "Lcom/medq/app/data/model/Appointment;", "scanQuery"}
)
@SourceDebugExtension({"SMAP\nHospitalQrScannerScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalQrScannerScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalQrScannerScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,206:1\n77#2:207\n1225#3,6:208\n1225#3,6:214\n1225#3,6:220\n1225#3,3:231\n1228#3,3:237\n1225#3,6:241\n1225#3,6:247\n481#4:226\n480#4,4:227\n484#4,2:234\n488#4:240\n480#5:236\n81#6:253\n107#6,2:254\n81#6:256\n107#6,2:257\n81#6:259\n107#6,2:260\n*S KotlinDebug\n*F\n+ 1 HospitalQrScannerScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalQrScannerScreenKt\n*L\n40#1:207\n41#1:208,6\n46#1:214,6\n47#1:220,6\n48#1:231,3\n48#1:237,3\n52#1:241,6\n56#1:247,6\n48#1:226\n48#1:227,4\n48#1:234,2\n48#1:240\n48#1:236\n41#1:253\n41#1:254,2\n46#1:256\n46#1:257,2\n47#1:259\n47#1:260,2\n*E\n"})
public final class HospitalQrScannerScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalQrScannerScreen(@NotNull final MedQRepository repository, @NotNull final Function0<Unit> onBack, @NotNull final Function1<? super String, Unit> onViewAppointment, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      Intrinsics.checkNotNullParameter(onViewAppointment, "onViewAppointment");
      $composer = $composer.startRestartGroup(-1187789138);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changedInstance(repository) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onViewAppointment) ? 256 : 128;
      }

      if (($dirty & 147) == 146 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1187789138, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalQrScannerScreen (HospitalQrScannerScreen.kt:38)");
         }

         CompositionLocal this_$iv = (CompositionLocal)AndroidCompositionLocals_androidKt.getLocalContext();
         int $changed$iv = 0;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
         Object scanQuery$delegate = $composer.consume(this_$iv);
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Context context = (Context)scanQuery$delegate;
         $composer.startReplaceGroup(971227517);
         boolean scanQuery$delegate = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var13 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(ContextCompat.checkSelfPermission(context, "android.permission.CAMERA") == 0, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState scannedAppointment$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(971233826);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var41 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var45 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default((Object)null, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(971236030);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var47 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("MQT25N110930", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState scope = (MutableState)var10000;
         $composer.endReplaceGroup();
         $i$f$cache = 0;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = false;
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
         final CoroutineScope wrapper$iv = wrapper$iv.getCoroutineScope();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ActivityResultContract var66 = (ActivityResultContract)(new ActivityResultContracts.RequestPermission());
         $composer.startReplaceGroup(971243051);
         boolean invalid$iv = false;
         var47 = 0;
         Object it$iv = $composer.rememberedValue();
         $i$f$cache = 0;
         Object var69;
         if (it$iv == Composer.Companion.getEmpty()) {
            ActivityResultContract var24 = var66;
            int var56 = 0;
            Function1 var10001 = HospitalQrScannerScreenKt::HospitalQrScannerScreen$lambda$10$lambda$9;
            var66 = var24;
            Object value$iv = var10001;
            $composer.updateRememberedValue(value$iv);
            var69 = value$iv;
         } else {
            var69 = it$iv;
         }

         Function1 var36 = (Function1)var69;
         $composer.endReplaceGroup();
         final ManagedActivityResultLauncher permissionLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(var66, var36, $composer, 48);
         Unit var67 = Unit.INSTANCE;
         $composer.startReplaceGroup(971245770);
         invalid$iv = $composer.changedInstance(permissionLauncher);
         var47 = 0;
         it$iv = $composer.rememberedValue();
         $i$f$cache = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var69 = it$iv;
         } else {
            Unit var62 = var67;
            int var57 = 0;
            Function2 var70 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (!HospitalQrScannerScreenKt.HospitalQrScannerScreen$lambda$1(scannedAppointment$delegate)) {
                           permissionLauncher.launch("android.permission.CAMERA");
                        }

                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation)(new <anonymous constructor>($completion));
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            };
            var67 = var62;
            Object value$iv = var70;
            $composer.updateRememberedValue(value$iv);
            var69 = value$iv;
         }

         Function2 var37 = (Function2)var69;
         $composer.endReplaceGroup();
         EffectsKt.LaunchedEffect(var67, var37, $composer, 6);
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1578545814, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1578545814, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalQrScannerScreen.<anonymous> (HospitalQrScannerScreen.kt:72)");
                  }

                  MedQTopBarsKt.MedQTopBar("Patient QR Scanner", onBack, (Function2)null, (Modifier)null, $composer, 6, 12);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-224967617, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(-224967617, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalQrScannerScreen.<anonymous> (HospitalQrScannerScreen.kt:79)");
                  }

                  Modifier var10000 = PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues);
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  Modifier modifier$ivxx = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                  Context var8 = context;
                  final CoroutineScope var9 = wrapper$iv;
                  final MedQRepository var10 = repository;
                  MutableState var11 = scannedAppointment$delegate;
                  final MutableState var12 = $this$cache$iv;
                  MutableState var13 = scope;
                  final Function1 var14 = onViewAppointment;
                  int $changed$iv = 384;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                  MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  int $changed$iv$iv = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxx);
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
                  int var27 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var29 = 0;
                  int var31 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var32 = 14 & $changed$iv$iv$iv >> 6;
                  int var34 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var35 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var154 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var38 = 0;
                  TextStyle var39 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                  long var40 = ColorKt.getSlate600();
                  TextKt.Text--4IGK_g("Point camera at patient's MedQ booking QR code", (Modifier)null, var40, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var39, $composer, 390, 0, 65530);
                  Modifier var155 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var155, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var155 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $this$dp$iv = 260;
                  $i$f$getDp = 0;
                  var155 = SizeKt.height-3ABfNKs(var155, Dp.constructor-impl((float)$this$dp$iv));
                  $this$dp$iv = 16;
                  $i$f$getDp = 0;
                  Modifier $this$dp$ivx = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var155, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), Color.Companion.getBlack-0d7_KjU(), (Shape)null, 2, (Object)null);
                  int $this$dp$iv = 0;
                  int $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                  Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                  boolean propagateMinConstraints$iv = (boolean)0;
                  MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
                  int $changed$iv$ivxx = 112 & $this$dp$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$ivx);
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
                  int var56 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var58 = 0;
                  int var60 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  int var63 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int $changedxx = 6 | 112 & $this$dp$iv >> 6;
                  BoxScope $this$invoke_u24lambda_u248_u24lambda_u242 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var67 = 0;
                  $composer.startReplaceGroup(-1658821949);
                  if (HospitalQrScannerScreenKt.HospitalQrScannerScreen$lambda$1(var11)) {
                     Context var158 = var8;
                     $composer.startReplaceGroup(-1658817339);
                     boolean invalid$ivx = $composer.changedInstance(var9) | $composer.changedInstance(var10);
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var72 = 0;
                     Object var166;
                     if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
                        var166 = it$iv;
                     } else {
                        int var74 = 0;
                        Function0 var10001 = <undefinedtype>::invoke$lambda$8$lambda$2$lambda$1$lambda$0;
                        var158 = var8;
                        Object value$iv = var10001;
                        $composer.updateRememberedValue(value$iv);
                        var166 = value$iv;
                     }

                     Function0 var76 = (Function0)var166;
                     $composer.endReplaceGroup();
                     AddMedicineScreenKt.CameraPreviewBox(var158, var76, $composer, 0);
                  }

                  $composer.endReplaceGroup();
                  Modifier var167 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 180;
                  int $i$f$getDp = 0;
                  var155 = $this$invoke_u24lambda_u248_u24lambda_u242.align(SizeKt.size-3ABfNKs(var167, Dp.constructor-impl((float)$this$dp$iv)), Alignment.Companion.getCenter());
                  $this$dp$iv = 3;
                  $i$f$getDp = 0;
                  float var168 = Dp.constructor-impl((float)$this$dp$iv);
                  long var10002 = ColorKt.getBlueAccent();
                  $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  BoxKt.Box(BorderKt.border-xT4_qwU(var155, var168, var10002, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), $composer, 0);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var155 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var155, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier $this$dp$ivxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $i$f$getDp = 8;
                  propagateMinConstraints$iv = (boolean)0;
                  Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                  $this$dp$iv = 438;
                  $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $this$dp$iv >> 3 | 112 & $this$dp$iv >> 3);
                  $changed$iv$ivxx = 112 & $this$dp$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$ivxx);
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
                  var56 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var58 = 0;
                  var60 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  var63 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxx = 6 | 112 & $this$dp$iv >> 6;
                  RowScope $this$invoke_u24lambda_u248_u24lambda_u247 = (RowScope)RowScopeInstance.INSTANCE;
                  var67 = 0;
                  String $i$f$getDpxxxxxxxxxxxx = HospitalQrScannerScreenKt.HospitalQrScannerScreen$lambda$7(var13);
                  Modifier $this$cache$ivx = RowScope.weight$default($this$invoke_u24lambda_u248_u24lambda_u247, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  String var161 = $i$f$getDpxxxxxxxxxxxx;
                  $composer.startReplaceGroup(-1658789502);
                  boolean invalid$iv = false;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var147 = 0;
                  Object var170;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     $this$dp$iv = 0;
                     Function1 var169 = <undefinedtype>::invoke$lambda$8$lambda$7$lambda$4$lambda$3;
                     var161 = $i$f$getDpxxxxxxxxxxxx;
                     Object value$iv = var169;
                     $composer.updateRememberedValue(value$iv);
                     var170 = value$iv;
                  } else {
                     var170 = it$iv;
                  }

                  Function1 var78 = (Function1)var170;
                  $composer.endReplaceGroup();
                  OutlinedTextFieldKt.OutlinedTextField(var161, var78, $this$cache$ivx, false, false, (TextStyle)null, ComposableSingletons$HospitalQrScannerScreenKt.INSTANCE.getLambda-1$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, true, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 12582912, 0, 8257464);
                  $composer.startReplaceGroup(-1658781748);
                  boolean var153 = $composer.changedInstance(var9) | $composer.changedInstance(var10);
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  $i$f$cache = 0;
                  Object var162;
                  if (!var153 && it$iv != Composer.Companion.getEmpty()) {
                     var162 = it$iv;
                  } else {
                     int var146 = 0;
                     Object value$iv = <undefinedtype>::invoke$lambda$8$lambda$7$lambda$6$lambda$5;
                     $composer.updateRememberedValue(value$iv);
                     var162 = value$iv;
                  }

                  Function0 $this$dp$ivxxxxxxx = (Function0)var162;
                  $composer.endReplaceGroup();
                  Function0 var163 = $this$dp$ivxxxxxxx;
                  Modifier var171 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 54;
                  int $i$f$getDp = 0;
                  var171 = SizeKt.height-3ABfNKs(var171, Dp.constructor-impl((float)$this$dp$iv));
                  $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  ButtonKt.Button(var163, var171, false, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)), ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, 6 | ButtonDefaults.$stable << 12, 14), (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalQrScannerScreenKt.INSTANCE.getLambda-2$app_release(), $composer, 805306416, 484);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var164 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var164, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  $composer.startReplaceGroup(232579049);
                  if (HospitalQrScannerScreenKt.HospitalQrScannerScreen$lambda$4(var12) != null) {
                     Appointment var165 = HospitalQrScannerScreenKt.HospitalQrScannerScreen$lambda$4(var12);
                     Intrinsics.checkNotNull(var165);
                     final Appointment apt = var165;
                     Modifier var100 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                     $this$dp$iv = 16;
                     $i$f$Box = 0;
                     RoundedCornerShape var107 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                     long var79 = Color.Companion.getWhite-0d7_KjU();
                     double $this$dp$iv = (double)1.5F;
                     compositeKeyHash$iv$iv = 0;
                     BorderStroke var109 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSuccessGreen());
                     $i$f$Layout = 3;
                     compositeKeyHash$iv$iv = 0;
                     float var111 = Dp.constructor-impl((float)$i$f$Layout);
                     SurfaceKt.Surface-T9BRK9s(var100, (Shape)var107, var79, 0L, 0.0F, var111, var109, (Function2)ComposableLambdaKt.rememberComposableLambda(-11696149, true, new Function2<Composer, Integer, Unit>() {
                        @Composable
                        @ComposableTarget(
                           applier = "androidx.compose.ui.UiComposable"
                        )
                        public final void invoke(Composer $composer, int $changed) {
                           if (($changed & 3) == 2 && $composer.getSkipping()) {
                              $composer.skipToGroupEnd();
                           } else {
                              if (ComposerKt.isTraceInProgress()) {
                                 ComposerKt.traceEventStart(-11696149, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalQrScannerScreen.<anonymous>.<anonymous>.<anonymous> (HospitalQrScannerScreen.kt:160)");
                              }

                              Modifier var10000 = (Modifier)Modifier.Companion;
                              int $this$dp$iv = 16;
                              int $i$f$getDp = 0;
                              Modifier modifier$ivxx = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                              final Appointment var6 = apt;
                              CoroutineScope var7 = var9;
                              MedQRepository var8 = var10;
                              Function1 var9x = var14;
                              MutableState var10x = var12;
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
                              Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxx);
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
                              int var23 = 0;
                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                              Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                              int var25 = 0;
                              int var27 = 0;
                              if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                                 $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                                 $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                              }

                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                              int var28 = 14 & $changed$iv$iv$iv >> 6;
                              int var30 = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                              int var31 = 6 | 112 & $changed$iv >> 6;
                              ColumnScope var141 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                              int var34 = 0;
                              Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                              int $changed$iv = 384;
                              int $i$f$Row = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                              Modifier modifier$iv = (Modifier)Modifier.Companion;
                              Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                              MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
                              int var50 = 0;
                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                              Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                              int var52 = 0;
                              int var54 = 0;
                              if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                                 $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                                 $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                              }

                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                              int $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
                              int var57 = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                              int $changedxx = 6 | 112 & $changed$iv >> 6;
                              RowScope var142 = (RowScope)RowScopeInstance.INSTANCE;
                              int var61 = 0;
                              ImageVector var62 = CheckCircleKt.getCheckCircle(Filled.INSTANCE);
                              long var63 = ColorKt.getSuccessGreen();
                              Modifier var143 = (Modifier)Modifier.Companion;
                              int $this$dp$iv = 24;
                              int $i$f$getDp = 0;
                              Modifier var67 = SizeKt.size-3ABfNKs(var143, Dp.constructor-impl((float)$this$dp$iv));
                              IconKt.Icon-ww6aTOc(var62, (String)null, var67, var63, $composer, 3504, 0);
                              var143 = (Modifier)Modifier.Companion;
                              int $this$dp$iv = 8;
                              int $i$f$getDp = 0;
                              SpacerKt.Spacer(SizeKt.width-3ABfNKs(var143, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                              FontWeight $this$dp$ivxxxx = FontWeight.Companion.getBold();
                              var63 = ColorKt.getSuccessGreen();
                              TextKt.Text--4IGK_g("Valid Appointment Found", (Modifier)null, var63, 0L, (FontStyle)null, $this$dp$ivxxxx, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 196998, 0, 131034);
                              ComposerKt.sourceInformationMarkerEnd($composer);
                              $composer.endNode();
                              ComposerKt.sourceInformationMarkerEnd($composer);
                              ComposerKt.sourceInformationMarkerEnd($composer);
                              ComposerKt.sourceInformationMarkerEnd($composer);
                              var143 = (Modifier)Modifier.Companion;
                              int $this$dp$iv = 10;
                              int $i$f$getDp = 0;
                              SpacerKt.Spacer(SizeKt.height-3ABfNKs(var143, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                              String $this$dp$iv = "Patient: " + var6.getPatientName();
                              FontWeight $i$f$getDpxx = FontWeight.Companion.getBold();
                              long var69 = TextUnitKt.getSp(16);
                              long var71 = ColorKt.getSlate900();
                              TextKt.Text--4IGK_g($this$dp$iv, (Modifier)null, var71, var69, (FontStyle)null, $i$f$getDpxx, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 200064, 0, 131026);
                              String var146 = var6.getTestName();
                              $this$dp$iv = "Test: " + var146 + " (" + var6.getTestCategory() + ")";
                              TextStyle $this$dp$ivxx = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                              var69 = ColorKt.getBlueAccent();
                              TextKt.Text--4IGK_g($this$dp$iv, (Modifier)null, var69, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$ivxx, $composer, 384, 0, 65530);
                              var146 = var6.getDate();
                              $this$dp$iv = "Scheduled: " + var146 + " â€¢ " + var6.getTimeSlot();
                              $this$dp$ivxx = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                              var69 = ColorKt.getSlate600();
                              TextKt.Text--4IGK_g($this$dp$iv, (Modifier)null, var69, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$ivxx, $composer, 384, 0, 65530);
                              $this$dp$iv = "Booking Ref: " + var6.getBookingReference();
                              $this$dp$ivxx = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                              var69 = ColorKt.getSlate500();
                              TextKt.Text--4IGK_g($this$dp$iv, (Modifier)null, var69, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$ivxx, $composer, 384, 0, 65530);
                              Modifier var148 = (Modifier)Modifier.Companion;
                              int $this$dp$iv = 14;
                              int $i$f$getDp = 0;
                              SpacerKt.Spacer(SizeKt.height-3ABfNKs(var148, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                              Modifier var91 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                              $i$f$getDp = 8;
                              int $i$f$getDp = 0;
                              Arrangement.Horizontal var99 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                              $changed$iv = 54;
                              $i$f$Row = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                              Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                              measurePolicy$iv = RowKt.rowMeasurePolicy(var99, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                              $changed$iv$ivxx = 112 & $changed$iv << 3;
                              $i$f$Layout = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                              compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                              localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                              materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var91);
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
                              var50 = 0;
                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                              block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                              var52 = 0;
                              var54 = 0;
                              if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                                 $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                                 $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                              }

                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                              $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
                              var57 = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                              $changedxx = 6 | 112 & $changed$iv >> 6;
                              RowScope $this$invoke_u24lambda_u246_u24lambda_u245 = (RowScope)RowScopeInstance.INSTANCE;
                              var61 = 0;
                              int $this$dp$iv = 10;
                              int $i$f$getDp = 0;
                              RoundedCornerShape var74 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                              ButtonColors var121 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, 6 | ButtonDefaults.$stable << 12, 14);
                              Modifier $i$f$getDpxxx = RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u245, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                              $composer.startReplaceGroup(-987139064);
                              $i$f$getDp = $composer.changedInstance(var7) | $composer.changedInstance(var8) | $composer.changed(var6);
                              int $i$f$cache = 0;
                              Object it$iv = $composer.rememberedValue();
                              int var75 = 0;
                              Object var149;
                              if (!$i$f$getDp && it$iv != Composer.Companion.getEmpty()) {
                                 var149 = it$iv;
                              } else {
                                 int var76 = 0;
                                 Object value$iv = <undefinedtype>::invoke$lambda$6$lambda$5$lambda$2$lambda$1;
                                 $composer.updateRememberedValue(value$iv);
                                 var149 = value$iv;
                              }

                              Function0 var78 = (Function0)var149;
                              $composer.endReplaceGroup();
                              ButtonKt.Button(var78, $i$f$getDpxxx, false, (Shape)var74, var121, (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-2115696758, true, new Function3<RowScope, Composer, Integer, Unit>() {
                                 @Composable
                                 @ComposableTarget(
                                    applier = "androidx.compose.ui.UiComposable"
                                 )
                                 public final void invoke(RowScope $this$Button, Composer $composer, int $changed) {
                                    Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
                                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                                       $composer.skipToGroupEnd();
                                    } else {
                                       if (ComposerKt.isTraceInProgress()) {
                                          ComposerKt.traceEventStart(-2115696758, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalQrScannerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HospitalQrScannerScreen.kt:188)");
                                       }

                                       TextKt.Text--4IGK_g(var6.getStatus() == AppointmentStatus.CHECKED_IN ? "Checked In âœ“" : "Check In Patient", (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 0, 0, 131070);
                                       if (ComposerKt.isTraceInProgress()) {
                                          ComposerKt.traceEventEnd();
                                       }
                                    }

                                 }
                              }, $composer, 54), $composer, 805306368, 484);
                              int $this$dp$iv = 10;
                              int $i$f$getDp = 0;
                              var74 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                              Modifier var123 = RowScope.weight$default($this$invoke_u24lambda_u246_u24lambda_u245, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                              $composer.startReplaceGroup(-987112213);
                              $this$dp$iv = $composer.changed(var9x) | $composer.changed(var6);
                              $i$f$getDp = 0;
                              Object it$iv = $composer.rememberedValue();
                              int var131 = 0;
                              if (!$this$dp$iv && it$iv != Composer.Companion.getEmpty()) {
                                 var149 = it$iv;
                              } else {
                                 var75 = 0;
                                 Object value$iv = <undefinedtype>::invoke$lambda$6$lambda$5$lambda$4$lambda$3;
                                 $composer.updateRememberedValue(value$iv);
                                 var149 = value$iv;
                              }

                              Function0 var137 = (Function0)var149;
                              $composer.endReplaceGroup();
                              ButtonKt.OutlinedButton(var137, var123, false, (Shape)var74, (ButtonColors)null, (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalQrScannerScreenKt.INSTANCE.getLambda-3$app_release(), $composer, 805306368, 500);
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

                        private static final Unit invoke$lambda$6$lambda$5$lambda$2$lambda$1(CoroutineScope $scope, final MedQRepository $repository, final Appointment $apt, final MutableState $scannedAppointment$delegate) {
                           BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                              int label;

                              public final Object invokeSuspend(Object $result) {
                                 Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure($result);
                                       MedQRepository var10000 = $repository;
                                       String var10001 = $apt.getId();
                                       AppointmentStatus var10002 = AppointmentStatus.CHECKED_IN;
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

                                 HospitalQrScannerScreenKt.HospitalQrScannerScreen$lambda$5($scannedAppointment$delegate, Appointment.copy$default($apt, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, AppointmentStatus.CHECKED_IN, (String)null, (double)0.0F, (String)null, (String)null, 253951, (Object)null));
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

                        private static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3(Function1 $onViewAppointment, Appointment $apt) {
                           $onViewAppointment.invoke($apt.getId());
                           return Unit.INSTANCE;
                        }
                     }, $composer, 54), $composer, 14352774, 24);
                  }

                  $composer.endReplaceGroup();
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

            private static final Unit invoke$lambda$8$lambda$2$lambda$1$lambda$0(CoroutineScope $scope, MedQRepository $repository, MutableState $scannedAppointment$delegate) {
               HospitalQrScannerScreenKt.HospitalQrScannerScreen$lookupBooking($scope, $repository, $scannedAppointment$delegate, "MQT25N110930");
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$8$lambda$7$lambda$4$lambda$3(MutableState $scanQuery$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               HospitalQrScannerScreenKt.HospitalQrScannerScreen$lambda$8($scanQuery$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$8$lambda$7$lambda$6$lambda$5(MutableState $scanQuery$delegate, CoroutineScope $scope, MedQRepository $repository, MutableState $scannedAppointment$delegate) {
               HospitalQrScannerScreenKt.HospitalQrScannerScreen$lookupBooking($scope, $repository, $scannedAppointment$delegate, HospitalQrScannerScreenKt.HospitalQrScannerScreen$lambda$7($scanQuery$delegate));
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 806879280, 445);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var68 = $composer.endRestartGroup();
      if (var68 != null) {
         var68.updateScope(HospitalQrScannerScreenKt::HospitalQrScannerScreen$lambda$12);
      }

   }

   private static final boolean HospitalQrScannerScreen$lambda$1(MutableState<Boolean> $hasCameraPermission$delegate) {
      State $this$getValue$iv = (State)$hasCameraPermission$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void HospitalQrScannerScreen$lambda$2(MutableState<Boolean> $hasCameraPermission$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $hasCameraPermission$delegate.setValue(value$iv);
   }

   private static final Appointment HospitalQrScannerScreen$lambda$4(MutableState<Appointment> $scannedAppointment$delegate) {
      State $this$getValue$iv = (State)$scannedAppointment$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Appointment)$this$getValue$iv.getValue();
   }

   private static final void HospitalQrScannerScreen$lambda$5(MutableState<Appointment> $scannedAppointment$delegate, Appointment var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $scannedAppointment$delegate.setValue(var1);
   }

   private static final String HospitalQrScannerScreen$lambda$7(MutableState<String> $scanQuery$delegate) {
      State $this$getValue$iv = (State)$scanQuery$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalQrScannerScreen$lambda$8(MutableState<String> $scanQuery$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $scanQuery$delegate.setValue(var1);
   }

   private static final Unit HospitalQrScannerScreen$lambda$10$lambda$9(MutableState $hasCameraPermission$delegate, boolean granted) {
      HospitalQrScannerScreen$lambda$2($hasCameraPermission$delegate, granted);
      return Unit.INSTANCE;
   }

   private static final void HospitalQrScannerScreen$lookupBooking(CoroutineScope scope, final MedQRepository $repository, final MutableState<Appointment> scannedAppointment$delegate, final String ref) {
      BuildersKt.launch$default(scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Appointment var7;
            label47: {
               label42: {
                  Object var3;
                  label43: {
                     var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           MedQRepository var6 = $repository;
                           String var10001 = StringsKt.trim((CharSequence)ref).toString();
                           Continuation var10002 = (Continuation)this;
                           this.label = 1;
                           var7 = (Appointment)var6.getAppointmentByReference(var10001, var10002);
                           if (var7 == var3) {
                              return var3;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           var7 = (Appointment)$result;
                           break;
                        case 2:
                           ResultKt.throwOnFailure($result);
                           var7 = (Appointment)$result;
                           break label43;
                        case 3:
                           ResultKt.throwOnFailure($result);
                           var7 = (Appointment)$result;
                           break label42;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var7 = var7;
                     if (var7 != null) {
                        break label47;
                     }

                     MedQRepository var8 = $repository;
                     String var10 = StringsKt.trim((CharSequence)ref).toString();
                     Continuation var11 = (Continuation)this;
                     this.label = 2;
                     var7 = (Appointment)var8.getAppointmentById(var10, var11);
                     if (var7 == var3) {
                        return var3;
                     }
                  }

                  var7 = var7;
                  if (var7 != null) {
                     break label47;
                  }

                  MedQRepository var9 = $repository;
                  Continuation var12 = (Continuation)this;
                  this.label = 3;
                  var7 = (Appointment)var9.getAppointmentByReference("MQT25N110930", var12);
                  if (var7 == var3) {
                     return var3;
                  }
               }

               var7 = var7;
            }

            Appointment apt = var7;
            HospitalQrScannerScreenKt.HospitalQrScannerScreen$lambda$5(scannedAppointment$delegate, apt);
            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, 3, (Object)null);
   }

   private static final Unit HospitalQrScannerScreen$lambda$12(MedQRepository $repository, Function0 $onBack, Function1 $onViewAppointment, int $$changed, Composer $composer, int $force) {
      HospitalQrScannerScreen($repository, $onBack, $onViewAppointment, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

