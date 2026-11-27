package com.medq.app.ui.screens.patient;

import android.content.Context;
import android.graphics.Bitmap;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.filled.CalendarMonthKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material.icons.filled.ScheduleKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import com.medq.app.data.model.Appointment;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQButtonsKt;
import com.medq.app.ui.theme.ColorKt;
import com.medq.app.util.CalendarHelper;
import com.medq.app.util.QrCodeGenerator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "app_release", "appointment", "Lcom/medq/app/data/model/Appointment;", "qrBitmap", "Landroid/graphics/Bitmap;"}
)
@SourceDebugExtension({"SMAP\nBookingConfirmationScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingConfirmationScreen.kt\ncom/medq/app/ui/screens/patient/BookingConfirmationScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,237:1\n77#2:238\n1225#3,6:239\n1225#3,6:245\n1225#3,6:251\n1225#3,6:347\n149#4:257\n149#4:294\n149#4:295\n149#4:331\n149#4:336\n149#4:337\n149#4:338\n149#4:339\n149#4:340\n149#4:341\n149#4:342\n149#4:343\n149#4:344\n149#4:345\n149#4:346\n149#4:353\n149#4:354\n86#5:258\n83#5,6:259\n89#5:293\n93#5:358\n79#6,6:265\n86#6,4:280\n90#6,2:290\n79#6,6:302\n86#6,4:317\n90#6,2:327\n94#6:334\n94#6:357\n368#7,9:271\n377#7:292\n368#7,9:308\n377#7:329\n378#7,2:332\n378#7,2:355\n4034#8,6:284\n4034#8,6:321\n71#9:296\n69#9,5:297\n74#9:330\n78#9:335\n81#10:359\n107#10,2:360\n81#10:362\n107#10,2:363\n*S KotlinDebug\n*F\n+ 1 BookingConfirmationScreen.kt\ncom/medq/app/ui/screens/patient/BookingConfirmationScreenKt\n*L\n43#1:238\n44#1:239,6\n45#1:245,6\n47#1:251,6\n214#1:347,6\n63#1:257\n66#1:294\n71#1:295\n80#1:331\n84#1:336\n95#1:337\n104#1:338\n109#1:339\n111#1:340\n112#1:341\n157#1:342\n162#1:343\n164#1:344\n165#1:345\n208#1:346\n219#1:353\n227#1:354\n58#1:258\n58#1:259,6\n58#1:293\n58#1:358\n58#1:265,6\n58#1:280,4\n58#1:290,2\n69#1:302,6\n69#1:317,4\n69#1:327,2\n69#1:334\n58#1:357\n58#1:271,9\n58#1:292\n69#1:308,9\n69#1:329\n69#1:332,2\n58#1:355,2\n58#1:284,6\n69#1:321,6\n69#1:296\n69#1:297,5\n69#1:330\n69#1:335\n44#1:359\n44#1:360,2\n45#1:362\n45#1:363,2\n*E\n"})
public final class BookingConfirmationScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void BookingConfirmationScreen(@NotNull final String appointmentId, @NotNull final MedQRepository repository, @NotNull Function0<Unit> onViewBookings, @NotNull Function0<Unit> onGoHome, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onViewBookings, "onViewBookings");
      Intrinsics.checkNotNullParameter(onGoHome, "onGoHome");
      $composer = $composer.startRestartGroup(417744867);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(appointmentId) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(repository) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onViewBookings) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onGoHome) ? 2048 : 1024;
      }

      if (($dirty & 1171) == 1170 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(417744867, $dirty, -1, "com.medq.app.ui.screens.patient.BookingConfirmationScreen (BookingConfirmationScreen.kt:41)");
         }

         CompositionLocal this_$iv = (CompositionLocal)AndroidCompositionLocals_androidKt.getLocalContext();
         int $changed$iv = 0;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
         Object var11 = $composer.consume(this_$iv);
         ComposerKt.sourceInformationMarkerEnd($composer);
         Context context = (Context)var11;
         $composer.startReplaceGroup(-1946437912);
         int $this$dp$iv = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var14 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default((Object)null, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState qrBitmap$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState appointment$delegate = qrBitmap$delegate;
         $composer.startReplaceGroup(-1946435741);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var100 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default((Object)null, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         qrBitmap$delegate = $this$cache$iv;
         String var161 = appointmentId;
         $composer.startReplaceGroup(-1946433000);
         $i$f$cache = $composer.changedInstance(repository) | ($dirty & 14) == 4;
         $i$f$cache = 0;
         it$iv = $composer.rememberedValue();
         var100 = 0;
         Object var179;
         if (!$i$f$cache && it$iv != Composer.Companion.getEmpty()) {
            var179 = it$iv;
         } else {
            int var104 = 0;
            Function2 var10001 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Appointment var6;
                  label30: {
                     label34: {
                        Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              MedQRepository var5 = repository;
                              String var10001 = appointmentId;
                              Continuation var10002 = (Continuation)this;
                              this.label = 1;
                              var6 = (Appointment)var5.getAppointmentById(var10001, var10002);
                              if (var6 == var3) {
                                 return var3;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              var6 = (Appointment)$result;
                              break;
                           case 2:
                              ResultKt.throwOnFailure($result);
                              var6 = (Appointment)$result;
                              break label34;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var6 = var6;
                        if (var6 != null) {
                           break label30;
                        }

                        MedQRepository var7 = repository;
                        Continuation var8 = (Continuation)this;
                        this.label = 2;
                        var6 = (Appointment)var7.getAppointmentByReference("MQT25N110930", var8);
                        if (var6 == var3) {
                           return var3;
                        }
                     }

                     var6 = var6;
                  }

                  Appointment found = var6;
                  BookingConfirmationScreenKt.BookingConfirmationScreen$lambda$2(appointment$delegate, found);
                  if (found != null) {
                     BookingConfirmationScreenKt.BookingConfirmationScreen$lambda$5($this$cache$iv, QrCodeGenerator.generateQrBitmap$default(QrCodeGenerator.INSTANCE, found.getBookingReference(), 0, 2, (Object)null));
                  }

                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation)(new <anonymous constructor>($completion));
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            };
            var161 = appointmentId;
            Object value$iv = var10001;
            $composer.updateRememberedValue(value$iv);
            var179 = value$iv;
         }

         Function2 currentApt = (Function2)var179;
         $composer.endReplaceGroup();
         EffectsKt.LaunchedEffect(var161, currentApt, $composer, 14 & $dirty);
         Appointment var162 = BookingConfirmationScreen$lambda$1(appointment$delegate);
         if (var162 == null) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var177 = $composer.endRestartGroup();
            if (var177 != null) {
               var177.updateScope(BookingConfirmationScreenKt::BookingConfirmationScreen$lambda$7);
            }

            return;
         }

         final Appointment currentApt = var162;
         Modifier var163 = ScrollKt.verticalScroll$default(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), ColorKt.getBlueBackground(), (Shape)null, 2, (Object)null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior)null, false, 14, (Object)null);
         $this$dp$iv = 24;
         $i$f$cache = 0;
         Modifier $this$dp$iv = PaddingKt.padding-3ABfNKs(var163, Dp.constructor-impl((float)$this$dp$iv));
         Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
         short $changed$iv = 384;
         var100 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
         Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$iv);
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
         int var30 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var31 = 14 & $changed$iv$iv$iv >> 6;
         int var33 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         int var34 = 6 | 112 & $changed$iv >> 6;
         ColumnScope var164 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var37 = 0;
         Modifier var165 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var165, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         var165 = (Modifier)Modifier.Companion;
         $this$dp$iv = 72;
         $i$f$getDp = 0;
         Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(var165, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), ColorKt.getSuccessGreen(), (Shape)null, 2, (Object)null);
         Alignment contentAlignment$iv = Alignment.Companion.getCenter();
         int $i$f$getDp = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         int $i$f$getDp = 112 & $i$f$getDp << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         int $changed$iv$iv$iv = 6 | 896 & $i$f$getDp << 6;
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
         int var61 = 6 | 112 & $i$f$getDp >> 6;
         BoxScope var167 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var64 = 0;
         ImageVector var65 = CheckKt.getCheck(Filled.INSTANCE);
         long var66 = Color.Companion.getWhite-0d7_KjU();
         Modifier var168 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 40;
         int $i$f$getDp = 0;
         Modifier var70 = SizeKt.size-3ABfNKs(var168, Dp.constructor-impl((float)$this$dp$iv));
         IconKt.Icon-ww6aTOc(var65, (String)null, var70, var66, $composer, 3504, 0);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         var168 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var168, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextStyle $i$f$getDp = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineMedium();
         FontWeight $this$dp$iv = FontWeight.Companion.getBold();
         long var71 = TextUnitKt.getSp(24);
         TextStyle $this$dp$iv = TextStyle.copy-p1EtxEg$default($i$f$getDp, 0L, var71, $this$dp$iv, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
         long var73 = ColorKt.getSlate900();
         TextKt.Text--4IGK_g("Booking Confirmed!", (Modifier)null, var73, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$iv, $composer, 390, 0, 65530);
         var168 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 6;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var168, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextStyle $this$dp$iv = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, TextUnitKt.getSp(14), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
         var73 = ColorKt.getSlate500();
         $i$f$getDp = TextAlign.Companion.getCenter-e0LSkKk();
         TextKt.Text--4IGK_g("Your appointment has been\nsuccessfully scheduled.", (Modifier)null, var73, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, TextAlign.box-impl($i$f$getDp), 0L, 0, false, 0, 0, (Function1)null, $this$dp$iv, $composer, 390, 0, 65018);
         var168 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 24;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var168, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         Modifier $this$dp$iv = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         int $this$dp$iv = 16;
         $i$f$getDp = 0;
         RoundedCornerShape $i$f$getDp = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         long var75 = Color.Companion.getWhite-0d7_KjU();
         int $this$dp$iv = 1;
         $i$f$getDp = 0;
         BorderStroke $i$f$cache = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
         $i$f$getDp = 2;
         $i$f$Layout = 0;
         float $this$dp$iv = Dp.constructor-impl((float)$i$f$getDp);
         SurfaceKt.Surface-T9BRK9s($this$dp$iv, (Shape)$i$f$getDp, var75, 0L, 0.0F, $this$dp$iv, $i$f$cache, (Function2)ComposableLambdaKt.rememberComposableLambda(1484760562, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(1484760562, $changed, -1, "com.medq.app.ui.screens.patient.BookingConfirmationScreen.<anonymous>.<anonymous> (BookingConfirmationScreen.kt:113)");
                  }

                  Modifier var10000 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                  Appointment var6 = currentApt;
                  int $changed$iv = 6;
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
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var27 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var113 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var30 = 0;
                  String var31 = var6.getTestName();
                  TextStyle var32 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var33 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g(var31, (Modifier)null, var33, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var32, $composer, 384, 0, 65530);
                  Modifier var114 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 8;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var114, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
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
                  Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivx << 6;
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
                  int var48 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var50 = 0;
                  int var52 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  int var55 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int $changedxx = 6 | 112 & $changed$iv >> 6;
                  RowScope var115 = (RowScope)RowScopeInstance.INSTANCE;
                  int var59 = 0;
                  ImageVector var60 = ScheduleKt.getSchedule(Filled.INSTANCE);
                  long var61 = ColorKt.getBlueAccent();
                  Modifier var116 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  Modifier var65 = SizeKt.size-3ABfNKs(var116, Dp.constructor-impl((float)$this$dp$iv));
                  IconKt.Icon-ww6aTOc(var60, (String)null, var65, var61, $composer, 3504, 0);
                  var116 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 6;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var116, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String var118 = var6.getDate();
                  String var101 = var118 + " â€¢ " + var6.getTimeSlot();
                  TextStyle $i$f$getDpxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var67 = ColorKt.getSlate700();
                  TextKt.Text--4IGK_g(var101, (Modifier)null, var67, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $i$f$getDpxx, $composer, 384, 0, 65530);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var119 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 6;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var119, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                  $changed$iv = 384;
                  $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                  measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  $changed$iv$ivx = 112 & $changed$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivx << 6;
                  $i$f$ReusableComposeNode = 0;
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

                  $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  var48 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var50 = 0;
                  var52 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  var55 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxx = 6 | 112 & $changed$iv >> 6;
                  RowScope var120 = (RowScope)RowScopeInstance.INSTANCE;
                  var59 = 0;
                  ImageVector var102 = LocationOnKt.getLocationOn(Filled.INSTANCE);
                  var61 = ColorKt.getSlate400();
                  Modifier var121 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 16;
                  $i$f$getDp = 0;
                  var65 = SizeKt.size-3ABfNKs(var121, Dp.constructor-impl((float)$this$dp$iv));
                  IconKt.Icon-ww6aTOc(var102, (String)null, var65, var61, $composer, 3504, 0);
                  var121 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 6;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var121, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String var104 = var6.getCenterName();
                  TextStyle var111 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                  var67 = ColorKt.getSlate500();
                  TextKt.Text--4IGK_g(var104, (Modifier)null, var67, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var111, $composer, 384, 0, 65530);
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
         }, $composer, 54), $composer, 14352774, 24);
         var168 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var168, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         Modifier var116 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         RoundedCornerShape $i$f$getDp = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         var75 = Color.Companion.getWhite-0d7_KjU();
         int $this$dp$iv = 1;
         $i$f$getDp = 0;
         $i$f$cache = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
         $i$f$getDp = 2;
         $i$f$Layout = 0;
         float var147 = Dp.constructor-impl((float)$i$f$getDp);
         SurfaceKt.Surface-T9BRK9s(var116, (Shape)$i$f$getDp, var75, 0L, 0.0F, var147, $i$f$cache, (Function2)ComposableLambdaKt.rememberComposableLambda(1108667739, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(1108667739, $changed, -1, "com.medq.app.ui.screens.patient.BookingConfirmationScreen.<anonymous>.<anonymous> (BookingConfirmationScreen.kt:166)");
                  }

                  Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                  Appointment var6 = currentApt;
                  MutableState var7 = qrBitmap$delegate;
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
                  int var25 = 14 & $changed$iv$iv$ivx >> 6;
                  int var27 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var28 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var76 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var31 = 0;
                  if (BookingConfirmationScreenKt.BookingConfirmationScreen$lambda$4(var7) != null) {
                     $composer.startReplaceGroup(793197778);
                     Bitmap var80 = BookingConfirmationScreenKt.BookingConfirmationScreen$lambda$4(var7);
                     Intrinsics.checkNotNull(var80);
                     ImageBitmap var81 = AndroidImageBitmap_androidKt.asImageBitmap(var80);
                     Modifier var10002 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 160;
                     int $i$f$getDp = 0;
                     ImageKt.Image-5h-nEew(var81, "Booking QR Code", SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), (Alignment)null, (ContentScale)null, 0.0F, (ColorFilter)null, 0, $composer, 432, 248);
                     $composer.endReplaceGroup();
                  } else {
                     $composer.startReplaceGroup(793455853);
                     Modifier var77 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 160;
                     int $i$f$getDp = 0;
                     var77 = SizeKt.size-3ABfNKs(var77, Dp.constructor-impl((float)$this$dp$iv));
                     long var10001 = ColorKt.getSlate100();
                     $this$dp$iv = 8;
                     $i$f$getDp = 0;
                     Modifier $this$dp$ivxx = BackgroundKt.background-bw27NRU(var77, var10001, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)));
                     Alignment $i$f$getDpxx = Alignment.Companion.getCenter();
                     byte $changed$ivx = 48;
                     int $i$f$Box = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                     boolean propagateMinConstraints$iv = false;
                     MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy($i$f$getDpxx, propagateMinConstraints$iv);
                     int $changed$iv$ivx = 112 & $changed$ivx << 3;
                     int $i$f$Layout = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                     int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                     CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                     Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$ivxx);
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
                     int var52 = 14 & $changed$iv$iv$iv >> 6;
                     int var54 = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                     int var55 = 6 | 112 & $changed$ivx >> 6;
                     BoxScope var79 = (BoxScope)BoxScopeInstance.INSTANCE;
                     int var58 = 0;
                     ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w((Modifier)null, ColorKt.getBlueAccent(), 0.0F, 0L, 0, $composer, 48, 29);
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     $composer.endNode();
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     ComposerKt.sourceInformationMarkerEnd($composer);
                     $composer.endReplaceGroup();
                  }

                  Modifier var82 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var82, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TextStyle var69 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(11), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  long var59 = ColorKt.getSlate400();
                  TextKt.Text--4IGK_g("Booking ID", (Modifier)null, var59, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var69, $composer, 390, 0, 65530);
                  String var70 = var6.getBookingReference();
                  TextStyle var75 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, TextUnitKt.getSp(1), (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777083, (Object)null);
                  long var61 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g(var70, (Modifier)null, var61, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var75, $composer, 384, 0, 65530);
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
         }, $composer, 54), $composer, 14352774, 24);
         var168 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var168, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         ImageVector var118 = CalendarMonthKt.getCalendarMonth(Filled.INSTANCE);
         String var174 = "Add to Calendar";
         $composer.startReplaceGroup(1545940084);
         $i$f$getDp = $composer.changedInstance(context) | $composer.changed(currentApt);
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         $i$f$getDp = 0;
         if (!$i$f$getDp && it$iv != Composer.Companion.getEmpty()) {
            var179 = it$iv;
         } else {
            String var77 = "Add to Calendar";
            $i$f$Layout = 0;
            Function0 var180 = BookingConfirmationScreenKt::BookingConfirmationScreen$lambda$11$lambda$10$lambda$9;
            var174 = var77;
            Object value$iv = var180;
            $composer.updateRememberedValue(value$iv);
            var179 = value$iv;
         }

         Function0 var131 = (Function0)var179;
         $composer.endReplaceGroup();
         MedQButtonsKt.MedQPrimaryButton-SxpAMN0(var174, var131, (Modifier)null, false, false, var118, 0L, 0L, $composer, 6, 220);
         Modifier var175 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var175, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         MedQButtonsKt.MedQSecondaryButton-WMdw5o4("View My Bookings", onViewBookings, (Modifier)null, false, (ImageVector)null, 0L, 0L, $composer, 6 | 112 & $dirty >> 3, 124);
         var175 = (Modifier)Modifier.Companion;
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var175, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         ButtonKt.TextButton(onGoHome, (Modifier)null, false, (Shape)null, (ButtonColors)null, (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$BookingConfirmationScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 805306368 | 14 & $dirty >> 9, 510);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var178 = $composer.endRestartGroup();
      if (var178 != null) {
         var178.updateScope(BookingConfirmationScreenKt::BookingConfirmationScreen$lambda$12);
      }

   }

   private static final Appointment BookingConfirmationScreen$lambda$1(MutableState<Appointment> $appointment$delegate) {
      State $this$getValue$iv = (State)$appointment$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Appointment)$this$getValue$iv.getValue();
   }

   private static final void BookingConfirmationScreen$lambda$2(MutableState<Appointment> $appointment$delegate, Appointment var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $appointment$delegate.setValue(var1);
   }

   private static final Bitmap BookingConfirmationScreen$lambda$4(MutableState<Bitmap> $qrBitmap$delegate) {
      State $this$getValue$iv = (State)$qrBitmap$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Bitmap)$this$getValue$iv.getValue();
   }

   private static final void BookingConfirmationScreen$lambda$5(MutableState<Bitmap> $qrBitmap$delegate, Bitmap var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $qrBitmap$delegate.setValue(var1);
   }

   private static final Unit BookingConfirmationScreen$lambda$7(String $appointmentId, MedQRepository $repository, Function0 $onViewBookings, Function0 $onGoHome, int $$changed, Composer $composer, int $force) {
      BookingConfirmationScreen($appointmentId, $repository, $onViewBookings, $onGoHome, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit BookingConfirmationScreen$lambda$11$lambda$10$lambda$9(Context $context, Appointment $currentApt) {
      CalendarHelper.INSTANCE.addAppointmentToCalendar($context, $currentApt);
      return Unit.INSTANCE;
   }

   private static final Unit BookingConfirmationScreen$lambda$12(String $appointmentId, MedQRepository $repository, Function0 $onViewBookings, Function0 $onGoHome, int $$changed, Composer $composer, int $force) {
      BookingConfirmationScreen($appointmentId, $repository, $onViewBookings, $onGoHome, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

