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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wq3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ wq3(byte b) {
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
                yv7.e().k(yv7.r4, new Object[0]);
                return;
            case 5:
                fna.z1 = !fna.z1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", fna.z1);
                nm.d0(LaunchActivity.N1.B0.getRootView(), new ao0((byte) 12));
                return;
            case 6:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (aje.Q0(string) == null || aje.Q0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (aje.Q0(string2) == null || !aje.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                zie zieVar = aje.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (zieVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    nm.i3(new wp4(aje.I.o() ? aje.Q0(str) : aje.Q0(str2), objArr == true ? 1 : 0), 200L);
                    return;
                }
                str2 = string;
                nm.i3(new wp4(aje.I.o() ? aje.Q0(str) : aje.Q0(str2), objArr == true ? 1 : 0), 200L);
                return;
            case 7:
                e R = LaunchActivity.R();
                if (R != null) {
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    R.showAsSheet(new PremiumPreviewFragment(0, "gifts"), ai0Var);
                    return;
                }
                return;
            case 8:
                e T = LaunchActivity.T();
                if (T != null) {
                    n41 I = u41.b0(T).I(R.raw.contact_check, ki6.M0(2131742635, null), ki6.M0(2131742633, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 9:
                CopyOnWriteArrayList copyOnWriteArrayList = db5.j;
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
                mg5 mg5Var = mg5.r5;
                if (mg5Var != null) {
                    mg5Var.show();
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
                yv7.e().k(yv7.G2, new Object[0]);
                return;
            case 13:
                if (VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute()) {
                    return;
                }
                VoIPService.getSharedInstance().setMicMute(false, true, false);
                return;
            case 14:
                ix0.h();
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
                    if (y21.a) {
                        tg4.b("starting keep-alive job");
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
                    tg4.g(th, true);
                }
                crh.l = SystemClock.elapsedRealtime();
                crh.m = false;
                if (i < 0 || i > 100) {
                    return;
                }
                crh.l = SystemClock.elapsedRealtime();
                if (crh.k != i) {
                    crh.k = i;
                    nm.h3(new wq3((byte) 22));
                    return;
                }
                return;
            case 22:
                crh.d(false);
                return;
            case 23:
                yv7.e().k(yv7.G4, new Object[0]);
                return;
            case 24:
                yv7.e().k(yv7.N4, new Object[0]);
                return;
            case 25:
                int i2 = LocationSharingService.d;
                for (int i3 = 0; i3 < 4; i3++) {
                    ek6.f(i3).t();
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

    public /* synthetic */ wq3(View view, ld6 ld6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    public /* synthetic */ wq3(Object obj, byte b) {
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
