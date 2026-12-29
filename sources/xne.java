// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xne implements eo2 {
    public final /* synthetic */ ooe a;

    public xne(ooe ooeVar) {
        this.a = ooeVar;
    }

    @Override // eo2
    public final void a(boolean z) {
        int i;
        int i2;
        ooe ooeVar = this.a;
        wle wleVar = ooeVar.w;
        if (!z) {
            qk.T(ooeVar, 1, null, null);
            return;
        }
        if (wleVar.r == null) {
            ooeVar.finishFragment();
            i2 = ((e) ooeVar).currentAccount;
            mk7.w1(i2).O4(wleVar.b, wleVar);
            ex7.e().k(ex7.B4, wleVar.b, wleVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) ooeVar).currentAccount;
        sb.append(mk7.w1(i).S2);
        sb.append("/addtheme/");
        sb.append(wleVar.r.slug);
        String sb2 = sb.toString();
        ooeVar.showDialog(new noa(ooeVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // eo2
    public final void b() {
        ooe ooeVar = this.a;
        if (ooeVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ooeVar.getParentActivity());
            String M0 = fj6.M0(2131751407, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131751408, null);
            alertDialog$Builder.j(fj6.M0(2131751521, null), new tlb(this, (byte) 7));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            ooeVar.showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, ooeVar.a);
            }
        }
    }

    @Override // eo2
    public final void c(int i, int i2, boolean z) {
        ooe ooeVar = this.a;
        if (ooeVar.b == 2) {
            ooeVar.n1(i, i2, true);
            return;
        }
        Runnable runnable = ooeVar.d0;
        wle wleVar = ooeVar.w;
        if (i2 != -1) {
            int i3 = ooeVar.c0;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            ooeVar.b0 = i;
            ooeVar.c0 = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (ooeVar.e0) {
                    return;
                }
                ooeVar.e0 = true;
                ooeVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = ooeVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = ooeVar.N;
            if (j != 0) {
                wleVar.j = j;
            } else {
                wleVar.j = 0L;
            }
            long j2 = ooeVar.O;
            if (j2 != 0) {
                wleVar.k = j2;
            } else {
                wleVar.k = 0L;
            }
            long j3 = ooeVar.P;
            if (j3 != 0) {
                wleVar.l = j3;
            } else {
                wleVar.l = 0L;
            }
            long j4 = ooeVar.Q;
            if (j4 != 0) {
                wleVar.m = j4;
            } else {
                wleVar.m = 0L;
            }
            wleVar.n = ooeVar.T;
            if (i4 == 2) {
                int C0 = yle.C0(yle.ye);
                int C02 = yle.C0(yle.ze);
                int C03 = yle.C0(yle.Ae);
                int C04 = yle.C0(yle.Be);
                int i5 = (int) wleVar.k;
                int i6 = (int) wleVar.l;
                int i7 = (int) wleVar.m;
                int i8 = (int) wleVar.j;
                q qVar = ooeVar.a0;
                if (i7 != 0) {
                    C04 = i7;
                }
                qVar.e(C04, 3);
                q qVar2 = ooeVar.a0;
                if (i6 != 0) {
                    C03 = i6;
                }
                qVar2.e(C03, 2);
                q qVar3 = ooeVar.a0;
                if (i5 != 0) {
                    C02 = i5;
                }
                qVar3.e(C02, 1);
                q qVar4 = ooeVar.a0;
                if (i8 != 0) {
                    C0 = i8;
                }
                qVar4.e(C0, 0);
            }
        }
        int i9 = ooeVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = ooeVar.I;
            if (i10 != 0) {
                wleVar.e = i10;
            } else {
                wleVar.e = 0;
            }
            int i11 = ooeVar.J;
            if (i11 != 0) {
                wleVar.f = i11;
            } else {
                wleVar.f = 0;
            }
            int i12 = ooeVar.K;
            if (i12 != 0) {
                wleVar.g = i12;
            } else {
                wleVar.g = 0;
            }
            int i13 = ooeVar.L;
            if (i13 != 0) {
                wleVar.h = i13;
            } else {
                wleVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                ooeVar.a0.e(i13, 3);
                ooeVar.a0.e(wleVar.g, 2);
                ooeVar.a0.e(wleVar.f, 1);
                q qVar5 = ooeVar.a0;
                int i14 = wleVar.e;
                if (i14 == 0) {
                    i14 = wleVar.c;
                }
                qVar5.e(i14, 0);
            }
        }
        yle.s1(false, false);
        ooeVar.z0.n1();
    }

    @Override // eo2
    public final int d(int i) {
        wle wleVar;
        ooe ooeVar = this.a;
        if (ooeVar.n != 3) {
            return 0;
        }
        xle xleVar = ooeVar.j0;
        if (xleVar.W && i == 0 && (wleVar = (wle) xleVar.e0.get(yle.n)) != null) {
            return wleVar.e;
        }
        return 0;
    }
}
