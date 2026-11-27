package com.medq.app.ui.screens.auth;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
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
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.Brush.Companion;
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
import androidx.compose.ui.unit.TextUnitKt;
import com.medq.app.R.drawable;
import com.medq.app.data.model.UserRole;
import com.medq.app.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "RoleSelectionCard", "title", "", "description", "vectorIcon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "drawableIconRes", "", "isSelected", "", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_release", "selectedRole"}
)
@SourceDebugExtension({"SMAP\nRoleSelectionScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoleSelectionScreen.kt\ncom/medq/app/ui/screens/auth/RoleSelectionScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,340:1\n1225#2,6:341\n1225#2,6:583\n1225#2,6:590\n1225#2,6:597\n71#3:347\n68#3,6:348\n74#3:382\n71#3:383\n68#3,6:384\n74#3:418\n78#3:422\n78#3:615\n79#4,6:354\n86#4,4:369\n90#4,2:379\n79#4,6:390\n86#4,4:405\n90#4,2:415\n94#4:421\n79#4,6:429\n86#4,4:444\n90#4,2:454\n79#4,6:466\n86#4,4:481\n90#4,2:491\n79#4,6:504\n86#4,4:519\n90#4,2:529\n79#4,6:543\n86#4,4:558\n90#4,2:568\n94#4:574\n94#4:578\n94#4:606\n94#4:610\n94#4:614\n368#5,9:360\n377#5:381\n368#5,9:396\n377#5:417\n378#5,2:419\n368#5,9:435\n377#5:456\n368#5,9:472\n377#5:493\n368#5,9:510\n377#5:531\n368#5,9:549\n377#5:570\n378#5,2:572\n378#5,2:576\n378#5,2:604\n378#5,2:608\n378#5,2:612\n4034#6,6:373\n4034#6,6:409\n4034#6,6:448\n4034#6,6:485\n4034#6,6:523\n4034#6,6:562\n86#7:423\n84#7,5:424\n89#7:457\n86#7:459\n83#7,6:460\n89#7:494\n86#7:535\n82#7,7:536\n89#7:571\n93#7:575\n93#7:607\n93#7:611\n149#8:458\n149#8:495\n149#8:533\n149#8:534\n149#8:580\n149#8:581\n149#8:582\n149#8:589\n149#8:596\n149#8:603\n149#8:616\n149#8:617\n159#8:618\n149#8:619\n149#8:620\n99#9:496\n95#9,7:497\n102#9:532\n106#9:579\n81#10:621\n107#10,2:622\n*S KotlinDebug\n*F\n+ 1 RoleSelectionScreen.kt\ncom/medq/app/ui/screens/auth/RoleSelectionScreenKt\n*L\n45#1:341,6\n167#1:583,6\n178#1:590,6\n189#1:597,6\n47#1:347\n47#1:348,6\n47#1:382\n53#1:383\n53#1:384,6\n53#1:418\n53#1:422\n47#1:615\n47#1:354,6\n47#1:369,4\n47#1:379,2\n53#1:390,6\n53#1:405,4\n53#1:415,2\n53#1:421\n84#1:429,6\n84#1:444,4\n84#1:454,2\n92#1:466,6\n92#1:481,4\n92#1:491,2\n103#1:504,6\n103#1:519,4\n103#1:529,2\n113#1:543,6\n113#1:558,4\n113#1:568,2\n113#1:574\n103#1:578\n92#1:606\n84#1:610\n47#1:614\n47#1:360,9\n47#1:381\n53#1:396,9\n53#1:417\n53#1:419,2\n84#1:435,9\n84#1:456\n92#1:472,9\n92#1:493\n103#1:510,9\n103#1:531\n113#1:549,9\n113#1:570\n113#1:572,2\n103#1:576,2\n92#1:604,2\n84#1:608,2\n47#1:612,2\n47#1:373,6\n53#1:409,6\n84#1:448,6\n92#1:485,6\n103#1:523,6\n113#1:562,6\n84#1:423\n84#1:424,5\n84#1:457\n92#1:459\n92#1:460,6\n92#1:494\n113#1:535\n113#1:536,7\n113#1:571\n113#1:575\n92#1:607\n84#1:611\n97#1:458\n100#1:495\n110#1:533\n112#1:534\n134#1:580\n147#1:581\n159#1:582\n170#1:589\n181#1:596\n192#1:603\n244#1:616\n245#1:617\n248#1:618\n248#1:619\n251#1:620\n103#1:496\n103#1:497,7\n103#1:532\n103#1:579\n45#1:621\n45#1:622,2\n*E\n"})
public final class RoleSelectionScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void RoleSelectionScreen(@NotNull final Function1<? super UserRole, Unit> onRoleSelected, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onRoleSelected, "onRoleSelected");
      $composer = $composer.startRestartGroup(-2018607841);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changedInstance(onRoleSelected) ? 4 : 2);
      }

      if (($dirty & 3) == 2 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2018607841, $dirty, -1, "com.medq.app.ui.screens.auth.RoleSelectionScreen (RoleSelectionScreen.kt:43)");
         }

         $composer.startReplaceGroup(32799393);
         boolean propagateMinConstraints$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var10 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var11 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(UserRole.PATIENT, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState var5 = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState selectedRole$delegate = var5;
         Modifier var160 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), ColorKt.getBlueBackground(), (Shape)null, 2, (Object)null);
         $i$f$cache = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         int $changed$iv$iv = 112 & $i$f$cache << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var160);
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
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         int var28 = 6 | 112 & $i$f$cache >> 6;
         BoxScope $this$RoleSelectionScreen_u24lambda_u2414 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var31 = 0;
         Modifier modifier$iv = $this$RoleSelectionScreen_u24lambda_u2414.align(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), 0.26F), Alignment.Companion.getTopCenter());
         byte $changed$iv = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
         int var47 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var49 = 0;
         int var51 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         int var54 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         int $changed = 6 | 112 & $changed$iv >> 6;
         BoxScope var250 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var58 = 0;
         ImageKt.Image(PainterResources_androidKt.painterResource(drawable.img_role_hospital_header, $composer, 0), (String)null, SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), (Alignment)null, ContentScale.Companion.getCrop(), 0.0F, (ColorFilter)null, $composer, 25008, 104);
         Modifier var251 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         Brush.Companion var10001 = Brush.Companion;
         Color[] var59 = new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.getBlueBackground(), 0.7F, 0.0F, 0.0F, 0.0F, 14, (Object)null)), Color.box-impl(ColorKt.getBlueBackground())};
         BoxKt.Box(BackgroundKt.background$default(var251, Companion.verticalGradient-8A-3gB4$default(var10001, CollectionsKt.listOf(var59), 0.0F, 0.0F, 0, 14, (Object)null), (Shape)null, 0.0F, 6, (Object)null), $composer, 0);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         modifier$iv = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null)));
         Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.getSpaceBetween();
         $changed$iv = 48;
         $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
         Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         $changed$iv$iv = 112 & $changed$iv << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
         factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         $i$f$ReusableComposeNode = 0;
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

         $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
         var47 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         var49 = 0;
         var51 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         var54 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         $changed = 6 | 112 & $changed$iv >> 6;
         ColumnScope $this$RoleSelectionScreen_u24lambda_u2414_u24lambda_u2413 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         var58 = 0;
         var251 = ScrollKt.verticalScroll$default(ColumnScope.weight$default($this$RoleSelectionScreen_u24lambda_u2414_u24lambda_u2413, SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), 1.0F, false, 2, (Object)null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior)null, false, 14, (Object)null);
         int $this$dp$iv = 24;
         int $i$f$getDp = 0;
         Modifier var191 = PaddingKt.padding-VpY3zN4$default(var251, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 2, (Object)null);
         Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
         short $changed$iv = 384;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
         Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var191);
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
         int var74 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var76 = 0;
         int var78 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var79 = 14 & $changed$iv$iv$iv >> 6;
         int var81 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         int var82 = 6 | 112 & $changed$iv >> 6;
         ColumnScope var253 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var85 = 0;
         Modifier var254 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var254, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         Alignment.Vertical $this$dp$iv = Alignment.Companion.getCenterVertically();
         Arrangement.HorizontalOrVertical $i$f$getDp = Arrangement.INSTANCE.getCenter();
         int $i$f$cache = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         Modifier modifier$iv = (Modifier)Modifier.Companion;
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$i$f$getDp, $this$dp$iv, $composer, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
         int $changed$iv$iv = 112 & $i$f$cache << 3;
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
         int var101 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var103 = 0;
         int var105 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var106 = 14 & $changed$iv$iv$iv >> 6;
         int var108 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int var109 = 6 | 112 & $i$f$cache >> 6;
         RowScope var255 = (RowScope)RowScopeInstance.INSTANCE;
         int var112 = 0;
         Painter var256 = PainterResources_androidKt.painterResource(drawable.ic_medq_logo, $composer, 0);
         Modifier var10002 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 36;
         int $i$f$getDp = 0;
         ImageKt.Image(var256, "MedQ Logo", SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), (Alignment)null, (ContentScale)null, 0.0F, (ColorFilter)null, $composer, 432, 120);
         Modifier var257 = (Modifier)Modifier.Companion;
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(var257, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         byte $changed$iv = 0;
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
         int var128 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var130 = 0;
         int var132 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var133 = 14 & $changed$iv$iv$iv >> 6;
         int var135 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         int var136 = 6 | 112 & $changed$iv >> 6;
         ColumnScope var258 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var139 = 0;
         TextStyle var140 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge();
         FontWeight var141 = FontWeight.Companion.getBold();
         long var142 = TextUnitKt.getSp(20);
         long var144 = TextUnitKt.getSp((double)0.5F);
         TextStyle var146 = TextStyle.copy-p1EtxEg$default(var140, 0L, var142, var141, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, var144, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777081, (Object)null);
         long var147 = ColorKt.getNavyPrimary();
         TextKt.Text--4IGK_g("MedQ", (Modifier)null, var147, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var146, $composer, 6, 0, 65530);
         var146 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(10), FontWeight.Companion.getMedium(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
         var147 = ColorKt.getSlate500();
         TextKt.Text--4IGK_g("Your Health, Connected", (Modifier)null, var147, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var146, $composer, 6, 0, 65530);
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
         Modifier var259 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var259, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextStyle $i$f$getDp = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineMedium();
         FontWeight invalid$iv = FontWeight.Companion.getBold();
         long var149 = TextUnitKt.getSp(24);
         TextStyle $this$dp$iv = TextStyle.copy-p1EtxEg$default($i$f$getDp, 0L, var149, invalid$iv, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
         long var151 = ColorKt.getSlate900();
         $i$f$cache = TextAlign.Companion.getCenter-e0LSkKk();
         TextKt.Text--4IGK_g("Welcome to MedQ", (Modifier)null, var151, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, TextAlign.box-impl($i$f$cache), 0L, 0, false, 0, 0, (Function1)null, $this$dp$iv, $composer, 6, 0, 65018);
         var259 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var259, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextStyle $this$dp$iv = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, TextUnitKt.getSp(14), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, TextUnitKt.getSp(20), (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16646141, (Object)null);
         var151 = ColorKt.getSlate500();
         $i$f$cache = TextAlign.Companion.getCenter-e0LSkKk();
         TextKt.Text--4IGK_g("Choose your account type to continue", (Modifier)null, var151, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, TextAlign.box-impl($i$f$cache), 0L, 0, false, 0, 0, (Function1)null, $this$dp$iv, $composer, 6, 0, 65018);
         var259 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 26;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var259, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         String var262 = "Patient";
         String var269 = "Book tests, manage medicines, view reports and more";
         ImageVector var272 = PersonKt.getPerson(Filled.INSTANCE);
         Object var10003 = null;
         boolean var10004 = RoleSelectionScreen$lambda$1(selectedRole$delegate) == UserRole.PATIENT;
         $composer.startReplaceGroup(1025883828);
         boolean invalid$iv = false;
         $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var225 = 0;
         Object var10005;
         if (it$iv == Composer.Companion.getEmpty()) {
            boolean var153 = var10004;
            Object var154 = null;
            ImageVector var155 = var272;
            String var156 = "Book tests, manage medicines, view reports and more";
            String var157 = "Patient";
            $changed$iv$iv = 0;
            Function0 value$iv = RoleSelectionScreenKt::RoleSelectionScreen$lambda$14$lambda$13$lambda$12$lambda$7$lambda$6;
            var262 = var157;
            var269 = var156;
            var272 = var155;
            var10003 = var154;
            var10004 = var153;
            $composer.updateRememberedValue(value$iv);
            var10005 = value$iv;
         } else {
            var10005 = it$iv;
         }

         Function0 var199 = (Function0)var10005;
         $composer.endReplaceGroup();
         RoleSelectionCard(var262, var269, var272, (Integer)var10003, var10004, var199, $composer, 196662, 8);
         Modifier var263 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 12;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var263, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         String var264 = "Hospital";
         var269 = "Manage appointments, patients and tests";
         Object var273 = null;
         Integer var275 = drawable.ic_hospital_role;
         var10004 = RoleSelectionScreen$lambda$1(selectedRole$delegate) == UserRole.HOSPITAL;
         $composer.startReplaceGroup(1025898933);
         invalid$iv = false;
         $i$f$cache = 0;
         it$iv = $composer.rememberedValue();
         var225 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            boolean var238 = var10004;
            Integer var240 = var275;
            Object var242 = null;
            String var244 = "Manage appointments, patients and tests";
            String var246 = "Hospital";
            $changed$iv$iv = 0;
            Function0 value$iv = RoleSelectionScreenKt::RoleSelectionScreen$lambda$14$lambda$13$lambda$12$lambda$9$lambda$8;
            var264 = var246;
            var269 = var244;
            var273 = var242;
            var275 = var240;
            var10004 = var238;
            $composer.updateRememberedValue(value$iv);
            var10005 = value$iv;
         } else {
            var10005 = it$iv;
         }

         Function0 var201 = (Function0)var10005;
         $composer.endReplaceGroup();
         RoleSelectionCard(var264, var269, (ImageVector)var273, var275, var10004, var201, $composer, 196662, 4);
         Modifier var265 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 12;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var265, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         String var266 = "Admin";
         var269 = "Manage platform and hospital data";
         var273 = null;
         var275 = drawable.ic_admin_role;
         var10004 = RoleSelectionScreen$lambda$1(selectedRole$delegate) == UserRole.ADMIN;
         $composer.startReplaceGroup(1025913490);
         invalid$iv = false;
         $i$f$cache = 0;
         it$iv = $composer.rememberedValue();
         var225 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            boolean var239 = var10004;
            Integer var241 = var275;
            Object var243 = null;
            String var245 = "Manage platform and hospital data";
            String var247 = "Admin";
            $changed$iv$iv = 0;
            Function0 value$iv = RoleSelectionScreenKt::RoleSelectionScreen$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10;
            var266 = var247;
            var269 = var245;
            var273 = var243;
            var275 = var241;
            var10004 = var239;
            $composer.updateRememberedValue(value$iv);
            var10005 = value$iv;
         } else {
            var10005 = it$iv;
         }

         Function0 var203 = (Function0)var10005;
         $composer.endReplaceGroup();
         RoleSelectionCard(var266, var269, (ImageVector)var273, var275, var10004, var203, $composer, 196662, 4);
         Modifier var267 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 16;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var267, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), (Shape)null, Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0F, 0.0F, (BorderStroke)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1627648330, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1627648330, $changed, -1, "com.medq.app.ui.screens.auth.RoleSelectionScreen.<anonymous>.<anonymous>.<anonymous> (RoleSelectionScreen.kt:199)");
                  }

                  Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 24;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 14;
                  $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  Function1 var6 = onRoleSelected;
                  MutableState var7 = selectedRole$delegate;
                  int $changed$iv = 6;
                  int $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                  Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                  boolean propagateMinConstraints$iv = false;
                  MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int var28 = 6 | 112 & $changed$iv >> 6;
                  BoxScope var49 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var31 = 0;
                  $composer.startReplaceGroup(-1200046960);
                  boolean invalid$iv = $composer.changed(var6);
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var36 = 0;
                  Object var50;
                  if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                     var50 = it$iv;
                  } else {
                     int var37 = 0;
                     Object value$iv = <undefinedtype>::invoke$lambda$2$lambda$1$lambda$0;
                     $composer.updateRememberedValue(value$iv);
                     var50 = value$iv;
                  }

                  Function0 var39 = (Function0)var50;
                  $composer.endReplaceGroup();
                  Function0 var51 = var39;
                  Modifier var52 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 52;
                  int $i$f$getDp = 0;
                  var52 = SizeKt.height-3ABfNKs(var52, Dp.constructor-impl((float)$this$dp$iv));
                  $this$dp$iv = 14;
                  $i$f$getDp = 0;
                  Shape var10003 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  ButtonColors var10004 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer, 48 | ButtonDefaults.$stable << 12, 12);
                  $this$dp$iv = 2;
                  $i$f$getDp = 0;
                  ButtonKt.Button(var51, var52, false, var10003, var10004, ButtonDefaults.INSTANCE.buttonElevation-R_JCAzs(Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 0.0F, 0.0F, $composer, 6 | ButtonDefaults.$stable << 15, 30), (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$RoleSelectionScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 805306416, 452);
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

            private static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onRoleSelected, MutableState $selectedRole$delegate) {
               $onRoleSelected.invoke(RoleSelectionScreenKt.RoleSelectionScreen$lambda$1($selectedRole$delegate));
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 12583302, 122);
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

      ScopeUpdateScope var268 = $composer.endRestartGroup();
      if (var268 != null) {
         var268.updateScope(RoleSelectionScreenKt::RoleSelectionScreen$lambda$15);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   private static final void RoleSelectionCard(final String title, final String description, final ImageVector vectorIcon, final Integer drawableIconRes, final boolean isSelected, Function0<Unit> onClick, Composer $composer, int $changed, int var8) {
      $composer = $composer.startRestartGroup(-787677677);
      int $dirty = $changed;
      if ((var8 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(title) ? 4 : 2);
      }

      if ((var8 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(description) ? 32 : 16;
      }

      if ((var8 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(vectorIcon) ? 256 : 128;
      }

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(drawableIconRes) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(isSelected) ? 16384 : 8192;
      }

      if ((var8 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
      }

      if (($dirty & 74899) == 74898 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var8 & 4) != 0) {
            vectorIcon = null;
         }

         if ((var8 & 8) != 0) {
            drawableIconRes = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-787677677, $dirty, -1, "com.medq.app.ui.screens.auth.RoleSelectionCard (RoleSelectionScreen.kt:238)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         int $this$dp$iv = 76;
         int $i$f$getDp = 0;
         Modifier var10 = SizeKt.height-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
         $i$f$getDp = 14;
         int $i$f$getDp = 0;
         RoundedCornerShape var19 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
         long var21 = isSelected ? androidx.compose.ui.graphics.ColorKt.Color(4293981951L) : Color.Companion.getWhite-0d7_KjU();
         float var28;
         if (isSelected) {
            double $this$dp$iv = (double)1.5F;
            int $i$f$getDp = 0;
            var28 = Dp.constructor-impl((float)$this$dp$iv);
         } else {
            int $this$dp$iv = 1;
            int $i$f$getDp = 0;
            var28 = Dp.constructor-impl((float)$this$dp$iv);
         }

         BorderStroke var14 = BorderStrokeKt.BorderStroke-cXLIe8U(var28, isSelected ? ColorKt.getBlueAccent() : ColorKt.getSlate200());
         if (isSelected) {
            int $this$dp$iv = 2;
            int $i$f$getDp = 0;
            var28 = Dp.constructor-impl((float)$this$dp$iv);
         } else {
            int $this$dp$iv = 1;
            int $i$f$getDp = 0;
            var28 = Dp.constructor-impl((float)$this$dp$iv);
         }

         float var23 = var28;
         SurfaceKt.Surface-o_FOJdg(onClick, var10, false, (Shape)var19, var21, 0L, 0.0F, var23, var14, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1471848034, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1471848034, $changed, -1, "com.medq.app.ui.screens.auth.RoleSelectionCard.<anonymous> (RoleSelectionScreen.kt:252)");
                  }

                  Modifier var10000 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  Modifier modifier$ivxx = PaddingKt.padding-VpY3zN4$default(var10000, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 2, (Object)null);
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                  boolean var6 = isSelected;
                  ImageVector var7 = vectorIcon;
                  String var8 = title;
                  Integer var9 = drawableIconRes;
                  String var10 = description;
                  int $changed$iv = 390;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var31 = 6 | 112 & $changed$iv >> 6;
                  RowScope $this$invoke_u24lambda_u243 = (RowScope)RowScopeInstance.INSTANCE;
                  int var34 = 0;
                  var10000 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 44;
                  int $i$f$getDp = 0;
                  var10000 = SizeKt.size-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                  $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  Modifier modifier$ivxxx = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var10000, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), var6 ? ColorKt.getBluePastel() : ColorKt.getSlate100(), (Shape)null, 2, (Object)null);
                  Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                  byte $changed$ivxxx = 48;
                  int $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                  boolean propagateMinConstraints$iv = false;
                  MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
                  int $changed$iv$ivxxx = 112 & $changed$ivxxx << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxxx);
                  Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxxx = 6 | 896 & $changed$iv$ivxxx << 6;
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
                  int $changed$ivxxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
                  int var57 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int $changedxxx = 6 | 112 & $changed$ivxxx >> 6;
                  BoxScope var155 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var61 = 0;
                  if (var7 != null) {
                     $composer.startReplaceGroup(-1000620541);
                     long var62 = var6 ? ColorKt.getBlueAccent() : ColorKt.getSlate600();
                     Modifier var156 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 22;
                     int $i$f$getDp = 0;
                     Modifier var66 = SizeKt.size-3ABfNKs(var156, Dp.constructor-impl((float)$this$dp$iv));
                     IconKt.Icon-ww6aTOc(var7, var8, var66, var62, $composer, 384, 0);
                     $composer.endReplaceGroup();
                  } else if (var9 != null) {
                     $composer.startReplaceGroup(-1000289492);
                     Painter var67 = PainterResources_androidKt.painterResource(var9, $composer, 0);
                     long var68 = var6 ? ColorKt.getBlueAccent() : ColorKt.getSlate600();
                     Modifier var157 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 22;
                     int $i$f$getDp = 0;
                     Modifier var142 = SizeKt.size-3ABfNKs(var157, Dp.constructor-impl((float)$this$dp$iv));
                     IconKt.Icon-ww6aTOc(var67, var8, var142, var68, $composer, 384, 0);
                     $composer.endReplaceGroup();
                  } else {
                     $composer.startReplaceGroup(-999981011);
                     $composer.endReplaceGroup();
                  }

                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var158 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var158, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier modifier$iv = RowScope.weight$default($this$invoke_u24lambda_u243, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.getCenter();
                  $changed$ivxxx = 48;
                  $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3);
                  $changed$iv$ivxxx = 112 & $changed$ivxxx << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxx = 6 | 896 & $changed$iv$ivxxx << 6;
                  $i$f$ReusableComposeNode = 0;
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
                  $changed$ivxxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
                  var57 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  $changedxxx = 6 | 112 & $changed$ivxxx >> 6;
                  ColumnScope var159 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  var61 = 0;
                  TextStyle var71 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
                  FontWeight var72 = FontWeight.Companion.getBold();
                  long var73 = TextUnitKt.getSp(15);
                  TextStyle var145 = TextStyle.copy-p1EtxEg$default(var71, 0L, var73, var72, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                  long var75 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g(var8, (Modifier)null, var75, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var145, $composer, 0, 0, 65530);
                  Modifier var160 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 2;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var160, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TextStyle var147 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(11), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, TextUnitKt.getSp(15), (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16646141, (Object)null);
                  var75 = ColorKt.getSlate500();
                  TextKt.Text--4IGK_g(var10, (Modifier)null, var75, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 2, 0, (Function1)null, var147, $composer, 0, 3072, 57338);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var160 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var160, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  if (!var6) {
                     $composer.startReplaceGroup(-1223247834);
                     var160 = (Modifier)Modifier.Companion;
                     $this$dp$iv = 22;
                     $i$f$getDp = 0;
                     var160 = SizeKt.size-3ABfNKs(var160, Dp.constructor-impl((float)$this$dp$iv));
                     Shape var10001 = (Shape)RoundedCornerShapeKt.getCircleShape();
                     long var10002 = Color.Companion.getTransparent-0d7_KjU();
                     double $this$dp$iv = (double)1.5F;
                     int $i$f$getDp = 0;
                     SurfaceKt.Surface-T9BRK9s(var160, var10001, var10002, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate300()), ComposableSingletons$RoleSelectionScreenKt.INSTANCE.getLambda-2$app_release(), $composer, 12583302, 56);
                     $composer.endReplaceGroup();
                  } else {
                     $composer.startReplaceGroup(-1223801990);
                     var160 = (Modifier)Modifier.Companion;
                     $this$dp$iv = 22;
                     $i$f$getDp = 0;
                     Modifier modifier$ivx = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(var160, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), ColorKt.getBlueAccent(), (Shape)null, 2, (Object)null);
                     Alignment contentAlignment$ivx = Alignment.Companion.getCenter();
                     $changed$ivxxx = 48;
                     $i$f$Box = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                     boolean propagateMinConstraints$iv = false;
                     measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$iv);
                     $changed$iv$ivxxx = 112 & $changed$ivxxx << 3;
                     $i$f$Layout = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                     compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                     localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                     materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
                     factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
                     $changed$iv$iv$ivxxx = 6 | 896 & $changed$iv$ivxxx << 6;
                     $i$f$ReusableComposeNode = 0;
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
                     $changed$ivxxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
                     var57 = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                     $changedxxx = 6 | 112 & $changed$ivxxx >> 6;
                     BoxScope var163 = (BoxScope)BoxScopeInstance.INSTANCE;
                     var61 = 0;
                     ImageVector var151 = CheckKt.getCheck(Filled.INSTANCE);
                     long var77 = Color.Companion.getWhite-0d7_KjU();
                     Modifier var164 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 14;
                     int $i$f$getDp = 0;
                     Modifier var149 = SizeKt.size-3ABfNKs(var164, Dp.constructor-impl((float)$this$dp$iv));
                     IconKt.Icon-ww6aTOc(var151, "Selected", var149, var77, $composer, 3504, 0);
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     $composer.endNode();
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     $composer.endReplaceGroup();
                  }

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
         }, $composer, 54), $composer, 48 | 14 & $dirty >> 15, 6, 612);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var30 = $composer.endRestartGroup();
      if (var30 != null) {
         var30.updateScope(RoleSelectionScreenKt::RoleSelectionCard$lambda$16);
      }

   }

   private static final UserRole RoleSelectionScreen$lambda$1(MutableState<UserRole> $selectedRole$delegate) {
      State $this$getValue$iv = (State)$selectedRole$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (UserRole)$this$getValue$iv.getValue();
   }

   private static final void RoleSelectionScreen$lambda$2(MutableState<UserRole> $selectedRole$delegate, UserRole var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedRole$delegate.setValue(var1);
   }

   private static final Unit RoleSelectionScreen$lambda$14$lambda$13$lambda$12$lambda$7$lambda$6(MutableState $selectedRole$delegate) {
      RoleSelectionScreen$lambda$2($selectedRole$delegate, UserRole.PATIENT);
      return Unit.INSTANCE;
   }

   private static final Unit RoleSelectionScreen$lambda$14$lambda$13$lambda$12$lambda$9$lambda$8(MutableState $selectedRole$delegate) {
      RoleSelectionScreen$lambda$2($selectedRole$delegate, UserRole.HOSPITAL);
      return Unit.INSTANCE;
   }

   private static final Unit RoleSelectionScreen$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(MutableState $selectedRole$delegate) {
      RoleSelectionScreen$lambda$2($selectedRole$delegate, UserRole.ADMIN);
      return Unit.INSTANCE;
   }

   private static final Unit RoleSelectionScreen$lambda$15(Function1 $onRoleSelected, int $$changed, Composer $composer, int $force) {
      RoleSelectionScreen($onRoleSelected, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit RoleSelectionCard$lambda$16(String $title, String $description, ImageVector $vectorIcon, Integer $drawableIconRes, boolean $isSelected, Function0 $onClick, int $$changed, int $$default, Composer $composer, int $force) {
      RoleSelectionCard($title, $description, $vectorIcon, $drawableIconRes, $isSelected, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }
}

