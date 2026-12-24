// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.BatteryManager;
import android.os.Looper;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.CallReceiver;
import org.telegram.messenger.KeepAliveJob;
import org.telegram.messenger.LocationSharingService;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.JobIntentService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ xs3(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = 0;
        switch (this.a) {
            case 0:
                ft3[] ft3VarArr = DictationAsr.a;
                ArrayList arrayList = new ArrayList(DictationAsr.h);
                int size = arrayList.size();
                while (b < size) {
                    ((Runnable) arrayList.get(b)).run();
                    b++;
                }
                return;
            case 1:
                DictationLid.c();
                return;
            case 2:
                return;
            case 3:
                EglBase10Impl.EglConnection.lambda$new$1();
                return;
            case 4:
                EglBase14Impl.EglConnection.lambda$new$1();
                return;
            case 5:
                j38.e().k(j38.r4, new Object[0]);
                return;
            case 6:
                yxa.z1 = !yxa.z1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", yxa.z1);
                cn.d0(LaunchActivity.O1.B0.getRootView(), new ap0((byte) 12));
                return;
            case 7:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (l8c.Q0(string) == null || l8c.Q0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (l8c.Q0(string2) == null || !l8c.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                k8c k8cVar = l8c.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (k8cVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    cn.h3(new bu4(l8c.I.o() ? l8c.Q0(str) : l8c.Q0(str2), b), 200L);
                    return;
                }
                str2 = string;
                cn.h3(new bu4(l8c.I.o() ? l8c.Q0(str) : l8c.Q0(str2), b), 200L);
                return;
            case 8:
                e R = LaunchActivity.R();
                if (R != null) {
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    R.showAsSheet(new PremiumPreviewFragment(0, "gifts"), wi0Var);
                    return;
                }
                return;
            case 9:
                e T = LaunchActivity.T();
                if (T != null) {
                    w51 I = d61.b0(T).I(R.raw.contact_check, xo6.M0(2131742632, null), xo6.M0(2131742630, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 10:
                CopyOnWriteArrayList copyOnWriteArrayList = pf5.j;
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
            case 11:
                yl5 yl5Var = yl5.r5;
                if (yl5Var != null) {
                    yl5Var.show();
                    return;
                }
                return;
            case 12:
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(false, true, false);
                    return;
                }
                return;
            case 13:
                j38.e().k(j38.G2, new Object[0]);
                return;
            case 14:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 15:
                pn5.f();
                return;
            case 16:
                return;
            case 17:
                KeepAliveJob.a();
                return;
            case 18:
                if (KeepAliveJob.b || KeepAliveJob.a != null) {
                    return;
                }
                try {
                    if (g41.a) {
                        tk4.b("starting keep-alive job");
                    }
                    synchronized (KeepAliveJob.c) {
                        KeepAliveJob.b = true;
                    }
                    JobIntentService.enqueueWork(a.b, KeepAliveJob.class, 1000, new Intent());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 19:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 20:
                String str3 = LaunchActivity.J1;
                a.I = false;
                a.K = System.currentTimeMillis();
                return;
            case 21:
                return;
            case 22:
                int i = -1;
                try {
                    BatteryManager batteryManager = (BatteryManager) a.b.getSystemService("batterymanager");
                    if (batteryManager != null) {
                        i = batteryManager.getIntProperty(4);
                    }
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
                ol6.l = SystemClock.elapsedRealtime();
                ol6.m = false;
                if (i < 0 || i > 100) {
                    return;
                }
                ol6.l = SystemClock.elapsedRealtime();
                if (ol6.k != i) {
                    ol6.k = i;
                    cn.g3(new xs3((byte) 23));
                    return;
                }
                return;
            case 23:
                ol6.d(false);
                return;
            case 24:
                j38.e().k(j38.G4, new Object[0]);
                return;
            case 25:
                j38.e().k(j38.N4, new Object[0]);
                return;
            case 26:
                int i2 = LocationSharingService.d;
                for (int i3 = 0; i3 < 4; i3++) {
                    sq6.f(i3).t();
                }
                return;
            case 27:
                return;
            case 28:
                CallReceiver.a();
                return;
            default:
                CallReceiver.a();
                return;
        }
    }

    public /* synthetic */ xs3(View view, wj6 wj6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    public /* synthetic */ xs3(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
