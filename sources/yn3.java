// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.BatteryManager;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.KeepAliveJob;
import org.telegram.messenger.LocationSharingService;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.JobIntentService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PremiumPreviewFragment;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ yn3(g36 g36Var) {
        this.a = (byte) 20;
    }

    private final void d() {
        LinkedList linkedList;
        boolean z;
        oc6 oc6Var;
        String str;
        int i = LocalTranslate.a;
        byte b = 1;
        try {
            Process.setThreadPriority(9);
        } catch (Exception e) {
            xc4.g(e, true);
        }
        while (true) {
            synchronized (LocalTranslate.b) {
                while (true) {
                    linkedList = LocalTranslate.b;
                    boolean isEmpty = linkedList.isEmpty();
                    z = LocalTranslate.g;
                    if (!isEmpty) {
                        break;
                    }
                    if (z) {
                        LocalTranslate.e();
                        LocalTranslate.g = false;
                    }
                    try {
                        linkedList.wait(30000L);
                    } catch (InterruptedException unused) {
                    }
                    if (LocalTranslate.b.isEmpty()) {
                        LocalTranslate.e();
                    }
                }
                if (z) {
                    LocalTranslate.e();
                    LocalTranslate.g = false;
                }
                oc6Var = (oc6) linkedList.removeFirst();
            }
            if (!oc6Var.f) {
                try {
                    str = LocalTranslate.k(oc6Var);
                } catch (Throwable th) {
                    xc4.e("LocalTranslate: translation failed", th);
                    str = null;
                }
                if (!oc6Var.f) {
                    pm.h3(new kc6(oc6Var, str, b));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0214  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                DictationLid.c();
                return;
            case 1:
                return;
            case 2:
                EglBase10Impl.EglConnection.lambda$new$1();
                return;
            case 3:
                EglBase14Impl.EglConnection.lambda$new$1();
                return;
            case 4:
                jq7.e().k(jq7.r4, new Object[0]);
                return;
            case 5:
                yda.z1 = !yda.z1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", yda.z1);
                pm.d0(LaunchActivity.N1.B0.getRootView(), new rn0((byte) 12));
                return;
            case 6:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (eve.Q0(string) == null || eve.Q0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (eve.Q0(string2) == null || !eve.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                dve dveVar = eve.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (dveVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    pm.i3(new rl4(eve.I.o() ? eve.Q0(str) : eve.Q0(str2), b), 200L);
                    return;
                }
                str2 = string;
                pm.i3(new rl4(eve.I.o() ? eve.Q0(str) : eve.Q0(str2), b), 200L);
                return;
            case 7:
                e R = LaunchActivity.R();
                if (R != null) {
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    R.showAsSheet(new PremiumPreviewFragment(0, "gifts"), th0Var);
                    return;
                }
                return;
            case 8:
                e T = LaunchActivity.T();
                if (T != null) {
                    w31 I = d41.b0(T).I(R.raw.contact_check, md6.M0(2131742536, null), md6.M0(2131742534, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 9:
                CopyOnWriteArrayList copyOnWriteArrayList = p65.j;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    Runnable runnable = (Runnable) weakReference.get();
                    if (runnable == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else {
                        runnable.run();
                    }
                }
                return;
            case 10:
                vb5 vb5Var = vb5.r5;
                if (vb5Var != null) {
                    vb5Var.show();
                    return;
                }
                return;
            case 11:
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(false, true, false);
                    return;
                }
                return;
            case 12:
                jq7.e().k(jq7.G2, new Object[0]);
                return;
            case 13:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 14:
                tw0.g();
                return;
            case 15:
                return;
            case 16:
                KeepAliveJob.a();
                return;
            case 17:
                if (KeepAliveJob.b || KeepAliveJob.a != null) {
                    return;
                }
                try {
                    if (i21.a) {
                        xc4.b("starting keep-alive job");
                    }
                    synchronized (KeepAliveJob.c) {
                        KeepAliveJob.b = true;
                    }
                    JobIntentService.enqueueWork(a.b, KeepAliveJob.class, 1000, new Intent());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 18:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 19:
                String str3 = LaunchActivity.I1;
                a.I = false;
                a.K = System.currentTimeMillis();
                return;
            case 20:
                return;
            case 21:
                int i2 = -1;
                try {
                    BatteryManager batteryManager = (BatteryManager) a.b.getSystemService("batterymanager");
                    if (batteryManager != null) {
                        i2 = batteryManager.getIntProperty(4);
                    }
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
                a3i.l = SystemClock.elapsedRealtime();
                a3i.m = false;
                if (i2 < 0 || i2 > 100) {
                    return;
                }
                a3i.l = SystemClock.elapsedRealtime();
                if (a3i.k != i2) {
                    a3i.k = i2;
                    pm.h3(new yn3((byte) 22));
                    return;
                }
                return;
            case 22:
                a3i.d(false);
                return;
            case 23:
                LocalTranslate.n();
                return;
            case 24:
                LocalTranslate.j = null;
                ArrayList arrayList = LocalTranslate.i;
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList.clear();
                LocalTranslate.h.clear();
                xc6.m.remove(LocalTranslate.k);
                cd1 cd1Var = LocalTranslate.j;
                if (cd1Var != null) {
                    cd1Var.b();
                    LocalTranslate.j = null;
                }
                int size = arrayList2.size();
                while (b < size) {
                    ((qc6) arrayList2.get(b)).c.run();
                    b++;
                }
                return;
            case 25:
                d();
                return;
            case 26:
                ArrayList arrayList3 = new ArrayList(xc6.m);
                int size2 = arrayList3.size();
                while (i < size2) {
                    Object obj = arrayList3.get(i);
                    i++;
                    ((Runnable) obj).run();
                }
                return;
            case 27:
                jq7.e().k(jq7.G4, new Object[0]);
                return;
            case 28:
                jq7.e().k(jq7.N4, new Object[0]);
                return;
            default:
                int i3 = LocationSharingService.d;
                for (int i4 = 0; i4 < 4; i4++) {
                    df6.f(i4).t();
                }
                return;
        }
    }

    public /* synthetic */ yn3(byte b) {
        this.a = b;
    }

    public /* synthetic */ yn3(View view, y76 y76Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
