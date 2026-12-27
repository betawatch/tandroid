// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class yz implements ve, bl6, nsd, osd, k95, io0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ yz(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static /* synthetic */ void b(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override // k95, dke
    public final void c(ake akeVar) {
        rmf.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", akeVar);
    }

    @Override // osd
    public final void d(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // nsd
    public final int e(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // io0
    public final int f(krd krdVar, boolean z) {
        switch (this.a) {
            case 13:
                return z ? ord.q1(0.9f, -15658735) : r1g.n(il6.e(262144) ? 0.82f : 0.76f, ord.u0(ord.X5, krdVar), -14145496);
            case 14:
                il6.e(262144);
                return 0;
            case 15:
                return ord.q1(il6.e(262144) ? 0.85f : 0.76f, ord.u0(ord.X5, krdVar));
            case 16:
                if (!il6.e(256)) {
                    return ord.v0(null, ord.A8, false);
                }
                return ord.q1(z ? 0.85f : 0.825f, ord.v0(null, ord.A8, false));
            case 17:
                return r1g.n(il6.e(262144) ? 0.85f : 0.76f, ord.u0(ord.X5, krdVar), ord.u0(ord.De, krdVar));
            case 18:
                return r1g.n(il6.e(262144) ? 0.85f : 0.76f, ord.u0(ord.X5, krdVar), ord.u0(ord.Il, krdVar));
            case 19:
                return r1g.n(il6.e(262144) ? 0.85f : 0.76f, ord.u0(ord.X5, krdVar), ord.u0(ord.Il, krdVar));
            case 20:
                return 855638016;
            case 21:
                return TLObject.FLAG_30;
            case 22:
                return ord.q1(0.88f, ord.u0(ord.X5, krdVar));
            case 23:
                return ord.q1(z ? 0.82f : 0.78f, ord.u0(ord.b5, krdVar));
            case 24:
                return ord.q1(0.075f, -16777216);
            case 25:
                return ord.q1(il6.e(262144) ? 0.85f : 0.76f, ord.u0(ord.oj, krdVar));
            case 26:
                return ord.q1(z ? 0.85f : 0.825f, ord.u0(ord.A8, krdVar));
            case 27:
                return r1g.n(il6.e(262144) ? 0.85f : 0.76f, ord.u0(ord.X5, krdVar), ord.u0(ord.Hl, krdVar));
            case 28:
                return ord.q1(il6.e(262144) ? 0.85f : 0.76f, ord.u0(ord.X5, krdVar));
            default:
                return ord.q1(0.78f, ord.u0(ord.b5, krdVar));
        }
    }

    @Override // bl6
    public final void invoke(Object obj) {
        long j;
        m60 m60Var;
        switch (this.a) {
            case 4:
                mf3 mf3Var = (mf3) obj;
                of3 of3Var = mf3Var.a;
                if (mf3Var == of3Var.j && of3Var.n != null) {
                    vl2 vl2Var = of3Var.p;
                    int i = vl2Var.b;
                    if (i != -1) {
                        long j2 = ((i30) vl2Var.e).f / i;
                        c70 c70Var = of3Var.t;
                        c70Var.getClass();
                        j = ghe.e0(c70Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    of3Var.n.M0(ghe.n0(j), ((i30) of3Var.p.e).f, SystemClock.elapsedRealtime() - of3Var.Z);
                    break;
                }
                break;
            case 5:
                m60 m60Var2 = ((mf3) obj).a.n;
                if (m60Var2 != null) {
                    m60Var2.r0(new yhg());
                    break;
                }
                break;
            case 6:
                mf3 mf3Var2 = (mf3) obj;
                of3 of3Var2 = mf3Var2.a;
                if (mf3Var2 == of3Var2.j && (m60Var = of3Var2.n) != null && of3Var2.R) {
                    m60Var.I0();
                    break;
                }
                break;
            case 7:
                mf3 mf3Var3 = (mf3) obj;
                of3 of3Var3 = mf3Var3.a;
                if (mf3Var3 == of3Var3.j && of3Var3.P) {
                    of3Var3.Q = true;
                    break;
                }
                break;
            default:
                m60 m60Var3 = ((lf3) obj).a.n;
                if (m60Var3 != null) {
                    m60Var3.k0();
                    break;
                }
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 1:
                dfVar.dismiss();
                break;
            default:
                dfVar.dismiss();
                break;
        }
    }
}
