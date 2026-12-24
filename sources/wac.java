// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wac extends d6 {
    public final /* synthetic */ hbc a;

    public wac(hbc hbcVar) {
        this.a = hbcVar;
    }

    @Override // d6
    public final void b(int i) {
        File file;
        String b;
        int i2;
        hbc hbcVar = this.a;
        if (i == -1) {
            if (hbcVar.Z0(true)) {
                hbcVar.X0(false);
                return;
            }
            return;
        }
        if (i >= 1 && i <= 3) {
            hbcVar.l1(i, true);
            return;
        }
        if (i == 4) {
            if (hbcVar.x) {
                l8c.u1(false);
            }
            j8c j8cVar = hbcVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = hbcVar.b1;
            j8cVar.o = tL_wallPaper != null ? tL_wallPaper.slug : "";
            j8cVar.p = hbcVar.q1;
            j8cVar.q = hbcVar.J1;
            if (((int) j8cVar.j) == 0) {
                j8cVar.j = 4294967296L;
            }
            if (((int) j8cVar.k) == 0) {
                j8cVar.k = 4294967296L;
            }
            if (((int) j8cVar.l) == 0) {
                j8cVar.l = 4294967296L;
            }
            if (((int) j8cVar.m) == 0) {
                j8cVar.m = 4294967296L;
            }
            hbcVar.j1();
            j38.e().n(hbcVar, j38.n4);
            l8c.y1(hbcVar.j0, true, false, false, true, false);
            l8c.o();
            j38.e().k(j38.C4, hbcVar.j0, Boolean.valueOf(hbcVar.k0), null, -1);
            hbcVar.finishFragment();
            return;
        }
        if (i == 5) {
            if (hbcVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (hbcVar.K1) {
                    sb.append("blur");
                }
                if (hbcVar.J1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = hbcVar.G1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) hbcVar).currentAccount;
                    sb2.append(pq7.v1(i2).S2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = y50.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else {
                    if (!(obj instanceof zjd)) {
                        boolean z = g41.a;
                        return;
                    }
                    TLRPC.TL_wallPaper tL_wallPaper2 = hbcVar.b1;
                    zjd zjdVar = new zjd(tL_wallPaper2 != null ? tL_wallPaper2.slug : "c", hbcVar.e1, hbcVar.g1, hbcVar.h1, hbcVar.i1, hbcVar.m1, hbcVar.q1, hbcVar.J1);
                    zjdVar.g = tL_wallPaper2;
                    b = zjdVar.b();
                }
                hbcVar.showDialog(new uac(this, hbcVar.getParentActivity(), b, b));
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7) {
                Object obj2 = hbcVar.G1;
                if (!(obj2 instanceof akd) || (file = ((akd) obj2).e) == null) {
                    return;
                }
                a27 a27Var = new a27(0, file.getAbsolutePath(), 0, false, 0, 0);
                a27Var.b = false;
                a27Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(a27Var);
                PhotoViewer.r0().U1(hbcVar.getParentActivity(), null, null);
                PhotoViewer.r0().p1(arrayList, 0, 3, false, new vac(this, a27Var), null);
                return;
            }
            return;
        }
        if (yxa.Q <= 3) {
            yxa.Q = 10;
            SharedPreferences.Editor edit = pq7.f1().edit();
            int i3 = yxa.Q + 1;
            yxa.Q = i3;
            edit.putInt("dayNightWallpaperSwitchHint", i3);
            edit.apply();
        }
        boolean a = hbcVar.u1.a();
        zac zacVar = hbcVar.u1;
        if (zacVar != null) {
            if (!zacVar.o()) {
                hbcVar.t1();
                return;
            }
            hbcVar.u1.u(true);
            vj9 vj9Var = hbcVar.S1;
            vj9Var.h = true;
            if (a) {
                vj9Var.L(0);
            } else {
                vj9Var.L(36);
            }
            hbcVar.S1.start();
            if (hbcVar.R1) {
                zac zacVar2 = hbcVar.u1;
                if (zacVar2 == null || !zacVar2.a()) {
                    hbcVar.W1.a(0.0f);
                } else {
                    hbcVar.W1.setVisibility(0);
                    hbcVar.W1.a(hbcVar.s1);
                }
                ValueAnimator valueAnimator = hbcVar.U1;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    hbcVar.U1.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(hbcVar.t1, hbcVar.u1.a() ? 1.0f : 0.0f);
                hbcVar.U1 = ofFloat;
                ofFloat.addUpdateListener(new usb(this, (byte) 7));
                hbcVar.U1.addListener(new qib(this, (byte) 13));
                hbcVar.U1.setDuration(250L);
                hbcVar.U1.setInterpolator(m93.f);
                hbcVar.U1.start();
            }
        }
    }
}
