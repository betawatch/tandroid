// default package

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xab implements Runnable {
    public final /* synthetic */ byte a;

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                e T = LaunchActivity.T();
                if (T != null) {
                    bwe bweVar = new bwe();
                    wye wyeVar = bweVar.r0;
                    if (wyeVar != null) {
                        wyeVar.b(false);
                    }
                    if (bweVar.o0) {
                        bweVar.Q0 = false;
                        bweVar.n0 = 1;
                        yt1 yt1Var = bweVar.A0;
                        if (yt1Var != null) {
                            yt1Var.setPosition(1);
                        }
                    } else {
                        bweVar.Q0 = true;
                    }
                    T.presentFragment(bweVar);
                    return;
                }
                return;
            case 1:
                oz0.H.a();
                return;
            case 2:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new xhb());
                    return;
                }
                return;
            case 3:
                q28.f(aee.w0).m(q28.y3, new Object[0]);
                return;
            case 4:
                wp7.g1().edit().putInt("storydualhint", wp7.g1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 5:
                czb.x = null;
                return;
            case 6:
                SharedPreferences.Editor edit = wp7.g1().edit();
                opd.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 7:
                SharedPreferences.Editor edit2 = wp7.g1().edit();
                opd.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 8:
                fqd.N = false;
                fqd.B(false);
                return;
            case 9:
                j5e.X = null;
                HashMap hashMap = j5e.W;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    j5e.B((hh7) obj);
                }
                hashMap.clear();
                return;
            case 10:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 11:
                dqe.b();
                return;
            case 12:
                eqe.d();
                return;
            case 13:
                VoIPPreNotificationService.lambda$dismiss$5();
                return;
            case 14:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 15:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 16:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 17:
                VoIPService.lambda$onDestroy$94();
                return;
            case 18:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 19:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 20:
                PhotoViewer.s0().B(false, false);
                return;
            case 21:
                return;
            case 22:
                break;
            case 23:
                g6f.i();
                return;
            default:
                if (z.a()) {
                    g6f.f.clear();
                    Iterator it = g6f.a.values().iterator();
                    while (it.hasNext()) {
                        m6f m6fVar = ((c6f) it.next()).v;
                        if (m6fVar != null && m6fVar.e != null) {
                            m6fVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (fof.a) {
                    while (fof.b == 0) {
                        fof.a.wait();
                    }
                }
                long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
                if (nativeHeapAllocatedSize > 419430400) {
                    Log.e("WidgetEngine", "native heap " + (nativeHeapAllocatedSize >> 20) + " MB, over 400 MB: the engine stops");
                    WidgetEngineService.exitNow(1);
                }
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public /* synthetic */ xab(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
