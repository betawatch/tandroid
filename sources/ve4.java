// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ve4 {
    public static final vj9 a = new vj9((byte) 2);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final ks3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final ey3 h;
    public static ye4 i;
    public static String j;
    public static final ze4 k;

    static {
        ft ftVar = ft.f;
        if (ftVar != null) {
            ftVar.d.add(new re4());
        }
        d = new HashMap();
        e = new ks3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new ey3((byte) 4, false);
        k = new ze4((byte) 0);
    }

    public static void a(ArrayList arrayList) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int[] iArr = (int[]) obj;
            ConnectionsManager.getInstance(iArr[0]).cancelRequest(iArr[1], false);
        }
    }

    public static boolean b(e eVar) {
        return eVar.getVisibleDialog() != null && eVar.getVisibleDialog().isShowing();
    }

    public static void c(int i2, ye4 ye4Var, String str) {
        i = str != null ? ye4Var : null;
        j = str;
        String i3 = i(i2);
        ye4 a2 = ye4.a(ye4Var.b());
        if (i3 != null) {
            e.postRunnable(new pe4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(ch9 ch9Var) {
        if (ch9Var != null && ch9Var.isShown() && ch9Var.getWidth() > 0) {
            float f2 = 1.0f;
            View view = ch9Var;
            while (view != null) {
                f2 *= view.getAlpha();
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
            ch9Var.getLocationInWindow(new int[2]);
            if (f2 >= 0.5f) {
                if (Math.min(ch9Var.getWidth() + r2[0], ch9Var.getRootView().getWidth()) - Math.max(r2[0], 0) >= ch9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        lr5 lr5Var = null;
        if ((eVar == null ? null : eVar.getParentActivity()) instanceof BubbleActivity) {
            if (a.H) {
                return false;
            }
        } else if (a.x) {
            return false;
        }
        lr5 parentLayout = eVar == null ? null : eVar.getParentLayout();
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        ActionBarLayout actionBarLayout = launchActivity != null ? launchActivity.t0 : null;
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                lr5Var = (lr5) h50.g(1, arrayList);
            }
        }
        if (parentLayout == null || parentLayout.getSafeLastFragment() != eVar || e.hasSheets(eVar) || b(eVar) || apa.A) {
            return false;
        }
        if (actionBarLayout != null && actionBarLayout != parentLayout && actionBarLayout.getLastFragment() != null) {
            return false;
        }
        if (lr5Var == null || lr5Var == parentLayout) {
            return (PhotoViewer.D0() && PhotoViewer.s0().W0()) ? false : true;
        }
        return false;
    }

    public static String f(dc7 dc7Var) {
        if (dc7Var.G4() || dc7Var.V2()) {
            return null;
        }
        return dc7Var.u4() ? "round" : dc7.H3(dc7Var.k) ? "gif" : dc7.Z4(dc7Var.k) ? MediaStreamTrack.VIDEO_TRACK_KIND : dc7.f5(dc7Var.k) ? "voice" : dc7Var.I0() != null ? "document" : "photo";
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static bf4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new bf4(new te4(str)));
        }
        return (bf4) hashMap.get(str);
    }

    public static String i(int i2) {
        t9f h2 = t9f.h(i2);
        if (!h2.o()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(h2.e());
        sb.append(ConnectionsManager.getInstance(i2).isTestBackend() ? "t" : "");
        return sb.toString();
    }

    public static g8c j(int i2, long j2, long j3, long j4, int i3) {
        bxb O0 = j3 != 0 ? null : mk7.w1(i2).O0(Long.valueOf(-j2));
        if (O0 != null && !O0.min) {
            long j5 = O0.access_hash;
            if (j5 != 0) {
                j3 = j5;
            }
        }
        if (j3 != 0) {
            i8c i8cVar = new i8c();
            i8cVar.channel_id = -j2;
            i8cVar.access_hash = j3;
            return i8cVar;
        }
        g8c n1 = j4 != 0 ? mk7.w1(i2).n1(j4) : null;
        if (n1 == null || (n1 instanceof o8c)) {
            return null;
        }
        j8c j8cVar = new j8c();
        j8cVar.peer = n1;
        j8cVar.msg_id = i3;
        j8cVar.channel_id = -j2;
        return j8cVar;
    }

    public static int k(String str, int i2, TLMethod tLMethod, RequestDelegate requestDelegate, int i3) {
        if (str == null || !str.equals(i(i2))) {
            return 0;
        }
        int[] iArr = {0};
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new zi7(i2, (Object) iArr, (Object) requestDelegate, (byte) 5), null, null, 2, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        iArr[0] = sendRequestSync;
        k.a.add(new int[]{i2, sendRequestSync, i3});
        return iArr[0];
    }

    public static e l(e eVar) {
        ActionBarLayout actionBarLayout;
        LaunchActivity launchActivity = (eVar == null || !(eVar.getParentActivity() instanceof LaunchActivity)) ? null : (LaunchActivity) eVar.getParentActivity();
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                return ((lr5) h50.g(1, arrayList)).getLastFragment();
            }
            actionBarLayout = launchActivity.t0;
        } else {
            actionBarLayout = null;
        }
        if (actionBarLayout != null && actionBarLayout.getLastFragment() != null) {
            return actionBarLayout.getLastFragment();
        }
        if (eVar == null || eVar.getParentLayout() == null) {
            return null;
        }
        return eVar.getParentLayout().getSafeLastFragment();
    }
}
