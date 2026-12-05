// default package

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wua implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ wua(byte b) {
        this.a = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e c0;
        int i = 0;
        switch (this.a) {
            case 0:
                return;
            case 1:
                e S = LaunchActivity.S();
                if (S != null) {
                    pyc pycVar = new pyc();
                    h1d h1dVar = pycVar.o0;
                    if (h1dVar != null) {
                        h1dVar.b(false);
                    }
                    if (pycVar.l0) {
                        pycVar.N0 = false;
                        pycVar.k0 = 1;
                        is1 is1Var = pycVar.x0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    } else {
                        pycVar.N0 = true;
                    }
                    S.presentFragment(pycVar);
                    return;
                }
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if ((S2 instanceof ypc) && (c0 = ((ypc) S2).c0()) != null) {
                    S2 = c0;
                }
                u31 Q = (S2 != null ? c41.b0(S2) : c41.Y()).Q(R.raw.ic_delete, 36, ag6.M0(2131750167, null));
                Q.u = true;
                Q.j();
                return;
            case 3:
                wx0.E.a();
                return;
            case 4:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new t6b());
                    return;
                }
                return;
            case 5:
                rt7.f(nic.t0).m(rt7.v3, new Object[0]);
                return;
            case 6:
                kh7.e1().edit().putInt("storydualhint", kh7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 7:
                pnb.y = null;
                return;
            case 8:
                SharedPreferences.Editor edit = kh7.e1().edit();
                tub.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 9:
                SharedPreferences.Editor edit2 = kh7.e1().edit();
                tub.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 10:
                lvb.N = false;
                lvb.E(false);
                return;
            case 11:
                gac.W = null;
                HashMap hashMap = gac.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    gac.B((e97) obj);
                }
                hashMap.clear();
                return;
            case 12:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 13:
                vsc.b();
                return;
            case 14:
                wsc.c();
                return;
            case 15:
                VoIPPreNotificationService.lambda$dismiss$5();
                return;
            case 16:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 17:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 18:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 19:
                VoIPService.lambda$onDestroy$94();
                return;
            case 20:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 21:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 22:
                PhotoViewer.r0().B(false, false);
                return;
            case 23:
                return;
            case 24:
                break;
            case 25:
                t8d.i();
                return;
            default:
                if (z.a()) {
                    t8d.f.clear();
                    Iterator it = t8d.a.values().iterator();
                    while (it.hasNext()) {
                        z8d z8dVar = ((q8d) it.next()).v;
                        if (z8dVar != null && z8dVar.e != null) {
                            z8dVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (sqd.a) {
                    while (sqd.b == 0) {
                        sqd.a.wait();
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

    public /* synthetic */ wua(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
