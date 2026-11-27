package com.medq.app.ui.screens.hospital;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import com.medq.app.R.drawable;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQButtonsKt;
import com.medq.app.ui.components.MedQTextFieldsKt;
import com.medq.app.ui.components.MedQTopBarsKt;
import com.medq.app.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "app_release", "name", "", "address", "phone", "hours", "facilities"}
)
@SourceDebugExtension({"SMAP\nHospitalDetailsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalDetailsScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalDetailsScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,107:1\n77#2:108\n1225#3,6:109\n1225#3,6:115\n1225#3,6:121\n1225#3,6:127\n1225#3,6:133\n81#4:139\n107#4,2:140\n81#4:142\n107#4,2:143\n81#4:145\n107#4,2:146\n81#4:148\n107#4,2:149\n81#4:151\n107#4,2:152\n*S KotlinDebug\n*F\n+ 1 HospitalDetailsScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalDetailsScreenKt\n*L\n32#1:108\n33#1:109,6\n34#1:115,6\n35#1:121,6\n36#1:127,6\n37#1:133,6\n33#1:139\n33#1:140,2\n34#1:142\n34#1:143,2\n35#1:145\n35#1:146,2\n36#1:148\n36#1:149,2\n37#1:151\n37#1:152,2\n*E\n"})
public final class HospitalDetailsScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalDetailsScreen(@NotNull MedQRepository repository, @NotNull final Function0<Unit> onBack, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      $composer = $composer.startRestartGroup(1265210967);
      int $dirty = $changed;
      if (($changed & 48) == 0) {
         $dirty = $changed | ($composer.changedInstance(onBack) ? 32 : 16);
      }

      if (($dirty & 17) == 16 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1265210967, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalDetailsScreen (HospitalDetailsScreen.kt:30)");
         }

         CompositionLocal this_$iv = (CompositionLocal)AndroidCompositionLocals_androidKt.getLocalContext();
         int $changed$iv = 0;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
         Object phone$delegate = $composer.consume(this_$iv);
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Context context = (Context)phone$delegate;
         $composer.startReplaceGroup(1527804528);
         boolean phone$delegate = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var12 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("HarborView Imaging Centre", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState address$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1527806962);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var32 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("12, Palm Grove Road, Mumbai", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1527809383);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var37 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("+91 22 4567 8900", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState hours$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1527811485);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var41 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("24 Hours (Round-the-clock Diagnostics)", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1527814465);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var44 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("1.5T High Field MRI, 64-Slice CT, Digital Radiography, Automated Pathology", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1653123565, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1653123565, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalDetailsScreen.<anonymous> (HospitalDetailsScreen.kt:40)");
                  }

                  MedQTopBarsKt.MedQTopBar("Hospital Details", onBack, (Function2)null, (Modifier)null, $composer, 6, 12);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(1950528936, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(1950528936, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalDetailsScreen.<anonymous> (HospitalDetailsScreen.kt:47)");
                  }

                  Modifier var10000 = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior)null, false, 14, (Object)null);
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 8;
                  $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  $i$f$getDp = 14;
                  int $i$f$getDp = 0;
                  Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  Context var8 = context;
                  Function0 var9 = onBack;
                  final MutableState var10 = address$delegate;
                  MutableState var11 = $this$cache$iv;
                  MutableState var12 = hours$delegate;
                  MutableState var13 = $this$cache$iv;
                  MutableState var14 = $this$cache$iv;
                  int $changed$iv = 48;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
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
                  ColumnScope var104 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var38 = 0;
                  Modifier var105 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  Shape var114 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  long var10002 = Color.Companion.getWhite-0d7_KjU();
                  $this$dp$iv = 1;
                  $i$f$getDp = 0;
                  SurfaceKt.Surface-T9BRK9s(var105, var114, var10002, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200()), (Function2)ComposableLambdaKt.rememberComposableLambda(869356985, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(869356985, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalDetailsScreen.<anonymous>.<anonymous>.<anonymous> (HospitalDetailsScreen.kt:61)");
                           }

                           Modifier var10000 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 16;
                           int $i$f$getDp = 0;
                           Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                           MutableState var6 = var10;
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
                           int var27 = 6 | 112 & $changed$iv >> 6;
                           ColumnScope var44 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                           int var30 = 0;
                           Painter var45 = PainterResources_androidKt.painterResource(drawable.ic_hospital_building, $composer, 0);
                           String var10001 = HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$1(var6);
                           Modifier var10002 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 100;
                           int $i$f$getDp = 0;
                           ImageKt.Image(var45, var10001, SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), (Alignment)null, (ContentScale)null, 0.0F, (ColorFilter)null, $composer, 384, 120);
                           Modifier var46 = (Modifier)Modifier.Companion;
                           $this$dp$iv = 10;
                           $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.height-3ABfNKs(var46, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           String var40 = HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$1(var6);
                           TextStyle var43 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                           long var33 = ColorKt.getSlate900();
                           TextKt.Text--4IGK_g(var40, (Modifier)null, var33, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var43, $composer, 0, 0, 65530);
                           TextStyle var41 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                           long var35 = ColorKt.getBlueAccent();
                           TextKt.Text--4IGK_g("Accreditation: NABL & ISO 15189 Certified", (Modifier)null, var35, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var41, $composer, 6, 0, 65530);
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
                  TextStyle $this$dp$ivxxxxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var41 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g("Facility Information", (Modifier)null, var41, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$ivxxxxx, $composer, 6, 0, 65530);
                  String var106 = HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$1(var10);
                  $composer.startReplaceGroup(461304387);
                  boolean invalid$iv = false;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var46 = 0;
                  Object var116;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var47 = var106;
                     int var48 = 0;
                     Function1 var115 = <undefinedtype>::invoke$lambda$12$lambda$1$lambda$0;
                     var106 = var47;
                     Object value$iv = var115;
                     $composer.updateRememberedValue(value$iv);
                     var116 = value$iv;
                  } else {
                     var116 = it$iv;
                  }

                  Function1 $this$dp$ivxxxxxx = (Function1)var116;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var106, $this$dp$ivxxxxxx, (Modifier)null, "Hospital / Diagnostic Center Name", (String)null, (ImageVector)null, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 3120, 0, 4084);
                  var106 = HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$4(var11);
                  $composer.startReplaceGroup(461308198);
                  invalid$iv = false;
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var46 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var89 = var106;
                     int var94 = 0;
                     Function1 var117 = <undefinedtype>::invoke$lambda$12$lambda$3$lambda$2;
                     var106 = var89;
                     Object value$iv = var117;
                     $composer.updateRememberedValue(value$iv);
                     var116 = value$iv;
                  } else {
                     var116 = it$iv;
                  }

                  $this$dp$ivxxxxxx = (Function1)var116;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var106, $this$dp$ivxxxxxx, (Modifier)null, "Address", (String)null, (ImageVector)null, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 3120, 0, 4084);
                  var106 = HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$7(var12);
                  $composer.startReplaceGroup(461311204);
                  invalid$iv = false;
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var46 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var90 = var106;
                     int var95 = 0;
                     Function1 var119 = <undefinedtype>::invoke$lambda$12$lambda$5$lambda$4;
                     var106 = var90;
                     Object value$iv = var119;
                     $composer.updateRememberedValue(value$iv);
                     var116 = value$iv;
                  } else {
                     var116 = it$iv;
                  }

                  $this$dp$ivxxxxxx = (Function1)var116;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var106, $this$dp$ivxxxxxx, (Modifier)null, "Contact Phone", (String)null, (ImageVector)null, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 3120, 0, 4084);
                  var106 = HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$10(var13);
                  $composer.startReplaceGroup(461314340);
                  invalid$iv = false;
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var46 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var91 = var106;
                     int var96 = 0;
                     Function1 var121 = <undefinedtype>::invoke$lambda$12$lambda$7$lambda$6;
                     var106 = var91;
                     Object value$iv = var121;
                     $composer.updateRememberedValue(value$iv);
                     var116 = value$iv;
                  } else {
                     var116 = it$iv;
                  }

                  $this$dp$ivxxxxxx = (Function1)var116;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var106, $this$dp$ivxxxxxx, (Modifier)null, "Operating Hours", (String)null, (ImageVector)null, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 3120, 0, 4084);
                  var106 = HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$13(var14);
                  $composer.startReplaceGroup(461317705);
                  invalid$iv = false;
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var46 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var92 = var106;
                     int var97 = 0;
                     Function1 var123 = <undefinedtype>::invoke$lambda$12$lambda$9$lambda$8;
                     var106 = var92;
                     Object value$iv = var123;
                     $composer.updateRememberedValue(value$iv);
                     var116 = value$iv;
                  } else {
                     var116 = it$iv;
                  }

                  $this$dp$ivxxxxxx = (Function1)var116;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var106, $this$dp$ivxxxxxx, (Modifier)null, "Available Facilities", (String)null, (ImageVector)null, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 805309488, 0, 3572);
                  Modifier var111 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var111, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String var112 = "Save Hospital Details";
                  $composer.startReplaceGroup(461325334);
                  invalid$iv = $composer.changedInstance(var8) | $composer.changed(var9);
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var46 = 0;
                  if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                     var116 = it$iv;
                  } else {
                     String var93 = "Save Hospital Details";
                     int var98 = 0;
                     Function0 var125 = <undefinedtype>::invoke$lambda$12$lambda$11$lambda$10;
                     var112 = var93;
                     Object value$iv = var125;
                     $composer.updateRememberedValue(value$iv);
                     var116 = value$iv;
                  }

                  Function0 var64 = (Function0)var116;
                  $composer.endReplaceGroup();
                  MedQButtonsKt.MedQPrimaryButton-SxpAMN0(var112, var64, (Modifier)null, false, false, (ImageVector)null, 0L, 0L, $composer, 6, 252);
                  Modifier var113 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var113, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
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

            private static final Unit invoke$lambda$12$lambda$1$lambda$0(MutableState $name$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$2($name$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$12$lambda$3$lambda$2(MutableState $address$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$5($address$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$12$lambda$5$lambda$4(MutableState $phone$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$8($phone$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$12$lambda$7$lambda$6(MutableState $hours$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$11($hours$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$12$lambda$9$lambda$8(MutableState $facilities$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               HospitalDetailsScreenKt.HospitalDetailsScreen$lambda$14($facilities$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$12$lambda$11$lambda$10(Context $context, Function0 $onBack) {
               Toast.makeText($context, (CharSequence)"Hospital details updated successfully", 0).show();
               $onBack.invoke();
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 805306416, 445);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var50 = $composer.endRestartGroup();
      if (var50 != null) {
         var50.updateScope(HospitalDetailsScreenKt::HospitalDetailsScreen$lambda$15);
      }

   }

   private static final String HospitalDetailsScreen$lambda$1(MutableState<String> $name$delegate) {
      State $this$getValue$iv = (State)$name$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalDetailsScreen$lambda$2(MutableState<String> $name$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $name$delegate.setValue(var1);
   }

   private static final String HospitalDetailsScreen$lambda$4(MutableState<String> $address$delegate) {
      State $this$getValue$iv = (State)$address$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalDetailsScreen$lambda$5(MutableState<String> $address$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $address$delegate.setValue(var1);
   }

   private static final String HospitalDetailsScreen$lambda$7(MutableState<String> $phone$delegate) {
      State $this$getValue$iv = (State)$phone$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalDetailsScreen$lambda$8(MutableState<String> $phone$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $phone$delegate.setValue(var1);
   }

   private static final String HospitalDetailsScreen$lambda$10(MutableState<String> $hours$delegate) {
      State $this$getValue$iv = (State)$hours$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalDetailsScreen$lambda$11(MutableState<String> $hours$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $hours$delegate.setValue(var1);
   }

   private static final String HospitalDetailsScreen$lambda$13(MutableState<String> $facilities$delegate) {
      State $this$getValue$iv = (State)$facilities$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalDetailsScreen$lambda$14(MutableState<String> $facilities$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $facilities$delegate.setValue(var1);
   }

   private static final Unit HospitalDetailsScreen$lambda$15(MedQRepository $repository, Function0 $onBack, int $$changed, Composer $composer, int $force) {
      HospitalDetailsScreen($repository, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

