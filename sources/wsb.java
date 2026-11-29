// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wsb implements on2 {
    public final /* synthetic */ stb a;

    public wsb(stb stbVar) {
        this.a = stbVar;
    }

    @Override // on2
    public final void a(boolean z) {
        int i;
        int i2;
        stb stbVar = this.a;
        zqb zqbVar = stbVar.w;
        if (!z) {
            jk.T(stbVar, 1, null, null);
            return;
        }
        if (zqbVar.r == null) {
            stbVar.finishFragment();
            i2 = ((e) stbVar).currentAccount;
            ye7.t1(i2).K4(zqbVar.b, zqbVar);
            op7.e().k(op7.v4, zqbVar.b, zqbVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) stbVar).currentAccount;
        sb.append(ye7.t1(i).N2);
        sb.append("/addtheme/");
        sb.append(zqbVar.r.slug);
        String sb2 = sb.toString();
        stbVar.showDialog(new dha(stbVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // on2
    public final void b() {
        stb stbVar = this.a;
        if (stbVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(stbVar.getParentActivity());
            String M0 = nd6.M0(2131751417, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131751418, null);
            alertDialog$Builder.j(nd6.M0(2131751531, null), new lrb(this, (byte) 1));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            stbVar.showDialog(ieVar);
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, stbVar.a);
            }
        }
    }

    @Override // on2
    public final void c(int i, int i2, boolean z) {
        stb stbVar = this.a;
        if (stbVar.b == 2) {
            stbVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = stbVar.a0;
        zqb zqbVar = stbVar.w;
        if (i2 != -1) {
            int i3 = stbVar.Z;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            stbVar.Y = i;
            stbVar.Z = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (stbVar.b0) {
                    return;
                }
                stbVar.b0 = true;
                stbVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = stbVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = stbVar.K;
            if (j != 0) {
                zqbVar.j = j;
            } else {
                zqbVar.j = 0L;
            }
            long j2 = stbVar.L;
            if (j2 != 0) {
                zqbVar.k = j2;
            } else {
                zqbVar.k = 0L;
            }
            long j3 = stbVar.M;
            if (j3 != 0) {
                zqbVar.l = j3;
            } else {
                zqbVar.l = 0L;
            }
            long j4 = stbVar.N;
            if (j4 != 0) {
                zqbVar.m = j4;
            } else {
                zqbVar.m = 0L;
            }
            zqbVar.n = stbVar.Q;
            if (i4 == 2) {
                int C0 = brb.C0(brb.Ee);
                int C02 = brb.C0(brb.Fe);
                int C03 = brb.C0(brb.Ge);
                int C04 = brb.C0(brb.He);
                int i5 = (int) zqbVar.k;
                int i6 = (int) zqbVar.l;
                int i7 = (int) zqbVar.m;
                int i8 = (int) zqbVar.j;
                p pVar = stbVar.X;
                if (i7 != 0) {
                    C04 = i7;
                }
                pVar.e(C04, 3);
                p pVar2 = stbVar.X;
                if (i6 != 0) {
                    C03 = i6;
                }
                pVar2.e(C03, 2);
                p pVar3 = stbVar.X;
                if (i5 != 0) {
                    C02 = i5;
                }
                pVar3.e(C02, 1);
                p pVar4 = stbVar.X;
                if (i8 != 0) {
                    C0 = i8;
                }
                pVar4.e(C0, 0);
            }
        }
        int i9 = stbVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = stbVar.F;
            if (i10 != 0) {
                zqbVar.e = i10;
            } else {
                zqbVar.e = 0;
            }
            int i11 = stbVar.G;
            if (i11 != 0) {
                zqbVar.f = i11;
            } else {
                zqbVar.f = 0;
            }
            int i12 = stbVar.H;
            if (i12 != 0) {
                zqbVar.g = i12;
            } else {
                zqbVar.g = 0;
            }
            int i13 = stbVar.I;
            if (i13 != 0) {
                zqbVar.h = i13;
            } else {
                zqbVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                stbVar.X.e(i13, 3);
                stbVar.X.e(zqbVar.g, 2);
                stbVar.X.e(zqbVar.f, 1);
                p pVar5 = stbVar.X;
                int i14 = zqbVar.e;
                if (i14 == 0) {
                    i14 = zqbVar.c;
                }
                pVar5.e(i14, 0);
            }
        }
        brb.r1(false, false);
        stbVar.w0.j1();
    }

    @Override // on2
    public final int d(int i) {
        zqb zqbVar;
        stb stbVar = this.a;
        if (stbVar.n != 3) {
            return 0;
        }
        arb arbVar = stbVar.g0;
        if (arbVar.T && i == 0 && (zqbVar = (zqb) arbVar.b0.get(brb.n)) != null) {
            return zqbVar.e;
        }
        return 0;
    }
}
