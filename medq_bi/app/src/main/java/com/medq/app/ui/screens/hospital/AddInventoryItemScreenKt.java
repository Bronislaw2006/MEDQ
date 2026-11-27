package com.medq.app.ui.screens.hospital;

import androidx.compose.foundation.BorderStrokeKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.SwitchKt;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.medq.app.data.model.InventoryItem;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQButtonsKt;
import com.medq.app.ui.components.MedQTextFieldsKt;
import com.medq.app.ui.components.MedQTopBarsKt;
import com.medq.app.ui.theme.ColorKt;
import java.util.UUID;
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

V", "app_release", "itemName", "", "category", "quantityStr", "unit", "reorderLevelStr", "isLowStockAlert", "", "notes", "isSaving"}
)
@SourceDebugExtension({"SMAP\nAddInventoryItemScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddInventoryItemScreen.kt\ncom/medq/app/ui/screens/hospital/AddInventoryItemScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,167:1\n1225#2,6:168\n1225#2,6:174\n1225#2,6:180\n1225#2,6:186\n1225#2,6:192\n1225#2,6:198\n1225#2,6:204\n1225#2,6:210\n1225#2,3:221\n1228#2,3:227\n481#3:216\n480#3,4:217\n484#3,2:224\n488#3:230\n480#4:226\n81#5:231\n107#5,2:232\n81#5:234\n107#5,2:235\n81#5:237\n107#5,2:238\n81#5:240\n107#5,2:241\n81#5:243\n107#5,2:244\n81#5:246\n107#5,2:247\n81#5:249\n107#5,2:250\n81#5:252\n107#5,2:253\n*S KotlinDebug\n*F\n+ 1 AddInventoryItemScreen.kt\ncom/medq/app/ui/screens/hospital/AddInventoryItemScreenKt\n*L\n30#1:168,6\n31#1:174,6\n32#1:180,6\n33#1:186,6\n34#1:192,6\n35#1:198,6\n36#1:204,6\n37#1:210,6\n38#1:221,3\n38#1:227,3\n38#1:216\n38#1:217,4\n38#1:224,2\n38#1:230\n38#1:226\n30#1:231\n30#1:232,2\n31#1:234\n31#1:235,2\n32#1:237\n32#1:238,2\n33#1:240\n33#1:241,2\n34#1:243\n34#1:244,2\n35#1:246\n35#1:247,2\n36#1:249\n36#1:250,2\n37#1:252\n37#1:253,2\n*E\n"})
public final class AddInventoryItemScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void AddInventoryItemScreen(@NotNull final MedQRepository repository, @NotNull final Function0<Unit> onBack, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      $composer = $composer.startRestartGroup(1906188491);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changedInstance(repository) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
      }

      if (($dirty & 19) == 18 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1906188491, $dirty, -1, "com.medq.app.ui.screens.hospital.AddInventoryItemScreen (AddInventoryItemScreen.kt:28)");
         }

         $composer.startReplaceGroup(1135285877);
         boolean quantityStr$delegate = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int isLowStockAlert$delegate = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int notes$delegate = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState itemName$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1135287552);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var40 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int isSaving$delegate = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("Consumables", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1135289653);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var46 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1135291194);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var52 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("units", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1135293239);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var57 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("10", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1135295191);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var63 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1135296821);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var68 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var18 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1135298488);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var71 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var19 = 0;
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
         boolean invalid$iv$iv = false;
         int $i$f$cache = 0;
         Object it$iv$iv = $composer.rememberedValue();
         int var22 = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var23 = 0;
            int var24 = 0;
            CoroutineScope var27 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)EmptyCoroutineContext.INSTANCE, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var27);
            $composer.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final CoroutineScope wrapper$iv = wrapper$iv.getCoroutineScope();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(2000347527, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(2000347527, $changed, -1, "com.medq.app.ui.screens.hospital.AddInventoryItemScreen.<anonymous> (AddInventoryItemScreen.kt:41)");
                  }

                  MedQTopBarsKt.MedQTopBar("Add Inventory Item", onBack, (Function2)null, (Modifier)null, $composer, 6, 12);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-928206884, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(-928206884, $dirty, -1, "com.medq.app.ui.screens.hospital.AddInventoryItemScreen.<anonymous> (AddInventoryItemScreen.kt:48)");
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
                  CoroutineScope var8 = wrapper$iv;
                  MedQRepository var9 = repository;
                  Function0 var10 = onBack;
                  MutableState var11 = itemName$delegate;
                  MutableState var12 = $this$cache$iv;
                  MutableState var13 = $this$cache$iv;
                  MutableState var14 = $this$cache$iv;
                  MutableState var15 = $this$cache$iv;
                  final MutableState var16 = $this$cache$iv;
                  MutableState var17 = $this$cache$iv;
                  MutableState var18 = $this$cache$iv;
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
                  int var31 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var33 = 0;
                  int var35 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var36 = 14 & $changed$iv$iv$iv >> 6;
                  int var38 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var39 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var150 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var42 = 0;
                  TextStyle var43 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var44 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g("Item Details", (Modifier)null, var44, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var43, $composer, 390, 0, 65530);
                  String var151 = AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$1(var11);
                  $composer.startReplaceGroup(530756933);
                  int $i$f$getDp = 0;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var50 = 0;
                  Object var162;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var51 = var151;
                     int var52 = 0;
                     Function1 var161 = <undefinedtype>::invoke$lambda$15$lambda$1$lambda$0;
                     var151 = var51;
                     Object value$iv = var161;
                     $composer.updateRememberedValue(value$iv);
                     var162 = value$iv;
                  } else {
                     var162 = it$iv;
                  }

                  Function1 var90 = (Function1)var162;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var151, var90, (Modifier)null, "Item Name *", "e.g. MRI Contrast Dye, Syringes", (ImageVector)null, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 27696, 0, 4068);
                  var151 = AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$4(var12);
                  $composer.startReplaceGroup(530764293);
                  $i$f$getDp = 0;
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var50 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var126 = var151;
                     int var129 = 0;
                     Function1 var163 = <undefinedtype>::invoke$lambda$15$lambda$3$lambda$2;
                     var151 = var126;
                     Object value$iv = var163;
                     $composer.updateRememberedValue(value$iv);
                     var162 = value$iv;
                  } else {
                     var162 = it$iv;
                  }

                  var90 = (Function1)var162;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var151, var90, (Modifier)null, "Category *", "Consumables, Equipment", (ImageVector)null, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 27696, 0, 4068);
                  Modifier $this$dp$ivxxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  Arrangement.Horizontal $this$cache$ivx = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  $i$f$cache = 54;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy($this$cache$ivx, verticalAlignment$iv, $composer, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
                  int $changed$iv$ivx = 112 & $i$f$cache << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$ivxxx);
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
                  int var61 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var63 = 0;
                  int var65 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var66 = 14 & $changed$iv$iv$ivx >> 6;
                  int var68 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var69 = 6 | 112 & $i$f$cache >> 6;
                  RowScope $this$invoke_u24lambda_u2415_u24lambda_u248 = (RowScope)RowScopeInstance.INSTANCE;
                  int var72 = 0;
                  String var73 = AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$7(var13);
                  Modifier var74 = RowScope.weight$default($this$invoke_u24lambda_u2415_u24lambda_u248, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  var151 = var73;
                  $composer.startReplaceGroup(512323783);
                  boolean invalid$ivxxxxxx = false;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var79 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     int var81 = 0;
                     Function1 var165 = <undefinedtype>::invoke$lambda$15$lambda$8$lambda$5$lambda$4;
                     var151 = var73;
                     Object value$iv = var165;
                     $composer.updateRememberedValue(value$iv);
                     var162 = value$iv;
                  } else {
                     var162 = it$iv;
                  }

                  Function1 var83 = (Function1)var162;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var151, var83, var74, "Quantity *", "50", (ImageVector)null, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 27696, 0, 4064);
                  var73 = AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$10(var14);
                  var74 = RowScope.weight$default($this$invoke_u24lambda_u2415_u24lambda_u248, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  var151 = var73;
                  $composer.startReplaceGroup(512332576);
                  invalid$ivxxxxxx = false;
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var79 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     int var147 = 0;
                     Function1 var167 = <undefinedtype>::invoke$lambda$15$lambda$8$lambda$7$lambda$6;
                     var151 = var73;
                     Object value$iv = var167;
                     $composer.updateRememberedValue(value$iv);
                     var162 = value$iv;
                  } else {
                     var162 = it$iv;
                  }

                  var83 = (Function1)var162;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var151, var83, var74, "Unit *", "units, vials", (ImageVector)null, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 27696, 0, 4064);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var151 = AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$13(var15);
                  $composer.startReplaceGroup(530793228);
                  boolean invalid$ivx = false;
                  $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var123 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var127 = var151;
                     $changed$iv$ivx = 0;
                     Function1 var169 = <undefinedtype>::invoke$lambda$15$lambda$10$lambda$9;
                     var151 = var127;
                     Object value$iv = var169;
                     $composer.updateRememberedValue(value$iv);
                     var162 = value$iv;
                  } else {
                     var162 = it$iv;
                  }

                  Function1 $this$dp$ivxxxx = (Function1)var162;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var151, $this$dp$ivxxxx, (Modifier)null, "Reorder Level *", "10", (ImageVector)null, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 27696, 0, 4068);
                  Modifier var156 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  Shape var171 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  long var10002 = Color.Companion.getWhite-0d7_KjU();
                  $this$dp$iv = 1;
                  $i$f$getDp = 0;
                  SurfaceKt.Surface-T9BRK9s(var156, var171, var10002, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200()), (Function2)ComposableLambdaKt.rememberComposableLambda(-552366163, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-552366163, $changed, -1, "com.medq.app.ui.screens.hospital.AddInventoryItemScreen.<anonymous>.<anonymous>.<anonymous> (AddInventoryItemScreen.kt:107)");
                           }

                           Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           int $this$dp$iv = 14;
                           int $i$f$getDp = 0;
                           Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                           Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                           MutableState var6 = var16;
                           int $changed$iv = 438;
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
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int var27 = 6 | 112 & $changed$iv >> 6;
                           RowScope var73 = (RowScope)RowScopeInstance.INSTANCE;
                           int var30 = 0;
                           int $i$f$cache = 0;
                           int $i$f$Column = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                           Modifier modifier$iv = (Modifier)Modifier.Companion;
                           Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                           Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                           MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
                           int $changed$iv$ivx = 112 & $i$f$cache << 3;
                           int $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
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
                           ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                           int var54 = 6 | 112 & $i$f$cache >> 6;
                           ColumnScope var74 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                           int var57 = 0;
                           FontWeight var58 = FontWeight.Companion.getBold();
                           long var59 = ColorKt.getSlate900();
                           TextKt.Text--4IGK_g("Low Stock Alert", (Modifier)null, var59, 0L, (FontStyle)null, var58, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 196998, 0, 131034);
                           TextStyle var71 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                           var59 = ColorKt.getSlate500();
                           TextKt.Text--4IGK_g("Get notified when stock falls below reorder level", (Modifier)null, var59, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var71, $composer, 390, 0, 65530);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           boolean var75 = AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$16(var6);
                           $composer.startReplaceGroup(1692380330);
                           boolean invalid$iv = false;
                           $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var69 = 0;
                           Object var10001;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              boolean var61 = var75;
                              $changed$iv$ivx = 0;
                              Function1 value$iv = <undefinedtype>::invoke$lambda$3$lambda$2$lambda$1;
                              var75 = var61;
                              $composer.updateRememberedValue(value$iv);
                              var10001 = value$iv;
                           } else {
                              var10001 = it$iv;
                           }

                           Function1 var67 = (Function1)var10001;
                           $composer.endReplaceGroup();
                           SwitchKt.Switch(var75, var67, (Modifier)null, (Function2)null, false, SwitchDefaults.INSTANCE.colors-V1nXRL4(Color.Companion.getWhite-0d7_KjU(), ColorKt.getBlueAccent(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 54, SwitchDefaults.$stable << 18, 65532), (MutableInteractionSource)null, $composer, 48, 92);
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

                     private static final Unit invoke$lambda$3$lambda$2$lambda$1(MutableState $isLowStockAlert$delegate, boolean it) {
                        AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$17($isLowStockAlert$delegate, it);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 14156166, 56);
                  String var157 = AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$19(var17);
                  $composer.startReplaceGroup(530837378);
                  invalid$ivx = false;
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var123 = 0;
                  Object var173;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var128 = var157;
                     $changed$iv$ivx = 0;
                     Function1 var172 = <undefinedtype>::invoke$lambda$15$lambda$12$lambda$11;
                     var157 = var128;
                     Object value$iv = var172;
                     $composer.updateRememberedValue(value$iv);
                     var173 = value$iv;
                  } else {
                     var173 = it$iv;
                  }

                  Function1 var96 = (Function1)var173;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var157, var96, (Modifier)null, "Notes (Optional)", "Add any additional details...", (ImageVector)null, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 805334064, 0, 3556);
                  Modifier var158 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var158, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String var98 = AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$22(var18) ? "Saving..." : "Save Item";
                  $i$f$getDp = !AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$22(var18);
                  String var159 = var98;
                  $composer.startReplaceGroup(530850756);
                  boolean invalid$ivxxx = $composer.changedInstance(var8) | $composer.changedInstance(var9) | $composer.changed(var10);
                  var123 = 0;
                  Object it$iv = $composer.rememberedValue();
                  $i$f$Layout = 0;
                  if (!invalid$ivxxx && it$iv != Composer.Companion.getEmpty()) {
                     var173 = it$iv;
                  } else {
                     compositeKeyHash$iv$iv = 0;
                     Function0 var174 = <undefinedtype>::invoke$lambda$15$lambda$14$lambda$13;
                     var159 = var98;
                     Object value$iv = var174;
                     $composer.updateRememberedValue(value$iv);
                     var173 = value$iv;
                  }

                  Function0 var111 = (Function0)var173;
                  $composer.endReplaceGroup();
                  MedQButtonsKt.MedQPrimaryButton-SxpAMN0(var159, var111, (Modifier)null, (boolean)$i$f$getDp, false, (ImageVector)null, 0L, 0L, $composer, 0, 244);
                  Modifier var160 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var160, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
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

            private static final Unit invoke$lambda$15$lambda$1$lambda$0(MutableState $itemName$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$2($itemName$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$15$lambda$3$lambda$2(MutableState $category$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$5($category$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$15$lambda$8$lambda$5$lambda$4(MutableState $quantityStr$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$8($quantityStr$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$15$lambda$8$lambda$7$lambda$6(MutableState $unit$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$11($unit$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$15$lambda$10$lambda$9(MutableState $reorderLevelStr$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$14($reorderLevelStr$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$15$lambda$12$lambda$11(MutableState $notes$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$20($notes$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$15$lambda$14$lambda$13(CoroutineScope $scope, final MutableState $itemName$delegate, final MutableState $isSaving$delegate, final MedQRepository $repository, final Function0 $onBack, final MutableState $quantityStr$delegate, final MutableState $reorderLevelStr$delegate, final MutableState $category$delegate, final MutableState $unit$delegate, final MutableState $isLowStockAlert$delegate, final MutableState $notes$delegate) {
               if (StringsKt.isBlank((CharSequence)AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$1($itemName$delegate))) {
                  return Unit.INSTANCE;
               } else {
                  AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$23($isSaving$delegate, true);
                  BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              Integer var10000 = StringsKt.toIntOrNull(AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$7($quantityStr$delegate));
                              int qty = var10000 != null ? var10000 : 10;
                              var10000 = StringsKt.toIntOrNull(AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$13($reorderLevelStr$delegate));
                              int reorder = var10000 != null ? var10000 : 5;
                              String var10002 = UUID.randomUUID().toString();
                              Intrinsics.checkNotNullExpressionValue(var10002, "toString(...)");
                              InventoryItem item = new InventoryItem("inv_" + StringsKt.take(var10002, 6), AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$1($itemName$delegate), AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$4($category$delegate), qty, AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$10($unit$delegate), reorder, AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$16($isLowStockAlert$delegate), AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$19($notes$delegate));
                              MedQRepository var7 = $repository;
                              Continuation var8 = (Continuation)this;
                              this.label = 1;
                              if (var7.addInventoryItem(item, var8) == var5) {
                                 return var5;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        AddInventoryItemScreenKt.AddInventoryItemScreen$lambda$23($isSaving$delegate, false);
                        $onBack.invoke();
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
            }
         }, $composer, 54), $composer, 806879280, 445);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var84 = $composer.endRestartGroup();
      if (var84 != null) {
         var84.updateScope(AddInventoryItemScreenKt::AddInventoryItemScreen$lambda$24);
      }

   }

   private static final String AddInventoryItemScreen$lambda$1(MutableState<String> $itemName$delegate) {
      State $this$getValue$iv = (State)$itemName$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddInventoryItemScreen$lambda$2(MutableState<String> $itemName$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $itemName$delegate.setValue(var1);
   }

   private static final String AddInventoryItemScreen$lambda$4(MutableState<String> $category$delegate) {
      State $this$getValue$iv = (State)$category$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddInventoryItemScreen$lambda$5(MutableState<String> $category$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $category$delegate.setValue(var1);
   }

   private static final String AddInventoryItemScreen$lambda$7(MutableState<String> $quantityStr$delegate) {
      State $this$getValue$iv = (State)$quantityStr$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddInventoryItemScreen$lambda$8(MutableState<String> $quantityStr$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $quantityStr$delegate.setValue(var1);
   }

   private static final String AddInventoryItemScreen$lambda$10(MutableState<String> $unit$delegate) {
      State $this$getValue$iv = (State)$unit$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddInventoryItemScreen$lambda$11(MutableState<String> $unit$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $unit$delegate.setValue(var1);
   }

   private static final String AddInventoryItemScreen$lambda$13(MutableState<String> $reorderLevelStr$delegate) {
      State $this$getValue$iv = (State)$reorderLevelStr$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddInventoryItemScreen$lambda$14(MutableState<String> $reorderLevelStr$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $reorderLevelStr$delegate.setValue(var1);
   }

   private static final boolean AddInventoryItemScreen$lambda$16(MutableState<Boolean> $isLowStockAlert$delegate) {
      State $this$getValue$iv = (State)$isLowStockAlert$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void AddInventoryItemScreen$lambda$17(MutableState<Boolean> $isLowStockAlert$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $isLowStockAlert$delegate.setValue(value$iv);
   }

   private static final String AddInventoryItemScreen$lambda$19(MutableState<String> $notes$delegate) {
      State $this$getValue$iv = (State)$notes$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddInventoryItemScreen$lambda$20(MutableState<String> $notes$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $notes$delegate.setValue(var1);
   }

   private static final boolean AddInventoryItemScreen$lambda$22(MutableState<Boolean> $isSaving$delegate) {
      State $this$getValue$iv = (State)$isSaving$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void AddInventoryItemScreen$lambda$23(MutableState<Boolean> $isSaving$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $isSaving$delegate.setValue(value$iv);
   }

   private static final Unit AddInventoryItemScreen$lambda$24(MedQRepository $repository, Function0 $onBack, int $$changed, Composer $composer, int $force) {
      AddInventoryItemScreen($repository, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

