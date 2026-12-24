// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wt0 extends zq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wt0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // zq
    public final int i(int i) {
        int i2;
        fi7 fi7Var;
        ai7 A7;
        int i3;
        xh7 e;
        fi7 fi7Var2;
        ai7 c;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((du0) obj).n.getClass();
                return 1;
            case 1:
                yx1 yx1Var = (yx1) obj;
                gw1 gw1Var = yx1Var.H0;
                int i9 = gw1Var.N;
                if (i < i9 || i >= gw1Var.O || (i2 = i - i9) < 0 || i2 >= gw1Var.G().size() || (A7 = yx1Var.A7((fi7Var = (fi7) yx1Var.H0.G().get(i2)))) == null) {
                    return 1000;
                }
                return A7.e(fi7Var).i;
            case 2:
                y52 y52Var = (y52) obj;
                int i10 = y52Var.N;
                byte b2 = y52Var.Q;
                return i10 + (i % b2 != b2 - 1 ? cn.M(5.0f) : 0);
            case 3:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                int d = chatAttachAlertPhotoLayout.V.d(i);
                if (d == 2 || d == 7 || d == 8) {
                    return chatAttachAlertPhotoLayout.U.J;
                }
                return 1;
            case 4:
                l34 l34Var = (l34) obj;
                if (l34Var.Y.c.E(i) == null) {
                    return l34Var.J;
                }
                l34Var.z1();
                return l34Var.R.get(i);
            case 5:
                s34 s34Var = (s34) obj;
                if (s34Var.c.d(i) != 2) {
                    return s34Var.h;
                }
                return 1;
            case 6:
                v84 v84Var = (v84) obj;
                p94 p94Var = v84Var.Y;
                if (i == 0) {
                    p94Var.r0.getClass();
                }
                zo9 adapter = p94Var.l0.getAdapter();
                u84 u84Var = p94Var.n0;
                if (adapter == u84Var && u84Var.y.isEmpty()) {
                    return v84Var.J;
                }
                p94Var.r0.getClass();
                v84Var.z1();
                return v84Var.R.get(i);
            case 7:
                return (i == 0 || i == 1 || i == ((i35) obj).f.b() - 1) ? 3 : 1;
            case 8:
                c95 c95Var = (c95) obj;
                df4 df4Var = c95Var.b2;
                suc sucVar = c95Var.S1;
                if (sucVar == null || i == 0) {
                    return df4Var.J;
                }
                htc G = sucVar.G(i - 1);
                return (G == null || (i3 = G.v) == -1) ? df4Var.J : i3;
            case 9:
                pd8 pd8Var = (pd8) obj;
                int size = (pd8Var.x0.size() - 1) - i;
                ai7 ai7Var = pd8Var.y0;
                if (ai7Var == null || size < 0 || size >= ai7Var.d.size() || (e = ai7Var.e((fi7) ai7Var.d.get(size))) == null) {
                    return 1000;
                }
                return e.i;
            case 10:
                aj7 aj7Var = (aj7) obj;
                if (i < 0 || i >= aj7Var.r.f.size() || (c = aj7Var.c((fi7Var2 = (fi7) aj7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.e(fi7Var2).i;
            case 11:
                fk7 fk7Var = (fk7) obj;
                ArrayList arrayList = fk7Var.Q;
                fi7 fi7Var3 = (fi7) arrayList.get((arrayList.size() - 1) - i);
                ai7 j = fk7Var.j(fi7Var3);
                if (j != null) {
                    return j.e(fi7Var3).i;
                }
                return 1000;
            case 12:
                wk8 wk8Var = (wk8) obj;
                return ((i < wk8Var.f0 || i >= wk8Var.g0) && (i < wk8Var.h0 || i >= wk8Var.i0)) ? 3 : 1;
            case 13:
                gq8 gq8Var = (gq8) obj;
                if (gq8Var.P.d(i) == 1 || gq8Var.c0 || (gq8Var.N == null && TextUtils.isEmpty(gq8Var.w))) {
                    return gq8Var.Q.J;
                }
                int i11 = gq8Var.V;
                byte b3 = gq8Var.k0;
                return i11 + (i % b3 != b3 - 1 ? cn.M(2.0f) : 0);
            case 14:
                kh9 kh9Var = (kh9) obj;
                if (kh9Var.e.d(i) == 0) {
                    return kh9Var.r;
                }
                return 1;
            case 15:
                htc G2 = ((yu9) obj).g2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 16:
                tka tkaVar = (tka) obj;
                df4 df4Var2 = tkaVar.U1;
                suc sucVar2 = tkaVar.a2;
                if (sucVar2 == null) {
                    return df4Var2.J;
                }
                htc G3 = sucVar2.G(i - 1);
                return (G3 == null || (i5 = G3.v) == -1) ? df4Var2.J : i5;
            case 17:
                xka xkaVar = (xka) obj;
                df4 df4Var3 = xkaVar.R1;
                suc sucVar3 = xkaVar.X1;
                if (sucVar3 == null) {
                    return df4Var3.J;
                }
                htc G4 = sucVar3.G(i - 1);
                return (G4 == null || (i6 = G4.v) == -1) ? df4Var3.J : i6;
            case 18:
                pab pabVar = (pab) obj;
                df4 df4Var4 = pabVar.b2;
                kab kabVar = pabVar.e2;
                if (kabVar == null || i == 0) {
                    return df4Var4.J;
                }
                htc G5 = kabVar.G(i - 1);
                return (G5 == null || (i7 = G5.v) == -1) ? df4Var4.J : i7;
            case 19:
                iob iobVar = (iob) obj;
                if ((iobVar.P1 == null || !(iobVar.m1.e.get(i) instanceof Integer)) && i != iobVar.m1.h) {
                    return 1;
                }
                return iobVar.m1.d;
            default:
                htc G6 = ((evc) obj).V1.G(i - 1);
                if (G6 == null || (i8 = G6.v) == -1) {
                    return 3;
                }
                return i8;
        }
    }
}
