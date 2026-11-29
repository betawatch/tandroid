// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class w00 implements z96, fe, xrb, yrb, nm0, js7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ w00(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // yrb
    public final void a(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override // js7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // nm0
    public final int e(wqb wqbVar, boolean z) {
        switch (this.a) {
            case 10:
                return z ? brb.p1(0.9f, -15658735) : swd.m(ga6.e(262144) ? 0.82f : 0.76f, brb.v0(brb.d6, wqbVar), -14145496);
            case 11:
                return brb.p1(ga6.e(262144) ? 0.85f : 0.76f, brb.v0(brb.d6, wqbVar));
            case 12:
                if (!ga6.e(256)) {
                    return brb.w0(null, brb.G8, false);
                }
                return brb.p1(z ? 0.85f : 0.825f, brb.w0(null, brb.G8, false));
            case 13:
                return swd.m(ga6.e(262144) ? 0.85f : 0.76f, brb.v0(brb.d6, wqbVar), brb.v0(brb.Je, wqbVar));
            case 14:
                return swd.m(ga6.e(262144) ? 0.85f : 0.8f, brb.v0(brb.a7, wqbVar), brb.v0(brb.d6, wqbVar));
            case 15:
                return swd.m(ga6.e(262144) ? 0.85f : 0.76f, brb.v0(brb.d6, wqbVar), brb.v0(brb.Ql, wqbVar));
            case 16:
                return swd.m(ga6.e(262144) ? 0.85f : 0.76f, brb.v0(brb.d6, wqbVar), brb.v0(brb.Ql, wqbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return brb.p1(0.88f, brb.v0(brb.d6, wqbVar));
            case 20:
                return brb.p1(ga6.e(262144) ? 0.85f : 0.76f, brb.v0(brb.wj, wqbVar));
            case 21:
                return brb.p1(z ? 0.82f : 0.78f, brb.v0(brb.h5, wqbVar));
            case 22:
                return brb.p1(0.075f, -16777216);
            case 23:
                return brb.p1(z ? 0.85f : 0.825f, brb.v0(brb.G8, wqbVar));
            case 24:
                return swd.m(ga6.e(262144) ? 0.85f : 0.76f, brb.v0(brb.d6, wqbVar), brb.v0(brb.Pl, wqbVar));
            case 25:
                return brb.p1(ga6.e(262144) ? 0.85f : 0.76f, brb.v0(brb.d6, wqbVar));
            case 26:
                return brb.p1(0.78f, brb.v0(brb.h5, wqbVar));
            case 27:
                return brb.p1(0.7f, brb.v0(brb.d6, wqbVar));
            default:
                ga6.e(262144);
                return 0;
        }
    }

    @Override // xrb
    public final int f(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // z96
    public final void invoke(Object obj) {
        long j;
        u40 u40Var;
        switch (this.a) {
            case 2:
                pb3 pb3Var = (pb3) obj;
                rb3 rb3Var = pb3Var.a;
                if (pb3Var == rb3Var.j && rb3Var.n != null) {
                    vi2 vi2Var = rb3Var.p;
                    int i = vi2Var.b;
                    if (i != -1) {
                        long j2 = ((r10) vi2Var.e).f / i;
                        k50 k50Var = rb3Var.t;
                        k50Var.getClass();
                        j = ifc.Z(k50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    rb3Var.n.A0(ifc.i0(j), ((r10) rb3Var.p.e).f, SystemClock.elapsedRealtime() - rb3Var.Z);
                    break;
                }
                break;
            case 3:
                u40 u40Var2 = ((pb3) obj).a.n;
                if (u40Var2 != null) {
                    u40Var2.u(new jh5((byte) 14));
                    break;
                }
                break;
            case 4:
                pb3 pb3Var2 = (pb3) obj;
                rb3 rb3Var2 = pb3Var2.a;
                if (pb3Var2 == rb3Var2.j && (u40Var = rb3Var2.n) != null && rb3Var2.R) {
                    u40Var.s0();
                    break;
                }
                break;
            case 5:
                pb3 pb3Var3 = (pb3) obj;
                rb3 rb3Var3 = pb3Var3.a;
                if (pb3Var3 == rb3Var3.j && rb3Var3.P) {
                    rb3Var3.Q = true;
                    break;
                }
                break;
            default:
                u40 u40Var3 = ((ob3) obj).a.n;
                if (u40Var3 != null) {
                    u40Var3.Y();
                    break;
                }
                break;
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        ieVar.dismiss();
    }
}
