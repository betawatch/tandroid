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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ wm3(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = 0;
        switch (this.a) {
            case 0:
                an3[] an3VarArr = DictationAsr.a;
                ArrayList arrayList = new ArrayList(DictationAsr.g);
                int size = arrayList.size();
                while (b < size) {
                    ((Runnable) arrayList.get(b)).run();
                    b++;
                }
                return;
            case 1:
                DictationAsr.d0(true);
                return;
            case 2:
                DictationLid.c();
                return;
            case 3:
                return;
            case 4:
                EglBase10Impl.EglConnection.lambda$new$1();
                return;
            case 5:
                EglBase14Impl.EglConnection.lambda$new$1();
                return;
            case 6:
                lq7.e().k(lq7.l4, new Object[0]);
                return;
            case 7:
                qia.z1 = !qia.z1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", qia.z1);
                hl.d0(LaunchActivity.H1.y0.getRootView(), new bm0((byte) 12));
                return;
            case 8:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (xrb.O0(string) == null || xrb.O0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (xrb.O0(string2) == null || !xrb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                wrb wrbVar = xrb.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (wrbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    hl.e3(new gm4(xrb.I.o() ? xrb.O0(str) : xrb.O0(str2), b), 200L);
                    return;
                }
                str2 = string;
                hl.e3(new gm4(xrb.I.o() ? xrb.O0(str) : xrb.O0(str2), b), 200L);
                return;
            case 9:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    bg0 bg0Var = new bg0();
                    bg0Var.a = true;
                    Q.showAsSheet(new PremiumPreviewFragment(0, "gifts"), bg0Var);
                    return;
                }
                return;
            case 10:
                e S = LaunchActivity.S();
                if (S != null) {
                    w21 I = e31.b0(S).I(R.raw.contact_check, xd6.M0(2131742834, null), xd6.M0(2131742832, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 11:
                CopyOnWriteArrayList copyOnWriteArrayList = l55.j;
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
            case 12:
                lb5 lb5Var = lb5.s5;
                if (lb5Var != null) {
                    lb5Var.show();
                    return;
                }
                return;
            case 13:
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(false, true, false);
                    return;
                }
                return;
            case 14:
                lq7.e().k(lq7.E2, new Object[0]);
                return;
            case 15:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 16:
                ed5.e();
                return;
            case 17:
                return;
            case 18:
                KeepAliveJob.a();
                return;
            case 19:
                if (KeepAliveJob.b || KeepAliveJob.a != null) {
                    return;
                }
                try {
                    if (g11.a) {
                        ed4.b("starting keep-alive job");
                    }
                    synchronized (KeepAliveJob.c) {
                        KeepAliveJob.b = true;
                    }
                    JobIntentService.enqueueWork(a.b, KeepAliveJob.class, 1000, new Intent());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 20:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 21:
                String str3 = LaunchActivity.C1;
                a.F = false;
                a.H = System.currentTimeMillis();
                return;
            case 22:
                return;
            case 23:
                int i = -1;
                try {
                    BatteryManager batteryManager = (BatteryManager) a.b.getSystemService("batterymanager");
                    if (batteryManager != null) {
                        i = batteryManager.getIntProperty(4);
                    }
                } catch (Throwable th) {
                    ed4.g(th, true);
                }
                oa6.l = SystemClock.elapsedRealtime();
                oa6.m = false;
                if (i < 0 || i > 100) {
                    return;
                }
                oa6.l = SystemClock.elapsedRealtime();
                if (oa6.k != i) {
                    oa6.k = i;
                    hl.d3(new wm3((byte) 24));
                    return;
                }
                return;
            case 24:
                oa6.d(false);
                return;
            case 25:
                lq7.e().k(lq7.A4, new Object[0]);
                return;
            case 26:
                lq7.e().k(lq7.H4, new Object[0]);
                return;
            case 27:
                int i2 = LocationSharingService.d;
                for (int i3 = 0; i3 < 4; i3++) {
                    rf6.f(i3).t();
                }
                return;
            case 28:
                return;
            default:
                CallReceiver.a();
                return;
        }
    }

    public /* synthetic */ wm3(View view, w86 w86Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    public /* synthetic */ wm3(Object obj, byte b) {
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
