// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.LongSparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.AppStartReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class vc implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ vc(byte b) {
        this.a = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 3;
        int i = 0;
        switch (this.a) {
            case 0:
                int i2 = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                e S = LaunchActivity.S();
                if (S != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    S.showAsSheet(new PremiumPreviewFragment(0, "schedule_repeat"), kh0Var);
                    return;
                }
                return;
            case 2:
                bm.r(qm.w);
                try {
                    if (qm.r != null) {
                        for (int i3 = 0; i3 < qm.r.size(); i3++) {
                            LongSparseArray longSparseArray = (LongSparseArray) qm.r.valueAt(i3);
                            int i4 = 0;
                            while (i4 < longSparseArray.size()) {
                                if (!((qm) longSparseArray.valueAt(i4)).a) {
                                    longSparseArray.removeAt(i4);
                                    i4--;
                                }
                                i4++;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    boolean z = o21.a;
                    return;
                }
            case 3:
                int i5 = AppStartReceiver.a;
                doa.s();
                if (doa.r.length() > 0) {
                    doa.w = true;
                    doa.x();
                }
                a.w();
                return;
            case 4:
                Utilities.e.b(new vc((byte) 7));
                return;
            case 5:
                boolean z2 = zf4.j;
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                    Thread key = entry.getKey();
                    StackTraceElement[] value = entry.getValue();
                    sb.append("Thread: ");
                    sb.append(key.getName());
                    sb.append("\n");
                    for (StackTraceElement stackTraceElement : value) {
                        sb.append("\tat ");
                        sb.append(stackTraceElement);
                        sb.append("\n");
                    }
                    sb.append("\n\n");
                }
                zf4.d("ANR thread dump\n".concat(sb.toString()));
                zf4.j();
                zf4.c(false);
                return;
            case 6:
                a.w();
                return;
            case 7:
                z.d(a.b);
                Context context = a.b;
                ExecutorService executorService = DictationLid.a;
                if (context != null) {
                    for (hp3 hp3Var : DictationAsr.X()) {
                        if (DictationAsr.B(hp3Var) && DictationAsr.J(hp3Var)) {
                            DictationLid.a(context, true, false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 8:
                if (((b) a.k()).hasServices()) {
                    ((b) a.k()).onRequestPushToken();
                    return;
                }
                if (o21.a) {
                    a.k();
                    zf4.b("No valid Google Play Services APK found.");
                }
                doa.g = "__NO_GOOGLE_PLAY_SERVICES__";
                a.k();
                PushListenerController.sendRegistrationToServer(2, null);
                return;
            case 9:
                kq kqVar = ol0.B;
                if (kqVar != null) {
                    ArrayList arrayList = null;
                    while (i < ol0.y) {
                        if (((Bitmap[]) kqVar.d)[i] != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(((Bitmap[]) kqVar.d)[i]);
                        }
                        ((Bitmap[]) kqVar.d)[i] = null;
                        ((nu5[]) kqVar.c)[i] = null;
                        i++;
                    }
                    if (arrayList != null) {
                        Utilities.e.b(new nf(arrayList, b));
                    }
                    ol0.B = null;
                    return;
                }
                return;
            case 10:
                return;
            case 11:
                Utilities.e.b(new vc((byte) 13));
                return;
            case 12:
                ArrayList arrayList2 = new ArrayList();
                LongSparseArray longSparseArray2 = new LongSparseArray();
                try {
                    File file = new File(uf4.A(4), "webhistory.dat");
                    if (file.exists()) {
                        SerializedData serializedData = new SerializedData(file);
                        long readInt64 = serializedData.readInt64(true);
                        for (long j = 0; j < readInt64; j++) {
                            w11 w11Var = new w11();
                            w11Var.readParams(serializedData, true);
                            arrayList2.add(w11Var);
                            longSparseArray2.put(w11Var.a, w11Var);
                        }
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                bm.f3(new d40(arrayList2, longSparseArray2, (byte) 29));
                return;
            case 13:
                try {
                    File file2 = new File(uf4.A(4), "webhistory.dat");
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    long size = w4e.c.size();
                    SerializedData serializedData2 = new SerializedData(true);
                    serializedData2.writeInt64(size);
                    ArrayList arrayList3 = w4e.c;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList3.get(i6);
                        i6++;
                        ((w11) obj).serializeToStream(serializedData2);
                    }
                    SerializedData serializedData3 = new SerializedData(serializedData2.length());
                    serializedData3.writeInt64(size);
                    ArrayList arrayList4 = w4e.c;
                    int size3 = arrayList4.size();
                    while (i < size3) {
                        Object obj2 = arrayList4.get(i);
                        i++;
                        ((w11) obj2).serializeToStream(serializedData3);
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        fileOutputStream.write(serializedData3.toByteArray());
                        fileOutputStream.close();
                        return;
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        return;
                    }
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 14:
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity == null || launchActivity.isFinishing()) {
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW_DOWNLOADS");
                intent.setFlags(268468224);
                LaunchActivity.I1.startActivity(intent);
                return;
            case 15:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", wkc.h(Q.getCurrentAccount()).e());
                    Q.presentFragment(new gw1(bundle));
                    return;
                }
                return;
            case 16:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", wkc.h(Q2.getCurrentAccount()).e());
                    bundle2.putInt("chatMode", 1);
                    Q2.presentFragment(new gw1(bundle2));
                    return;
                }
                return;
            case 17:
                qd9.b(true);
                return;
            case 18:
                ov7 e4 = ov7.e();
                Boolean bool = Boolean.TRUE;
                e4.k(ov7.s4, Boolean.FALSE, bool, bool);
                return;
            case 19:
                int i7 = ChatActivityEnterView.U7;
                return;
            case 20:
                MediaController.y().A0(0, 0, false, false);
                return;
            case 21:
                MediaController.y().A0(0, 0, false, false);
                return;
            case 22:
                ov7.e().k(ov7.m1, 512);
                return;
            case 23:
                PhotoViewer.r0().A(false, false);
                return;
            case 24:
                PhotoViewer.r0().A(false, false);
                return;
            case 25:
                ConnectionsManager.lambda$onProxyError$19();
                return;
            case 26:
                break;
            case 27:
                return;
            case 28:
                ybb.y0();
                return;
            default:
                return;
        }
        while (i < 4) {
            if (wkc.h(i).o()) {
                ConnectionsManager.getInstance(i).resumeNetworkMaybe();
                Utilities.e.b(new hx2(by2.r(i), b));
            }
            i++;
        }
    }

    public /* synthetic */ vc(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
