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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vc implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ vc(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 3;
        byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                int i2 = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                e S = LaunchActivity.S();
                if (S != null) {
                    vh0 vh0Var = new vh0();
                    vh0Var.a = true;
                    S.showAsSheet(new PremiumPreviewFragment(0, "schedule_repeat"), vh0Var);
                    return;
                }
                return;
            case 2:
                cm.r(rm.w);
                try {
                    if (rm.r != null) {
                        for (int i3 = 0; i3 < rm.r.size(); i3++) {
                            LongSparseArray longSparseArray = (LongSparseArray) rm.r.valueAt(i3);
                            int i4 = 0;
                            while (i4 < longSparseArray.size()) {
                                if (!((rm) longSparseArray.valueAt(i4)).a) {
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
                    boolean z = g31.a;
                    return;
                }
            case 3:
                int i5 = AppStartReceiver.a;
                hwa.s();
                if (hwa.r.length() > 0) {
                    hwa.w = true;
                    hwa.x();
                }
                a.w();
                return;
            case 4:
                Utilities.e.b(new vc((byte) 7));
                return;
            case 5:
                boolean z2 = pj4.j;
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
                pj4.d("ANR thread dump\n".concat(sb.toString()));
                pj4.j();
                pj4.c(false);
                return;
            case 6:
                a.w();
                return;
            case 7:
                z.d(a.b);
                Context context = a.b;
                ExecutorService executorService = DictationLid.a;
                if (context != null) {
                    for (yr3 yr3Var : DictationAsr.a0()) {
                        if (DictationAsr.D(yr3Var) && DictationAsr.L(yr3Var)) {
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
                if (g31.a) {
                    a.k();
                    pj4.b("No valid Google Play Services APK found.");
                }
                hwa.g = "__NO_GOOGLE_PLAY_SERVICES__";
                a.k();
                PushListenerController.sendRegistrationToServer(2, null);
                return;
            case 9:
                lq lqVar = em0.B;
                if (lqVar != null) {
                    ArrayList arrayList = null;
                    for (int i6 = 0; i6 < em0.y; i6++) {
                        if (((Bitmap[]) lqVar.d)[i6] != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(((Bitmap[]) lqVar.d)[i6]);
                        }
                        ((Bitmap[]) lqVar.d)[i6] = null;
                        ((mz5[]) lqVar.c)[i6] = null;
                    }
                    if (arrayList != null) {
                        Utilities.e.b(new of(arrayList, b));
                    }
                    em0.B = null;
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
                    File file = new File(kj4.A(4), "webhistory.dat");
                    if (file.exists()) {
                        SerializedData serializedData = new SerializedData(file);
                        long readInt64 = serializedData.readInt64(true);
                        for (long j = 0; j < readInt64; j++) {
                            n21 n21Var = new n21();
                            n21Var.readParams(serializedData, true);
                            arrayList2.add(n21Var);
                            longSparseArray2.put(n21Var.a, n21Var);
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                cm.f3(new m21(arrayList2, longSparseArray2, b2));
                return;
            case 13:
                try {
                    File file2 = new File(kj4.A(4), "webhistory.dat");
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    long size = cge.c.size();
                    SerializedData serializedData2 = new SerializedData(true);
                    serializedData2.writeInt64(size);
                    ArrayList arrayList3 = cge.c;
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj = arrayList3.get(i7);
                        i7++;
                        ((n21) obj).serializeToStream(serializedData2);
                    }
                    SerializedData serializedData3 = new SerializedData(serializedData2.length());
                    serializedData3.writeInt64(size);
                    ArrayList arrayList4 = cge.c;
                    int size3 = arrayList4.size();
                    while (i < size3) {
                        Object obj2 = arrayList4.get(i);
                        i++;
                        ((n21) obj2).serializeToStream(serializedData3);
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        fileOutputStream.write(serializedData3.toByteArray());
                        fileOutputStream.close();
                        return;
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                        return;
                    }
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
            case 14:
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity == null || launchActivity.isFinishing()) {
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW_DOWNLOADS");
                intent.setFlags(268468224);
                LaunchActivity.L1.startActivity(intent);
                return;
            case 15:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", ztc.h(Q.getCurrentAccount()).e());
                    Q.presentFragment(new zw1(bundle));
                    return;
                }
                return;
            case 16:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", ztc.h(Q2.getCurrentAccount()).e());
                    bundle2.putInt("chatMode", 1);
                    Q2.presentFragment(new zw1(bundle2));
                    return;
                }
                return;
            case 17:
                rk9.b(true);
                return;
            case 18:
                v18 e4 = v18.e();
                Boolean bool = Boolean.TRUE;
                e4.k(v18.s4, Boolean.FALSE, bool, bool);
                return;
            case 19:
                float f = ChatActivityEnterView.j9;
                return;
            case 20:
                MediaController.x().A0(0, 0, false, false);
                return;
            case 21:
                MediaController.x().A0(0, 0, false, false);
                return;
            case 22:
                v18.e().k(v18.m1, 512);
                return;
            case 23:
                PhotoViewer.q0().A(false, false);
                return;
            case 24:
                PhotoViewer.q0().A(false, false);
                return;
            case 25:
                ConnectionsManager.lambda$onProxyError$19();
                return;
            case 26:
                break;
            case 27:
                return;
            case 28:
                xjb.x0();
                return;
            default:
                return;
        }
        while (b2 < 4) {
            if (ztc.h(b2).o()) {
                ConnectionsManager.getInstance(b2).resumeNetworkMaybe();
                Utilities.e.b(new ly2(gz2.r(b2), b));
            }
            b2++;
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
