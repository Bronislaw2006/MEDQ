package com.medq.app.ui.screens.hospital;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.medq.app.data.model.User;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007Â¢\u0006\u0002\u0010\u0007Â¨\u0006\bÂ²\u0006\u0010\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u008a\u0084\u0002Â²\u0006\n\u0010\f\u001a\u00020\u0006X\u008a\u008e\u0002"},
   d2 = {"HospitalPatientsScreen", "", "repository", "Lcom/medq/app/data/repository/MedQRepository;", "onNavigate", "Lkotlin/Function1;", "", "(Lcom/medq/app/data/repository/MedQRepository;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "patients", "", "Lcom/medq/app/data/model/User;", "searchQuery"}
)
@SourceDebugExtension({"SMAP\nHospitalPatientsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalPatientsScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalPatientsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,129:1\n1225#2,6:130\n774#3:136\n865#3,2:137\n81#4:139\n81#4:140\n107#4,2:141\n*S KotlinDebug\n*F\n+ 1 HospitalPatientsScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalPatientsScreenKt\n*L\n36#1:130,6\n38#1:136\n38#1:137,2\n35#1:139\n36#1:140\n36#1:141,2\n*E\n"})
public final class HospitalPatientsScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalPatientsScreen(@NotNull MedQRepository repository, @NotNull final Function1<? super String, Unit> onNavigate, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
      $composer = $composer.startRestartGroup(-698056406);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ((($changed & 8) == 0 ? $composer.changed(repository) : $composer.changedInstance(repository)) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onNavigate) ? 32 : 16;
      }

      if (($dirty & 19) == 18 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-698056406, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalPatientsScreen (HospitalPatientsScreen.kt:33)");
         }

         State patients$delegate = SnapshotStateKt.collectAsState(repository.getAllPatients(), CollectionsKt.emptyList(), (CoroutineContext)null, $composer, 48, 2);
         $composer.startReplaceGroup(-1394334353);
         int $i$f$filter = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var12 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState var7 = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState searchQuery$delegate = var7;
         Iterable $this$filter$iv = (Iterable)HospitalPatientsScreen$lambda$0(patients$delegate);
         $i$f$filter = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         var12 = 0;

         for(Object element$iv$iv : $this$filter$iv) {
            User it = (User)element$iv$iv;
            int var16 = 0;
            if (StringsKt.isBlank((CharSequence)HospitalPatientsScreen$lambda$2(searchQuery$delegate)) || StringsKt.contains((CharSequence)it.getName(), (CharSequence)HospitalPatientsScreen$lambda$2(searchQuery$delegate), true) || StringsKt.contains((CharSequence)it.getId(), (CharSequence)HospitalPatientsScreen$lambda$2(searchQuery$delegate), true)) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         final List filtered = (List)destination$iv$iv;
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, ComposableSingletons$HospitalPatientsScreenKt.INSTANCE.getLambda-1$app_release(), (Function2)ComposableLambdaKt.rememberComposableLambda(1748891461, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(1748891461, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalPatientsScreen.<anonymous> (HospitalPatientsScreen.kt:48)");
                  }

                  MedQBottomNavKt.MedQBottomNavBar(MedQBottomNavKt.getHospitalNavItems(), "hospital_patients", onNavigate, (Modifier)null, $composer, 48, 8);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(762515515, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(762515515, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalPatientsScreen.<anonymous> (HospitalPatientsScreen.kt:56)");
                  }

                  Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues);
                  List var8 = filtered;
                  Function1 var9 = onNavigate;
                  MutableState var10 = searchQuery$delegate;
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
                  ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var34 = 0;
                  Modifier var98 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  Modifier modifier$ivx = PaddingKt.padding-VpY3zN4(var98, var10001, Dp.constructor-impl((float)$this$dp$iv));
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
                  int var55 = 14 & $changed$iv$iv$ivx >> 6;
                  int var57 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int var58 = 6 | 112 & $changed$iv >> 6;
                  BoxScope var99 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var61 = 0;
                  String var100 = HospitalPatientsScreenKt.HospitalPatientsScreen$lambda$2(var10);
                  $composer.startReplaceGroup(-167472031);
                  boolean var63 = false;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var66 = 0;
                  Object var104;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var67 = var100;
                     int var68 = 0;
                     Function1 var103 = <undefinedtype>::invoke$lambda$7$lambda$2$lambda$1$lambda$0;
                     var100 = var67;
                     Object value$iv = var103;
                     $composer.updateRememberedValue(value$iv);
                     var104 = value$iv;
                  } else {
                     var104 = it$iv;
                  }

                  Function1 var70 = (Function1)var104;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQSearchBar(var100, var70, (Modifier)null, "Search patients...", (Function0)null, $composer, 3120, 20);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var101 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var101, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var101 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  var104 = null;
                  $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  float var10002 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  PaddingValues var106 = PaddingKt.PaddingValues-YgX7TsA(var10002, Dp.constructor-impl((float)$this$dp$iv));
                  boolean var10003 = false;
                  $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  Arrangement.Vertical var10004 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  Object var10005 = null;
                  Object var10006 = null;
                  boolean var10007 = false;
                  $composer.startReplaceGroup(2090533854);
                  propagateMinConstraints$iv = $composer.changedInstance(var8) | $composer.changed(var9);
                  $changed$iv = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var96 = 0;
                  Object var10008;
                  if (!propagateMinConstraints$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10008 = it$iv;
                  } else {
                     boolean var71 = false;
                     Object var72 = null;
                     Object var73 = null;
                     Arrangement.Vertical var74 = var10004;
                     boolean var75 = false;
                     PaddingValues var76 = var106;
                     Object var77 = null;
                     Modifier var78 = var101;
                     $changed$iv$ivx = 0;
                     Function1 value$iv = <undefinedtype>::invoke$lambda$7$lambda$6$lambda$5;
                     var101 = var78;
                     var104 = var77;
                     var106 = var76;
                     var10003 = var75;
                     var10004 = var74;
                     var10005 = var73;
                     var10006 = var72;
                     var10007 = var71;
                     $composer.updateRememberedValue(value$iv);
                     var10008 = value$iv;
                  }

                  Function1 var86 = (Function1)var10008;
                  $composer.endReplaceGroup();
                  LazyDslKt.LazyColumn(var101, (LazyListState)var104, var106, var10003, var10004, (Alignment.Horizontal)var10005, (FlingBehavior)var10006, var10007, var86, $composer, 24966, 234);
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

            private static final Unit invoke$lambda$7$lambda$2$lambda$1$lambda$0(MutableState $searchQuery$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               HospitalPatientsScreenKt.HospitalPatientsScreen$lambda$3($searchQuery$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$7$lambda$6$lambda$5(List $filtered, Function1 $onNavigate, LazyListScope $this$LazyColumn) {
               Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
               Function1 key$iv = null;
               Function1 contentType$iv = HospitalPatientsScreenKt$HospitalPatientsScreen$2$invoke$lambda$7$lambda$6$lambda$5$$inlined$items$default$1.INSTANCE;
               int $i$f$items = 0;
               $this$LazyColumn.items($filtered.size(), (Function1)null, new HospitalPatientsScreenKt$HospitalPatientsScreen$2$invoke$lambda$7$lambda$6$lambda$5$$inlined$items$default$3(contentType$iv, $filtered), (Function4)ComposableLambdaKt.composableLambdaInstance(-632812321, true, new HospitalPatientsScreenKt$HospitalPatientsScreen$2$invoke$lambda$7$lambda$6$lambda$5$$inlined$items$default$4($filtered, $onNavigate)));
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 805306800, 441);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var24 = $composer.endRestartGroup();
      if (var24 != null) {
         var24.updateScope(HospitalPatientsScreenKt::HospitalPatientsScreen$lambda$5);
      }

   }

   private static final List<User> HospitalPatientsScreen$lambda$0(State<? extends List<User>> $patients$delegate) {
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List)$patients$delegate.getValue();
   }

   private static final String HospitalPatientsScreen$lambda$2(MutableState<String> $searchQuery$delegate) {
      State $this$getValue$iv = (State)$searchQuery$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalPatientsScreen$lambda$3(MutableState<String> $searchQuery$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $searchQuery$delegate.setValue(var1);
   }

   private static final Unit HospitalPatientsScreen$lambda$5(MedQRepository $repository, Function1 $onNavigate, int $$changed, Composer $composer, int $force) {
      HospitalPatientsScreen($repository, $onNavigate, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

