// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class w00 implements ac6, nd, rub, sub, lm0, bv7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ w00(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // sub
    public final void a(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override // bv7
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override // rub
    public final int e(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // ac6
    public final void invoke(Object obj) {
        long j;
        s40 s40Var;
        switch (this.a) {
            case 2:
                hc3 hc3Var = (hc3) obj;
                jc3 jc3Var = hc3Var.a;
                if (hc3Var == jc3Var.j && jc3Var.n != null) {
                    ej2 ej2Var = jc3Var.p;
                    int i = ej2Var.b;
                    if (i != -1) {
                        long j2 = ((q10) ej2Var.e).f / i;
                        i50 i50Var = jc3Var.t;
                        i50Var.getClass();
                        j = hic.Z(i50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    jc3Var.n.A0(hic.i0(j), ((q10) jc3Var.p.e).f, SystemClock.elapsedRealtime() - jc3Var.Z);
                    break;
                }
                break;
            case 3:
                s40 s40Var2 = ((hc3) obj).a.n;
                if (s40Var2 != null) {
                    s40Var2.s(new lj5((byte) 14));
                    break;
                }
                break;
            case 4:
                hc3 hc3Var2 = (hc3) obj;
                jc3 jc3Var2 = hc3Var2.a;
                if (hc3Var2 == jc3Var2.j && (s40Var = jc3Var2.n) != null && jc3Var2.R) {
                    s40Var.u0();
                    break;
                }
                break;
            case 5:
                hc3 hc3Var3 = (hc3) obj;
                jc3 jc3Var3 = hc3Var3.a;
                if (hc3Var3 == jc3Var3.j && jc3Var3.P) {
                    jc3Var3.Q = true;
                    break;
                }
                break;
            default:
                s40 s40Var3 = ((gc3) obj).a.n;
                if (s40Var3 != null) {
                    s40Var3.Y();
                    break;
                }
                break;
        }
    }

    @Override // lm0
    public final int l(stb stbVar, boolean z) {
        switch (this.a) {
            case 10:
                return z ? wtb.p1(0.9f, -15658735) : h0e.m(hc6.e(262144) ? 0.82f : 0.76f, wtb.v0(wtb.d6, stbVar), -14145496);
            case 11:
                return wtb.p1(hc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, stbVar));
            case 12:
                if (!hc6.e(256)) {
                    return wtb.w0(null, wtb.G8, false);
                }
                return wtb.p1(z ? 0.85f : 0.825f, wtb.w0(null, wtb.G8, false));
            case 13:
                return h0e.m(hc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, stbVar), wtb.v0(wtb.Je, stbVar));
            case 14:
                return h0e.m(hc6.e(262144) ? 0.85f : 0.8f, wtb.v0(wtb.a7, stbVar), wtb.v0(wtb.d6, stbVar));
            case 15:
                return h0e.m(hc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, stbVar), wtb.v0(wtb.Ql, stbVar));
            case 16:
                return h0e.m(hc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, stbVar), wtb.v0(wtb.Ql, stbVar));
            case 17:
                return 855638016;
            case 18:
                return TLObject.FLAG_30;
            case 19:
                return wtb.p1(0.88f, wtb.v0(wtb.d6, stbVar));
            case 20:
                return wtb.p1(hc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.wj, stbVar));
            case 21:
                return wtb.p1(z ? 0.82f : 0.78f, wtb.v0(wtb.h5, stbVar));
            case 22:
                return wtb.p1(0.075f, -16777216);
            case 23:
                return wtb.p1(z ? 0.85f : 0.825f, wtb.v0(wtb.G8, stbVar));
            case 24:
                return h0e.m(hc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, stbVar), wtb.v0(wtb.Pl, stbVar));
            case 25:
                return wtb.p1(hc6.e(262144) ? 0.85f : 0.76f, wtb.v0(wtb.d6, stbVar));
            case 26:
                return wtb.p1(0.78f, wtb.v0(wtb.h5, stbVar));
            case 27:
                return wtb.p1(0.7f, wtb.v0(wtb.d6, stbVar));
            default:
                hc6.e(262144);
                return 0;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        qdVar.dismiss();
    }
}
