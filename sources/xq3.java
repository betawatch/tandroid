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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq3 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ xq3(w86 w86Var) {
        this.a = (byte) 20;
    }

    private final void d() {
        LinkedList linkedList;
        boolean z;
        fi6 fi6Var;
        String str;
        int i = LocalTranslate.a;
        byte b = 1;
        try {
            Process.setThreadPriority(9);
        } catch (Exception e) {
            ug4.g(e, true);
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
                fi6Var = (fi6) linkedList.removeFirst();
            }
            if (!fi6Var.f) {
                try {
                    str = LocalTranslate.k(fi6Var);
                } catch (Throwable th) {
                    ug4.e("LocalTranslate: translation failed", th);
                    str = null;
                }
                if (!fi6Var.f) {
                    nm.h3(new ai6(fi6Var, str, b));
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
                ex7.e().k(ex7.r4, new Object[0]);
                return;
            case 5:
                apa.z1 = !apa.z1;
                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("drawActionBarShadow", apa.z1);
                nm.d0(LaunchActivity.N1.B0.getRootView(), new ao0((byte) 12));
                return;
            case 6:
                String str = "Dark Blue";
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str2 = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (yle.Q0(string) == null || yle.Q0(string).o()) {
                    string = "Blue";
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (yle.Q0(string2) == null || !yle.Q0(string2).o()) {
                    string2 = "Dark Blue";
                }
                xle xleVar = yle.I;
                if (!string.equals(string2)) {
                    str = string2;
                } else if (xleVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str = string2;
                    nm.i3(new xp4(yle.I.o() ? yle.Q0(str) : yle.Q0(str2), b), 200L);
                    return;
                }
                str2 = string;
                nm.i3(new xp4(yle.I.o() ? yle.Q0(str) : yle.Q0(str2), b), 200L);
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
                    o41 I = v41.b0(T).I(R.raw.contact_check, fj6.M0(2131742600, null), fj6.M0(2131742598, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 9:
                CopyOnWriteArrayList copyOnWriteArrayList = fb5.j;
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
                og5 og5Var = og5.r5;
                if (og5Var != null) {
                    og5Var.show();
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
                ex7.e().k(ex7.G2, new Object[0]);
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
                    if (z21.a) {
                        ug4.b("starting keep-alive job");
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
                    ug4.g(th, true);
                }
                tuh.l = SystemClock.elapsedRealtime();
                tuh.m = false;
                if (i2 < 0 || i2 > 100) {
                    return;
                }
                tuh.l = SystemClock.elapsedRealtime();
                if (tuh.k != i2) {
                    tuh.k = i2;
                    nm.h3(new xq3((byte) 22));
                    return;
                }
                return;
            case 22:
                tuh.d(false);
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
                qi6.m.remove(LocalTranslate.k);
                xd1 xd1Var = LocalTranslate.j;
                if (xd1Var != null) {
                    xd1Var.b();
                    LocalTranslate.j = null;
                }
                int size = arrayList2.size();
                while (b < size) {
                    ((hi6) arrayList2.get(b)).c.run();
                    b++;
                }
                return;
            case 25:
                d();
                return;
            case 26:
                ArrayList arrayList3 = new ArrayList(qi6.m);
                int size2 = arrayList3.size();
                while (i < size2) {
                    Object obj = arrayList3.get(i);
                    i++;
                    ((Runnable) obj).run();
                }
                return;
            case 27:
                ex7.e().k(ex7.G4, new Object[0]);
                return;
            case 28:
                ex7.e().k(ex7.N4, new Object[0]);
                return;
            default:
                int i3 = LocationSharingService.d;
                for (int i4 = 0; i4 < 4; i4++) {
                    zk6.f(i4).t();
                }
                return;
        }
    }

    public /* synthetic */ xq3(byte b) {
        this.a = b;
    }

    public /* synthetic */ xq3(View view, pd6 pd6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
