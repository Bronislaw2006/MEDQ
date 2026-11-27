package com.medq.app.ui.screens.hospital;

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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.automirrored.filled.ExitToAppKt;
import androidx.compose.material.icons.filled.BarChartKt;
import androidx.compose.material.icons.filled.DomainKt;
import androidx.compose.material.icons.filled.HelpKt;
import androidx.compose.material.icons.filled.InventoryKt;
import androidx.compose.material.icons.filled.LocalHospitalKt;
import androidx.compose.material.icons.filled.PeopleAltKt;
import androidx.compose.material.icons.filled.QrCodeScannerKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.material3.DividerKt;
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
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import com.medq.app.data.local.DataStoreManager;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQBottomNavKt;
import com.medq.app.ui.components.MedQCardsKt;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "app_release"}
)
@SourceDebugExtension({"SMAP\nHospitalMoreScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalMoreScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalMoreScreenKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,164:1\n481#2:165\n480#2,4:166\n484#2,2:173\n488#2:179\n1225#3,3:170\n1228#3,3:176\n480#4:175\n*S KotlinDebug\n*F\n+ 1 HospitalMoreScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalMoreScreenKt\n*L\n40#1:165\n40#1:166,4\n40#1:173,2\n40#1:179\n40#1:170,3\n40#1:176,3\n40#1:175\n*E\n"})
public final class HospitalMoreScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalMoreScreen(@NotNull final MedQRepository repository, @NotNull final Function1<? super String, Unit> onNavigate, @NotNull final Function0<Unit> onLogout, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
      Intrinsics.checkNotNullParameter(onLogout, "onLogout");
      $composer = $composer.startRestartGroup(1265395902);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ((($changed & 8) == 0 ? $composer.changed(repository) : $composer.changedInstance(repository)) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onNavigate) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onLogout) ? 256 : 128;
      }

      if (($dirty & 147) == 146 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1265395902, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalMoreScreen (HospitalMoreScreen.kt:38)");
         }

         boolean var7 = false;
         int $i$f$rememberCoroutineScope = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = false;
         int $i$f$cache = 0;
         Object it$iv$iv = $composer.rememberedValue();
         int var14 = 0;
         Object var10000;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var15 = 0;
            int var16 = 0;
            CoroutineScope var19 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)EmptyCoroutineContext.INSTANCE, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var19);
            $composer.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final CoroutineScope wrapper$iv = wrapper$iv.getCoroutineScope();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-859782119, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-859782119, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalMoreScreen.<anonymous> (HospitalMoreScreen.kt:43)");
                  }

                  MedQBottomNavKt.MedQBottomNavBar(MedQBottomNavKt.getHospitalNavItems(), "hospital_more", onNavigate, (Modifier)null, $composer, 48, 8);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(420706191, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(420706191, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalMoreScreen.<anonymous> (HospitalMoreScreen.kt:51)");
                  }

                  Modifier var10000 = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior)null, false, 14, (Object)null);
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  final Function1 var8 = onNavigate;
                  final CoroutineScope var9 = wrapper$iv;
                  final MedQRepository var10 = repository;
                  final Function0 var11 = onLogout;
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
                  ColumnScope var111 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var35 = 0;
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                  int $changed$iv = 384;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  int $changed$iv$ivx = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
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
                  int var51 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var53 = 0;
                  int var55 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var56 = 14 & $changed$iv$iv$ivx >> 6;
                  int var58 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var59 = 6 | 112 & $changed$iv >> 6;
                  RowScope var112 = (RowScope)RowScopeInstance.INSTANCE;
                  int var62 = 0;
                  Painter var113 = PainterResources_androidKt.painterResource(drawable.ic_medq_logo, $composer, 0);
                  Modifier var10002 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 36;
                  int $i$f$getDp = 0;
                  ImageKt.Image(var113, (String)null, SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), (Alignment)null, (ContentScale)null, 0.0F, (ColorFilter)null, $composer, 432, 120);
                  Modifier var114 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var114, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  byte $changed$ivxx = 0;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3);
                  int $changed$iv$ivxx = 112 & $changed$ivxx << 3;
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
                  int var78 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var80 = 0;
                  int var82 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var83 = 14 & $changed$iv$iv$ivxx >> 6;
                  int var85 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var86 = 6 | 112 & $changed$ivxx >> 6;
                  ColumnScope var115 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var89 = 0;
                  TextStyle var90 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var91 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g("More", (Modifier)null, var91, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var90, $composer, 6, 0, 65530);
                  var90 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                  var91 = ColorKt.getSlate500();
                  TextKt.Text--4IGK_g("Manage your hospital operations", (Modifier)null, var91, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var90, $composer, 6, 0, 65530);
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
                  Modifier var116 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 18;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var116, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var116 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $this$dp$iv = 18;
                  $i$f$getDp = 0;
                  Shape var119 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  long var120 = Color.Companion.getWhite-0d7_KjU();
                  $this$dp$iv = 1;
                  $i$f$getDp = 0;
                  SurfaceKt.Surface-T9BRK9s(var116, var119, var120, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200()), (Function2)ComposableLambdaKt.rememberComposableLambda(826386208, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(826386208, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalMoreScreen.<anonymous>.<anonymous>.<anonymous> (HospitalMoreScreen.kt:89)");
                           }

                           Function1 var6 = var8;
                           CoroutineScope var7 = var9;
                           MedQRepository var8x = var10;
                           Function0 var9x = var11;
                           int $changed$iv = 0;
                           int $i$f$Column = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                           Modifier modifier$iv = (Modifier)Modifier.Companion;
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
                           int var22 = 0;
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                           Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                           int var24 = 0;
                           int var26 = 0;
                           if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                              $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                              $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                           }

                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                           int var27 = 14 & $changed$iv$iv$iv >> 6;
                           int var29 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                           int var30 = 6 | 112 & $changed$iv >> 6;
                           ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                           int var33 = 0;
                           ImageVector var146 = LocalHospitalKt.getLocalHospital(Filled.INSTANCE);
                           String var10001 = "Hospital Details";
                           String var10002 = "View and edit hospital information";
                           long var10003 = 0L;
                           long var10004 = 0L;
                           $composer.startReplaceGroup(-32727499);
                           boolean invalid$iv = $composer.changed(var6);
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var38 = 0;
                           Object var10005;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var10005 = it$iv;
                           } else {
                              long var39 = 0L;
                              long var41 = 0L;
                              String var43 = "View and edit hospital information";
                              String var44 = "Hospital Details";
                              ImageVector var45 = var146;
                              int var46 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$18$lambda$1$lambda$0;
                              var146 = var45;
                              var10001 = var44;
                              var10002 = var43;
                              var10003 = var41;
                              var10004 = var39;
                              $composer.updateRememberedValue(value$iv);
                              var10005 = value$iv;
                           }

                           Function0 var49 = (Function0)var10005;
                           $composer.endReplaceGroup();
                           MedQCardsKt.ProfileMenuItem-jB83MbM(var146, var10001, var10002, var10003, var10004, var49, $composer, 432, 24);
                           DividerKt.HorizontalDivider-9IZ8Weo((Modifier)null, 0.0F, ColorKt.getSlate100(), $composer, 0, 3);
                           var146 = DomainKt.getDomain(Filled.INSTANCE);
                           var10001 = "Department Management";
                           var10002 = "Manage departments and services";
                           var10003 = 0L;
                           var10004 = 0L;
                           $composer.startReplaceGroup(-32715879);
                           invalid$iv = $composer.changed(var6);
                           $i$f$cache = 0;
                           it$iv = $composer.rememberedValue();
                           var38 = 0;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var10005 = it$iv;
                           } else {
                              long var82 = 0L;
                              long var90 = 0L;
                              String var98 = "Manage departments and services";
                              String var106 = "Department Management";
                              ImageVector var114 = var146;
                              int var122 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$18$lambda$3$lambda$2;
                              var146 = var114;
                              var10001 = var106;
                              var10002 = var98;
                              var10003 = var90;
                              var10004 = var82;
                              $composer.updateRememberedValue(value$iv);
                              var10005 = value$iv;
                           }

                           var49 = (Function0)var10005;
                           $composer.endReplaceGroup();
                           MedQCardsKt.ProfileMenuItem-jB83MbM(var146, var10001, var10002, var10003, var10004, var49, $composer, 432, 24);
                           DividerKt.HorizontalDivider-9IZ8Weo((Modifier)null, 0.0F, ColorKt.getSlate100(), $composer, 0, 3);
                           var146 = PeopleAltKt.getPeopleAlt(Filled.INSTANCE);
                           var10001 = "Staff Management";
                           var10002 = "Manage doctors, technicians and staff";
                           var10003 = 0L;
                           var10004 = 0L;
                           $composer.startReplaceGroup(-32704013);
                           invalid$iv = $composer.changed(var6);
                           $i$f$cache = 0;
                           it$iv = $composer.rememberedValue();
                           var38 = 0;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var10005 = it$iv;
                           } else {
                              long var83 = 0L;
                              long var91 = 0L;
                              String var99 = "Manage doctors, technicians and staff";
                              String var107 = "Staff Management";
                              ImageVector var115 = var146;
                              int var123 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$18$lambda$5$lambda$4;
                              var146 = var115;
                              var10001 = var107;
                              var10002 = var99;
                              var10003 = var91;
                              var10004 = var83;
                              $composer.updateRememberedValue(value$iv);
                              var10005 = value$iv;
                           }

                           var49 = (Function0)var10005;
                           $composer.endReplaceGroup();
                           MedQCardsKt.ProfileMenuItem-jB83MbM(var146, var10001, var10002, var10003, var10004, var49, $composer, 432, 24);
                           DividerKt.HorizontalDivider-9IZ8Weo((Modifier)null, 0.0F, ColorKt.getSlate100(), $composer, 0, 3);
                           var146 = InventoryKt.getInventory(Filled.INSTANCE);
                           var10001 = "Inventory";
                           var10002 = "Manage medical supplies and equipment";
                           var10003 = 0L;
                           var10004 = 0L;
                           $composer.startReplaceGroup(-32692553);
                           invalid$iv = $composer.changed(var6);
                           $i$f$cache = 0;
                           it$iv = $composer.rememberedValue();
                           var38 = 0;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var10005 = it$iv;
                           } else {
                              long var84 = 0L;
                              long var92 = 0L;
                              String var100 = "Manage medical supplies and equipment";
                              String var108 = "Inventory";
                              ImageVector var116 = var146;
                              int var124 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$18$lambda$7$lambda$6;
                              var146 = var116;
                              var10001 = var108;
                              var10002 = var100;
                              var10003 = var92;
                              var10004 = var84;
                              $composer.updateRememberedValue(value$iv);
                              var10005 = value$iv;
                           }

                           var49 = (Function0)var10005;
                           $composer.endReplaceGroup();
                           MedQCardsKt.ProfileMenuItem-jB83MbM(var146, var10001, var10002, var10003, var10004, var49, $composer, 432, 24);
                           DividerKt.HorizontalDivider-9IZ8Weo((Modifier)null, 0.0F, ColorKt.getSlate100(), $composer, 0, 3);
                           var146 = BarChartKt.getBarChart(Filled.INSTANCE);
                           var10001 = "Reports & Analytics";
                           var10002 = "View reports and hospital statistics";
                           var10003 = 0L;
                           var10004 = 0L;
                           $composer.startReplaceGroup(-32680713);
                           invalid$iv = $composer.changed(var6);
                           $i$f$cache = 0;
                           it$iv = $composer.rememberedValue();
                           var38 = 0;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var10005 = it$iv;
                           } else {
                              long var85 = 0L;
                              long var93 = 0L;
                              String var101 = "View reports and hospital statistics";
                              String var109 = "Reports & Analytics";
                              ImageVector var117 = var146;
                              int var125 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$18$lambda$9$lambda$8;
                              var146 = var117;
                              var10001 = var109;
                              var10002 = var101;
                              var10003 = var93;
                              var10004 = var85;
                              $composer.updateRememberedValue(value$iv);
                              var10005 = value$iv;
                           }

                           var49 = (Function0)var10005;
                           $composer.endReplaceGroup();
                           MedQCardsKt.ProfileMenuItem-jB83MbM(var146, var10001, var10002, var10003, var10004, var49, $composer, 432, 24);
                           DividerKt.HorizontalDivider-9IZ8Weo((Modifier)null, 0.0F, ColorKt.getSlate100(), $composer, 0, 3);
                           var146 = QrCodeScannerKt.getQrCodeScanner(Filled.INSTANCE);
                           var10001 = "Patient QR Scanner";
                           var10002 = "Check-in patients by scanning appointment tickets";
                           var10003 = 0L;
                           var10004 = 0L;
                           $composer.startReplaceGroup(-32668328);
                           invalid$iv = $composer.changed(var6);
                           $i$f$cache = 0;
                           it$iv = $composer.rememberedValue();
                           var38 = 0;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var10005 = it$iv;
                           } else {
                              long var86 = 0L;
                              long var94 = 0L;
                              String var102 = "Check-in patients by scanning appointment tickets";
                              String var110 = "Patient QR Scanner";
                              ImageVector var118 = var146;
                              int var126 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$18$lambda$11$lambda$10;
                              var146 = var118;
                              var10001 = var110;
                              var10002 = var102;
                              var10003 = var94;
                              var10004 = var86;
                              $composer.updateRememberedValue(value$iv);
                              var10005 = value$iv;
                           }

                           var49 = (Function0)var10005;
                           $composer.endReplaceGroup();
                           MedQCardsKt.ProfileMenuItem-jB83MbM(var146, var10001, var10002, var10003, var10004, var49, $composer, 432, 24);
                           DividerKt.HorizontalDivider-9IZ8Weo((Modifier)null, 0.0F, ColorKt.getSlate100(), $composer, 0, 3);
                           var146 = SettingsKt.getSettings(Filled.INSTANCE);
                           var10001 = "Settings";
                           Object var168 = null;
                           var10003 = 0L;
                           var10004 = 0L;
                           $composer.startReplaceGroup(-32659211);
                           invalid$iv = $composer.changed(var6);
                           $i$f$cache = 0;
                           it$iv = $composer.rememberedValue();
                           var38 = 0;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var10005 = it$iv;
                           } else {
                              long var87 = 0L;
                              long var95 = 0L;
                              Object var103 = null;
                              String var111 = "Settings";
                              ImageVector var119 = var146;
                              int var127 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$18$lambda$13$lambda$12;
                              var146 = var119;
                              var10001 = var111;
                              var168 = var103;
                              var10003 = var95;
                              var10004 = var87;
                              $composer.updateRememberedValue(value$iv);
                              var10005 = value$iv;
                           }

                           var49 = (Function0)var10005;
                           $composer.endReplaceGroup();
                           MedQCardsKt.ProfileMenuItem-jB83MbM(var146, var10001, (String)var168, var10003, var10004, var49, $composer, 48, 28);
                           DividerKt.HorizontalDivider-9IZ8Weo((Modifier)null, 0.0F, ColorKt.getSlate100(), $composer, 0, 3);
                           var146 = HelpKt.getHelp(Filled.INSTANCE);
                           var10001 = "Help & Support";
                           var168 = null;
                           var10003 = 0L;
                           var10004 = 0L;
                           $composer.startReplaceGroup(-32650127);
                           invalid$iv = $composer.changed(var6);
                           $i$f$cache = 0;
                           it$iv = $composer.rememberedValue();
                           var38 = 0;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var10005 = it$iv;
                           } else {
                              long var88 = 0L;
                              long var96 = 0L;
                              Object var104 = null;
                              String var112 = "Help & Support";
                              ImageVector var120 = var146;
                              int var128 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$18$lambda$15$lambda$14;
                              var146 = var120;
                              var10001 = var112;
                              var168 = var104;
                              var10003 = var96;
                              var10004 = var88;
                              $composer.updateRememberedValue(value$iv);
                              var10005 = value$iv;
                           }

                           var49 = (Function0)var10005;
                           $composer.endReplaceGroup();
                           MedQCardsKt.ProfileMenuItem-jB83MbM(var146, var10001, (String)var168, var10003, var10004, var49, $composer, 48, 28);
                           DividerKt.HorizontalDivider-9IZ8Weo((Modifier)null, 0.0F, ColorKt.getSlate100(), $composer, 0, 3);
                           var146 = ExitToAppKt.getExitToApp(androidx.compose.material.icons.Icons.AutoMirrored.Filled.INSTANCE);
                           var10001 = "Logout";
                           var168 = null;
                           var10003 = ColorKt.getDangerRed();
                           var10004 = ColorKt.getDangerRed();
                           $composer.startReplaceGroup(-32637686);
                           invalid$iv = $composer.changedInstance(var7) | $composer.changedInstance(var8x) | $composer.changed(var9x);
                           $i$f$cache = 0;
                           it$iv = $composer.rememberedValue();
                           var38 = 0;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var10005 = it$iv;
                           } else {
                              long var89 = var10004;
                              long var97 = var10003;
                              Object var105 = null;
                              String var113 = "Logout";
                              ImageVector var121 = var146;
                              int var129 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$18$lambda$17$lambda$16;
                              var146 = var121;
                              var10001 = var113;
                              var168 = var105;
                              var10003 = var97;
                              var10004 = var89;
                              $composer.updateRememberedValue(value$iv);
                              var10005 = value$iv;
                           }

                           var49 = (Function0)var10005;
                           $composer.endReplaceGroup();
                           MedQCardsKt.ProfileMenuItem-jB83MbM(var146, var10001, (String)var168, var10003, var10004, var49, $composer, 48, 4);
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

                     private static final Unit invoke$lambda$18$lambda$1$lambda$0(Function1 $onNavigate) {
                        $onNavigate.invoke("hospital_details");
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$18$lambda$3$lambda$2(Function1 $onNavigate) {
                        $onNavigate.invoke("hospital_departments");
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$18$lambda$5$lambda$4(Function1 $onNavigate) {
                        $onNavigate.invoke("hospital_staff");
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$18$lambda$7$lambda$6(Function1 $onNavigate) {
                        $onNavigate.invoke("hospital_inventory");
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$18$lambda$9$lambda$8(Function1 $onNavigate) {
                        $onNavigate.invoke("hospital_analytics");
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$18$lambda$11$lambda$10(Function1 $onNavigate) {
                        $onNavigate.invoke("hospital_qr_scanner");
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$18$lambda$13$lambda$12(Function1 $onNavigate) {
                        $onNavigate.invoke("patient_settings");
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$18$lambda$15$lambda$14(Function1 $onNavigate) {
                        $onNavigate.invoke("help_support");
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$18$lambda$17$lambda$16(CoroutineScope $scope, final MedQRepository $repository, final Function0 $onLogout) {
                        BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                           int label;

                           public final Object invokeSuspend(Object $result) {
                              Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    DataStoreManager var10000 = $repository.getDataStore();
                                    Continuation var10001 = (Continuation)this;
                                    this.label = 1;
                                    if (var10000.clearUserSession(var10001) == var2) {
                                       return var2;
                                    }
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    break;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              $onLogout.invoke();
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
                  }, $composer, 54), $composer, 12583302, 56);
                  var116 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var116, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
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
         }, $composer, 54), $composer, 805306752, 443);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var23 = $composer.endRestartGroup();
      if (var23 != null) {
         var23.updateScope(HospitalMoreScreenKt::HospitalMoreScreen$lambda$0);
      }

   }

   private static final Unit HospitalMoreScreen$lambda$0(MedQRepository $repository, Function1 $onNavigate, Function0 $onLogout, int $$changed, Composer $composer, int $force) {
      HospitalMoreScreen($repository, $onNavigate, $onLogout, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

