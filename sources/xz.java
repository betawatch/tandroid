// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xz implements wd, yj6, j7c, k7c, h85, mn0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ xz(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override // h85
    public final void c(kyc kycVar) {
        v0e.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", kycVar);
    }

    @Override // k7c
    public final void d(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // j7c
    public final int f(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // yj6
    public final void invoke(Object obj) {
        long j;
        o50 o50Var;
        switch (this.a) {
            case 3:
                qe3 qe3Var = (qe3) obj;
                te3 te3Var = qe3Var.a;
                if (qe3Var == te3Var.j && te3Var.n != null) {
                    bl2 bl2Var = te3Var.p;
                    int i = bl2Var.b;
                    if (i != -1) {
                        long j2 = ((j20) bl2Var.e).f / i;
                        e60 e60Var = te3Var.t;
                        e60Var.getClass();
                        j = ovc.e0(e60Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    te3Var.n.x0(ovc.n0(j), ((j20) te3Var.p.e).f, SystemClock.elapsedRealtime() - te3Var.Z);
                    break;
                }
                break;
            case 4:
                o50 o50Var2 = ((qe3) obj).a.n;
                if (o50Var2 != null) {
                    o50Var2.j0(new ewe());
                    break;
                }
                break;
            case 5:
                qe3 qe3Var2 = (qe3) obj;
                te3 te3Var2 = qe3Var2.a;
                if (qe3Var2 == te3Var2.j && (o50Var = te3Var2.n) != null && te3Var2.R) {
                    o50Var.s0();
                    break;
                }
                break;
            case 6:
                qe3 qe3Var3 = (qe3) obj;
                te3 te3Var3 = qe3Var3.a;
                if (qe3Var3 == te3Var3.j && te3Var3.P) {
                    te3Var3.Q = true;
                    break;
                }
                break;
            default:
                o50 o50Var3 = ((pe3) obj).a.n;
                if (o50Var3 != null) {
                    o50Var3.a0();
                    break;
                }
                break;
        }
    }

    @Override // mn0
    public final int o(f6c f6cVar, boolean z) {
        switch (this.a) {
            case 12:
                return pfe.m(fk6.e(262144) ? 0.85f : 0.8f, j6c.u0(j6c.U6, f6cVar), j6c.u0(j6c.X5, f6cVar));
            case 13:
                fk6.e(262144);
                return 0;
            case 14:
                return j6c.p1(fk6.e(262144) ? 0.85f : 0.76f, j6c.u0(j6c.X5, f6cVar));
            case 15:
                if (!fk6.e(256)) {
                    return j6c.v0(null, j6c.A8, false);
                }
                return j6c.p1(z ? 0.85f : 0.825f, j6c.v0(null, j6c.A8, false));
            case 16:
                return pfe.m(fk6.e(262144) ? 0.85f : 0.76f, j6c.u0(j6c.X5, f6cVar), j6c.u0(j6c.De, f6cVar));
            case 17:
                return pfe.m(fk6.e(262144) ? 0.85f : 0.76f, j6c.u0(j6c.X5, f6cVar), j6c.u0(j6c.Il, f6cVar));
            case 18:
                return pfe.m(fk6.e(262144) ? 0.85f : 0.76f, j6c.u0(j6c.X5, f6cVar), j6c.u0(j6c.Il, f6cVar));
            case 19:
                return 855638016;
            case 20:
                return TLObject.FLAG_30;
            case 21:
                return j6c.p1(0.88f, j6c.u0(j6c.X5, f6cVar));
            case 22:
                return z ? j6c.p1(0.9f, -15658735) : pfe.m(fk6.e(262144) ? 0.82f : 0.76f, j6c.u0(j6c.X5, f6cVar), -14145496);
            case 23:
                return j6c.p1(z ? 0.82f : 0.78f, j6c.u0(j6c.b5, f6cVar));
            case 24:
                return j6c.p1(0.075f, -16777216);
            case 25:
                return j6c.p1(fk6.e(262144) ? 0.85f : 0.76f, j6c.u0(j6c.oj, f6cVar));
            case 26:
                return j6c.p1(z ? 0.85f : 0.825f, j6c.u0(j6c.A8, f6cVar));
            case 27:
                return pfe.m(fk6.e(262144) ? 0.85f : 0.76f, j6c.u0(j6c.X5, f6cVar), j6c.u0(j6c.Hl, f6cVar));
            case 28:
                return j6c.p1(fk6.e(262144) ? 0.85f : 0.76f, j6c.u0(j6c.X5, f6cVar));
            default:
                return j6c.p1(0.78f, j6c.u0(j6c.b5, f6cVar));
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 0:
                eeVar.dismiss();
                break;
            default:
                eeVar.dismiss();
                break;
        }
    }
}
