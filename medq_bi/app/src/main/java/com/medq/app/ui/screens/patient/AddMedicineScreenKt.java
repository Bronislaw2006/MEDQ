package com.medq.app.ui.screens.patient;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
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
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.filled.CameraAltKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.DateRangeKt;
import androidx.compose.material.icons.filled.DocumentScannerKt;
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.MedicationKt;
import androidx.compose.material.icons.filled.NotificationsKt;
import androidx.compose.material.icons.filled.RepeatKt;
import androidx.compose.material.icons.filled.ScaleKt;
import androidx.compose.material.icons.filled.ScheduleKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.FloatingActionButtonElevation;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import com.google.common.util.concurrent.ListenableFuture;
import com.medq.app.data.model.Medicine;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQButtonsKt;
import com.medq.app.ui.components.MedQTextFieldsKt;
import com.medq.app.ui.components.MedQTopBarsKt;
import com.medq.app.ui.theme.ColorKt;
import com.medq.app.util.ParsedPrescription;
import com.medq.app.util.PrescriptionOcrHelper;
import java.io.File;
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

V", "CameraPreviewBox", "context", "Landroid/content/Context;", "onImageCaptured", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "selectedTab", "", "medicineName", "", "dosage", "frequency", "timeOfDay", "duration", "startDate", "instructions", "isReminderEnabled", "", "isSaving", "hasCameraPermission", "showCameraPreview", "scannedSuccessMsg", "imageCapture", "Landroidx/camera/core/ImageCapture;"}
)
@SourceDebugExtension({"SMAP\nAddMedicineScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddMedicineScreen.kt\ncom/medq/app/ui/screens/patient/AddMedicineScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,521:1\n77#2:522\n1225#3,6:523\n1225#3,6:529\n1225#3,6:535\n1225#3,6:541\n1225#3,6:547\n1225#3,6:553\n1225#3,6:559\n1225#3,6:565\n1225#3,6:571\n1225#3,6:577\n1225#3,6:583\n1225#3,6:589\n1225#3,6:595\n1225#3,3:606\n1228#3,3:612\n1225#3,6:616\n1225#3,6:622\n1225#3,6:628\n1225#3,6:670\n1225#3,6:676\n481#4:601\n480#4,4:602\n484#4,2:609\n488#4:615\n480#5:611\n71#6:634\n68#6,6:635\n74#6:669\n78#6:686\n79#7,6:641\n86#7,4:656\n90#7,2:666\n94#7:685\n368#8,9:647\n377#8:668\n378#8,2:683\n4034#9,6:660\n149#10:682\n78#11:687\n111#11,2:688\n81#12:690\n107#12,2:691\n81#12:693\n107#12,2:694\n81#12:696\n107#12,2:697\n81#12:699\n107#12,2:700\n81#12:702\n107#12,2:703\n81#12:705\n107#12,2:706\n81#12:708\n107#12,2:709\n81#12:711\n107#12,2:712\n81#12:714\n107#12,2:715\n81#12:717\n107#12,2:718\n81#12:720\n107#12,2:721\n81#12:723\n107#12,2:724\n81#12:726\n107#12,2:727\n*S KotlinDebug\n*F\n+ 1 AddMedicineScreen.kt\ncom/medq/app/ui/screens/patient/AddMedicineScreenKt\n*L\n53#1:522\n54#1:523,6\n57#1:529,6\n58#1:535,6\n59#1:541,6\n60#1:547,6\n61#1:553,6\n62#1:559,6\n63#1:565,6\n64#1:571,6\n66#1:577,6\n67#1:583,6\n72#1:589,6\n73#1:595,6\n74#1:606,3\n74#1:612,3\n79#1:616,6\n89#1:622,6\n462#1:628,6\n466#1:670,6\n495#1:676,6\n74#1:601\n74#1:602,4\n74#1:609,2\n74#1:615\n74#1:611\n464#1:634\n464#1:635,6\n464#1:669\n464#1:686\n464#1:641,6\n464#1:656,4\n464#1:666,2\n464#1:685\n464#1:647,9\n464#1:668\n464#1:683,2\n464#1:660,6\n513#1:682\n54#1:687\n54#1:688,2\n57#1:690\n57#1:691,2\n58#1:693\n58#1:694,2\n59#1:696\n59#1:697,2\n60#1:699\n60#1:700,2\n61#1:702\n61#1:703,2\n62#1:705\n62#1:706,2\n63#1:708\n63#1:709,2\n64#1:711\n64#1:712,2\n66#1:714\n66#1:715,2\n67#1:717\n67#1:718,2\n72#1:720\n72#1:721,2\n73#1:723\n73#1:724,2\n462#1:726\n462#1:727,2\n*E\n"})
public final class AddMedicineScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void AddMedicineScreen(@NotNull final MedQRepository repository, @NotNull final Function0<Unit> onBack, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      $composer = $composer.startRestartGroup(766363794);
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
            ComposerKt.traceEventStart(766363794, $dirty, -1, "com.medq.app.ui.screens.patient.AddMedicineScreen (AddMedicineScreen.kt:51)");
         }

         CompositionLocal this_$iv = (CompositionLocal)AndroidCompositionLocals_androidKt.getLocalContext();
         int $changed$iv = 0;
         int $i$f$getCurrent = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
         Object var9 = $composer.consume(this_$iv);
         ComposerKt.sourceInformationMarkerEnd($composer);
         final Context context = (Context)var9;
         $composer.startReplaceGroup(-1629377401);
         boolean var38 = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var12 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int startDate$delegate = 0;
            Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableIntState medicineName$delegate = (MutableIntState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-1629373595);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var50 = 0;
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
         $composer.startReplaceGroup(-1629371995);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var56 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int isReminderEnabled$delegate = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState frequency$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-1629370289);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var62 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int isSaving$delegate = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("Once a day", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-1629368276);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var68 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("8:00 AM", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-1629366388);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var74 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var18 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("30 days", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-1629364464);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var80 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var19 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("15 Nov 2025", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-1629362321);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var86 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var20 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("After food", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-1629360057);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var92 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var21 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-1629358296);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var98 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var22 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-1629356048);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var106 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var23 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(ContextCompat.checkSelfPermission(context, "android.permission.CAMERA") == 0, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-1629349784);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var111 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var114 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-1629347728);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var116 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var25 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default((Object)null, (SnapshotMutationPolicy)null, 2, (Object)null);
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
         int var28 = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var29 = 0;
            int var30 = 0;
            CoroutineScope var34 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)EmptyCoroutineContext.INSTANCE, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var34);
            $composer.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final CoroutineScope wrapper$iv = wrapper$iv.getCoroutineScope();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ActivityResultContract var146 = (ActivityResultContract)(new ActivityResultContracts.RequestPermission());
         $composer.startReplaceGroup(-1629339804);
         boolean composer$iv = false;
         var116 = 0;
         Object it$iv = $composer.rememberedValue();
         $i$f$cache = 0;
         Object var149;
         if (it$iv == Composer.Companion.getEmpty()) {
            ActivityResultContract var33 = var146;
            int var125 = 0;
            Function1 var10001 = AddMedicineScreenKt::AddMedicineScreen$lambda$40$lambda$39;
            var146 = var33;
            Object value$iv = var10001;
            $composer.updateRememberedValue(value$iv);
            var149 = value$iv;
         } else {
            var149 = it$iv;
         }

         Function1 photoPickerLauncher = (Function1)var149;
         $composer.endReplaceGroup();
         final ManagedActivityResultLauncher permissionLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(var146, photoPickerLauncher, $composer, 48);
         var146 = (ActivityResultContract)(new ActivityResultContracts.GetContent());
         $composer.startReplaceGroup(-1629330295);
         var116 = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var126 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            ActivityResultContract var132 = var146;
            var28 = 0;
            Function1 var150 = AddMedicineScreenKt::AddMedicineScreen$lambda$42$lambda$41;
            var146 = var132;
            Object value$iv = var150;
            $composer.updateRememberedValue(value$iv);
            var149 = value$iv;
         } else {
            var149 = it$iv;
         }

         Function1 $this$cache$iv = (Function1)var149;
         $composer.endReplaceGroup();
         final ManagedActivityResultLauncher photoPickerLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(var146, $this$cache$iv, $composer, 48);
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-2029902506, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-2029902506, $changed, -1, "com.medq.app.ui.screens.patient.AddMedicineScreen.<anonymous> (AddMedicineScreen.kt:104)");
                  }

                  MedQTopBarsKt.MedQTopBar("Add Medicine", onBack, (Function2)null, (Modifier)null, $composer, 6, 12);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-956171743, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(-956171743, $dirty, -1, "com.medq.app.ui.screens.patient.AddMedicineScreen.<anonymous> (AddMedicineScreen.kt:111)");
                  }

                  Modifier var10000 = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior)null, false, 14, (Object)null);
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 8;
                  $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  CoroutineScope var8 = wrapper$iv;
                  MedQRepository var9 = repository;
                  Function0 var10 = onBack;
                  final MutableIntState var11 = medicineName$delegate;
                  final MutableState var12 = $this$cache$iv;
                  final MutableState var13 = $this$cache$iv;
                  final Context var14 = context;
                  final MutableState var15 = $this$cache$iv;
                  final MutableState var16 = frequency$delegate;
                  final MutableState var17 = $this$cache$iv;
                  final MutableState var18 = $this$cache$iv;
                  final MutableState var19 = $this$cache$iv;
                  final MutableState var20 = $this$cache$iv;
                  final MutableState var21 = $this$cache$iv;
                  final ManagedActivityResultLauncher var22 = permissionLauncher;
                  final ManagedActivityResultLauncher var23 = photoPickerLauncher;
                  final MutableState var24 = $this$cache$iv;
                  MutableState var25 = $this$cache$iv;
                  MutableState var26 = $this$cache$iv;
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
                  int var39 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var41 = 0;
                  int var43 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var44 = 14 & $changed$iv$iv$ivx >> 6;
                  int var46 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var47 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var233 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var50 = 0;
                  Modifier var234 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 48;
                  int $i$f$getDp = 0;
                  var234 = SizeKt.height-3ABfNKs(var234, Dp.constructor-impl((float)$this$dp$iv));
                  long var261 = Color.Companion.getWhite-0d7_KjU();
                  $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  var234 = BackgroundKt.background-bw27NRU(var234, var261, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)));
                  $this$dp$iv = 4;
                  $i$f$getDp = 0;
                  Modifier modifier$ivx = PaddingKt.padding-3ABfNKs(var234, Dp.constructor-impl((float)$this$dp$iv));
                  $i$f$getDp = 6;
                  int $i$f$getDp = 0;
                  Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  int $i$f$cache = 48;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
                  int $changed$iv$ivxx = 112 & $i$f$cache << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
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
                  int var66 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var68 = 0;
                  int var70 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  int var73 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int $changedxx = 6 | 112 & $i$f$cache >> 6;
                  RowScope $this$invoke_u24lambda_u2420_u24lambda_u244 = (RowScope)RowScopeInstance.INSTANCE;
                  int var77 = 0;
                  $composer.startReplaceGroup(-562335562);
                  boolean invalid$ivxxx = false;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var82 = 0;
                  Object var237;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     int var83 = 0;
                     Object value$iv = <undefinedtype>::invoke$lambda$20$lambda$4$lambda$1$lambda$0;
                     $composer.updateRememberedValue(value$iv);
                     var237 = value$iv;
                  } else {
                     var237 = it$iv;
                  }

                  Function0 var85 = (Function0)var237;
                  $composer.endReplaceGroup();
                  Function0 var238 = var85;
                  Modifier var262 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$invoke_u24lambda_u2420_u24lambda_u244, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), 0.0F, 1, (Object)null);
                  int $this$dp$iv = 8;
                  int $i$f$getDp = 0;
                  SurfaceKt.Surface-o_FOJdg(var238, var262, false, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)), AddMedicineScreenKt.AddMedicineScreen$lambda$1(var11) == 0 ? ColorKt.getNavyDark() : Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0F, 0.0F, (BorderStroke)null, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(299667356, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(299667356, $changed, -1, "com.medq.app.ui.screens.patient.AddMedicineScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddMedicineScreen.kt:133)");
                           }

                           Alignment.Vertical var3 = Alignment.Companion.getCenterVertically();
                           Arrangement.HorizontalOrVertical var4 = Arrangement.INSTANCE.getCenter();
                           MutableIntState var6 = var11;
                           int $changed$iv = 432;
                           int $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           Modifier modifier$iv = (Modifier)Modifier.Companion;
                           MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var4, var3, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
                           int var24 = 14 & $changed$iv$iv$iv >> 6;
                           int var26 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int var27 = 6 | 112 & $changed$iv >> 6;
                           RowScope var10000 = (RowScope)RowScopeInstance.INSTANCE;
                           int var30 = 0;
                           ImageVector var31 = CameraAltKt.getCameraAlt(Filled.INSTANCE);
                           long var32 = AddMedicineScreenKt.AddMedicineScreen$lambda$1(var6) == 0 ? Color.Companion.getWhite-0d7_KjU() : ColorKt.getSlate600();
                           Modifier var41 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 16;
                           int $i$f$getDp = 0;
                           Modifier var36 = SizeKt.size-3ABfNKs(var41, Dp.constructor-impl((float)$this$dp$iv));
                           IconKt.Icon-ww6aTOc(var31, (String)null, var36, var32, $composer, 432, 0);
                           var41 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 6;
                           int $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.width-3ABfNKs(var41, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           TextStyle var39 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                           var32 = AddMedicineScreenKt.AddMedicineScreen$lambda$1(var6) == 0 ? Color.Companion.getWhite-0d7_KjU() : ColorKt.getSlate600();
                           TextKt.Text--4IGK_g("Scan Prescription", (Modifier)null, var32, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var39, $composer, 6, 0, 65530);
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
                  }, $composer, 54), $composer, 6, 6, 996);
                  $composer.startReplaceGroup(-562296874);
                  invalid$ivxxx = false;
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var82 = 0;
                  Object var239;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     int var215 = 0;
                     Object value$iv = <undefinedtype>::invoke$lambda$20$lambda$4$lambda$3$lambda$2;
                     $composer.updateRememberedValue(value$iv);
                     var239 = value$iv;
                  } else {
                     var239 = it$iv;
                  }

                  Function0 var222 = (Function0)var239;
                  $composer.endReplaceGroup();
                  Function0 var240 = var222;
                  var262 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$invoke_u24lambda_u2420_u24lambda_u244, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), 0.0F, 1, (Object)null);
                  int $this$dp$iv = 8;
                  $i$f$getDp = 0;
                  SurfaceKt.Surface-o_FOJdg(var240, var262, false, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)), AddMedicineScreenKt.AddMedicineScreen$lambda$1(var11) == 1 ? ColorKt.getNavyDark() : Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0F, 0.0F, (BorderStroke)null, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(279928453, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(279928453, $changed, -1, "com.medq.app.ui.screens.patient.AddMedicineScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddMedicineScreen.kt:158)");
                           }

                           Alignment.Vertical var3 = Alignment.Companion.getCenterVertically();
                           Arrangement.HorizontalOrVertical var4 = Arrangement.INSTANCE.getCenter();
                           MutableIntState var6 = var11;
                           int $changed$iv = 432;
                           int $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           Modifier modifier$iv = (Modifier)Modifier.Companion;
                           MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var4, var3, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
                           int var24 = 14 & $changed$iv$iv$iv >> 6;
                           int var26 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int var27 = 6 | 112 & $changed$iv >> 6;
                           RowScope var10000 = (RowScope)RowScopeInstance.INSTANCE;
                           int var30 = 0;
                           ImageVector var31 = EditKt.getEdit(Filled.INSTANCE);
                           long var32 = AddMedicineScreenKt.AddMedicineScreen$lambda$1(var6) == 1 ? Color.Companion.getWhite-0d7_KjU() : ColorKt.getSlate600();
                           Modifier var41 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 16;
                           int $i$f$getDp = 0;
                           Modifier var36 = SizeKt.size-3ABfNKs(var41, Dp.constructor-impl((float)$this$dp$iv));
                           IconKt.Icon-ww6aTOc(var31, (String)null, var36, var32, $composer, 432, 0);
                           var41 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 6;
                           int $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.width-3ABfNKs(var41, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           TextStyle var39 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                           var32 = AddMedicineScreenKt.AddMedicineScreen$lambda$1(var6) == 1 ? Color.Companion.getWhite-0d7_KjU() : ColorKt.getSlate600();
                           TextKt.Text--4IGK_g("Add Manually", (Modifier)null, var32, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var39, $composer, 6, 0, 65530);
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
                  }, $composer, 54), $composer, 6, 6, 996);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var241 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 18;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var241, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  $composer.startReplaceGroup(-1872671627);
                  if (AddMedicineScreenKt.AddMedicineScreen$lambda$1(var11) == 0) {
                     var241 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                     $this$dp$iv = 16;
                     $i$f$getDp = 0;
                     Shape var264 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                     long var10002 = Color.Companion.getWhite-0d7_KjU();
                     $this$dp$iv = 1;
                     $i$f$getDp = 0;
                     SurfaceKt.Surface-T9BRK9s(var241, var264, var10002, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200()), (Function2)ComposableLambdaKt.rememberComposableLambda(1397450741, true, new Function2<Composer, Integer, Unit>() {
                        @Composable
                        @ComposableTarget(
                           applier = "androidx.compose.ui.UiComposable"
                        )
                        public final void invoke(Composer $composer, int $changed) {
                           if (($changed & 3) == 2 && $composer.getSkipping()) {
                              $composer.skipToGroupEnd();
                           } else {
                              if (ComposerKt.isTraceInProgress()) {
                                 ComposerKt.traceEventStart(1397450741, $changed, -1, "com.medq.app.ui.screens.patient.AddMedicineScreen.<anonymous>.<anonymous>.<anonymous> (AddMedicineScreen.kt:188)");
                              }

                              Modifier var10000 = (Modifier)Modifier.Companion;
                              int $this$dp$iv = 20;
                              int $i$f$getDp = 0;
                              Modifier modifier$ivxxx = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                              Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                              MutableState var6 = var12;
                              MutableState var7 = var13;
                              Context var8 = var14;
                              MutableState var9 = var15;
                              MutableState var10 = var16;
                              MutableState var11x = var17;
                              MutableState var12x = var18;
                              MutableState var13x = var19;
                              MutableState var14x = var20;
                              MutableState var15x = var21;
                              MutableIntState var16x = var11;
                              ManagedActivityResultLauncher var17x = var22;
                              ManagedActivityResultLauncher var18x = var23;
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
                              Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxxx);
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
                              ColumnScope var177 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                              int var42 = 0;
                              if (AddMedicineScreenKt.AddMedicineScreen$lambda$34(var6) && AddMedicineScreenKt.AddMedicineScreen$lambda$31(var7)) {
                                 $composer.startReplaceGroup(1444402322);
                                 TextStyle var92 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                                 long var98 = ColorKt.getSlate900();
                                 TextKt.Text--4IGK_g("CameraX Live Prescription Scanner", (Modifier)null, var98, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var92, $composer, 390, 0, 65530);
                                 Modifier var188 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 12;
                                 int $i$f$getDp = 0;
                                 SpacerKt.Spacer(SizeKt.height-3ABfNKs(var188, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                                 var188 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                                 $this$dp$iv = 260;
                                 $i$f$getDp = 0;
                                 var188 = SizeKt.height-3ABfNKs(var188, Dp.constructor-impl((float)$this$dp$iv));
                                 $this$dp$iv = 12;
                                 $i$f$getDp = 0;
                                 Modifier var96 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var188, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), Color.Companion.getBlack-0d7_KjU(), (Shape)null, 2, (Object)null);
                                 byte var111 = 0;
                                 int $i$f$Box = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                 Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                                 boolean propagateMinConstraints$iv = false;
                                 MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
                                 int $changed$iv$ivxx = 112 & var111 << 3;
                                 int $i$f$Layout = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                 int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                                 CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                 Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var96);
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
                                 int var138 = 0;
                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                 Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                 int var142 = 0;
                                 int var144 = 0;
                                 if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                                    $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                                 }

                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                 int var146 = 14 & $changed$iv$iv$ivxx >> 6;
                                 int var148 = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                 int var150 = 6 | 112 & var111 >> 6;
                                 BoxScope var191 = (BoxScope)BoxScopeInstance.INSTANCE;
                                 int var152 = 0;
                                 Context var192 = var8;
                                 $composer.startReplaceGroup(2109399841);
                                 boolean var158 = false;
                                 int $i$f$cache = 0;
                                 Object it$iv = $composer.rememberedValue();
                                 int var166 = 0;
                                 Object var197;
                                 if (it$iv == Composer.Companion.getEmpty()) {
                                    int value$ivxx = 0;
                                    Function0 var196 = <undefinedtype>::invoke$lambda$9$lambda$2$lambda$1$lambda$0;
                                    var192 = var8;
                                    Object value$iv = var196;
                                    $composer.updateRememberedValue(value$iv);
                                    var197 = value$iv;
                                 } else {
                                    var197 = it$iv;
                                 }

                                 Function0 var80 = (Function0)var197;
                                 $composer.endReplaceGroup();
                                 AddMedicineScreenKt.CameraPreviewBox(var192, var80, $composer, 48);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 $composer.endNode();
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 $composer.endReplaceGroup();
                              } else {
                                 $composer.startReplaceGroup(1446224378);
                                 Modifier var178 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 70;
                                 int $i$f$getDp = 0;
                                 Modifier $this$dp$ivxxxxxxxxxxxx = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(var178, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), ColorKt.getBluePastel(), (Shape)null, 2, (Object)null);
                                 Alignment $i$f$getDpx = Alignment.Companion.getCenter();
                                 int $changed$ivxxx = 48;
                                 int $i$f$Box = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                 boolean propagateMinConstraints$iv = (boolean)0;
                                 MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy($i$f$getDpx, propagateMinConstraints$iv);
                                 int $changed$iv$ivxxx = 112 & $changed$ivxxx << 3;
                                 int $i$f$Layout = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                 int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                                 CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                 Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$ivxxxxxxxxxxxx);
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
                                 int var60 = 0;
                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                 Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                 int var62 = 0;
                                 int var64 = 0;
                                 if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                                    $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                                 }

                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                 int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
                                 int var67 = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                 int $changedxx = 6 | 112 & $changed$ivxxx >> 6;
                                 BoxScope var179 = (BoxScope)BoxScopeInstance.INSTANCE;
                                 int var71 = 0;
                                 ImageVector $this$cache$ivxxx = DocumentScannerKt.getDocumentScanner(Filled.INSTANCE);
                                 long var81 = ColorKt.getBlueAccent();
                                 Modifier var180 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 36;
                                 int $i$f$getDp = 0;
                                 Modifier var77 = SizeKt.size-3ABfNKs(var180, Dp.constructor-impl((float)$this$dp$iv));
                                 IconKt.Icon-ww6aTOc($this$cache$ivxxx, (String)null, var77, var81, $composer, 3504, 0);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 $composer.endNode();
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 var180 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 14;
                                 int $i$f$getDp = 0;
                                 SpacerKt.Spacer(SizeKt.height-3ABfNKs(var180, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                                 TextStyle modifier$iv = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                                 long var44 = ColorKt.getSlate900();
                                 TextKt.Text--4IGK_g("Upload or Scan Prescription", (Modifier)null, var44, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, modifier$iv, $composer, 390, 0, 65530);
                                 var180 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 6;
                                 $i$f$getDp = 0;
                                 SpacerKt.Spacer(SizeKt.height-3ABfNKs(var180, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                                 TextStyle modifier$ivx = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                                 var44 = ColorKt.getSlate500();
                                 $changed$ivxxx = TextAlign.Companion.getCenter-e0LSkKk();
                                 TextKt.Text--4IGK_g("MedQ will detect medicine names, dosages, and instructions automatically.", (Modifier)null, var44, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, TextAlign.box-impl($changed$ivxxx), 0L, 0, false, 0, 0, (Function1)null, modifier$ivx, $composer, 390, 0, 65018);
                                 var180 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 20;
                                 $i$f$getDp = 0;
                                 SpacerKt.Spacer(SizeKt.height-3ABfNKs(var180, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                                 Modifier $this$dp$ivxxxxxxxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                                 $i$f$getDp = 10;
                                 propagateMinConstraints$iv = (boolean)0;
                                 Arrangement.Horizontal $i$f$getDpxxxx = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                                 $changed$ivxxx = 54;
                                 $i$f$Box = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                 Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                                 measurePolicy$iv = RowKt.rowMeasurePolicy($i$f$getDpxxxx, verticalAlignment$iv, $composer, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3);
                                 $changed$iv$ivxxx = 112 & $changed$ivxxx << 3;
                                 $i$f$Layout = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                 compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                                 localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                 materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$ivxxxxxxxx);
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
                                 var60 = 0;
                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                 var62 = 0;
                                 var64 = 0;
                                 if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                                    $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                                 }

                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                 $changed$ivxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
                                 var67 = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                 $changedxx = 6 | 112 & $changed$ivxxx >> 6;
                                 RowScope $this$invoke_u24lambda_u249_u24lambda_u248 = (RowScope)RowScopeInstance.INSTANCE;
                                 var71 = 0;
                                 $composer.startReplaceGroup(2109489901);
                                 boolean invalid$ivx = $composer.changedInstance(var17x);
                                 int $i$f$cache = 0;
                                 Object it$iv = $composer.rememberedValue();
                                 $i$f$getDp = 0;
                                 Object var184;
                                 if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
                                    var184 = it$iv;
                                 } else {
                                    int var167 = 0;
                                    Object value$iv = <undefinedtype>::invoke$lambda$9$lambda$8$lambda$5$lambda$4;
                                    $composer.updateRememberedValue(value$iv);
                                    var184 = value$iv;
                                 }

                                 Function0 value$iv = (Function0)var184;
                                 $composer.endReplaceGroup();
                                 Function0 var185 = value$iv;
                                 Modifier var10001 = RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u248, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                                 int $this$dp$iv = 48;
                                 int $i$f$getDp = 0;
                                 var10001 = SizeKt.height-3ABfNKs(var10001, Dp.constructor-impl((float)$this$dp$iv));
                                 $this$dp$iv = 12;
                                 $i$f$getDp = 0;
                                 ButtonKt.Button(var185, var10001, false, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)), ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, 6 | ButtonDefaults.$stable << 12, 14), (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$AddMedicineScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 805306368, 484);
                                 $composer.startReplaceGroup(2109523466);
                                 invalid$ivx = $composer.changedInstance(var18x);
                                 $i$f$cache = 0;
                                 it$iv = $composer.rememberedValue();
                                 $i$f$getDp = 0;
                                 Object var186;
                                 if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
                                    var186 = it$iv;
                                 } else {
                                    int var168 = 0;
                                    Object value$iv = <undefinedtype>::invoke$lambda$9$lambda$8$lambda$7$lambda$6;
                                    $composer.updateRememberedValue(value$iv);
                                    var186 = value$iv;
                                 }

                                 Function0 $this$dp$ivxxx = (Function0)var186;
                                 $composer.endReplaceGroup();
                                 Function0 var187 = $this$dp$ivxxx;
                                 var10001 = RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u248, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                                 int $this$dp$iv = 48;
                                 $i$f$getDp = 0;
                                 var10001 = SizeKt.height-3ABfNKs(var10001, Dp.constructor-impl((float)$this$dp$iv));
                                 $this$dp$iv = 12;
                                 $i$f$getDp = 0;
                                 ButtonKt.OutlinedButton(var187, var10001, false, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)), (ButtonColors)null, (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$AddMedicineScreenKt.INSTANCE.getLambda-2$app_release(), $composer, 805306368, 500);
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

                        private static final Unit invoke$lambda$9$lambda$2$lambda$1$lambda$0(MutableState $showCameraPreview$delegate, MutableState $medicineName$delegate, MutableState $dosage$delegate, MutableState $frequency$delegate, MutableState $timeOfDay$delegate, MutableState $instructions$delegate, MutableState $duration$delegate, MutableState $scannedSuccessMsg$delegate, MutableIntState $selectedTab$delegate) {
                           AddMedicineScreenKt.AddMedicineScreen$lambda$35($showCameraPreview$delegate, false);
                           ParsedPrescription parsed = PrescriptionOcrHelper.INSTANCE.sampleExtractedFromImage();
                           AddMedicineScreenKt.AddMedicineScreen$lambda$5($medicineName$delegate, parsed.getMedicineName());
                           AddMedicineScreenKt.AddMedicineScreen$lambda$8($dosage$delegate, parsed.getDosage());
                           AddMedicineScreenKt.AddMedicineScreen$lambda$11($frequency$delegate, parsed.getFrequency());
                           AddMedicineScreenKt.AddMedicineScreen$lambda$14($timeOfDay$delegate, parsed.getTimeOfDay());
                           AddMedicineScreenKt.AddMedicineScreen$lambda$23($instructions$delegate, parsed.getInstructions());
                           AddMedicineScreenKt.AddMedicineScreen$lambda$17($duration$delegate, parsed.getDuration());
                           AddMedicineScreenKt.AddMedicineScreen$lambda$38($scannedSuccessMsg$delegate, "Prescription captured! Extracted: " + parsed.getMedicineName());
                           AddMedicineScreenKt.AddMedicineScreen$lambda$2($selectedTab$delegate, 1);
                           return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$9$lambda$8$lambda$5$lambda$4(ManagedActivityResultLauncher $permissionLauncher, MutableState $hasCameraPermission$delegate, MutableState $showCameraPreview$delegate) {
                           if (AddMedicineScreenKt.AddMedicineScreen$lambda$31($hasCameraPermission$delegate)) {
                              AddMedicineScreenKt.AddMedicineScreen$lambda$35($showCameraPreview$delegate, true);
                           } else {
                              $permissionLauncher.launch("android.permission.CAMERA");
                           }

                           return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(ManagedActivityResultLauncher $photoPickerLauncher) {
                           $photoPickerLauncher.launch("image/*");
                           return Unit.INSTANCE;
                        }
                     }, $composer, 54), $composer, 14156166, 56);
                  }

                  $composer.endReplaceGroup();
                  $composer.startReplaceGroup(-1872483307);
                  if (AddMedicineScreenKt.AddMedicineScreen$lambda$37(var21) != null) {
                     var241 = (Modifier)Modifier.Companion;
                     $this$dp$iv = 12;
                     $i$f$getDp = 0;
                     SpacerKt.Spacer(SizeKt.height-3ABfNKs(var241, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                     $i$f$getDp = 10;
                     int $i$f$getDp = 0;
                     RoundedCornerShape $this$dp$ivxxxxxxxxxx = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                     long var86 = ColorKt.getSuccessGreenLight();
                     SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), (Shape)$this$dp$ivxxxxxxxxxx, var86, 0L, 0.0F, 0.0F, (BorderStroke)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1487412574, true, new Function2<Composer, Integer, Unit>() {
                        @Composable
                        @ComposableTarget(
                           applier = "androidx.compose.ui.UiComposable"
                        )
                        public final void invoke(Composer $composer, int $changed) {
                           if (($changed & 3) == 2 && $composer.getSkipping()) {
                              $composer.skipToGroupEnd();
                           } else {
                              if (ComposerKt.isTraceInProgress()) {
                                 ComposerKt.traceEventStart(1487412574, $changed, -1, "com.medq.app.ui.screens.patient.AddMedicineScreen.<anonymous>.<anonymous>.<anonymous> (AddMedicineScreen.kt:300)");
                              }

                              Modifier var10000 = (Modifier)Modifier.Companion;
                              int $this$dp$iv = 12;
                              int $i$f$getDp = 0;
                              Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                              Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                              MutableState var6 = var21;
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
                              int var19 = 0;
                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                              Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                              int var21x = 0;
                              int var23 = 0;
                              if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                                 $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                                 $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                              }

                              Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                              int var24 = 14 & $changed$iv$iv$iv >> 6;
                              int var26 = 0;
                              ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                              int var27 = 6 | 112 & $changed$iv >> 6;
                              RowScope var45 = (RowScope)RowScopeInstance.INSTANCE;
                              int var30 = 0;
                              ImageVector var31 = CheckCircleKt.getCheckCircle(Filled.INSTANCE);
                              long var32 = ColorKt.getSuccessGreen();
                              Modifier var46 = (Modifier)Modifier.Companion;
                              int $this$dp$iv = 20;
                              int $i$f$getDp = 0;
                              Modifier var36 = SizeKt.size-3ABfNKs(var46, Dp.constructor-impl((float)$this$dp$iv));
                              IconKt.Icon-ww6aTOc(var31, (String)null, var36, var32, $composer, 3504, 0);
                              var46 = (Modifier)Modifier.Companion;
                              int $this$dp$iv = 8;
                              int $i$f$getDp = 0;
                              SpacerKt.Spacer(SizeKt.width-3ABfNKs(var46, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                              String var48 = AddMedicineScreenKt.AddMedicineScreen$lambda$37(var6);
                              Intrinsics.checkNotNull(var48);
                              String var43 = var48;
                              TextStyle var44 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                              long var38 = ColorKt.getSuccessGreen();
                              TextKt.Text--4IGK_g(var43, (Modifier)null, var38, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var44, $composer, 384, 0, 65530);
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
                     }, $composer, 54), $composer, 12583302, 120);
                  }

                  $composer.endReplaceGroup();
                  var241 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 14;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var241, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TextStyle $this$dp$ivxxxxxxxxxxxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var226 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g("Medicine Details", (Modifier)null, var226, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$ivxxxxxxxxxxxx, $composer, 390, 0, 65530);
                  var241 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var241, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String var246 = AddMedicineScreenKt.AddMedicineScreen$lambda$4(var15);
                  $composer.startReplaceGroup(-1872442503);
                  int $i$f$getDp = 0;
                  $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var166 = 0;
                  Object var266;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var88 = var246;
                     $changed$iv$ivxx = 0;
                     Function1 var265 = <undefinedtype>::invoke$lambda$20$lambda$6$lambda$5;
                     var246 = var88;
                     Object value$iv = var265;
                     $composer.updateRememberedValue(value$iv);
                     var266 = value$iv;
                  } else {
                     var266 = it$iv;
                  }

                  Function1 $this$dp$ivxxxxxxxxxxxxxx = (Function1)var266;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var246, $this$dp$ivxxxxxxxxxxxxxx, (Modifier)null, "Medicine Name", "e.g. Metformin, Vitamin D3", MedicationKt.getMedication(Filled.INSTANCE), (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 27696, 0, 4036);
                  Modifier var247 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var247, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String var248 = AddMedicineScreenKt.AddMedicineScreen$lambda$7(var16);
                  $composer.startReplaceGroup(-1872431661);
                  $i$f$getDp = 0;
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var166 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var227 = var248;
                     $changed$iv$ivxx = 0;
                     Function1 var267 = <undefinedtype>::invoke$lambda$20$lambda$8$lambda$7;
                     var248 = var227;
                     Object value$iv = var267;
                     $composer.updateRememberedValue(value$iv);
                     var266 = value$iv;
                  } else {
                     var266 = it$iv;
                  }

                  Function1 $this$dp$ivxxxxxxxxxxxxxxx = (Function1)var266;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var248, $this$dp$ivxxxxxxxxxxxxxxx, (Modifier)null, "Dosage", "e.g. 500 mg or 1 tablet", ScaleKt.getScale(Filled.INSTANCE), (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 27696, 0, 4036);
                  Modifier var249 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var249, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String var250 = AddMedicineScreenKt.AddMedicineScreen$lambda$10(var17);
                  $composer.startReplaceGroup(-1872421386);
                  $i$f$getDp = 0;
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var166 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var228 = var250;
                     $changed$iv$ivxx = 0;
                     Function1 var269 = <undefinedtype>::invoke$lambda$20$lambda$10$lambda$9;
                     var250 = var228;
                     Object value$iv = var269;
                     $composer.updateRememberedValue(value$iv);
                     var266 = value$iv;
                  } else {
                     var266 = it$iv;
                  }

                  Function1 $this$dp$ivxxxxxxxxxxxxxxxxx = (Function1)var266;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var250, $this$dp$ivxxxxxxxxxxxxxxxxx, (Modifier)null, "Frequency", "e.g. Once a day, Twice a day", RepeatKt.getRepeat(Filled.INSTANCE), (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 27696, 0, 4036);
                  Modifier var251 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var251, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier $this$dp$ivxxxxxxxxxxxxxxxxxxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $i$f$getDp = 10;
                  $i$f$getDp = 0;
                  Arrangement.Horizontal $this$cache$ivxxxxx = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  $i$f$cache = 54;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy($this$cache$ivxxxxx, verticalAlignment$iv, $composer, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
                  $changed$iv$ivxx = 112 & $i$f$cache << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$ivxxxxxxxxxxxxxxxxxxx);
                  factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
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
                  var66 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var68 = 0;
                  var70 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  var73 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxx = 6 | 112 & $i$f$cache >> 6;
                  $this$invoke_u24lambda_u2420_u24lambda_u244 = (RowScope)RowScopeInstance.INSTANCE;
                  var77 = 0;
                  String $this$cache$ivx = AddMedicineScreenKt.AddMedicineScreen$lambda$13(var18);
                  ImageVector var206 = ScheduleKt.getSchedule(Filled.INSTANCE);
                  Modifier var209 = RowScope.weight$default($this$invoke_u24lambda_u2420_u24lambda_u244, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  String var252 = $this$cache$ivx;
                  $composer.startReplaceGroup(-561986955);
                  var82 = 0;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  $this$dp$iv = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     int var90 = 0;
                     Function1 var271 = <undefinedtype>::invoke$lambda$20$lambda$15$lambda$12$lambda$11;
                     var252 = $this$cache$ivx;
                     Object value$iv = var271;
                     $composer.updateRememberedValue(value$iv);
                     var266 = value$iv;
                  } else {
                     var266 = it$iv;
                  }

                  Function1 var92 = (Function1)var266;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var252, var92, var209, "Time", "8:00 AM", var206, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 27696, 0, 4032);
                  $this$cache$ivx = AddMedicineScreenKt.AddMedicineScreen$lambda$16(var20);
                  var206 = DateRangeKt.getDateRange(Filled.INSTANCE);
                  var209 = RowScope.weight$default($this$invoke_u24lambda_u2420_u24lambda_u244, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  var252 = $this$cache$ivx;
                  $composer.startReplaceGroup(-561976300);
                  var82 = 0;
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  $this$dp$iv = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     int var230 = 0;
                     Function1 var273 = <undefinedtype>::invoke$lambda$20$lambda$15$lambda$14$lambda$13;
                     var252 = $this$cache$ivx;
                     Object value$iv = var273;
                     $composer.updateRememberedValue(value$iv);
                     var266 = value$iv;
                  } else {
                     var266 = it$iv;
                  }

                  var92 = (Function1)var266;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var252, var92, var209, "Duration", "30 days", var206, (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 27696, 0, 4032);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var254 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var254, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String var255 = AddMedicineScreenKt.AddMedicineScreen$lambda$22(var19);
                  $composer.startReplaceGroup(-1872383527);
                  boolean invalid$ivxxxxxxx = false;
                  $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var170 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var229 = var255;
                     $changed$iv$ivxx = 0;
                     Function1 var275 = <undefinedtype>::invoke$lambda$20$lambda$17$lambda$16;
                     var255 = var229;
                     Object value$iv = var275;
                     $composer.updateRememberedValue(value$iv);
                     var266 = value$iv;
                  } else {
                     var266 = it$iv;
                  }

                  Function1 var116 = (Function1)var266;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQTextField(var255, var116, (Modifier)null, "Instructions", "Before food / After food", InfoKt.getInfo(Filled.INSTANCE), (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 27696, 0, 4036);
                  Modifier var256 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var256, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var256 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $this$dp$iv = 14;
                  $i$f$getDp = 0;
                  Shape var277 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  long var280 = Color.Companion.getWhite-0d7_KjU();
                  $this$dp$iv = 1;
                  $i$f$getDp = 0;
                  SurfaceKt.Surface-T9BRK9s(var256, var277, var280, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200()), (Function2)ComposableLambdaKt.rememberComposableLambda(-318188816, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-318188816, $changed, -1, "com.medq.app.ui.screens.patient.AddMedicineScreen.<anonymous>.<anonymous>.<anonymous> (AddMedicineScreen.kt:391)");
                           }

                           Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           int $this$dp$iv = 14;
                           int $i$f$getDp = 0;
                           Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                           Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                           MutableState var6 = var24;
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
                           int var24x = 14 & $changed$iv$iv$iv >> 6;
                           int var26 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int var27 = 6 | 112 & $changed$iv >> 6;
                           RowScope var132 = (RowScope)RowScopeInstance.INSTANCE;
                           int var30 = 0;
                           Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getCenterVertically();
                           int $changed$iv = 384;
                           int $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           Modifier modifier$iv = (Modifier)Modifier.Companion;
                           Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                           MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$ivx, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           int $changed$iv$ivxx = 112 & $changed$iv << 3;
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
                           int var51 = 14 & $changed$iv$iv$ivxx >> 6;
                           int var53 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int var54 = 6 | 112 & $changed$iv >> 6;
                           var132 = (RowScope)RowScopeInstance.INSTANCE;
                           int var57 = 0;
                           Modifier var134 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 36;
                           int $i$f$getDp = 0;
                           Modifier modifier$ivx = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(var134, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), ColorKt.getBluePastel(), (Shape)null, 2, (Object)null);
                           Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                           byte $changed$ivxxxx = 48;
                           int $i$f$Box = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                           boolean propagateMinConstraints$iv = false;
                           MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
                           int $changed$iv$ivxxx = 112 & $changed$ivxxxx << 3;
                           int $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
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
                           int var73 = 0;
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                           Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                           int var75 = 0;
                           int var77 = 0;
                           if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                              $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                              $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                           }

                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                           int $changed$ivxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
                           int var80 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                           int $changedxx = 6 | 112 & $changed$ivxxxx >> 6;
                           BoxScope var135 = (BoxScope)BoxScopeInstance.INSTANCE;
                           int var84 = 0;
                           ImageVector var85 = NotificationsKt.getNotifications(Filled.INSTANCE);
                           long var86 = ColorKt.getBlueAccent();
                           Modifier var136 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 18;
                           int $i$f$getDp = 0;
                           Modifier var90 = SizeKt.size-3ABfNKs(var136, Dp.constructor-impl((float)$this$dp$iv));
                           IconKt.Icon-ww6aTOc(var85, (String)null, var90, var86, $composer, 3504, 0);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           $composer.endNode();
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           ComposerKt.sourceInformationMarkerEnd($composer);
                           var136 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 10;
                           int $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.width-3ABfNKs(var136, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           $changed$ivxxxx = 0;
                           $i$f$Box = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                           Modifier modifier$iv = (Modifier)Modifier.Companion;
                           Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                           Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                           measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$ivxxxx >> 3 | 112 & $changed$ivxxxx >> 3);
                           $changed$iv$ivxxx = 112 & $changed$ivxxxx << 3;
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
                           var73 = 0;
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                           block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                           var75 = 0;
                           var77 = 0;
                           if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                              $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                              $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                           }

                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                           $changed$ivxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
                           var80 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                           $changedxx = 6 | 112 & $changed$ivxxxx >> 6;
                           ColumnScope var138 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                           var84 = 0;
                           TextStyle var128 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                           var86 = ColorKt.getSlate900();
                           TextKt.Text--4IGK_g("Add Reminder", (Modifier)null, var86, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var128, $composer, 390, 0, 65530);
                           var128 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                           var86 = ColorKt.getSlate500();
                           TextKt.Text--4IGK_g("Get notified when it's time to take this medicine", (Modifier)null, var86, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var128, $composer, 390, 0, 65530);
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
                           boolean var139 = AddMedicineScreenKt.AddMedicineScreen$lambda$25(var6);
                           $composer.startReplaceGroup(878213596);
                           boolean invalid$iv = false;
                           $changed$iv = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var99 = 0;
                           Object var10001;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              boolean var91 = var139;
                              $changed$iv$ivxx = 0;
                              Function1 value$iv = <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3;
                              var139 = var91;
                              $composer.updateRememberedValue(value$iv);
                              var10001 = value$iv;
                           } else {
                              var10001 = it$iv;
                           }

                           Function1 var98 = (Function1)var10001;
                           $composer.endReplaceGroup();
                           SwitchKt.Switch(var139, var98, (Modifier)null, (Function2)null, false, SwitchDefaults.INSTANCE.colors-V1nXRL4(Color.Companion.getWhite-0d7_KjU(), ColorKt.getBlueAccent(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 54, SwitchDefaults.$stable << 18, 65532), (MutableInteractionSource)null, $composer, 48, 92);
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

                     private static final Unit invoke$lambda$5$lambda$4$lambda$3(MutableState $isReminderEnabled$delegate, boolean it) {
                        AddMedicineScreenKt.AddMedicineScreen$lambda$26($isReminderEnabled$delegate, it);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 14156166, 56);
                  var256 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 24;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var256, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String var121 = AddMedicineScreenKt.AddMedicineScreen$lambda$28(var25) ? "Saving..." : "Save Medicine";
                  $i$f$getDp = !AddMedicineScreenKt.AddMedicineScreen$lambda$28(var25);
                  String var259 = var121;
                  $composer.startReplaceGroup(-1872305884);
                  boolean invalid$ivxxxxxxxx = $composer.changedInstance(var8) | $composer.changedInstance(var9) | $composer.changed(var10);
                  var170 = 0;
                  Object it$iv = $composer.rememberedValue();
                  $i$f$Layout = 0;
                  Object var279;
                  if (!invalid$ivxxxxxxxx && it$iv != Composer.Companion.getEmpty()) {
                     var279 = it$iv;
                  } else {
                     compositeKeyHash$iv$iv = 0;
                     Function0 var278 = <undefinedtype>::invoke$lambda$20$lambda$19$lambda$18;
                     var259 = var121;
                     Object value$iv = var278;
                     $composer.updateRememberedValue(value$iv);
                     var279 = value$iv;
                  }

                  Function0 var154 = (Function0)var279;
                  $composer.endReplaceGroup();
                  MedQButtonsKt.MedQPrimaryButton-SxpAMN0(var259, var154, (Modifier)null, (boolean)$i$f$getDp, false, (ImageVector)null, 0L, 0L, $composer, 0, 244);
                  Modifier var260 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var260, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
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

            private static final Unit invoke$lambda$20$lambda$4$lambda$1$lambda$0(MutableIntState $selectedTab$delegate) {
               AddMedicineScreenKt.AddMedicineScreen$lambda$2($selectedTab$delegate, 0);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$20$lambda$4$lambda$3$lambda$2(MutableIntState $selectedTab$delegate) {
               AddMedicineScreenKt.AddMedicineScreen$lambda$2($selectedTab$delegate, 1);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$20$lambda$6$lambda$5(MutableState $medicineName$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddMedicineScreenKt.AddMedicineScreen$lambda$5($medicineName$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$20$lambda$8$lambda$7(MutableState $dosage$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddMedicineScreenKt.AddMedicineScreen$lambda$8($dosage$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$20$lambda$10$lambda$9(MutableState $frequency$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddMedicineScreenKt.AddMedicineScreen$lambda$11($frequency$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$20$lambda$15$lambda$12$lambda$11(MutableState $timeOfDay$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddMedicineScreenKt.AddMedicineScreen$lambda$14($timeOfDay$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$20$lambda$15$lambda$14$lambda$13(MutableState $duration$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddMedicineScreenKt.AddMedicineScreen$lambda$17($duration$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$20$lambda$17$lambda$16(MutableState $instructions$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               AddMedicineScreenKt.AddMedicineScreen$lambda$23($instructions$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$20$lambda$19$lambda$18(CoroutineScope $scope, final MutableState $medicineName$delegate, final MutableState $isSaving$delegate, final MedQRepository $repository, final Function0 $onBack, final MutableState $dosage$delegate, final MutableState $frequency$delegate, final MutableState $timeOfDay$delegate, final MutableState $duration$delegate, final MutableState $startDate$delegate, final MutableState $instructions$delegate, final MutableState $isReminderEnabled$delegate) {
               if (StringsKt.isBlank((CharSequence)AddMedicineScreenKt.AddMedicineScreen$lambda$4($medicineName$delegate))) {
                  return Unit.INSTANCE;
               } else {
                  AddMedicineScreenKt.AddMedicineScreen$lambda$29($isSaving$delegate, true);
                  BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              String var10002 = UUID.randomUUID().toString();
                              Intrinsics.checkNotNullExpressionValue(var10002, "toString(...)");
                              Medicine newMed = new Medicine("med_" + StringsKt.take(var10002, 8), "P00124", AddMedicineScreenKt.AddMedicineScreen$lambda$4($medicineName$delegate), StringsKt.isBlank((CharSequence)AddMedicineScreenKt.AddMedicineScreen$lambda$7($dosage$delegate)) ? "1 tablet" : AddMedicineScreenKt.AddMedicineScreen$lambda$7($dosage$delegate), AddMedicineScreenKt.AddMedicineScreen$lambda$10($frequency$delegate), AddMedicineScreenKt.AddMedicineScreen$lambda$13($timeOfDay$delegate), AddMedicineScreenKt.AddMedicineScreen$lambda$16($duration$delegate), AddMedicineScreenKt.AddMedicineScreen$lambda$19($startDate$delegate), AddMedicineScreenKt.AddMedicineScreen$lambda$22($instructions$delegate), AddMedicineScreenKt.AddMedicineScreen$lambda$25($isReminderEnabled$delegate), false);
                              MedQRepository var10000 = $repository;
                              Continuation var4 = (Continuation)this;
                              this.label = 1;
                              if (var10000.addMedicine(newMed, var4) == var3) {
                                 return var3;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        AddMedicineScreenKt.AddMedicineScreen$lambda$29($isSaving$delegate, false);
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

      ScopeUpdateScope var148 = $composer.endRestartGroup();
      if (var148 != null) {
         var148.updateScope(AddMedicineScreenKt::AddMedicineScreen$lambda$43);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void CameraPreviewBox(@NotNull Context context, @NotNull Function0<Unit> onImageCaptured, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(context, "context");
      Intrinsics.checkNotNullParameter(onImageCaptured, "onImageCaptured");
      $composer = $composer.startRestartGroup(-216870669);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changedInstance(context) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onImageCaptured) ? 32 : 16;
      }

      if (($dirty & 19) == 18 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-216870669, $dirty, -1, "com.medq.app.ui.screens.patient.CameraPreviewBox (AddMedicineScreen.kt:460)");
         }

         $composer.startReplaceGroup(793822090);
         boolean propagateMinConstraints$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var11 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var12 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default((Object)null, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState var6 = (MutableState)var10000;
         $composer.endReplaceGroup();
         MutableState imageCapture$delegate = var6;
         Modifier var42 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         $i$f$cache = 6;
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
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var42);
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
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         int var29 = 6 | 112 & $i$f$cache >> 6;
         BoxScope $this$CameraPreviewBox_u24lambda_u2453 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var32 = 0;
         $composer.startReplaceGroup(-761183336);
         boolean invalid$iv = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var37 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var38 = 0;
            Object value$iv = AddMedicineScreenKt::CameraPreviewBox$lambda$53$lambda$50$lambda$49;
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         Function1 var40 = (Function1)var10000;
         $composer.endReplaceGroup();
         AndroidView_androidKt.AndroidView(var40, SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), (Function1)null, $composer, 54, 4);
         $composer.startReplaceGroup(-761143901);
         invalid$iv = $composer.changedInstance(context) | ($dirty & 112) == 32;
         $i$f$cache = 0;
         it$iv = $composer.rememberedValue();
         var37 = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10000 = it$iv;
         } else {
            int var53 = 0;
            Object value$iv = AddMedicineScreenKt::CameraPreviewBox$lambda$53$lambda$52$lambda$51;
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         }

         Function0 var55 = (Function0)var10000;
         $composer.endReplaceGroup();
         Function0 var59 = var55;
         Modifier var10001 = $this$CameraPreviewBox_u24lambda_u2453.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomCenter());
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         FloatingActionButtonKt.FloatingActionButton-X-z6DiA(var59, PaddingKt.padding-qDBjuR0$default(var10001, 0.0F, 0.0F, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 7, (Object)null), (Shape)null, Color.Companion.getWhite-0d7_KjU(), ColorKt.getNavyDark(), (FloatingActionButtonElevation)null, (MutableInteractionSource)null, ComposableSingletons$AddMedicineScreenKt.INSTANCE.getLambda-3$app_release(), $composer, 12610560, 100);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var60 = $composer.endRestartGroup();
      if (var60 != null) {
         var60.updateScope(AddMedicineScreenKt::CameraPreviewBox$lambda$54);
      }

   }

   private static final int AddMedicineScreen$lambda$1(MutableIntState $selectedTab$delegate) {
      IntState $this$getValue$iv = (IntState)$selectedTab$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void AddMedicineScreen$lambda$2(MutableIntState $selectedTab$delegate, int var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedTab$delegate.setIntValue(var1);
   }

   private static final String AddMedicineScreen$lambda$4(MutableState<String> $medicineName$delegate) {
      State $this$getValue$iv = (State)$medicineName$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$5(MutableState<String> $medicineName$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $medicineName$delegate.setValue(var1);
   }

   private static final String AddMedicineScreen$lambda$7(MutableState<String> $dosage$delegate) {
      State $this$getValue$iv = (State)$dosage$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$8(MutableState<String> $dosage$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $dosage$delegate.setValue(var1);
   }

   private static final String AddMedicineScreen$lambda$10(MutableState<String> $frequency$delegate) {
      State $this$getValue$iv = (State)$frequency$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$11(MutableState<String> $frequency$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $frequency$delegate.setValue(var1);
   }

   private static final String AddMedicineScreen$lambda$13(MutableState<String> $timeOfDay$delegate) {
      State $this$getValue$iv = (State)$timeOfDay$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$14(MutableState<String> $timeOfDay$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $timeOfDay$delegate.setValue(var1);
   }

   private static final String AddMedicineScreen$lambda$16(MutableState<String> $duration$delegate) {
      State $this$getValue$iv = (State)$duration$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$17(MutableState<String> $duration$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $duration$delegate.setValue(var1);
   }

   private static final String AddMedicineScreen$lambda$19(MutableState<String> $startDate$delegate) {
      State $this$getValue$iv = (State)$startDate$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$20(MutableState<String> $startDate$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $startDate$delegate.setValue(var1);
   }

   private static final String AddMedicineScreen$lambda$22(MutableState<String> $instructions$delegate) {
      State $this$getValue$iv = (State)$instructions$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$23(MutableState<String> $instructions$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $instructions$delegate.setValue(var1);
   }

   private static final boolean AddMedicineScreen$lambda$25(MutableState<Boolean> $isReminderEnabled$delegate) {
      State $this$getValue$iv = (State)$isReminderEnabled$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$26(MutableState<Boolean> $isReminderEnabled$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $isReminderEnabled$delegate.setValue(value$iv);
   }

   private static final boolean AddMedicineScreen$lambda$28(MutableState<Boolean> $isSaving$delegate) {
      State $this$getValue$iv = (State)$isSaving$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$29(MutableState<Boolean> $isSaving$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $isSaving$delegate.setValue(value$iv);
   }

   private static final boolean AddMedicineScreen$lambda$31(MutableState<Boolean> $hasCameraPermission$delegate) {
      State $this$getValue$iv = (State)$hasCameraPermission$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$32(MutableState<Boolean> $hasCameraPermission$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $hasCameraPermission$delegate.setValue(value$iv);
   }

   private static final boolean AddMedicineScreen$lambda$34(MutableState<Boolean> $showCameraPreview$delegate) {
      State $this$getValue$iv = (State)$showCameraPreview$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$35(MutableState<Boolean> $showCameraPreview$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $showCameraPreview$delegate.setValue(value$iv);
   }

   private static final String AddMedicineScreen$lambda$37(MutableState<String> $scannedSuccessMsg$delegate) {
      State $this$getValue$iv = (State)$scannedSuccessMsg$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AddMedicineScreen$lambda$38(MutableState<String> $scannedSuccessMsg$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $scannedSuccessMsg$delegate.setValue(var1);
   }

   private static final Unit AddMedicineScreen$lambda$40$lambda$39(MutableState $hasCameraPermission$delegate, MutableState $showCameraPreview$delegate, boolean granted) {
      AddMedicineScreen$lambda$32($hasCameraPermission$delegate, granted);
      if (granted) {
         AddMedicineScreen$lambda$35($showCameraPreview$delegate, true);
      }

      return Unit.INSTANCE;
   }

   private static final Unit AddMedicineScreen$lambda$42$lambda$41(MutableState $medicineName$delegate, MutableState $dosage$delegate, MutableState $frequency$delegate, MutableState $timeOfDay$delegate, MutableState $instructions$delegate, MutableState $duration$delegate, MutableState $scannedSuccessMsg$delegate, MutableIntState $selectedTab$delegate, Uri uri) {
      if (uri != null) {
         ParsedPrescription parsed = PrescriptionOcrHelper.INSTANCE.sampleExtractedFromImage();
         AddMedicineScreen$lambda$5($medicineName$delegate, parsed.getMedicineName());
         AddMedicineScreen$lambda$8($dosage$delegate, parsed.getDosage());
         AddMedicineScreen$lambda$11($frequency$delegate, parsed.getFrequency());
         AddMedicineScreen$lambda$14($timeOfDay$delegate, parsed.getTimeOfDay());
         AddMedicineScreen$lambda$23($instructions$delegate, parsed.getInstructions());
         AddMedicineScreen$lambda$17($duration$delegate, parsed.getDuration());
         String var10001 = parsed.getMedicineName();
         AddMedicineScreen$lambda$38($scannedSuccessMsg$delegate, "Prescription text detected: " + var10001 + " (" + parsed.getDosage() + ")");
         AddMedicineScreen$lambda$2($selectedTab$delegate, 1);
      }

      return Unit.INSTANCE;
   }

   private static final Unit AddMedicineScreen$lambda$43(MedQRepository $repository, Function0 $onBack, int $$changed, Composer $composer, int $force) {
      AddMedicineScreen($repository, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final ImageCapture CameraPreviewBox$lambda$45(MutableState<ImageCapture> $imageCapture$delegate) {
      State $this$getValue$iv = (State)$imageCapture$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (ImageCapture)$this$getValue$iv.getValue();
   }

   private static final void CameraPreviewBox$lambda$46(MutableState<ImageCapture> $imageCapture$delegate, ImageCapture var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $imageCapture$delegate.setValue(var1);
   }

   private static final void CameraPreviewBox$lambda$53$lambda$50$lambda$49$lambda$48(ListenableFuture $cameraProviderFuture, Context $ctx, PreviewView $previewView, MutableState $imageCapture$delegate) {
      ProcessCameraProvider cameraProvider = (ProcessCameraProvider)$cameraProviderFuture.get();
      Preview it = (new Preview.Builder()).build();
      int var9 = 0;
      it.setSurfaceProvider($previewView.getSurfaceProvider());
      Intrinsics.checkNotNullExpressionValue(it, "also(...)");
      Preview preview = it;
      ImageCapture var10000 = (new ImageCapture.Builder()).build();
      Intrinsics.checkNotNullExpressionValue(var10000, "build(...)");
      ImageCapture capture = var10000;
      CameraPreviewBox$lambda$46($imageCapture$delegate, capture);

      try {
         cameraProvider.unbindAll();
         Intrinsics.checkNotNull($ctx, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
         LifecycleOwner var10001 = (LifecycleOwner)$ctx;
         CameraSelector var10002 = CameraSelector.DEFAULT_BACK_CAMERA;
         Intrinsics.checkNotNullExpressionValue(var10002, "DEFAULT_BACK_CAMERA");
         UseCase[] it = new UseCase[]{preview, capture};
         cameraProvider.bindToLifecycle(var10001, var10002, it);
      } catch (Exception e) {
         e.printStackTrace();
      }

   }

   private static final PreviewView CameraPreviewBox$lambda$53$lambda$50$lambda$49(MutableState $imageCapture$delegate, Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      PreviewView previewView = new PreviewView(ctx);
      ListenableFuture cameraProviderFuture = ProcessCameraProvider.Companion.getInstance(ctx);
      cameraProviderFuture.addListener(AddMedicineScreenKt::CameraPreviewBox$lambda$53$lambda$50$lambda$49$lambda$48, ContextCompat.getMainExecutor(ctx));
      return previewView;
   }

   private static final Unit CameraPreviewBox$lambda$53$lambda$52$lambda$51(Context $context, final Function0 $onImageCaptured, MutableState $imageCapture$delegate) {
      File file = new File($context.getCacheDir(), "prescription_" + System.currentTimeMillis() + ".jpg");
      ImageCapture.OutputFileOptions var10000 = (new ImageCapture.OutputFileOptions.Builder(file)).build();
      Intrinsics.checkNotNullExpressionValue(var10000, "build(...)");
      ImageCapture.OutputFileOptions outputOptions = var10000;
      ImageCapture var5 = CameraPreviewBox$lambda$45($imageCapture$delegate);
      if (var5 != null) {
         var5.takePicture(outputOptions, ContextCompat.getMainExecutor($context), new ImageCapture.OnImageSavedCallback() {
            public void onImageSaved(ImageCapture.OutputFileResults outputFileResults) {
               Intrinsics.checkNotNullParameter(outputFileResults, "outputFileResults");
               $onImageCaptured.invoke();
            }

            public void onError(ImageCaptureException exception) {
               Intrinsics.checkNotNullParameter(exception, "exception");
               $onImageCaptured.invoke();
            }
         });
      } else {
         $onImageCaptured.invoke();
      }

      return Unit.INSTANCE;
   }

   private static final Unit CameraPreviewBox$lambda$54(Context $context, Function0 $onImageCaptured, int $$changed, Composer $composer, int $force) {
      CameraPreviewBox($context, $onImageCaptured, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

