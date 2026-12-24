// default package

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;

    public /* synthetic */ zc6(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WeakReference weakReference;
        byte b = this.a;
        e eVar = null;
        byte b2 = 0;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                launchActivity.B1 = null;
                break;
            case 1:
                String str2 = LaunchActivity.J1;
                launchActivity.C1 = null;
                break;
            case 2:
                String str3 = LaunchActivity.J1;
                launchActivity.getClass();
                d51 d51Var = new d51(launchActivity, null);
                d51Var.h(R.raw.email_check_inbox, new String[0]);
                d51Var.b.setText(xo6.M0(2131742154, null));
                e R = LaunchActivity.R();
                if (R != null) {
                    w51.g(R, d51Var, 1500).j();
                    try {
                        R.fragmentView.performHapticFeedback(3, 2);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 3:
                String str4 = LaunchActivity.J1;
                if (launchActivity.W0 != null) {
                    File file = new File(a.h(), yz6.p(new StringBuilder("remote"), launchActivity.W0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = launchActivity.W0;
                    k8c r = l8c.r(file, tL_theme.title, tL_theme, true);
                    if (r != null) {
                        launchActivity.u0(new hbc(r, true, 0, false, false));
                    }
                    launchActivity.j0();
                    break;
                }
                break;
            case 4:
                String str5 = LaunchActivity.J1;
                if (!launchActivity.D1) {
                    try {
                        ef z = el.z(launchActivity);
                        z.setOnDismissListener(new cd6(launchActivity, b2));
                        launchActivity.D1 = true;
                        z.show();
                        break;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                break;
            case 5:
                String str6 = LaunchActivity.J1;
                if (!launchActivity.s0.getFragmentStack().isEmpty()) {
                    launchActivity.s0.getFragmentStack().get(0).showDialog(new iob(launchActivity, launchActivity.n0, launchActivity.l0, launchActivity.m0));
                    break;
                }
                break;
            case 6:
                String str7 = LaunchActivity.J1;
                fn5.j0 = false;
                fn5.k(launchActivity);
                break;
            case 7:
                String str8 = LaunchActivity.J1;
                if (cn.g != -10 && cn.f == -10 && launchActivity.getResources().getConfiguration().smallestScreenWidthDp < 600 && (weakReference = cn.i) != null && weakReference.get() == launchActivity) {
                    int i = cn.h;
                    int i2 = cn.g;
                    cn.g = -10;
                    cn.h = -10;
                    cn.i = null;
                    try {
                        launchActivity.setRequestedOrientation(i);
                        launchActivity.setRequestedOrientation(i2);
                        break;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                break;
            case 8:
                String str9 = LaunchActivity.J1;
                if (launchActivity.Z0) {
                    launchActivity.Z0 = false;
                    launchActivity.H(false, false, true);
                    break;
                }
                break;
            case 9:
                String str10 = LaunchActivity.J1;
                launchActivity.H(false, true, false);
                if (LaunchActivity.R() != null && LaunchActivity.R().getLastStoryViewer() != null) {
                    LaunchActivity.R().getLastStoryViewer().U();
                    break;
                }
                break;
            case 10:
                String str11 = LaunchActivity.J1;
                ArrayList arrayList = launchActivity.h0;
                ArrayList arrayList2 = launchActivity.i0;
                if (cn.S1()) {
                    if (!arrayList2.isEmpty()) {
                        eVar = (e) y50.g(1, arrayList2);
                    }
                } else if (!arrayList.isEmpty()) {
                    eVar = (e) y50.g(1, arrayList);
                }
                if (!(eVar instanceof ProxyListActivity) && !(eVar instanceof gf9)) {
                    launchActivity.u0(new ProxyListActivity());
                    break;
                }
                break;
            default:
                String str12 = LaunchActivity.J1;
                launchActivity.u0(new wl6());
                break;
        }
    }
}
