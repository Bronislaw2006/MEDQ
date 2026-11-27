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
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextFieldColors;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import com.medq.app.data.model.Department;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQTextFieldsKt;
import com.medq.app.ui.components.MedQTopBarsKt;
import com.medq.app.ui.theme.ColorKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "app_release", "departments", "", "Lcom/medq/app/data/model/Department;", "searchQuery", "", "showAddDialog", "", "name", "staffCountStr", "services"}
)
@SourceDebugExtension({"SMAP\nHospitalDepartmentsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalDepartmentsScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalDepartmentsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,182:1\n1225#2,6:183\n1225#2,6:189\n1225#2,3:200\n1228#2,3:206\n1225#2,6:213\n1225#2,6:219\n1225#2,6:225\n1225#2,6:231\n481#3:195\n480#3,4:196\n484#3,2:203\n488#3:209\n480#4:205\n774#5:210\n865#5,2:211\n81#6:237\n81#6:238\n107#6,2:239\n81#6:241\n107#6,2:242\n81#6:244\n107#6,2:245\n81#6:247\n107#6,2:248\n81#6:250\n107#6,2:251\n*S KotlinDebug\n*F\n+ 1 HospitalDepartmentsScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalDepartmentsScreenKt\n*L\n36#1:183,6\n37#1:189,6\n38#1:200,3\n38#1:206,3\n45#1:213,6\n46#1:219,6\n47#1:225,6\n50#1:231,6\n38#1:195\n38#1:196,4\n38#1:203,2\n38#1:209\n38#1:205\n40#1:210\n40#1:211,2\n35#1:237\n36#1:238\n36#1:239,2\n37#1:241\n37#1:242,2\n45#1:244\n45#1:245,2\n46#1:247\n46#1:248,2\n47#1:250\n47#1:251,2\n*E\n"})
public final class HospitalDepartmentsScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalDepartmentsScreen(@NotNull final MedQRepository repository, @NotNull final Function0<Unit> onBack, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      $composer = $composer.startRestartGroup(2130050713);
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
            ComposerKt.traceEventStart(2130050713, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalDepartmentsScreen (HospitalDepartmentsScreen.kt:33)");
         }

         State departments$delegate = SnapshotStateKt.collectAsState(repository.getAllDepartments(), CollectionsKt.emptyList(), (CoroutineContext)null, $composer, 48, 2);
         $composer.startReplaceGroup(441511542);
         boolean var9 = false;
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

         final MutableState showAddDialog$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState searchQuery$delegate = showAddDialog$delegate;
         $composer.startReplaceGroup(441513369);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var40 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         showAddDialog$delegate = $this$cache$iv;
         $i$f$cache = 0;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = (boolean)0;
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
         Iterable $this$filter$iv = (Iterable)HospitalDepartmentsScreen$lambda$0(departments$delegate);
         $i$f$cache = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         invalid$iv$iv = (boolean)0;

         for(Object element$iv$iv : $this$filter$iv) {
            Department it = (Department)element$iv$iv;
            int var66 = 0;
            if (StringsKt.isBlank((CharSequence)HospitalDepartmentsScreen$lambda$2(searchQuery$delegate)) || StringsKt.contains((CharSequence)it.getName(), (CharSequence)HospitalDepartmentsScreen$lambda$2(searchQuery$delegate), true) || StringsKt.contains((CharSequence)it.getServices(), (CharSequence)HospitalDepartmentsScreen$lambda$2(searchQuery$delegate), true)) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         final List filtered = (List)destination$iv$iv;
         $composer.startReplaceGroup(441523772);
         if (HospitalDepartmentsScreen$lambda$5(showAddDialog$delegate)) {
            $composer.startReplaceGroup(441523190);
            boolean destination$iv$iv = false;
            invalid$iv$iv = (boolean)0;
            Object it$iv = $composer.rememberedValue();
            int var56 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               var17 = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            final MutableState staffCountStr$delegate = (MutableState)var10000;
            $composer.endReplaceGroup();
            final MutableState name$delegate = staffCountStr$delegate;
            $composer.startReplaceGroup(441525143);
            invalid$iv$iv = (boolean)0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            var17 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var67 = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default("6", (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            final MutableState services$delegate = (MutableState)var10000;
            $composer.endReplaceGroup();
            staffCountStr$delegate = services$delegate;
            $composer.startReplaceGroup(441526966);
            $i$f$cache = 0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var69 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var72 = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            MutableState invalid$iv = (MutableState)var10000;
            $composer.endReplaceGroup();
            services$delegate = invalid$iv;
            $composer.startReplaceGroup(441529680);
            $i$f$cache = 0;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var69 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var74 = 0;
               Object value$iv = HospitalDepartmentsScreenKt::HospitalDepartmentsScreen$lambda$18$lambda$17;
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            Function0 $this$cache$iv = (Function0)var10000;
            $composer.endReplaceGroup();
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0($this$cache$iv, (Function2)ComposableLambdaKt.rememberComposableLambda(1841859174, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1841859174, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalDepartmentsScreen.<anonymous> (HospitalDepartmentsScreen.kt:59)");
                     }

                     $composer.startReplaceGroup(-613906397);
                     boolean invalid$iv = $composer.changedInstance(scope) | $composer.changedInstance(repository);
                     CoroutineScope var6 = scope;
                     MutableState var7 = name$delegate;
                     MedQRepository var8 = repository;
                     MutableState var9 = staffCountStr$delegate;
                     MutableState var10 = services$delegate;
                     MutableState var11 = showAddDialog$delegate;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var14 = 0;
                     Object var10000;
                     if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                        var10000 = it$iv;
                     } else {
                        int var15 = 0;
                        Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                        $composer.updateRememberedValue(value$iv);
                        var10000 = value$iv;
                     }

                     Function0 var3 = (Function0)var10000;
                     $composer.endReplaceGroup();
                     ButtonKt.Button(var3, (Modifier)null, false, (Shape)null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, 6 | ButtonDefaults.$stable << 12, 14), (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalDepartmentsScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 805306368, 494);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, final MutableState $name$delegate, final MedQRepository $repository, final MutableState $staffCountStr$delegate, final MutableState $services$delegate, final MutableState $showAddDialog$delegate) {
                  if (!StringsKt.isBlank((CharSequence)HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$9($name$delegate))) {
                     BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                        int label;

                        public final Object invokeSuspend(Object $result) {
                           Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 String var10002 = UUID.randomUUID().toString();
                                 Intrinsics.checkNotNullExpressionValue(var10002, "toString(...)");
                                 var10002 = StringsKt.take(var10002, 6);
                                 var10002 = "dep_" + var10002;
                                 String var10003 = HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$9($name$delegate);
                                 Integer var10004 = StringsKt.toIntOrNull(HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$12($staffCountStr$delegate));
                                 Department dept = new Department(var10002, var10003, var10004 != null ? var10004 : 5, HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$15($services$delegate), (String)null, 16, (DefaultConstructorMarker)null);
                                 MedQRepository var10000 = $repository;
                                 Continuation var6 = (Continuation)this;
                                 this.label = 1;
                                 if (var10000.addDepartment(dept, var6) == var3) {
                                    return var3;
                                 }
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$6($showAddDialog$delegate, false);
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

                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1785726232, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1785726232, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalDepartmentsScreen.<anonymous> (HospitalDepartmentsScreen.kt:80)");
                     }

                     $composer.startReplaceGroup(-613878385);
                     boolean var5 = false;
                     MutableState var6 = showAddDialog$delegate;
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
                     ButtonKt.OutlinedButton(var3, (Modifier)null, false, (Shape)null, (ButtonColors)null, (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalDepartmentsScreenKt.INSTANCE.getLambda-2$app_release(), $composer, 805306374, 510);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(MutableState $showAddDialog$delegate) {
                  HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$6($showAddDialog$delegate, false);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Function2)null, ComposableSingletons$HospitalDepartmentsScreenKt.INSTANCE.getLambda-3$app_release(), (Function2)ComposableLambdaKt.rememberComposableLambda(1362830251, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1362830251, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalDepartmentsScreen.<anonymous> (HospitalDepartmentsScreen.kt:52)");
                     }

                     int $this$dp$iv = 10;
                     int $i$f$getDp = 0;
                     Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                     MutableState var6 = name$delegate;
                     MutableState var7 = staffCountStr$delegate;
                     MutableState var8 = services$delegate;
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
                     String var60 = HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$9(var6);
                     $composer.startReplaceGroup(1774518434);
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
                     OutlinedTextFieldKt.OutlinedTextField(var60, var41, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalDepartmentsScreenKt.INSTANCE.getLambda-4$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var60 = HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$12(var7);
                     $composer.startReplaceGroup(1774522571);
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
                     OutlinedTextFieldKt.OutlinedTextField(var60, var41, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalDepartmentsScreenKt.INSTANCE.getLambda-5$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var60 = HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$15(var8);
                     $composer.startReplaceGroup(1774526694);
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
                     OutlinedTextFieldKt.OutlinedTextField(var60, var41, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalDepartmentsScreenKt.INSTANCE.getLambda-6$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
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

               private static final Unit invoke$lambda$6$lambda$1$lambda$0(MutableState $name$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$10($name$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$6$lambda$3$lambda$2(MutableState $staffCountStr$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$13($staffCountStr$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState $services$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$16($services$delegate, it);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Shape)null, 0L, 0L, 0L, 0L, 0.0F, (DialogProperties)null, $composer, 1772598, 0, 16276);
         }

         $composer.endReplaceGroup();
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1695957589, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(1695957589, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalDepartmentsScreen.<anonymous> (HospitalDepartmentsScreen.kt:87)");
                  }

                  MedQTopBarsKt.MedQTopBar("Hospital Departments", onBack, (Function2)ComposableLambdaKt.rememberComposableLambda(210871331, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(210871331, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalDepartmentsScreen.<anonymous>.<anonymous> (HospitalDepartmentsScreen.kt:91)");
                           }

                           int $this$dp$iv = 8;
                           int $i$f$getDp = 0;
                           RoundedCornerShape var3 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                           ButtonColors var16 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, 6 | ButtonDefaults.$stable << 12, 14);
                           int $this$dp$iv = 10;
                           int $i$f$getDp = 0;
                           float var10000 = Dp.constructor-impl((float)$this$dp$iv);
                           $this$dp$iv = 0;
                           $i$f$getDp = 0;
                           PaddingValues var17 = PaddingKt.PaddingValues-YgX7TsA(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           Modifier var23 = (Modifier)Modifier.Companion;
                           $i$f$getDp = 34;
                           int $i$f$getDp = 0;
                           Modifier var19 = SizeKt.height-3ABfNKs(var23, Dp.constructor-impl((float)$i$f$getDp));
                           $composer.startReplaceGroup(1774571053);
                           boolean var9 = false;
                           MutableState var10 = showAddDialog$delegate;
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var13 = 0;
                           Object var24;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              int var14 = 0;
                              Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                              $composer.updateRememberedValue(value$iv);
                              var24 = value$iv;
                           } else {
                              var24 = it$iv;
                           }

                           Function0 var22 = (Function0)var24;
                           $composer.endReplaceGroup();
                           ButtonKt.Button(var22, var19, false, (Shape)var3, var16, (ButtonElevation)null, (BorderStroke)null, var17, (MutableInteractionSource)null, ComposableSingletons$HospitalDepartmentsScreenKt.INSTANCE.getLambda-7$app_release(), $composer, 817889334, 356);
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }

                     private static final Unit invoke$lambda$1$lambda$0(MutableState $showAddDialog$delegate) {
                        HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$6($showAddDialog$delegate, true);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), (Modifier)null, $composer, 390, 8);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-236503830, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(-236503830, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalDepartmentsScreen.<anonymous> (HospitalDepartmentsScreen.kt:107)");
                  }

                  Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues);
                  List var8 = filtered;
                  MutableState var9 = searchQuery$delegate;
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
                  Modifier var97 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  Modifier modifier$ivx = PaddingKt.padding-VpY3zN4(var97, var10001, Dp.constructor-impl((float)$this$dp$iv));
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
                  int var49 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var51 = 0;
                  int var53 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var54 = 14 & $changed$iv$iv$ivx >> 6;
                  int var56 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int var57 = 6 | 112 & $changed$iv >> 6;
                  BoxScope var98 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var60 = 0;
                  String var99 = HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$2(var9);
                  $composer.startReplaceGroup(-148997912);
                  boolean var62 = false;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var65 = 0;
                  Object var103;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var66 = var99;
                     int var67 = 0;
                     Function1 var102 = <undefinedtype>::invoke$lambda$6$lambda$2$lambda$1$lambda$0;
                     var99 = var66;
                     Object value$iv = var102;
                     $composer.updateRememberedValue(value$iv);
                     var103 = value$iv;
                  } else {
                     var103 = it$iv;
                  }

                  Function1 var69 = (Function1)var103;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQSearchBar(var99, var69, (Modifier)null, "Search departments...", (Function0)null, $composer, 3120, 20);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var100 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var100, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var100 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  var103 = null;
                  $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  float var10002 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  PaddingValues var105 = PaddingKt.PaddingValues-YgX7TsA(var10002, Dp.constructor-impl((float)$this$dp$iv));
                  boolean var10003 = false;
                  $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  Arrangement.Vertical var10004 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  Object var10005 = null;
                  Object var10006 = null;
                  boolean var10007 = false;
                  $composer.startReplaceGroup(1774619797);
                  propagateMinConstraints$iv = $composer.changedInstance(var8);
                  $changed$iv = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var95 = 0;
                  Object var10008;
                  if (!propagateMinConstraints$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10008 = it$iv;
                  } else {
                     boolean var70 = false;
                     Object var71 = null;
                     Object var72 = null;
                     Arrangement.Vertical var73 = var10004;
                     boolean var74 = false;
                     PaddingValues var75 = var105;
                     Object var76 = null;
                     Modifier var77 = var100;
                     $changed$iv$ivx = 0;
                     Function1 value$iv = <undefinedtype>::invoke$lambda$6$lambda$5$lambda$4;
                     var100 = var77;
                     var103 = var76;
                     var105 = var75;
                     var10003 = var74;
                     var10004 = var73;
                     var10005 = var72;
                     var10006 = var71;
                     var10007 = var70;
                     $composer.updateRememberedValue(value$iv);
                     var10008 = value$iv;
                  }

                  Function1 var85 = (Function1)var10008;
                  $composer.endReplaceGroup();
                  LazyDslKt.LazyColumn(var100, (LazyListState)var103, var105, var10003, var10004, (Alignment.Horizontal)var10005, (FlingBehavior)var10006, var10007, var85, $composer, 24966, 234);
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
               HospitalDepartmentsScreenKt.HospitalDepartmentsScreen$lambda$3($searchQuery$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$6$lambda$5$lambda$4(List $filtered, LazyListScope $this$LazyColumn) {
               Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
               Function1 key$iv = null;
               Function1 contentType$iv = HospitalDepartmentsScreenKt$HospitalDepartmentsScreen$6$invoke$lambda$6$lambda$5$lambda$4$$inlined$items$default$1.INSTANCE;
               int $i$f$items = 0;
               $this$LazyColumn.items($filtered.size(), (Function1)null, new HospitalDepartmentsScreenKt$HospitalDepartmentsScreen$6$invoke$lambda$6$lambda$5$lambda$4$$inlined$items$default$3(contentType$iv, $filtered), (Function4)ComposableLambdaKt.composableLambdaInstance(-632812321, true, new HospitalDepartmentsScreenKt$HospitalDepartmentsScreen$6$invoke$lambda$6$lambda$5$lambda$4$$inlined$items$default$4($filtered)));
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 806879280, 445);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var83 = $composer.endRestartGroup();
      if (var83 != null) {
         var83.updateScope(HospitalDepartmentsScreenKt::HospitalDepartmentsScreen$lambda$19);
      }

   }

   private static final List<Department> HospitalDepartmentsScreen$lambda$0(State<? extends List<Department>> $departments$delegate) {
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List)$departments$delegate.getValue();
   }

   private static final String HospitalDepartmentsScreen$lambda$2(MutableState<String> $searchQuery$delegate) {
      State $this$getValue$iv = (State)$searchQuery$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalDepartmentsScreen$lambda$3(MutableState<String> $searchQuery$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $searchQuery$delegate.setValue(var1);
   }

   private static final boolean HospitalDepartmentsScreen$lambda$5(MutableState<Boolean> $showAddDialog$delegate) {
      State $this$getValue$iv = (State)$showAddDialog$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void HospitalDepartmentsScreen$lambda$6(MutableState<Boolean> $showAddDialog$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $showAddDialog$delegate.setValue(value$iv);
   }

   private static final String HospitalDepartmentsScreen$lambda$9(MutableState<String> $name$delegate) {
      State $this$getValue$iv = (State)$name$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalDepartmentsScreen$lambda$10(MutableState<String> $name$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $name$delegate.setValue(var1);
   }

   private static final String HospitalDepartmentsScreen$lambda$12(MutableState<String> $staffCountStr$delegate) {
      State $this$getValue$iv = (State)$staffCountStr$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalDepartmentsScreen$lambda$13(MutableState<String> $staffCountStr$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $staffCountStr$delegate.setValue(var1);
   }

   private static final String HospitalDepartmentsScreen$lambda$15(MutableState<String> $services$delegate) {
      State $this$getValue$iv = (State)$services$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalDepartmentsScreen$lambda$16(MutableState<String> $services$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $services$delegate.setValue(var1);
   }

   private static final Unit HospitalDepartmentsScreen$lambda$18$lambda$17(MutableState $showAddDialog$delegate) {
      HospitalDepartmentsScreen$lambda$6($showAddDialog$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit HospitalDepartmentsScreen$lambda$19(MedQRepository $repository, Function0 $onBack, int $$changed, Composer $composer, int $force) {
      HospitalDepartmentsScreen($repository, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

