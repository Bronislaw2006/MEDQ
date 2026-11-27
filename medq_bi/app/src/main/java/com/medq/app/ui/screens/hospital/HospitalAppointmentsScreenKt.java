package com.medq.app.ui.screens.hospital;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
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
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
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
import com.medq.app.data.model.Appointment;
import com.medq.app.data.model.AppointmentStatus;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQBottomNavKt;
import com.medq.app.ui.components.MedQTopBarsKt;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007Â¢\u0006\u0002\u0010\u0007Â¨\u0006\bÂ²\u0006\u0010\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u008a\u0084\u0002Â²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002"},
   d2 = {"HospitalAppointmentsScreen", "", "repository", "Lcom/medq/app/data/repository/MedQRepository;", "onNavigate", "Lkotlin/Function1;", "", "(Lcom/medq/app/data/repository/MedQRepository;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "appointments", "", "Lcom/medq/app/data/model/Appointment;", "selectedTab", ""}
)
@SourceDebugExtension({"SMAP\nHospitalAppointmentsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalAppointmentsScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalAppointmentsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,175:1\n1225#2,6:176\n774#3:182\n865#3,2:183\n81#4:185\n78#5:186\n111#5,2:187\n*S KotlinDebug\n*F\n+ 1 HospitalAppointmentsScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalAppointmentsScreenKt\n*L\n38#1:176,6\n42#1:182\n42#1:183,2\n37#1:185\n38#1:186\n38#1:187,2\n*E\n"})
public final class HospitalAppointmentsScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalAppointmentsScreen(@NotNull MedQRepository repository, @NotNull final Function1<? super String, Unit> onNavigate, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
      $composer = $composer.startRestartGroup(-1426077590);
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
            ComposerKt.traceEventStart(-1426077590, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentsScreen (HospitalAppointmentsScreen.kt:35)");
         }

         State appointments$delegate = SnapshotStateKt.collectAsState(repository.getAllAppointments(), CollectionsKt.emptyList(), (CoroutineContext)null, $composer, 48, 2);
         $composer.startReplaceGroup(-1993640361);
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
         String[] $this$cache$iv = new String[]{"All", "Upcoming", "Completed", "Cancelled"};
         final List tabs = CollectionsKt.listOf($this$cache$iv);
         Iterable $this$filter$iv = (Iterable)HospitalAppointmentsScreen$lambda$0(appointments$delegate);
         $i$f$cache = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$filterTo = 0;

         for(Object element$iv$iv : $this$filter$iv) {
            Appointment apt = (Appointment)element$iv$iv;
            int var17 = 0;
            boolean var26;
            switch (HospitalAppointmentsScreen$lambda$2(selectedTab$delegate)) {
               case 1 -> var26 = apt.getStatus() == AppointmentStatus.CONFIRMED || apt.getStatus() == AppointmentStatus.WAITING || apt.getStatus() == AppointmentStatus.ARRIVED || apt.getStatus() == AppointmentStatus.CHECKED_IN;
               case 2 -> var26 = apt.getStatus() == AppointmentStatus.COMPLETED;
               case 3 -> var26 = apt.getStatus() == AppointmentStatus.CANCELLED;
               default -> var26 = true;
            }

            if (var26) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         final List filtered = (List)destination$iv$iv;
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1977742042, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1977742042, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentsScreen.<anonymous> (HospitalAppointmentsScreen.kt:52)");
                  }

                  MedQTopBarsKt.MedQTopBar("Appointments", (Function0)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1078473588, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(1078473588, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentsScreen.<anonymous>.<anonymous> (HospitalAppointmentsScreen.kt:55)");
                           }

                           $composer.startReplaceGroup(-1363087303);
                           boolean invalid$iv = $composer.changed(onNavigate);
                           Function1 var6 = onNavigate;
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var9 = 0;
                           Object var10000;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var10000 = it$iv;
                           } else {
                              int var10 = 0;
                              Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                              $composer.updateRememberedValue(value$iv);
                              var10000 = value$iv;
                           }

                           Function0 var3 = (Function0)var10000;
                           $composer.endReplaceGroup();
                           IconButtonKt.IconButton(var3, (Modifier)null, false, (IconButtonColors)null, (MutableInteractionSource)null, ComposableSingletons$HospitalAppointmentsScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 196608, 30);
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }

                     private static final Unit invoke$lambda$1$lambda$0(Function1 $onNavigate) {
                        $onNavigate.invoke("hospital_qr_scanner");
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), (Modifier)null, $composer, 390, 10);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)ComposableLambdaKt.rememberComposableLambda(-2110065787, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-2110065787, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentsScreen.<anonymous> (HospitalAppointmentsScreen.kt:62)");
                  }

                  MedQBottomNavKt.MedQBottomNavBar(MedQBottomNavKt.getHospitalNavItems(), "hospital_appointments", onNavigate, (Modifier)null, $composer, 48, 8);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(647673467, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(647673467, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentsScreen.<anonymous> (HospitalAppointmentsScreen.kt:70)");
                  }

                  Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues);
                  List var8 = filtered;
                  Function1 var9 = onNavigate;
                  final MutableIntState var10 = selectedTab$delegate;
                  final List var11 = tabs;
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
                  ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var35 = 0;
                  TabRowKt.TabRow-pAZo6Ak(HospitalAppointmentsScreenKt.HospitalAppointmentsScreen$lambda$2(var10), (Modifier)null, Color.Companion.getWhite-0d7_KjU(), ColorKt.getBlueAccent(), (Function3)null, (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(2010683913, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(2010683913, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentsScreen.<anonymous>.<anonymous>.<anonymous> (HospitalAppointmentsScreen.kt:81)");
                           }

                           Iterable $this$forEachIndexed$iv = (Iterable)var11;
                           final MutableIntState var4 = var10;
                           int $i$f$forEachIndexed = 0;
                           int index$iv = 0;

                           for(Object item$iv : $this$forEachIndexed$iv) {
                              final int var9 = index$iv++;
                              if (var9 < 0) {
                                 CollectionsKt.throwIndexOverflow();
                              }

                              final String title = (String)item$iv;
                              int var12 = 0;
                              boolean var23 = HospitalAppointmentsScreenKt.HospitalAppointmentsScreen$lambda$2(var4) == var9;
                              $composer.startReplaceGroup(-851743255);
                              boolean invalid$iv = $composer.changed(var9);
                              int $i$f$cache = 0;
                              Object it$iv = $composer.rememberedValue();
                              int var17 = 0;
                              Object var10001;
                              if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                                 var10001 = it$iv;
                              } else {
                                 boolean var18 = var23;
                                 int var19x = 0;
                                 Function0 value$iv = <undefinedtype>::invoke$lambda$2$lambda$1$lambda$0;
                                 var23 = var18;
                                 $composer.updateRememberedValue(value$iv);
                                 var10001 = value$iv;
                              }

                              Function0 var22 = (Function0)var10001;
                              $composer.endReplaceGroup();
                              TabKt.Tab-wqdebIU(var23, var22, (Modifier)null, false, (Function2)ComposableLambdaKt.rememberComposableLambda(1234725461, true, new Function2<Composer, Integer, Unit>() {
                                 @Composable
                                 @ComposableTarget(
                                    applier = "androidx.compose.ui.UiComposable"
                                 )
                                 public final void invoke(Composer $composer, int $changed) {
                                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                                       $composer.skipToGroupEnd();
                                    } else {
                                       if (ComposerKt.isTraceInProgress()) {
                                          ComposerKt.traceEventStart(1234725461, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalAppointmentsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HospitalAppointmentsScreen.kt:86)");
                                       }

                                       TextKt.Text--4IGK_g(title, (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, HospitalAppointmentsScreenKt.HospitalAppointmentsScreen$lambda$2(var4) == var9 ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null), $composer, 0, 0, 65534);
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
                        HospitalAppointmentsScreenKt.HospitalAppointmentsScreen$lambda$3($selectedTab$delegate, $index);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 1573248, 50);
                  Modifier var60 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var60, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var60 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Object var10001 = null;
                  $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  float var10002 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  PaddingValues var62 = PaddingKt.PaddingValues-YgX7TsA(var10002, Dp.constructor-impl((float)$this$dp$iv));
                  boolean var10003 = false;
                  $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  Arrangement.Vertical var10004 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  Object var10005 = null;
                  Object var10006 = null;
                  boolean var10007 = false;
                  $composer.startReplaceGroup(-1363026831);
                  boolean invalid$iv = $composer.changedInstance(var8) | $composer.changed(var9);
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var41 = 0;
                  Object var10008;
                  if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10008 = it$iv;
                  } else {
                     boolean var42 = false;
                     Object var43 = null;
                     Object var44 = null;
                     Arrangement.Vertical var45 = var10004;
                     boolean var46 = false;
                     PaddingValues var47 = var62;
                     Object var48 = null;
                     Modifier var49 = var60;
                     int var50 = 0;
                     Function1 value$iv = <undefinedtype>::invoke$lambda$4$lambda$3$lambda$2;
                     var60 = var49;
                     var10001 = var48;
                     var62 = var47;
                     var10003 = var46;
                     var10004 = var45;
                     var10005 = var44;
                     var10006 = var43;
                     var10007 = var42;
                     $composer.updateRememberedValue(value$iv);
                     var10008 = value$iv;
                  }

                  Function1 var56 = (Function1)var10008;
                  $composer.endReplaceGroup();
                  LazyDslKt.LazyColumn(var60, (LazyListState)var10001, var62, var10003, var10004, (Alignment.Horizontal)var10005, (FlingBehavior)var10006, var10007, var56, $composer, 24966, 234);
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

            private static final Unit invoke$lambda$4$lambda$3$lambda$2(List $filtered, Function1 $onNavigate, LazyListScope $this$LazyColumn) {
               Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
               Function1 key$iv = null;
               Function1 contentType$iv = HospitalAppointmentsScreenKt$HospitalAppointmentsScreen$3$invoke$lambda$4$lambda$3$lambda$2$$inlined$items$default$1.INSTANCE;
               int $i$f$items = 0;
               $this$LazyColumn.items($filtered.size(), (Function1)null, new HospitalAppointmentsScreenKt$HospitalAppointmentsScreen$3$invoke$lambda$4$lambda$3$lambda$2$$inlined$items$default$3(contentType$iv, $filtered), (Function4)ComposableLambdaKt.composableLambdaInstance(-632812321, true, new HospitalAppointmentsScreenKt$HospitalAppointmentsScreen$3$invoke$lambda$4$lambda$3$lambda$2$$inlined$items$default$4($filtered, $onNavigate)));
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 805306800, 441);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var27 = $composer.endRestartGroup();
      if (var27 != null) {
         var27.updateScope(HospitalAppointmentsScreenKt::HospitalAppointmentsScreen$lambda$5);
      }

   }

   private static final List<Appointment> HospitalAppointmentsScreen$lambda$0(State<? extends List<Appointment>> $appointments$delegate) {
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List)$appointments$delegate.getValue();
   }

   private static final int HospitalAppointmentsScreen$lambda$2(MutableIntState $selectedTab$delegate) {
      IntState $this$getValue$iv = (IntState)$selectedTab$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void HospitalAppointmentsScreen$lambda$3(MutableIntState $selectedTab$delegate, int var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedTab$delegate.setIntValue(var1);
   }

   private static final Unit HospitalAppointmentsScreen$lambda$5(MedQRepository $repository, Function1 $onNavigate, int $$changed, Composer $composer, int $force) {
      HospitalAppointmentsScreen($repository, $onNavigate, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

