package com.medq.app.ui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.Icons.Outlined;
import androidx.compose.material.icons.filled.CalendarMonthKt;
import androidx.compose.material.icons.filled.DescriptionKt;
import androidx.compose.material.icons.filled.GridViewKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.MedicalServicesKt;
import androidx.compose.material.icons.filled.MedicationKt;
import androidx.compose.material.icons.filled.PeopleAltKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.medq.app.ui.theme.ColorKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

Ljava/util/List;", "HospitalNavItems", "getHospitalNavItems", "MedQBottomNavBar", "", "items", "currentRoute", "", "onNavigate", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_release"}
)
@SourceDebugExtension({"SMAP\nMedQBottomNav.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MedQBottomNav.kt\ncom/medq/app/ui/components/MedQBottomNavKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,97:1\n149#2:98\n149#2:99\n*S KotlinDebug\n*F\n+ 1 MedQBottomNav.kt\ncom/medq/app/ui/components/MedQBottomNavKt\n*L\n55#1:98\n57#1:99\n*E\n"})
public final class MedQBottomNavKt {
   @NotNull
   private static final List<BottomNavItem> PatientNavItems;
   @NotNull
   private static final List<BottomNavItem> HospitalNavItems;

   @NotNull
   public static final List<BottomNavItem> getPatientNavItems() {
      return PatientNavItems;
   }

   @NotNull
   public static final List<BottomNavItem> getHospitalNavItems() {
      return HospitalNavItems;
   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void MedQBottomNavBar(@NotNull final List<BottomNavItem> items, @NotNull final String currentRoute, @NotNull final Function1<? super String, Unit> onNavigate, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var6) {
      Intrinsics.checkNotNullParameter(items, "items");
      Intrinsics.checkNotNullParameter(currentRoute, "currentRoute");
      Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
      $composer = $composer.startRestartGroup(-1322158239);
      int $dirty = $changed;
      if ((var6 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changedInstance(items) ? 4 : 2);
      }

      if ((var6 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(currentRoute) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onNavigate) ? 256 : 128;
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
            ComposerKt.traceEventStart(-1322158239, $dirty, -1, "com.medq.app.ui.components.MedQBottomNavBar (MedQBottomNav.kt:50)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 20;
         $i$f$getDp = 0;
         float var10002 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 20;
         $i$f$getDp = 0;
         Modifier var8 = ShadowKt.shadow-s4CzXII$default(var10000, var10001, (Shape)RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(var10002, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 12, (Object)null), false, 0L, 0L, 28, (Object)null);
         long var17 = Color.Companion.getWhite-0d7_KjU();
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         float var22 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 20;
         $i$f$getDp = 0;
         RoundedCornerShape var11 = RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(var22, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 12, (Object)null);
         SurfaceKt.Surface-T9BRK9s(var8, (Shape)var11, var17, 0L, 0.0F, 0.0F, (BorderStroke)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1739367676, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(1739367676, $changed, -1, "com.medq.app.ui.components.MedQBottomNavBar.<anonymous> (MedQBottomNav.kt:58)");
                  }

                  Modifier modifier$iv = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 8;
                  int $i$f$getDp = 0;
                  float var4 = Dp.constructor-impl((float)$this$dp$iv);
                  $i$f$getDp = 4;
                  int $i$f$getDp = 0;
                  float verticalAlignment$iv = Dp.constructor-impl((float)$i$f$getDp);
                  modifier$iv = PaddingKt.padding-VpY3zN4(modifier$iv, verticalAlignment$iv, var4);
                  Arrangement.Horizontal var78 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceAround();
                  Alignment.Vertical var80 = Alignment.Companion.getCenterVertically();
                  List var82 = items;
                  String var83 = currentRoute;
                  Function1 var8 = onNavigate;
                  int $changed$iv = 432;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var78, var80, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  int $changed$iv$ivx = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$iv = 6 | 896 & $changed$iv$ivx << 6;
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
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var29 = 6 | 112 & $changed$iv >> 6;
                  Composer $composer = $composer;
                  RowScope var10000 = (RowScope)RowScopeInstance.INSTANCE;
                  int var32 = 0;
                  $composer.startReplaceGroup(144462834);

                  for(BottomNavItem item : var82) {
                     boolean isSelected = Intrinsics.areEqual(var83, item.getRoute());
                     ImageVector icon = isSelected ? item.getSelectedIcon() : item.getUnselectedIcon();
                     long tint = isSelected ? ColorKt.getBlueAccent() : ColorKt.getSlate400();
                     Modifier var100 = (Modifier)Modifier.Companion;
                     boolean var10001 = false;
                     Object var10002 = null;
                     Object var10003 = null;
                     $composer.startReplaceGroup(144472383);
                     boolean invalid$iv = $composer.changed(var8) | $composer.changed(item);
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var43 = 0;
                     Object var10004;
                     if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                        var10004 = it$iv;
                     } else {
                        Object var44 = null;
                        Object var45 = null;
                        boolean var46 = false;
                        Modifier var47 = var100;
                        int var48 = 0;
                        Function0 value$iv = <undefinedtype>::invoke$lambda$3$lambda$1$lambda$0;
                        var100 = var47;
                        var10001 = var46;
                        var10002 = var45;
                        var10003 = var44;
                        $composer.updateRememberedValue(value$iv);
                        var10004 = value$iv;
                     }

                     Function0 var51 = (Function0)var10004;
                     $composer.endReplaceGroup();
                     var100 = ClickableKt.clickable-XHw0xAI$default(var100, var10001, (String)var10002, (Role)var10003, var51, 7, (Object)null);
                     int $this$dp$iv = 8;
                     int $i$f$getDp = 0;
                     float var105 = Dp.constructor-impl((float)$this$dp$iv);
                     $this$dp$iv = 4;
                     $i$f$getDp = 0;
                     Modifier var93 = PaddingKt.padding-VpY3zN4(var100, var105, Dp.constructor-impl((float)$this$dp$iv));
                     Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                     $i$f$cache = 384;
                     int $i$f$Column = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                     Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                     MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
                     int $changed$iv$iv = 112 & $i$f$cache << 3;
                     int $i$f$Layout = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                     int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                     CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                     Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var93);
                     Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
                     int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$iv << 6;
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
                     int var59 = 0;
                     Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                     Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                     Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                     int var61 = 0;
                     int var63 = 0;
                     if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                        $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                     }

                     Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                     int var64 = 14 & $changed$iv$iv$ivx >> 6;
                     int var66 = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                     int var67 = 6 | 112 & $i$f$cache >> 6;
                     ColumnScope var102 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                     int var70 = 0;
                     String var71 = item.getLabel();
                     Modifier var103 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 24;
                     int $i$f$getDp = 0;
                     Modifier var74 = SizeKt.size-3ABfNKs(var103, Dp.constructor-impl((float)$this$dp$iv));
                     IconKt.Icon-ww6aTOc(icon, var71, var74, tint, $composer, 384, 0);
                     var103 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 3;
                     int $i$f$getDp = 0;
                     SpacerKt.Spacer(SizeKt.height-3ABfNKs(var103, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                     String var95 = item.getLabel();
                     TextStyle var96 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
                     FontWeight var97 = isSelected ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal();
                     long var75 = TextUnitKt.getSp(11);
                     TextStyle var99 = TextStyle.copy-p1EtxEg$default(var96, 0L, var75, var97, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                     TextKt.Text--4IGK_g(var95, (Modifier)null, tint, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var99, $composer, 0, 0, 65530);
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     $composer.endNode();
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     ComposerKt.sourceInformationMarkerEnd($composer);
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

            private static final Unit invoke$lambda$3$lambda$1$lambda$0(Function1 $onNavigate, BottomNavItem $item) {
               $onNavigate.invoke($item.getRoute());
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 12583296, 120);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var23 = $composer.endRestartGroup();
      if (var23 != null) {
         var23.updateScope(MedQBottomNavKt::MedQBottomNavBar$lambda$0);
      }

   }

   private static final Unit MedQBottomNavBar$lambda$0(List $items, String $currentRoute, Function1 $onNavigate, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      MedQBottomNavBar($items, $currentRoute, $onNavigate, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   static {
      BottomNavItem[] var0 = new BottomNavItem[]{new BottomNavItem("patient_home", "Home", HomeKt.getHome(Filled.INSTANCE), androidx.compose.material.icons.outlined.HomeKt.getHome(Outlined.INSTANCE)), new BottomNavItem("patient_bookings", "Bookings", CalendarMonthKt.getCalendarMonth(Filled.INSTANCE), androidx.compose.material.icons.outlined.CalendarMonthKt.getCalendarMonth(Outlined.INSTANCE)), new BottomNavItem("patient_meds", "Meds", MedicationKt.getMedication(Filled.INSTANCE), androidx.compose.material.icons.outlined.MedicationKt.getMedication(Outlined.INSTANCE)), new BottomNavItem("patient_reports", "Reports", DescriptionKt.getDescription(Filled.INSTANCE), androidx.compose.material.icons.outlined.DescriptionKt.getDescription(Outlined.INSTANCE)), new BottomNavItem("patient_profile", "Profile", PersonKt.getPerson(Filled.INSTANCE), androidx.compose.material.icons.outlined.PersonKt.getPerson(Outlined.INSTANCE))};
      PatientNavItems = CollectionsKt.listOf(var0);
      var0 = new BottomNavItem[]{new BottomNavItem("hospital_home", "Home", HomeKt.getHome(Filled.INSTANCE), androidx.compose.material.icons.outlined.HomeKt.getHome(Outlined.INSTANCE)), new BottomNavItem("hospital_appointments", "Appointments", CalendarMonthKt.getCalendarMonth(Filled.INSTANCE), androidx.compose.material.icons.outlined.CalendarMonthKt.getCalendarMonth(Outlined.INSTANCE)), new BottomNavItem("hospital_patients", "Patients", PeopleAltKt.getPeopleAlt(Filled.INSTANCE), androidx.compose.material.icons.outlined.PeopleAltKt.getPeopleAlt(Outlined.INSTANCE)), new BottomNavItem("hospital_tests", "Tests", MedicalServicesKt.getMedicalServices(Filled.INSTANCE), androidx.compose.material.icons.outlined.MedicalServicesKt.getMedicalServices(Outlined.INSTANCE)), new BottomNavItem("hospital_more", "More", GridViewKt.getGridView(Filled.INSTANCE), androidx.compose.material.icons.outlined.GridViewKt.getGridView(Outlined.INSTANCE))};
      HospitalNavItems = CollectionsKt.listOf(var0);
   }
}

