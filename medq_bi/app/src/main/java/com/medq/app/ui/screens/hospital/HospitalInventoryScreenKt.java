package com.medq.app.ui.screens.hospital;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TabRowKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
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
import com.medq.app.data.model.StockStatus;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQBottomNavKt;
import com.medq.app.ui.components.MedQTextFieldsKt;
import com.medq.app.ui.theme.ColorKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007Â¢\u0006\u0002\u0010\u0007Â¨\u0006\bÂ²\u0006\u0010\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u008a\u0084\u0002Â²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002Â²\u0006\n\u0010\u000e\u001a\u00020\u0006X\u008a\u008e\u0002"},
   d2 = {"HospitalInventoryScreen", "", "repository", "Lcom/medq/app/data/repository/MedQRepository;", "onNavigate", "Lkotlin/Function1;", "", "(Lcom/medq/app/data/repository/MedQRepository;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "items", "", "Lcom/medq/app/data/model/InventoryItem;", "selectedTab", "", "searchQuery"}
)
@SourceDebugExtension({"SMAP\nHospitalInventoryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalInventoryScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalInventoryScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,206:1\n1225#2,6:207\n1225#2,6:213\n1225#2,3:224\n1228#2,3:230\n481#3:219\n480#3,4:220\n484#3,2:227\n488#3:233\n480#4:229\n774#5:234\n865#5,2:235\n81#6:237\n81#6:241\n107#6,2:242\n78#7:238\n111#7,2:239\n*S KotlinDebug\n*F\n+ 1 HospitalInventoryScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalInventoryScreenKt\n*L\n33#1:207,6\n34#1:213,6\n35#1:224,3\n35#1:230,3\n35#1:219\n35#1:220,4\n35#1:227,2\n35#1:233\n35#1:229\n39#1:234\n39#1:235,2\n32#1:237\n34#1:241\n34#1:242,2\n33#1:238\n33#1:239,2\n*E\n"})
public final class HospitalInventoryScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalInventoryScreen(@NotNull final MedQRepository repository, @NotNull final Function1<? super String, Unit> onNavigate, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
      $composer = $composer.startRestartGroup(856516580);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changedInstance(repository) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onNavigate) ? 32 : 16;
      }

      if (($dirty & 19) == 18 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(856516580, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalInventoryScreen (HospitalInventoryScreen.kt:30)");
         }

         State items$delegate = SnapshotStateKt.collectAsState(repository.getAllInventoryItems(), CollectionsKt.emptyList(), (CoroutineContext)null, $composer, 48, 2);
         $composer.startReplaceGroup(-1873283373);
         boolean var9 = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var12 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13 = 0;
            Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableIntState var7 = (MutableIntState)var10000;
         $composer.endReplaceGroup();
         final MutableIntState selectedTab$delegate = var7;
         $composer.startReplaceGroup(-1873279823);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var37 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState searchQuery$delegate = $this$cache$iv;
         $i$f$cache = 0;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = false;
         int $i$f$cache = 0;
         Object it$iv$iv = $composer.rememberedValue();
         int var17 = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var18 = 0;
            int var19 = 0;
            CoroutineScope var22 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)EmptyCoroutineContext.INSTANCE, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var22);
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
         String[] filtered = new String[]{"All", "Low Stock", "Consumables", "Equipment"};
         final List tabs = CollectionsKt.listOf(filtered);
         Iterable $this$filter$iv = (Iterable)HospitalInventoryScreen$lambda$0(items$delegate);
         int $i$f$filter = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         $i$f$cache = 0;

         for(Object element$iv$iv : $this$filter$iv) {
            InventoryItem item = (InventoryItem)element$iv$iv;
            int var46 = 0;
            boolean matchesSearch = StringsKt.isBlank((CharSequence)HospitalInventoryScreen$lambda$5(searchQuery$delegate)) || StringsKt.contains((CharSequence)item.getName(), (CharSequence)HospitalInventoryScreen$lambda$5(searchQuery$delegate), true) || StringsKt.contains((CharSequence)item.getCategory(), (CharSequence)HospitalInventoryScreen$lambda$5(searchQuery$delegate), true);
            boolean var51;
            switch (HospitalInventoryScreen$lambda$2(selectedTab$delegate)) {
               case 1 -> var51 = item.getStatus() == StockStatus.LOW_STOCK;
               case 2 -> var51 = StringsKt.equals(item.getCategory(), "Consumables", true);
               case 3 -> var51 = StringsKt.equals(item.getCategory(), "Equipment", true);
               default -> var51 = true;
            }

            boolean matchesTab = var51;
            if (matchesSearch && matchesTab) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         final List filtered = (List)destination$iv$iv;
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1149036960, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(1149036960, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalInventoryScreen.<anonymous> (HospitalInventoryScreen.kt:51)");
                  }

                  Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                  Function1 var6 = onNavigate;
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
                  RowScope var86 = (RowScope)RowScopeInstance.INSTANCE;
                  int var30 = 0;
                  int $this$dp$iv = 0;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $this$dp$iv >> 3 | 112 & $this$dp$iv >> 3);
                  int $changed$iv$ivx = 112 & $this$dp$iv << 3;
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
                  int var54 = 6 | 112 & $this$dp$iv >> 6;
                  ColumnScope var87 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var57 = 0;
                  TextStyle var58 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var59 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g("Inventory", (Modifier)null, var59, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var58, $composer, 390, 0, 65530);
                  var58 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                  var59 = ColorKt.getSlate500();
                  TextKt.Text--4IGK_g("Manage hospital inventory and supplies", (Modifier)null, var59, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var58, $composer, 390, 0, 65530);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  RoundedCornerShape var72 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  ButtonColors var74 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, 6 | ButtonDefaults.$stable << 12, 14);
                  $this$dp$iv = 12;
                  $i$f$Column = 0;
                  float var88 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 0;
                  $i$f$Column = 0;
                  PaddingValues var76 = PaddingKt.PaddingValues-YgX7TsA(var88, Dp.constructor-impl((float)$this$dp$iv));
                  Modifier var89 = (Modifier)Modifier.Companion;
                  $i$f$Column = 36;
                  int $i$f$getDp = 0;
                  Modifier var67 = SizeKt.height-3ABfNKs(var89, Dp.constructor-impl((float)$i$f$Column));
                  $composer.startReplaceGroup(898003124);
                  $changed$iv$ivx = $composer.changed(var6);
                  $i$f$Layout = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var81 = 0;
                  Object var90;
                  if (!$changed$iv$ivx && it$iv != Composer.Companion.getEmpty()) {
                     var90 = it$iv;
                  } else {
                     int var82 = 0;
                     Object value$iv = <undefinedtype>::invoke$lambda$3$lambda$2$lambda$1;
                     $composer.updateRememberedValue(value$iv);
                     var90 = value$iv;
                  }

                  Function0 var71 = (Function0)var90;
                  $composer.endReplaceGroup();
                  ButtonKt.Button(var71, var67, false, (Shape)var72, var74, (ButtonElevation)null, (BorderStroke)null, var76, (MutableInteractionSource)null, ComposableSingletons$HospitalInventoryScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 817889328, 356);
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

            private static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 $onNavigate) {
               $onNavigate.invoke("add_inventory_item");
               return Unit.INSTANCE;
            }
         }, $composer, 54), (Function2)ComposableLambdaKt.rememberComposableLambda(-1268661441, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1268661441, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalInventoryScreen.<anonymous> (HospitalInventoryScreen.kt:85)");
                  }

                  MedQBottomNavKt.MedQBottomNavBar(MedQBottomNavKt.getHospitalNavItems(), "hospital_inventory", onNavigate, (Modifier)null, $composer, 48, 8);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(11826869, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(11826869, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalInventoryScreen.<anonymous> (HospitalInventoryScreen.kt:93)");
                  }

                  Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues);
                  List var8 = filtered;
                  CoroutineScope var9 = scope;
                  MedQRepository var10 = repository;
                  MutableState var11 = searchQuery$delegate;
                  final MutableIntState var12 = selectedTab$delegate;
                  final List var13 = tabs;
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
                  int var26 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var28 = 0;
                  int var30x = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var31 = 14 & $changed$iv$iv$iv >> 6;
                  int var33 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var34 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var37 = 0;
                  Modifier var103 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  Modifier modifier$ivx = PaddingKt.padding-VpY3zN4(var103, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  int $changed$iv = 6;
                  int $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                  Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                  boolean propagateMinConstraints$iv = false;
                  MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
                  int $changed$iv$ivx = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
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
                  int var53 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var55 = 0;
                  int var57 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var58 = 14 & $changed$iv$iv$ivx >> 6;
                  int var60 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int var61 = 6 | 112 & $changed$iv >> 6;
                  BoxScope var104 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var64 = 0;
                  String var105 = HospitalInventoryScreenKt.HospitalInventoryScreen$lambda$5(var11);
                  $composer.startReplaceGroup(183457123);
                  boolean var66 = false;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var69 = 0;
                  Object var110;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var70 = var105;
                     int var71 = 0;
                     Function1 var109 = <undefinedtype>::invoke$lambda$6$lambda$2$lambda$1$lambda$0;
                     var105 = var70;
                     Object value$iv = var109;
                     $composer.updateRememberedValue(value$iv);
                     var110 = value$iv;
                  } else {
                     var110 = it$iv;
                  }

                  Function1 var73 = (Function1)var110;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQSearchBar(var105, var73, (Modifier)null, "Search items, category...", (Function0)null, $composer, 3120, 20);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var106 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 8;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var106, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TabRowKt.TabRow-pAZo6Ak(HospitalInventoryScreenKt.HospitalInventoryScreen$lambda$2(var12), (Modifier)null, Color.Companion.getWhite-0d7_KjU(), ColorKt.getBlueAccent(), (Function3)null, (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(13606083, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(13606083, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalInventoryScreen.<anonymous>.<anonymous>.<anonymous> (HospitalInventoryScreen.kt:113)");
                           }

                           Iterable $this$forEachIndexed$iv = (Iterable)var13;
                           final MutableIntState var4 = var12;
                           int $i$f$forEachIndexed = 0;
                           int index$iv = 0;

                           for(Object item$iv : $this$forEachIndexed$iv) {
                              final int var9 = index$iv++;
                              if (var9 < 0) {
                                 CollectionsKt.throwIndexOverflow();
                              }

                              final String title = (String)item$iv;
                              int var12x = 0;
                              boolean var23 = HospitalInventoryScreenKt.HospitalInventoryScreen$lambda$2(var4) == var9;
                              $composer.startReplaceGroup(-172631803);
                              boolean invalid$iv = $composer.changed(var9);
                              int $i$f$cache = 0;
                              Object it$iv = $composer.rememberedValue();
                              int var17 = 0;
                              Object var10001;
                              if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                                 var10001 = it$iv;
                              } else {
                                 boolean var18 = var23;
                                 int var19 = 0;
                                 Function0 value$iv = <undefinedtype>::invoke$lambda$2$lambda$1$lambda$0;
                                 var23 = var18;
                                 $composer.updateRememberedValue(value$iv);
                                 var10001 = value$iv;
                              }

                              Function0 var22 = (Function0)var10001;
                              $composer.endReplaceGroup();
                              TabKt.Tab-wqdebIU(var23, var22, (Modifier)null, false, (Function2)ComposableLambdaKt.rememberComposableLambda(-778791409, true, new Function2<Composer, Integer, Unit>() {
                                 @Composable
                                 @ComposableTarget(
                                    applier = "androidx.compose.ui.UiComposable"
                                 )
                                 public final void invoke(Composer $composer, int $changed) {
                                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                                       $composer.skipToGroupEnd();
                                    } else {
                                       if (ComposerKt.isTraceInProgress()) {
                                          ComposerKt.traceEventStart(-778791409, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalInventoryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HospitalInventoryScreen.kt:118)");
                                       }

                                       TextKt.Text--4IGK_g(title, (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, HospitalInventoryScreenKt.HospitalInventoryScreen$lambda$2(var4) == var9 ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null), $composer, 0, 0, 65534);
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
                        HospitalInventoryScreenKt.HospitalInventoryScreen$lambda$3($selectedTab$delegate, $index);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 1576320, 50);
                  var106 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var106, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var106 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  var110 = null;
                  $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  float var10002 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  PaddingValues var112 = PaddingKt.PaddingValues-YgX7TsA(var10002, Dp.constructor-impl((float)$this$dp$iv));
                  boolean var10003 = false;
                  $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  Arrangement.Vertical var10004 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  Object var10005 = null;
                  Object var10006 = null;
                  boolean var10007 = false;
                  $composer.startReplaceGroup(898087361);
                  propagateMinConstraints$iv = $composer.changedInstance(var8) | $composer.changedInstance(var9) | $composer.changedInstance(var10);
                  $changed$iv = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var101 = 0;
                  Object var10008;
                  if (!propagateMinConstraints$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10008 = it$iv;
                  } else {
                     boolean var74 = false;
                     Object var75 = null;
                     Object var76 = null;
                     Arrangement.Vertical var77 = var10004;
                     boolean var78 = false;
                     PaddingValues var79 = var112;
                     Object var80 = null;
                     Modifier var81 = var106;
                     $changed$iv$ivx = 0;
                     Function1 value$iv = <undefinedtype>::invoke$lambda$6$lambda$5$lambda$4;
                     var106 = var81;
                     var110 = var80;
                     var112 = var79;
                     var10003 = var78;
                     var10004 = var77;
                     var10005 = var76;
                     var10006 = var75;
                     var10007 = var74;
                     $composer.updateRememberedValue(value$iv);
                     var10008 = value$iv;
                  }

                  Function1 var90 = (Function1)var10008;
                  $composer.endReplaceGroup();
                  LazyDslKt.LazyColumn(var106, (LazyListState)var110, var112, var10003, var10004, (Alignment.Horizontal)var10005, (FlingBehavior)var10006, var10007, var90, $composer, 24966, 234);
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

            private static final Unit invoke$lambda$6$lambda$2$lambda$1$lambda$0(MutableState $searchQuery$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               HospitalInventoryScreenKt.HospitalInventoryScreen$lambda$6($searchQuery$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$6$lambda$5$lambda$4(List $filtered, CoroutineScope $scope, MedQRepository $repository, LazyListScope $this$LazyColumn) {
               Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
               Function1 key$iv = null;
               Function1 contentType$iv = HospitalInventoryScreenKt$HospitalInventoryScreen$3$invoke$lambda$6$lambda$5$lambda$4$$inlined$items$default$1.INSTANCE;
               int $i$f$items = 0;
               $this$LazyColumn.items($filtered.size(), (Function1)null, new HospitalInventoryScreenKt$HospitalInventoryScreen$3$invoke$lambda$6$lambda$5$lambda$4$$inlined$items$default$3(contentType$iv, $filtered), (Function4)ComposableLambdaKt.composableLambdaInstance(-632812321, true, new HospitalInventoryScreenKt$HospitalInventoryScreen$3$invoke$lambda$6$lambda$5$lambda$4$$inlined$items$default$4($filtered, $scope, $repository)));
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 806879664, 441);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var52 = $composer.endRestartGroup();
      if (var52 != null) {
         var52.updateScope(HospitalInventoryScreenKt::HospitalInventoryScreen$lambda$8);
      }

   }

   private static final List<InventoryItem> HospitalInventoryScreen$lambda$0(State<? extends List<InventoryItem>> $items$delegate) {
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List)$items$delegate.getValue();
   }

   private static final int HospitalInventoryScreen$lambda$2(MutableIntState $selectedTab$delegate) {
      IntState $this$getValue$iv = (IntState)$selectedTab$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void HospitalInventoryScreen$lambda$3(MutableIntState $selectedTab$delegate, int var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedTab$delegate.setIntValue(var1);
   }

   private static final String HospitalInventoryScreen$lambda$5(MutableState<String> $searchQuery$delegate) {
      State $this$getValue$iv = (State)$searchQuery$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalInventoryScreen$lambda$6(MutableState<String> $searchQuery$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $searchQuery$delegate.setValue(var1);
   }

   private static final Unit HospitalInventoryScreen$lambda$8(MedQRepository $repository, Function1 $onNavigate, int $$changed, Composer $composer, int $force) {
      HospitalInventoryScreen($repository, $onNavigate, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

