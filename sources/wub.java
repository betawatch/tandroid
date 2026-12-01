// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wub implements kn2 {
    public final /* synthetic */ svb a;

    public wub(svb svbVar) {
        this.a = svbVar;
    }

    @Override // kn2
    public final void a(boolean z) {
        int i;
        int i2;
        svb svbVar = this.a;
        atb atbVar = svbVar.w;
        if (!z) {
            ij.T(svbVar, 1, null, null);
            return;
        }
        if (atbVar.r == null) {
            svbVar.finishFragment();
            i2 = ((e) svbVar).currentAccount;
            fg7.s1(i2).J4(atbVar.b, atbVar);
            nr7.e().k(nr7.v4, atbVar.b, atbVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) svbVar).currentAccount;
        sb.append(fg7.s1(i).N2);
        sb.append("/addtheme/");
        sb.append(atbVar.r.slug);
        String sb2 = sb.toString();
        svbVar.showDialog(new ija(svbVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // kn2
    public final void b() {
        svb svbVar = this.a;
        if (svbVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(svbVar.getParentActivity());
            String M0 = ve6.M0(2131751441, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.M0(2131751442, null);
            alertDialog$Builder.j(ve6.M0(2131751555, null), new cla(this, (byte) 29));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            svbVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                aub.X(textView, ctb.q7, svbVar.a);
            }
        }
    }

    @Override // kn2
    public final void c(int i, int i2, boolean z) {
        svb svbVar = this.a;
        if (svbVar.b == 2) {
            svbVar.e1(i, i2, true);
            return;
        }
        Runnable runnable = svbVar.a0;
        atb atbVar = svbVar.w;
        if (i2 != -1) {
            int i3 = svbVar.Z;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            svbVar.Y = i;
            svbVar.Z = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (svbVar.b0) {
                    return;
                }
                svbVar.b0 = true;
                svbVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = svbVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = svbVar.K;
            if (j != 0) {
                atbVar.j = j;
            } else {
                atbVar.j = 0L;
            }
            long j2 = svbVar.L;
            if (j2 != 0) {
                atbVar.k = j2;
            } else {
                atbVar.k = 0L;
            }
            long j3 = svbVar.M;
            if (j3 != 0) {
                atbVar.l = j3;
            } else {
                atbVar.l = 0L;
            }
            long j4 = svbVar.N;
            if (j4 != 0) {
                atbVar.m = j4;
            } else {
                atbVar.m = 0L;
            }
            atbVar.n = svbVar.Q;
            if (i4 == 2) {
                int C0 = ctb.C0(ctb.Ee);
                int C02 = ctb.C0(ctb.Fe);
                int C03 = ctb.C0(ctb.Ge);
                int C04 = ctb.C0(ctb.He);
                int i5 = (int) atbVar.k;
                int i6 = (int) atbVar.l;
                int i7 = (int) atbVar.m;
                int i8 = (int) atbVar.j;
                p pVar = svbVar.X;
                if (i7 != 0) {
                    C04 = i7;
                }
                pVar.e(C04, 3);
                p pVar2 = svbVar.X;
                if (i6 != 0) {
                    C03 = i6;
                }
                pVar2.e(C03, 2);
                p pVar3 = svbVar.X;
                if (i5 != 0) {
                    C02 = i5;
                }
                pVar3.e(C02, 1);
                p pVar4 = svbVar.X;
                if (i8 != 0) {
                    C0 = i8;
                }
                pVar4.e(C0, 0);
            }
        }
        int i9 = svbVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = svbVar.F;
            if (i10 != 0) {
                atbVar.e = i10;
            } else {
                atbVar.e = 0;
            }
            int i11 = svbVar.G;
            if (i11 != 0) {
                atbVar.f = i11;
            } else {
                atbVar.f = 0;
            }
            int i12 = svbVar.H;
            if (i12 != 0) {
                atbVar.g = i12;
            } else {
                atbVar.g = 0;
            }
            int i13 = svbVar.I;
            if (i13 != 0) {
                atbVar.h = i13;
            } else {
                atbVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                svbVar.X.e(i13, 3);
                svbVar.X.e(atbVar.g, 2);
                svbVar.X.e(atbVar.f, 1);
                p pVar5 = svbVar.X;
                int i14 = atbVar.e;
                if (i14 == 0) {
                    i14 = atbVar.c;
                }
                pVar5.e(i14, 0);
            }
        }
        ctb.r1(false, false);
        svbVar.w0.l1();
    }

    @Override // kn2
    public final int d(int i) {
        atb atbVar;
        svb svbVar = this.a;
        if (svbVar.n != 3) {
            return 0;
        }
        btb btbVar = svbVar.g0;
        if (btbVar.T && i == 0 && (atbVar = (atb) btbVar.b0.get(ctb.n)) != null) {
            return atbVar.e;
        }
        return 0;
    }
}
