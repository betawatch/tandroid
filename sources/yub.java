// default package

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yub implements kn2 {
    public final /* synthetic */ uvb a;

    public yub(uvb uvbVar) {
        this.a = uvbVar;
    }

    @Override // kn2
    public final void a(boolean z) {
        int i;
        int i2;
        uvb uvbVar = this.a;
        ctb ctbVar = uvbVar.w;
        if (!z) {
            ij.T(uvbVar, 1, null, null);
            return;
        }
        if (ctbVar.r == null) {
            uvbVar.finishFragment();
            i2 = ((e) uvbVar).currentAccount;
            fg7.s1(i2).J4(ctbVar.b, ctbVar);
            or7.e().k(or7.v4, ctbVar.b, ctbVar);
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        i = ((e) uvbVar).currentAccount;
        sb.append(fg7.s1(i).N2);
        sb.append("/addtheme/");
        sb.append(ctbVar.r.slug);
        String sb2 = sb.toString();
        uvbVar.showDialog(new jja(uvbVar.getParentActivity(), null, sb2, false, sb2, false, null));
    }

    @Override // kn2
    public final void b() {
        uvb uvbVar = this.a;
        if (uvbVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uvbVar.getParentActivity());
            String M0 = ue6.M0(2131751441, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131751442, null);
            alertDialog$Builder.j(ue6.M0(2131751555, null), new ioa(this, (byte) 28));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            uvbVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, uvbVar.a);
            }
        }
    }

    @Override // kn2
    public final void c(int i, int i2, boolean z) {
        uvb uvbVar = this.a;
        if (uvbVar.b == 2) {
            uvbVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = uvbVar.a0;
        ctb ctbVar = uvbVar.w;
        if (i2 != -1) {
            int i3 = uvbVar.Z;
            if (i3 != -1 && i3 != i2) {
                runnable.run();
            }
            uvbVar.Y = i;
            uvbVar.Z = i2;
            if (z) {
                runnable.run();
                return;
            } else {
                if (uvbVar.b0) {
                    return;
                }
                uvbVar.b0 = true;
                uvbVar.fragmentView.postDelayed(runnable, 16L);
                return;
            }
        }
        int i4 = uvbVar.n;
        if (i4 == 1 || i4 == 2) {
            long j = uvbVar.K;
            if (j != 0) {
                ctbVar.j = j;
            } else {
                ctbVar.j = 0L;
            }
            long j2 = uvbVar.L;
            if (j2 != 0) {
                ctbVar.k = j2;
            } else {
                ctbVar.k = 0L;
            }
            long j3 = uvbVar.M;
            if (j3 != 0) {
                ctbVar.l = j3;
            } else {
                ctbVar.l = 0L;
            }
            long j4 = uvbVar.N;
            if (j4 != 0) {
                ctbVar.m = j4;
            } else {
                ctbVar.m = 0L;
            }
            ctbVar.n = uvbVar.Q;
            if (i4 == 2) {
                int C0 = etb.C0(etb.Ee);
                int C02 = etb.C0(etb.Fe);
                int C03 = etb.C0(etb.Ge);
                int C04 = etb.C0(etb.He);
                int i5 = (int) ctbVar.k;
                int i6 = (int) ctbVar.l;
                int i7 = (int) ctbVar.m;
                int i8 = (int) ctbVar.j;
                p pVar = uvbVar.X;
                if (i7 != 0) {
                    C04 = i7;
                }
                pVar.e(C04, 3);
                p pVar2 = uvbVar.X;
                if (i6 != 0) {
                    C03 = i6;
                }
                pVar2.e(C03, 2);
                p pVar3 = uvbVar.X;
                if (i5 != 0) {
                    C02 = i5;
                }
                pVar3.e(C02, 1);
                p pVar4 = uvbVar.X;
                if (i8 != 0) {
                    C0 = i8;
                }
                pVar4.e(C0, 0);
            }
        }
        int i9 = uvbVar.n;
        if (i9 == 1 || i9 == 3) {
            int i10 = uvbVar.F;
            if (i10 != 0) {
                ctbVar.e = i10;
            } else {
                ctbVar.e = 0;
            }
            int i11 = uvbVar.G;
            if (i11 != 0) {
                ctbVar.f = i11;
            } else {
                ctbVar.f = 0;
            }
            int i12 = uvbVar.H;
            if (i12 != 0) {
                ctbVar.g = i12;
            } else {
                ctbVar.g = 0;
            }
            int i13 = uvbVar.I;
            if (i13 != 0) {
                ctbVar.h = i13;
            } else {
                ctbVar.h = 0;
                i13 = 0;
            }
            if (i9 == 3) {
                uvbVar.X.e(i13, 3);
                uvbVar.X.e(ctbVar.g, 2);
                uvbVar.X.e(ctbVar.f, 1);
                p pVar5 = uvbVar.X;
                int i14 = ctbVar.e;
                if (i14 == 0) {
                    i14 = ctbVar.c;
                }
                pVar5.e(i14, 0);
            }
        }
        etb.r1(false, false);
        uvbVar.w0.l1();
    }

    @Override // kn2
    public final int d(int i) {
        ctb ctbVar;
        uvb uvbVar = this.a;
        if (uvbVar.n != 3) {
            return 0;
        }
        dtb dtbVar = uvbVar.g0;
        if (dtbVar.T && i == 0 && (ctbVar = (ctb) dtbVar.b0.get(etb.n)) != null) {
            return ctbVar.e;
        }
        return 0;
    }
}
