package com.medq.app.ui.screens.hospital;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.InventoryKt;
import androidx.compose.material.icons.filled.MedicalServicesKt;
import androidx.compose.material.icons.filled.PeopleAltKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.semantics.Role;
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
import androidx.compose.ui.unit.TextUnitKt;
import com.medq.app.R.drawable;
import com.medq.app.data.model.Appointment;
import com.medq.app.data.model.AppointmentStatus;
import com.medq.app.data.model.InventoryItem;
import com.medq.app.data.model.User;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.BadgeStyle;
import com.medq.app.ui.components.MedQBadgesKt;
import com.medq.app.ui.components.MedQBottomNavKt;
import com.medq.app.ui.components.MedQTopBarsKt;
import com.medq.app.ui.theme.ColorKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007Â¢\u0006\u0002\u0010\u0007\u001a5\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007Â¢\u0006\u0002\u0010\u0010\u001a9\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007Â¢\u0006\u0004\b\u0016\u0010\u0017\u001a1\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007Â¢\u0006\u0004\b\u001c\u0010\u001dÂ¨\u0006\u001eÂ²\u0006\u0010\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u008a\u0084\u0002Â²\u0006\u0010\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0 X\u008a\u0084\u0002Â²\u0006\u0010\u0010$\u001a\b\u0012\u0004\u0012\u00020%0 X\u008a\u0084\u0002Â²\u0006\n\u0010&\u001a\u00020\u0006X\u008a\u008e\u0002"},
   d2 = {"HospitalDashboardScreen", "", "repository", "Lcom/medq/app/data/repository/MedQRepository;", "onNavigate", "Lkotlin/Function1;", "", "(Lcom/medq/app/data/repository/MedQRepository;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "DashboardActionIcon", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "StatCard", "number", "growth", "growthColor", "Landroidx/compose/ui/graphics/Color;", "StatCard-uDo3WH8", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "EquipmentCard", "name", "status", "statusColor", "EquipmentCard-cf5BqRc", "(Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_release", "appointments", "", "Lcom/medq/app/data/model/Appointment;", "patients", "Lcom/medq/app/data/model/User;", "inventory", "Lcom/medq/app/data/model/InventoryItem;", "selectedScheduleTab"}
)
@SourceDebugExtension({"SMAP\nHospitalDashboardScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalDashboardScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalDashboardScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,394:1\n1225#2,6:395\n149#3:401\n149#3:402\n149#3:403\n149#3:404\n149#3:405\n149#3:406\n149#3:407\n149#3:408\n149#3:409\n81#4:410\n81#4:411\n81#4:412\n81#4:413\n107#4,2:414\n*S KotlinDebug\n*F\n+ 1 HospitalDashboardScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalDashboardScreenKt\n*L\n42#1:395,6\n317#1:401\n319#1:402\n320#1:403\n343#1:404\n345#1:405\n346#1:406\n369#1:407\n371#1:408\n372#1:409\n39#1:410\n40#1:411\n41#1:412\n42#1:413\n42#1:414,2\n*E\n"})
public final class HospitalDashboardScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalDashboardScreen(@NotNull MedQRepository repository, @NotNull final Function1<? super String, Unit> onNavigate, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
      $composer = $composer.startRestartGroup(1161044852);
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
            ComposerKt.traceEventStart(1161044852, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalDashboardScreen (HospitalDashboardScreen.kt:37)");
         }

         final State appointments$delegate = SnapshotStateKt.collectAsState(repository.getAllAppointments(), CollectionsKt.emptyList(), (CoroutineContext)null, $composer, 48, 2);
         final State patients$delegate = SnapshotStateKt.collectAsState(repository.getAllPatients(), CollectionsKt.emptyList(), (CoroutineContext)null, $composer, 48, 2);
         State inventory$delegate = SnapshotStateKt.collectAsState(repository.getAllInventoryItems(), CollectionsKt.emptyList(), (CoroutineContext)null, $composer, 48, 2);
         $composer.startReplaceGroup(2112508721);
         boolean var11 = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var14 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("All (16)", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState var9 = (MutableState)var10000;
         $composer.endReplaceGroup();
         String[] $this$cache$iv = new String[]{"All (16)", "MRI (5)", "CT Scan (4)", "X-Ray (4)", "Ultrasound (3)"};
         List scheduleTabs = CollectionsKt.listOf($this$cache$iv);
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1453565232, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(1453565232, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalDashboardScreen.<anonymous> (HospitalDashboardScreen.kt:47)");
                  }

                  String var10000 = "HarborView Imaging Centre";
                  String var10001 = "Dr. Mehta";
                  $composer.startReplaceGroup(-27000536);
                  boolean invalid$iv = $composer.changed(onNavigate);
                  Function1 var6 = onNavigate;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var9 = 0;
                  Object var10002;
                  if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10002 = it$iv;
                  } else {
                     String var13 = "Dr. Mehta";
                     String var12 = "HarborView Imaging Centre";
                     int var10 = 0;
                     Function0 value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                     var10000 = var12;
                     var10001 = var13;
                     $composer.updateRememberedValue(value$iv);
                     var10002 = value$iv;
                  }

                  Function0 var3 = (Function0)var10002;
                  $composer.endReplaceGroup();
                  MedQTopBarsKt.MedQHospitalHeader(var10000, var10001, var3, (Modifier)null, $composer, 54, 8);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }

            private static final Unit invoke$lambda$1$lambda$0(Function1 $onNavigate) {
               $onNavigate.invoke("notifications");
               return Unit.INSTANCE;
            }
         }, $composer, 54), (Function2)ComposableLambdaKt.rememberComposableLambda(-964133169, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-964133169, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalDashboardScreen.<anonymous> (HospitalDashboardScreen.kt:54)");
                  }

                  MedQBottomNavKt.MedQBottomNavBar(MedQBottomNavKt.getHospitalNavItems(), "hospital_home", onNavigate, (Modifier)null, $composer, 48, 8);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(316355141, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(316355141, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalDashboardScreen.<anonymous> (HospitalDashboardScreen.kt:62)");
                  }

                  Modifier var10000 = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior)null, false, 14, (Object)null);
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  final Function1 var8 = onNavigate;
                  State var9 = appointments$delegate;
                  State var10 = patients$delegate;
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
                  Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxxxxx = 6 | 896 & $changed$iv$iv << 6;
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
                  int var28 = 14 & $changed$iv$iv$ivxxxxx >> 6;
                  int var30 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var31 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var299 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var34 = 0;
                  Modifier var300 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  SurfaceKt.Surface-T9BRK9s(var300, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)), ColorKt.getNavyDark(), 0L, 0.0F, 0.0F, (BorderStroke)null, (Function2)ComposableLambdaKt.rememberComposableLambda(722035158, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(722035158, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalDashboardScreen.<anonymous>.<anonymous>.<anonymous> (HospitalDashboardScreen.kt:75)");
                           }

                           Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           int $this$dp$iv = 16;
                           int $i$f$getDp = 0;
                           Modifier var3 = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           Alignment.Vertical var76 = Alignment.Companion.getCenterVertically();
                           Arrangement.HorizontalOrVertical var77 = Arrangement.INSTANCE.getSpaceBetween();
                           Function1 var6 = var8;
                           int $changed$iv = 438;
                           int $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var77, var76, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           int $changed$iv$iv = 112 & $changed$iv << 3;
                           int $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var3);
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
                           RowScope $this$invoke_u24lambda_u243 = (RowScope)RowScopeInstance.INSTANCE;
                           int var30 = 0;
                           Modifier modifier$iv = RowScope.weight$default($this$invoke_u24lambda_u243, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                           int $changed$iv = 0;
                           int $i$f$Column = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                           Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                           Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                           MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           int $changed$iv$ivx = 112 & $changed$iv << 3;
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
                           int var54 = 6 | 112 & $changed$iv >> 6;
                           ColumnScope var96 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                           int var57 = 0;
                           TextStyle var58 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
                           FontWeight var59 = FontWeight.Companion.getBold();
                           long var60 = TextUnitKt.getSp(16);
                           long var62 = TextUnitKt.getSp(22);
                           TextStyle var64 = TextStyle.copy-p1EtxEg$default(var58, 0L, var60, var59, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, var62, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16646137, (Object)null);
                           long var65 = Color.Companion.getWhite-0d7_KjU();
                           TextKt.Text--4IGK_g("Manage Today's\nOperations Seamlessly", (Modifier)null, var65, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var64, $composer, 390, 0, 65530);
                           Modifier var97 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 4;
                           int $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.height-3ABfNKs(var97, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           TextStyle var87 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(11), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                           var65 = ColorKt.getBluePastel();
                           TextKt.Text--4IGK_g("Efficient care. Better outcomes.", (Modifier)null, var65, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var87, $composer, 6, 0, 65530);
                           var97 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 10;
                           $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.height-3ABfNKs(var97, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           $i$f$getDp = 8;
                           int $i$f$getDp = 0;
                           RoundedCornerShape var89 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                           ButtonColors var83 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getBlueAccent(), 0L, 0L, 0L, $composer, ButtonDefaults.$stable << 12, 14);
                           int $this$dp$iv = 12;
                           int $i$f$getDp = 0;
                           float var99 = Dp.constructor-impl((float)$this$dp$iv);
                           $this$dp$iv = 0;
                           $i$f$getDp = 0;
                           PaddingValues var85 = PaddingKt.PaddingValues-YgX7TsA(var99, Dp.constructor-impl((float)$this$dp$iv));
                           Modifier var100 = (Modifier)Modifier.Companion;
                           $i$f$getDp = 34;
                           int $i$f$getDp = 0;
                           Modifier var92 = SizeKt.height-3ABfNKs(var100, Dp.constructor-impl((float)$i$f$getDp));
                           $composer.startReplaceGroup(-1037480340);
                           boolean invalid$iv = $composer.changed(var6);
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var73 = 0;
                           Object var101;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var101 = it$iv;
                           } else {
                              int var74 = 0;
                              Object value$iv = <undefinedtype>::invoke$lambda$3$lambda$2$lambda$1$lambda$0;
                              $composer.updateRememberedValue(value$iv);
                              var101 = value$iv;
                           }

                           Function0 var95 = (Function0)var101;
                           $composer.endReplaceGroup();
                           ButtonKt.Button(var95, var92, false, (Shape)var89, var83, (ButtonElevation)null, (BorderStroke)null, var85, (MutableInteractionSource)null, ComposableSingletons$HospitalDashboardScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 817889328, 356);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           Painter var102 = PainterResources_androidKt.painterResource(drawable.ic_hospital_building, $composer, 0);
                           Modifier var10002 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 90;
                           int $i$f$getDp = 0;
                           ImageKt.Image(var102, (String)null, SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), (Alignment)null, (ContentScale)null, 0.0F, (ColorFilter)null, $composer, 432, 120);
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

                     private static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(Function1 $onNavigate) {
                        $onNavigate.invoke("hospital_appointments");
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 12582918, 120);
                  var300 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 16;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var300, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier modifier$ivx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                  int $changed$iv = 438;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  int $changed$iv$ivx = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
                  Function0 factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxxxxxx = 6 | 896 & $changed$iv$ivx << 6;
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
                  int $changed$ivxxxxxxx = 14 & $changed$iv$iv$ivxxxxxx >> 6;
                  int var57 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int $changedxxxxxx = 6 | 112 & $changed$iv >> 6;
                  RowScope var302 = (RowScope)RowScopeInstance.INSTANCE;
                  int var61 = 0;
                  TextStyle $this$cache$ivxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var63 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g("Quick Actions", (Modifier)null, var63, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$cache$ivxx, $composer, 6, 0, 65530);
                  $this$cache$ivxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  var63 = ColorKt.getBlueAccent();
                  Modifier var303 = (Modifier)Modifier.Companion;
                  boolean var320 = false;
                  Object var10002 = null;
                  Object var10003 = null;
                  $composer.startReplaceGroup(-941621940);
                  boolean invalid$iv = $composer.changed(var8);
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var69 = 0;
                  Object var10004;
                  if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10004 = it$iv;
                  } else {
                     Object value$iv = null;
                     Object var71 = null;
                     boolean var72 = false;
                     Modifier var73 = var303;
                     int var74 = 0;
                     Function0 value$iv = <undefinedtype>::invoke$lambda$21$lambda$2$lambda$1$lambda$0;
                     var303 = var73;
                     var320 = var72;
                     var10002 = var71;
                     var10003 = value$iv;
                     $composer.updateRememberedValue(value$iv);
                     var10004 = value$iv;
                  }

                  Function0 var77 = (Function0)var10004;
                  $composer.endReplaceGroup();
                  Modifier var78 = ClickableKt.clickable-XHw0xAI$default(var303, var320, (String)var10002, (Role)var10003, var77, 7, (Object)null);
                  TextKt.Text--4IGK_g("QR Scan", var78, var63, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$cache$ivxx, $composer, 6, 0, 65528);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var303 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var303, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier modifier$ivxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $i$f$getDp = 8;
                  int $i$f$getDp = 0;
                  Arrangement.Horizontal horizontalArrangement$ivx = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  $changed$iv = 54;
                  $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                  measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  $changed$iv$ivx = 112 & $changed$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxx);
                  factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxxxxx = 6 | 896 & $changed$iv$ivx << 6;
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
                  $changed$ivxxxxxxx = 14 & $changed$iv$iv$ivxxxxxx >> 6;
                  var57 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxxxx = 6 | 112 & $changed$iv >> 6;
                  RowScope $this$invoke_u24lambda_u2421_u24lambda_u2411 = (RowScope)RowScopeInstance.INSTANCE;
                  var61 = 0;
                  ImageVector var305 = AddKt.getAdd(Filled.INSTANCE);
                  String var321 = "Add Apt";
                  $composer.startReplaceGroup(-941608210);
                  int $i$f$forEach = $composer.changed(var8);
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  invalid$iv = (boolean)0;
                  if (!$i$f$forEach && it$iv != Composer.Companion.getEmpty()) {
                     var10002 = it$iv;
                  } else {
                     String $i$f$cachex = "Add Apt";
                     ImageVector it$ivxxxxx = var305;
                     var69 = 0;
                     Function0 value$iv = <undefinedtype>::invoke$lambda$21$lambda$11$lambda$4$lambda$3;
                     var305 = it$ivxxxxx;
                     var321 = $i$f$cachex;
                     $composer.updateRememberedValue(value$iv);
                     var10002 = value$iv;
                  }

                  Function0 var275 = (Function0)var10002;
                  $composer.endReplaceGroup();
                  HospitalDashboardScreenKt.DashboardActionIcon(var305, var321, var275, RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 48, 0);
                  var305 = PeopleAltKt.getPeopleAlt(Filled.INSTANCE);
                  var321 = "Patients";
                  $composer.startReplaceGroup(-941599638);
                  $i$f$forEach = $composer.changed(var8);
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  invalid$iv = (boolean)0;
                  if (!$i$f$forEach && it$iv != Composer.Companion.getEmpty()) {
                     var10002 = it$iv;
                  } else {
                     String var249 = "Patients";
                     ImageVector $this$cache$ivxxxxx = var305;
                     var69 = 0;
                     Function0 value$iv = <undefinedtype>::invoke$lambda$21$lambda$11$lambda$6$lambda$5;
                     var305 = $this$cache$ivxxxxx;
                     var321 = var249;
                     $composer.updateRememberedValue(value$iv);
                     var10002 = value$iv;
                  }

                  var275 = (Function0)var10002;
                  $composer.endReplaceGroup();
                  HospitalDashboardScreenKt.DashboardActionIcon(var305, var321, var275, RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 48, 0);
                  var305 = MedicalServicesKt.getMedicalServices(Filled.INSTANCE);
                  var321 = "Manage Tests";
                  $composer.startReplaceGroup(-941590873);
                  $i$f$forEach = $composer.changed(var8);
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  invalid$iv = (boolean)0;
                  if (!$i$f$forEach && it$iv != Composer.Companion.getEmpty()) {
                     var10002 = it$iv;
                  } else {
                     String var250 = "Manage Tests";
                     ImageVector $i$f$getDpxxx = var305;
                     var69 = 0;
                     Function0 value$iv = <undefinedtype>::invoke$lambda$21$lambda$11$lambda$8$lambda$7;
                     var305 = $i$f$getDpxxx;
                     var321 = var250;
                     $composer.updateRememberedValue(value$iv);
                     var10002 = value$iv;
                  }

                  var275 = (Function0)var10002;
                  $composer.endReplaceGroup();
                  HospitalDashboardScreenKt.DashboardActionIcon(var305, var321, var275, RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 48, 0);
                  var305 = InventoryKt.getInventory(Filled.INSTANCE);
                  var321 = "Inventory";
                  $composer.startReplaceGroup(-941582485);
                  $i$f$forEach = $composer.changed(var8);
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  invalid$iv = (boolean)0;
                  if (!$i$f$forEach && it$iv != Composer.Companion.getEmpty()) {
                     var10002 = it$iv;
                  } else {
                     String var251 = "Inventory";
                     ImageVector $i$f$getDpxxxx = var305;
                     var69 = 0;
                     Function0 value$iv = <undefinedtype>::invoke$lambda$21$lambda$11$lambda$10$lambda$9;
                     var305 = $i$f$getDpxxxx;
                     var321 = var251;
                     $composer.updateRememberedValue(value$iv);
                     var10002 = value$iv;
                  }

                  var275 = (Function0)var10002;
                  $composer.endReplaceGroup();
                  HospitalDashboardScreenKt.DashboardActionIcon(var305, var321, var275, RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 48, 0);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var309 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var309, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier modifier$ivxxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $i$f$getDp = 8;
                  int $i$f$getDp = 0;
                  Arrangement.Horizontal horizontalArrangement$ivxx = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  $changed$iv = 54;
                  $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                  measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivxx, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  $changed$iv$ivx = 112 & $changed$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxxx);
                  factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxxxxx = 6 | 896 & $changed$iv$ivx << 6;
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
                  $changed$ivxxxxxxx = 14 & $changed$iv$iv$ivxxxxxx >> 6;
                  var57 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxxxx = 6 | 112 & $changed$iv >> 6;
                  $this$invoke_u24lambda_u2421_u24lambda_u2411 = (RowScope)RowScopeInstance.INSTANCE;
                  var61 = 0;
                  HospitalDashboardScreenKt.StatCard-uDo3WH8(String.valueOf(RangesKt.coerceAtLeast(HospitalDashboardScreenKt.HospitalDashboardScreen$lambda$0(var9).size(), 32)), "Today's Apts", "â†— +12%", ColorKt.getSuccessGreen(), RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 432, 0);
                  HospitalDashboardScreenKt.StatCard-uDo3WH8(String.valueOf(RangesKt.coerceAtLeast(HospitalDashboardScreenKt.HospitalDashboardScreen$lambda$1(var10).size(), 126)), "Total Patients", "â†— +8%", ColorKt.getSuccessGreen(), RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 432, 0);
                  HospitalDashboardScreenKt.StatCard-uDo3WH8("58", "Tests Booked", "Active", ColorKt.getBlueAccent(), RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 438, 0);
                  HospitalDashboardScreenKt.StatCard-uDo3WH8("24", "Reports Ready", "Today", ColorKt.getWarningAmber(), RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 438, 0);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var309 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 18;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var309, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier modifier$ivxxxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Arrangement.Horizontal horizontalArrangement$ivxxx = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                  verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                  $changed$iv = 438;
                  $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivxxx, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  $changed$iv$ivx = 112 & $changed$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxxxx);
                  factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxxxxx = 6 | 896 & $changed$iv$ivx << 6;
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
                  $changed$ivxxxxxxx = 14 & $changed$iv$iv$ivxxxxxx >> 6;
                  var57 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxxxx = 6 | 112 & $changed$iv >> 6;
                  RowScope var311 = (RowScope)RowScopeInstance.INSTANCE;
                  var61 = 0;
                  $this$cache$ivxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  var63 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g("Today's Appointments", (Modifier)null, var63, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$cache$ivxx, $composer, 6, 0, 65530);
                  $this$cache$ivxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  var63 = ColorKt.getBlueAccent();
                  Modifier var312 = (Modifier)Modifier.Companion;
                  boolean var325 = false;
                  var10002 = null;
                  var10003 = null;
                  $composer.startReplaceGroup(-941508370);
                  invalid$iv = $composer.changed(var8);
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var69 = 0;
                  if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10004 = it$iv;
                  } else {
                     Object value$iv = null;
                     Object value$iv = null;
                     boolean var279 = false;
                     Modifier var281 = var312;
                     int var283 = 0;
                     Function0 value$iv = <undefinedtype>::invoke$lambda$21$lambda$15$lambda$14$lambda$13;
                     var312 = var281;
                     var325 = var279;
                     var10002 = value$iv;
                     var10003 = value$iv;
                     $composer.updateRememberedValue(value$iv);
                     var10004 = value$iv;
                  }

                  var77 = (Function0)var10004;
                  $composer.endReplaceGroup();
                  var78 = ClickableKt.clickable-XHw0xAI$default(var312, var325, (String)var10002, (Role)var10003, var77, 7, (Object)null);
                  TextKt.Text--4IGK_g("See All â†’", var78, var63, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$cache$ivxx, $composer, 6, 0, 65528);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var312 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var312, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  $i$f$getDp = 10;
                  int $i$f$getDp = 0;
                  Arrangement.Vertical verticalArrangement$ivx = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  $changed$iv = 48;
                  $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$ivx, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  $changed$iv$ivx = 112 & $changed$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxxxxx = 6 | 896 & $changed$iv$ivx << 6;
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
                  $changed$ivxxxxxxx = 14 & $changed$iv$iv$ivxxxxxx >> 6;
                  var57 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  $changedxxxxxx = 6 | 112 & $changed$iv >> 6;
                  Composer $composer = $composer;
                  ColumnScope var314 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  var61 = 0;
                  $composer.startReplaceGroup(-941498228);
                  Iterable $this$forEach$iv = (Iterable)CollectionsKt.take((Iterable)HospitalDashboardScreenKt.HospitalDashboardScreen$lambda$0(var9), 4);
                  $i$f$forEach = 0;

                  for(Object element$iv : $this$forEach$iv) {
                     final Appointment apt = (Appointment)element$iv;
                     $i$f$cache = 0;
                     $composer.startReplaceGroup(225316893);
                     var69 = $composer.changed(var8) | $composer.changed(apt);
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var280 = 0;
                     Object var315;
                     if (!var69 && it$iv != Composer.Companion.getEmpty()) {
                        var315 = it$iv;
                     } else {
                        int var282 = 0;
                        Object value$iv = <undefinedtype>::invoke$lambda$21$lambda$19$lambda$18$lambda$17$lambda$16;
                        $composer.updateRememberedValue(value$iv);
                        var315 = value$iv;
                     }

                     Function0 value$iv = (Function0)var315;
                     $composer.endReplaceGroup();
                     Function0 var316 = value$iv;
                     Modifier var326 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                     int $this$dp$iv = 14;
                     int $i$f$getDp = 0;
                     Shape var333 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                     long var335 = Color.Companion.getWhite-0d7_KjU();
                     $this$dp$iv = 1;
                     $i$f$getDp = 0;
                     SurfaceKt.Surface-o_FOJdg(var316, var326, false, var333, var335, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200()), (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(454355908, true, new Function2<Composer, Integer, Unit>() {
                        @Composable
                        @ComposableTarget(
                           applier = "androidx.compose.ui.UiComposable"
                        )
                        public final void invoke(Composer $composer, int $changed) {
                           if (($changed & 3) == 2 && $composer.getSkipping()) {
                              $composer.skipToGroupEnd();
                           } else {
                              if (ComposerKt.isTraceInProgress()) {
                                 ComposerKt.traceEventStart(454355908, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalDashboardScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HospitalDashboardScreen.kt:240)");
                              }

                              Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                              int $this$dp$iv = 12;
                              int $i$f$getDp = 0;
                              Modifier var3 = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                              Alignment.Vertical var91 = Alignment.Companion.getCenterVertically();
                              Arrangement.HorizontalOrVertical var92 = Arrangement.INSTANCE.getSpaceBetween();
                              Appointment var6 = apt;
                              int $changed$iv = 438;
                              int $i$f$Row = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                              MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var92, var91, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                              int $changed$iv$iv = 112 & $changed$iv << 3;
                              int $i$f$Layout = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                              int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                              CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                              Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var3);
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
                              RowScope var102 = (RowScope)RowScopeInstance.INSTANCE;
                              int var30 = 0;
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
                              int $changed$iv$iv$iv = 6 | 896 & $changed$iv$ivxx << 6;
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
                              int var54 = 6 | 112 & $changed$iv >> 6;
                              var102 = (RowScope)RowScopeInstance.INSTANCE;
                              int var57 = 0;
                              String var58 = var6.getTimeSlot();
                              TextStyle var59 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                              long var60 = ColorKt.getBlueAccent();
                              Modifier var104 = (Modifier)Modifier.Companion;
                              int $this$dp$iv = 68;
                              int $i$f$getDp = 0;
                              Modifier var64 = SizeKt.width-3ABfNKs(var104, Dp.constructor-impl((float)$this$dp$iv));
                              TextKt.Text--4IGK_g(var58, var64, var60, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var59, $composer, 48, 0, 65528);
                              byte $changed$ivx = 0;
                              int $i$f$Column = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                              Modifier modifier$iv = (Modifier)Modifier.Companion;
                              Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                              Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                              MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$ivx >> 3 | 112 & $changed$ivx >> 3);
                              $i$f$getDp = 112 & $changed$ivx << 3;
                              int $i$f$Layout = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                              int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                              CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                              Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                              Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
                              int $changed$iv$iv$ivxx = 6 | 896 & $i$f$getDp << 6;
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
                              int var75 = 0;
                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                              Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                              int var77 = 0;
                              int var79 = 0;
                              if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                                 $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                                 $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                              }

                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                              int var80 = 14 & $changed$iv$iv$ivxx >> 6;
                              int var82 = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                              int var83 = 6 | 112 & $changed$ivx >> 6;
                              ColumnScope var105 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                              int var86 = 0;
                              String var87 = var6.getPatientName();
                              TextStyle var88 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                              long var89 = ColorKt.getSlate900();
                              TextKt.Text--4IGK_g(var87, (Modifier)null, var89, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var88, $composer, 0, 0, 65530);
                              var87 = var6.getTestName();
                              var88 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(11), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                              var89 = ColorKt.getSlate500();
                              TextKt.Text--4IGK_g(var87, (Modifier)null, var89, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var88, $composer, 0, 0, 65530);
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
                              BadgeStyle var106;
                              switch (null.WhenMappings.$EnumSwitchMapping$0[var6.getStatus().ordinal()]) {
                                 case 1 -> var106 = BadgeStyle.SUCCESS;
                                 case 2 -> var106 = BadgeStyle.INFO;
                                 case 3 -> var106 = BadgeStyle.INFO;
                                 case 4 -> var106 = BadgeStyle.WARNING;
                                 default -> var106 = BadgeStyle.NEUTRAL;
                              }

                              BadgeStyle badgeStyle = var106;
                              MedQBadgesKt.MedQStatusBadge(StringsKt.replace$default(var6.getStatus().name(), "_", " ", false, 4, (Object)null), badgeStyle, (Modifier)null, $composer, 0, 4);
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

                        // $FF: synthetic class
                        
                        public class WhenMappings {
                           // $FF: synthetic field
                           public static final int[] $EnumSwitchMapping$0;

                           static {
                              int[] var0 = new int[AppointmentStatus.values().length];

                              try {
                                 var0[AppointmentStatus.CONFIRMED.ordinal()] = 1;
                              } catch (NoSuchFieldError var5) {
                              }

                              try {
                                 var0[AppointmentStatus.CHECKED_IN.ordinal()] = 2;
                              } catch (NoSuchFieldError var4) {
                              }

                              try {
                                 var0[AppointmentStatus.ARRIVED.ordinal()] = 3;
                              } catch (NoSuchFieldError var3) {
                              }

                              try {
                                 var0[AppointmentStatus.WAITING.ordinal()] = 4;
                              } catch (NoSuchFieldError var2) {
                              }

                              $EnumSwitchMapping$0 = var0;
                           }
                        }
                     }, $composer, 54), $composer, 24624, 6, 740);
                  }

                  $composer.endReplaceGroup();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var317 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 18;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var317, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TextStyle $this$dp$ivxxxxxxxxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var81 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g("Equipment Status", (Modifier)null, var81, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$ivxxxxxxxxx, $composer, 6, 0, 65530);
                  var317 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var317, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier $this$dp$ivxxxxxxxxxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $i$f$getDp = 8;
                  int $i$f$getDp = 0;
                  Arrangement.Horizontal horizontalArrangement$ivxxxx = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  $changed$iv = 54;
                  $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                  measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivxxxx, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  $changed$iv$ivx = 112 & $changed$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$ivxxxxxxxxxx);
                  factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxxxxx = 6 | 896 & $changed$iv$ivx << 6;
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
                  $changed$ivxxxxxxx = 14 & $changed$iv$iv$ivxxxxxx >> 6;
                  var57 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxxxx = 6 | 112 & $changed$iv >> 6;
                  $this$invoke_u24lambda_u2421_u24lambda_u2411 = (RowScope)RowScopeInstance.INSTANCE;
                  var61 = 0;
                  HospitalDashboardScreenKt.EquipmentCard-cf5BqRc("MRI Machine", "In Use", ColorKt.getWarningAmber(), RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 54, 0);
                  HospitalDashboardScreenKt.EquipmentCard-cf5BqRc("CT Scanner", "Available", ColorKt.getSuccessGreen(), RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 54, 0);
                  HospitalDashboardScreenKt.EquipmentCard-cf5BqRc("X-Ray", "In Use", ColorKt.getWarningAmber(), RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 54, 0);
                  HospitalDashboardScreenKt.EquipmentCard-cf5BqRc("Ultrasound", "Available", ColorKt.getSuccessGreen(), RowScope.weight$default($this$invoke_u24lambda_u2421_u24lambda_u2411, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 54, 0);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var317 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var317, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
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

            private static final Unit invoke$lambda$21$lambda$2$lambda$1$lambda$0(Function1 $onNavigate) {
               $onNavigate.invoke("hospital_qr_scanner");
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$21$lambda$11$lambda$4$lambda$3(Function1 $onNavigate) {
               $onNavigate.invoke("hospital_appointments");
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$21$lambda$11$lambda$6$lambda$5(Function1 $onNavigate) {
               $onNavigate.invoke("hospital_patients");
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$21$lambda$11$lambda$8$lambda$7(Function1 $onNavigate) {
               $onNavigate.invoke("hospital_tests");
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$21$lambda$11$lambda$10$lambda$9(Function1 $onNavigate) {
               $onNavigate.invoke("hospital_inventory");
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$21$lambda$15$lambda$14$lambda$13(Function1 $onNavigate) {
               $onNavigate.invoke("hospital_appointments");
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$21$lambda$19$lambda$18$lambda$17$lambda$16(Function1 $onNavigate, Appointment $apt) {
               $onNavigate.invoke("hospital_appointment_detail/" + $apt.getId());
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 805306800, 441);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var19 = $composer.endRestartGroup();
      if (var19 != null) {
         var19.updateScope(HospitalDashboardScreenKt::HospitalDashboardScreen$lambda$6);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void DashboardActionIcon(@NotNull final ImageVector icon, @NotNull final String label, @NotNull Function0<Unit> onClick, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var6) {
      Intrinsics.checkNotNullParameter(icon, "icon");
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(1201055149);
      int $dirty = $changed;
      if ((var6 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(icon) ? 4 : 2);
      }

      if ((var6 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(label) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ((var6 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if (($dirty & 1171) == 1170 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var6 & 8) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1201055149, $dirty, -1, "com.medq.app.ui.screens.hospital.DashboardActionIcon (HospitalDashboardScreen.kt:313)");
         }

         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         RoundedCornerShape var8 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         long var16 = Color.Companion.getWhite-0d7_KjU();
         int $this$dp$iv = 1;
         int $i$f$getDp = 0;
         BorderStroke var11 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
         $i$f$getDp = 68;
         int $i$f$getDp = 0;
         Modifier var17 = SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl((float)$i$f$getDp));
         SurfaceKt.Surface-o_FOJdg(onClick, var17, false, (Shape)var8, var16, 0L, 0.0F, 0.0F, var11, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(516884792, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(516884792, $changed, -1, "com.medq.app.ui.screens.hospital.DashboardActionIcon.<anonymous> (HospitalDashboardScreen.kt:321)");
                  }

                  Modifier modifier$iv = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.getCenter();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                  ImageVector var6 = icon;
                  String var7 = label;
                  int $changed$iv = 438;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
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
                  long var32 = ColorKt.getBlueAccent();
                  Modifier var42 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 22;
                  int $i$f$getDp = 0;
                  Modifier var36 = SizeKt.size-3ABfNKs(var42, Dp.constructor-impl((float)$this$dp$iv));
                  IconKt.Icon-ww6aTOc(var6, var7, var36, var32, $composer, 384, 0);
                  var42 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 4;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var42, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TextStyle var41 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(10), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  long var39 = ColorKt.getSlate700();
                  TextKt.Text--4IGK_g(var7, (Modifier)null, var39, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var41, $composer, 0, 0, 65530);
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
         }, $composer, 54), $composer, 24576 | 14 & $dirty >> 6, 6, 740);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(HospitalDashboardScreenKt::DashboardActionIcon$lambda$7);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void StatCard_uDo3WH8/* $FF was: StatCard-uDo3WH8*/(@NotNull final String number, @NotNull final String label, @NotNull final String growth, final long growthColor, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var8) {
      Intrinsics.checkNotNullParameter(number, "number");
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(growth, "growth");
      $composer = $composer.startRestartGroup(-483036531);
      int $dirty = $changed;
      if ((var8 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(number) ? 4 : 2);
      }

      if ((var8 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(label) ? 32 : 16;
      }

      if ((var8 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(growth) ? 256 : 128;
      }

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(growthColor) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(modifier) ? 16384 : 8192;
      }

      if (($dirty & 9363) == 9362 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var8 & 16) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-483036531, $dirty, -1, "com.medq.app.ui.screens.hospital.StatCard (HospitalDashboardScreen.kt:340)");
         }

         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         RoundedCornerShape var10 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         long var18 = Color.Companion.getWhite-0d7_KjU();
         int $this$dp$iv = 1;
         int $i$f$getDp = 0;
         BorderStroke var13 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
         $i$f$getDp = 76;
         int $i$f$getDp = 0;
         SurfaceKt.Surface-T9BRK9s(SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl((float)$i$f$getDp)), (Shape)var10, var18, 0L, 0.0F, 0.0F, var13, (Function2)ComposableLambdaKt.rememberComposableLambda(-1974175534, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1974175534, $changed, -1, "com.medq.app.ui.screens.hospital.StatCard.<anonymous> (HospitalDashboardScreen.kt:347)");
                  }

                  Modifier var10000 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 8;
                  int $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                  Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.getCenter();
                  String var6 = number;
                  String var7 = label;
                  String var8 = growth;
                  long var9 = growthColor;
                  int $changed$iv = 54;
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
                  ColumnScope var43 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var34 = 0;
                  TextStyle var35 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var36 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g(var6, (Modifier)null, var36, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var35, $composer, 0, 0, 65530);
                  var35 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(9), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  var36 = ColorKt.getSlate500();
                  TextKt.Text--4IGK_g(var7, (Modifier)null, var36, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 1, 0, (Function1)null, var35, $composer, 0, 3072, 57338);
                  var35 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(9), FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                  TextKt.Text--4IGK_g(var8, (Modifier)null, var9, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var35, $composer, 0, 0, 65530);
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
         }, $composer, 54), $composer, 12583296, 56);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(HospitalDashboardScreenKt::StatCard_uDo3WH8$lambda$8);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void EquipmentCard_cf5BqRc/* $FF was: EquipmentCard-cf5BqRc*/(@NotNull final String name, @NotNull final String status, final long statusColor, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var7) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(status, "status");
      $composer = $composer.startRestartGroup(-1922833024);
      int $dirty = $changed;
      if ((var7 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(name) ? 4 : 2);
      }

      if ((var7 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(status) ? 32 : 16;
      }

      if ((var7 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(statusColor) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if (($dirty & 1171) == 1170 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var7 & 8) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1922833024, $dirty, -1, "com.medq.app.ui.screens.hospital.EquipmentCard (HospitalDashboardScreen.kt:366)");
         }

         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         RoundedCornerShape var9 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         long var17 = Color.Companion.getWhite-0d7_KjU();
         int $this$dp$iv = 1;
         int $i$f$getDp = 0;
         BorderStroke var12 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
         $i$f$getDp = 68;
         int $i$f$getDp = 0;
         SurfaceKt.Surface-T9BRK9s(SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl((float)$i$f$getDp)), (Shape)var9, var17, 0L, 0.0F, 0.0F, var12, (Function2)ComposableLambdaKt.rememberComposableLambda(1856616709, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(1856616709, $changed, -1, "com.medq.app.ui.screens.hospital.EquipmentCard.<anonymous> (HospitalDashboardScreen.kt:373)");
                  }

                  Modifier var10000 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 6;
                  int $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                  Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.getCenter();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                  String var6 = name;
                  long var7 = statusColor;
                  String var9 = status;
                  int $changed$iv = 438;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
                  int var27 = 14 & $changed$iv$iv$ivx >> 6;
                  int var29 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var30 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var79 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var33 = 0;
                  TextStyle var34 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
                  FontWeight var35 = FontWeight.Companion.getBold();
                  long var36 = TextUnitKt.getSp(10);
                  TextStyle var38 = TextStyle.copy-p1EtxEg$default(var34, 0L, var36, var35, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                  long var39 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g(var6, (Modifier)null, var39, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 1, 0, (Function1)null, var38, $composer, 0, 3072, 57338);
                  Modifier var80 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 4;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var80, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var80 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 8;
                  $i$f$getDp = 0;
                  var80 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var80, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), Color.copy-wmQWz5c$default(var7, 0.15F, 0.0F, 0.0F, 0.0F, 14, (Object)null), (Shape)null, 2, (Object)null);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 2;
                  $i$f$getDp = 0;
                  Modifier var78 = PaddingKt.padding-VpY3zN4(var80, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  byte $changed$ivx = 0;
                  int $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                  Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                  boolean propagateMinConstraints$iv = false;
                  MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
                  int $changed$iv$iv = 112 & $changed$ivx << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var78);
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
                  int var58 = 14 & $changed$iv$iv$iv >> 6;
                  int var60 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int var61 = 6 | 112 & $changed$ivx >> 6;
                  BoxScope var83 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var64 = 0;
                  TextStyle var65 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(9), FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                  TextKt.Text--4IGK_g(var9, (Modifier)null, var7, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var65, $composer, 0, 0, 65530);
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
         }, $composer, 54), $composer, 12583296, 56);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(HospitalDashboardScreenKt::EquipmentCard_cf5BqRc$lambda$9);
      }

   }

   private static final List<Appointment> HospitalDashboardScreen$lambda$0(State<? extends List<Appointment>> $appointments$delegate) {
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List)$appointments$delegate.getValue();
   }

   private static final List<User> HospitalDashboardScreen$lambda$1(State<? extends List<User>> $patients$delegate) {
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List)$patients$delegate.getValue();
   }

   private static final List<InventoryItem> HospitalDashboardScreen$lambda$2(State<? extends List<InventoryItem>> $inventory$delegate) {
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List)$inventory$delegate.getValue();
   }

   private static final String HospitalDashboardScreen$lambda$4(MutableState<String> $selectedScheduleTab$delegate) {
      State $this$getValue$iv = (State)$selectedScheduleTab$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalDashboardScreen$lambda$5(MutableState<String> $selectedScheduleTab$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedScheduleTab$delegate.setValue(var1);
   }

   private static final Unit HospitalDashboardScreen$lambda$6(MedQRepository $repository, Function1 $onNavigate, int $$changed, Composer $composer, int $force) {
      HospitalDashboardScreen($repository, $onNavigate, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DashboardActionIcon$lambda$7(ImageVector $icon, String $label, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      DashboardActionIcon($icon, $label, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit StatCard_uDo3WH8$lambda$8(String $number, String $label, String $growth, long $growthColor, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      StatCard-uDo3WH8($number, $label, $growth, $growthColor, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit EquipmentCard_cf5BqRc$lambda$9(String $name, String $status, long $statusColor, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      EquipmentCard-cf5BqRc($name, $status, $statusColor, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }
}

