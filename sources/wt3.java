// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.BatteryManager;
import android.os.Looper;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.view.View;
import java.lang.ref.WeakReference;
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
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ wt3(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ce  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object[] objArr = 0;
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
                q28.e().k(q28.r4, new Object[0]);
                return;
            case 5:
                pwa.z1 = !pwa.z1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", pwa.z1);
                an.d0(LaunchActivity.N1.B0.getRootView(), new wo0((byte) 12));
                return;
            case 6:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (fqd.Q0(string) == null || fqd.Q0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (fqd.Q0(string2) == null || !fqd.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                eqd eqdVar = fqd.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (eqdVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    an.i3(new tt4(fqd.I.o() ? fqd.Q0(str) : fqd.Q0(str2), objArr == true ? 1 : 0), 200L);
                    return;
                }
                str2 = string;
                an.i3(new tt4(fqd.I.o() ? fqd.Q0(str) : fqd.Q0(str2), objArr == true ? 1 : 0), 200L);
                return;
            case 7:
                e R = LaunchActivity.R();
                if (R != null) {
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    R.showAsSheet(new PremiumPreviewFragment(0, "gifts"), ti0Var);
                    return;
                }
                return;
            case 8:
                e T = LaunchActivity.T();
                if (T != null) {
                    p51 I = w51.b0(T).I(R.raw.contact_check, oo6.M0(2131742635, null), oo6.M0(2131742633, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 9:
                CopyOnWriteArrayList copyOnWriteArrayList = ff5.j;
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
                nl5 nl5Var = nl5.r5;
                if (nl5Var != null) {
                    nl5Var.show();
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
                q28.e().k(q28.G2, new Object[0]);
                return;
            case 13:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 14:
                en5.f();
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
                    if (z31.a) {
                        lk4.b("starting keep-alive job");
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
                int i = -1;
                try {
                    BatteryManager batteryManager = (BatteryManager) a.b.getSystemService("batterymanager");
                    if (batteryManager != null) {
                        i = batteryManager.getIntProperty(4);
                    }
                } catch (Throwable th) {
                    lk4.g(th, true);
                }
                gl6.l = SystemClock.elapsedRealtime();
                gl6.m = false;
                if (i < 0 || i > 100) {
                    return;
                }
                gl6.l = SystemClock.elapsedRealtime();
                if (gl6.k != i) {
                    gl6.k = i;
                    an.h3(new wt3((byte) 22));
                    return;
                }
                return;
            case 22:
                gl6.d(false);
                return;
            case 23:
                q28.e().k(q28.G4, new Object[0]);
                return;
            case 24:
                q28.e().k(q28.N4, new Object[0]);
                return;
            case 25:
                int i2 = LocationSharingService.d;
                for (int i3 = 0; i3 < 4; i3++) {
                    jq6.f(i3).t();
                }
                return;
            case 26:
                return;
            case 27:
                CallReceiver.a();
                return;
            case 28:
                CallReceiver.a();
                return;
            default:
                Looper myLooper2 = Looper.myLooper();
                if (myLooper2 != null) {
                    myLooper2.quit();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ wt3(View view, oj6 oj6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    public /* synthetic */ wt3(Object obj, byte b) {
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
