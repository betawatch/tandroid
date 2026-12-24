// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class z2c extends d6 {
    public final /* synthetic */ k3c a;

    public z2c(k3c k3cVar) {
        this.a = k3cVar;
    }

    @Override // d6
    public final void b(int i) {
        File file;
        String b;
        int i2;
        k3c k3cVar = this.a;
        if (i == -1) {
            if (k3cVar.S0(true)) {
                k3cVar.Q0(false);
                return;
            }
            return;
        }
        if (i >= 1 && i <= 3) {
            k3cVar.e1(i, true);
            return;
        }
        if (i == 4) {
            if (k3cVar.x) {
                p0c.t1(false);
            }
            n0c n0cVar = k3cVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = k3cVar.Y0;
            n0cVar.o = tL_wallPaper != null ? tL_wallPaper.slug : "";
            n0cVar.p = k3cVar.n1;
            n0cVar.q = k3cVar.G1;
            if (((int) n0cVar.j) == 0) {
                n0cVar.j = 4294967296L;
            }
            if (((int) n0cVar.k) == 0) {
                n0cVar.k = 4294967296L;
            }
            if (((int) n0cVar.l) == 0) {
                n0cVar.l = 4294967296L;
            }
            if (((int) n0cVar.m) == 0) {
                n0cVar.m = 4294967296L;
            }
            k3cVar.c1();
            xw7.e().n(k3cVar, xw7.m4);
            p0c.x1(k3cVar.g0, true, false, false, true, false);
            p0c.o();
            xw7.e().k(xw7.B4, k3cVar.g0, Boolean.valueOf(k3cVar.h0), null, -1);
            k3cVar.finishFragment();
            return;
        }
        if (i == 5) {
            if (k3cVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (k3cVar.H1) {
                    sb.append("blur");
                }
                if (k3cVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = k3cVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) k3cVar).currentAccount;
                    sb2.append(pk7.u1(i2).P2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder m = o40.m(b, "?mode=");
                        m.append(sb.toString());
                        b = m.toString();
                    }
                } else {
                    if (!(obj instanceof kad)) {
                        boolean z = l21.a;
                        return;
                    }
                    TLRPC.TL_wallPaper tL_wallPaper2 = k3cVar.Y0;
                    kad kadVar = new kad(tL_wallPaper2 != null ? tL_wallPaper2.slug : "c", k3cVar.b1, k3cVar.d1, k3cVar.e1, k3cVar.f1, k3cVar.j1, k3cVar.n1, k3cVar.G1);
                    kadVar.g = tL_wallPaper2;
                    b = kadVar.b();
                }
                k3cVar.showDialog(new x2c(this, k3cVar.getParentActivity(), b, b));
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7) {
                Object obj2 = k3cVar.D1;
                if (!(obj2 instanceof lad) || (file = ((lad) obj2).e) == null) {
                    return;
                }
                xv6 xv6Var = new xv6(0, file.getAbsolutePath(), 0, false, 0, 0);
                xv6Var.b = false;
                xv6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(xv6Var);
                PhotoViewer.s0().U1(k3cVar.getParentActivity(), null, null);
                PhotoViewer.s0().p1(arrayList, 0, 3, false, new y2c(this, xv6Var), null);
                return;
            }
            return;
        }
        if (hqa.Q <= 3) {
            hqa.Q = 10;
            SharedPreferences.Editor edit = pk7.e1().edit();
            int i3 = hqa.Q + 1;
            hqa.Q = i3;
            edit.putInt("dayNightWallpaperSwitchHint", i3);
            edit.apply();
        }
        boolean a = k3cVar.r1.a();
        c3c c3cVar = k3cVar.r1;
        if (c3cVar != null) {
            if (!c3cVar.i()) {
                k3cVar.m1();
                return;
            }
            k3cVar.r1.n(true);
            cd9 cd9Var = k3cVar.P1;
            cd9Var.h = true;
            if (a) {
                cd9Var.L(0);
            } else {
                cd9Var.L(36);
            }
            k3cVar.P1.start();
            if (k3cVar.O1) {
                c3c c3cVar2 = k3cVar.r1;
                if (c3cVar2 == null || !c3cVar2.a()) {
                    k3cVar.T1.a(0.0f);
                } else {
                    k3cVar.T1.setVisibility(0);
                    k3cVar.T1.a(k3cVar.p1);
                }
                ValueAnimator valueAnimator = k3cVar.R1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    k3cVar.R1.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(k3cVar.q1, k3cVar.r1.a() ? 1.0f : 0.0f);
                k3cVar.R1 = ofFloat;
                ofFloat.addUpdateListener(new wlb(this, (byte) 5));
                k3cVar.R1.addListener(new eeb(this, (byte) 11));
                k3cVar.R1.setDuration(250L);
                k3cVar.R1.setInterpolator(a73.f);
                k3cVar.R1.start();
            }
        }
    }
}
