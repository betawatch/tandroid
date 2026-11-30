// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class wz implements e96, ed, krb, lrb, nl0, yr7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ wz(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // yr7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // lrb
    public final void d(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override // krb
    public final int f(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // e96
    public final void invoke(Object obj) {
        long j;
        u30 u30Var;
        switch (this.a) {
            case 2:
                qa3 qa3Var = (qa3) obj;
                sa3 sa3Var = qa3Var.a;
                if (qa3Var == sa3Var.j && sa3Var.n != null) {
                    wh2 wh2Var = sa3Var.p;
                    int i = wh2Var.b;
                    if (i != -1) {
                        long j2 = ((r00) wh2Var.e).f / i;
                        k40 k40Var = sa3Var.t;
                        k40Var.getClass();
                        j = xec.Z(k40Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    sa3Var.n.C0(xec.i0(j), ((r00) sa3Var.p.e).f, SystemClock.elapsedRealtime() - sa3Var.Z);
                    break;
                }
                break;
            case 3:
                u30 u30Var2 = ((qa3) obj).a.n;
                if (u30Var2 != null) {
                    u30Var2.u(new og5((byte) 14));
                    break;
                }
                break;
            case 4:
                qa3 qa3Var2 = (qa3) obj;
                sa3 sa3Var2 = qa3Var2.a;
                if (qa3Var2 == sa3Var2.j && (u30Var = sa3Var2.n) != null && sa3Var2.R) {
                    u30Var.w0();
                    break;
                }
                break;
            case 5:
                qa3 qa3Var3 = (qa3) obj;
                sa3 sa3Var3 = qa3Var3.a;
                if (qa3Var3 == sa3Var3.j && sa3Var3.P) {
                    sa3Var3.Q = true;
                    break;
                }
                break;
            default:
                u30 u30Var3 = ((pa3) obj).a.n;
                if (u30Var3 != null) {
                    u30Var3.Z();
                    break;
                }
                break;
        }
    }

    @Override // nl0
    public final int k(kqb kqbVar, boolean z) {
        switch (this.a) {
            case 10:
                return z ? pqb.p1(0.9f, -15658735) : awd.m(l96.e(262144) ? 0.82f : 0.76f, pqb.v0(pqb.d6, kqbVar), -14145496);
            case 11:
                return pqb.p1(l96.e(262144) ? 0.85f : 0.76f, pqb.v0(pqb.d6, kqbVar));
            case 12:
                if (!l96.e(256)) {
                    return pqb.w0(null, pqb.G8, false);
                }
                return pqb.p1(z ? 0.85f : 0.825f, pqb.w0(null, pqb.G8, false));
            case 13:
                return awd.m(l96.e(262144) ? 0.85f : 0.76f, pqb.v0(pqb.d6, kqbVar), pqb.v0(pqb.Je, kqbVar));
            case 14:
                return awd.m(l96.e(262144) ? 0.85f : 0.8f, pqb.v0(pqb.a7, kqbVar), pqb.v0(pqb.d6, kqbVar));
            case 15:
                return awd.m(l96.e(262144) ? 0.85f : 0.76f, pqb.v0(pqb.d6, kqbVar), pqb.v0(pqb.Ql, kqbVar));
            case 16:
                return awd.m(l96.e(262144) ? 0.85f : 0.76f, pqb.v0(pqb.d6, kqbVar), pqb.v0(pqb.Ql, kqbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return pqb.p1(0.88f, pqb.v0(pqb.d6, kqbVar));
            case 20:
                return pqb.p1(l96.e(262144) ? 0.85f : 0.76f, pqb.v0(pqb.wj, kqbVar));
            case 21:
                return pqb.p1(z ? 0.82f : 0.78f, pqb.v0(pqb.h5, kqbVar));
            case 22:
                return pqb.p1(0.075f, -16777216);
            case 23:
                return pqb.p1(z ? 0.85f : 0.825f, pqb.v0(pqb.G8, kqbVar));
            case 24:
                return awd.m(l96.e(262144) ? 0.85f : 0.76f, pqb.v0(pqb.d6, kqbVar), pqb.v0(pqb.Pl, kqbVar));
            case 25:
                return pqb.p1(l96.e(262144) ? 0.85f : 0.76f, pqb.v0(pqb.d6, kqbVar));
            case 26:
                return pqb.p1(0.78f, pqb.v0(pqb.h5, kqbVar));
            case 27:
                return pqb.p1(0.7f, pqb.v0(pqb.d6, kqbVar));
            default:
                l96.e(262144);
                return 0;
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        hdVar.dismiss();
    }
}
