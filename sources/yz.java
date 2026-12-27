// default package

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class yz implements ve, zk6, erd, frd, j95, io0 {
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

    @Override // j95, oie
    public final void c(lie lieVar) {
        flf.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", lieVar);
    }

    @Override // frd
    public final void d(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override // erd
    public final int e(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override // io0
    public final int f(bqd bqdVar, boolean z) {
        switch (this.a) {
            case 13:
                return z ? fqd.q1(0.9f, -15658735) : d0g.n(gl6.e(262144) ? 0.82f : 0.76f, fqd.u0(fqd.X5, bqdVar), -14145496);
            case 14:
                gl6.e(262144);
                return 0;
            case 15:
                return fqd.q1(gl6.e(262144) ? 0.85f : 0.76f, fqd.u0(fqd.X5, bqdVar));
            case 16:
                if (!gl6.e(256)) {
                    return fqd.v0(null, fqd.A8, false);
                }
                return fqd.q1(z ? 0.85f : 0.825f, fqd.v0(null, fqd.A8, false));
            case 17:
                return d0g.n(gl6.e(262144) ? 0.85f : 0.76f, fqd.u0(fqd.X5, bqdVar), fqd.u0(fqd.De, bqdVar));
            case 18:
                return d0g.n(gl6.e(262144) ? 0.85f : 0.76f, fqd.u0(fqd.X5, bqdVar), fqd.u0(fqd.Il, bqdVar));
            case 19:
                return d0g.n(gl6.e(262144) ? 0.85f : 0.76f, fqd.u0(fqd.X5, bqdVar), fqd.u0(fqd.Il, bqdVar));
            case 20:
                return 855638016;
            case 21:
                return TLObject.FLAG_30;
            case 22:
                return fqd.q1(0.88f, fqd.u0(fqd.X5, bqdVar));
            case 23:
                return fqd.q1(z ? 0.82f : 0.78f, fqd.u0(fqd.b5, bqdVar));
            case 24:
                return fqd.q1(0.075f, -16777216);
            case 25:
                return fqd.q1(gl6.e(262144) ? 0.85f : 0.76f, fqd.u0(fqd.oj, bqdVar));
            case 26:
                return fqd.q1(z ? 0.85f : 0.825f, fqd.u0(fqd.A8, bqdVar));
            case 27:
                return d0g.n(gl6.e(262144) ? 0.85f : 0.76f, fqd.u0(fqd.X5, bqdVar), fqd.u0(fqd.Hl, bqdVar));
            case 28:
                return fqd.q1(gl6.e(262144) ? 0.85f : 0.76f, fqd.u0(fqd.X5, bqdVar));
            default:
                return fqd.q1(0.78f, fqd.u0(fqd.b5, bqdVar));
        }
    }

    @Override // zk6
    public final void invoke(Object obj) {
        long j;
        m60 m60Var;
        switch (this.a) {
            case 4:
                lf3 lf3Var = (lf3) obj;
                nf3 nf3Var = lf3Var.a;
                if (lf3Var == nf3Var.j && nf3Var.n != null) {
                    ul2 ul2Var = nf3Var.p;
                    int i = ul2Var.b;
                    if (i != -1) {
                        long j2 = ((i30) ul2Var.e).f / i;
                        c70 c70Var = nf3Var.t;
                        c70Var.getClass();
                        j = ufe.e0(c70Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    nf3Var.n.N0(ufe.n0(j), ((i30) nf3Var.p.e).f, SystemClock.elapsedRealtime() - nf3Var.Z);
                    break;
                }
                break;
            case 5:
                m60 m60Var2 = ((lf3) obj).a.n;
                if (m60Var2 != null) {
                    m60Var2.s0(new jgg());
                    break;
                }
                break;
            case 6:
                lf3 lf3Var2 = (lf3) obj;
                nf3 nf3Var2 = lf3Var2.a;
                if (lf3Var2 == nf3Var2.j && (m60Var = nf3Var2.n) != null && nf3Var2.R) {
                    m60Var.K0();
                    break;
                }
                break;
            case 7:
                lf3 lf3Var3 = (lf3) obj;
                nf3 nf3Var3 = lf3Var3.a;
                if (lf3Var3 == nf3Var3.j && nf3Var3.P) {
                    nf3Var3.Q = true;
                    break;
                }
                break;
            default:
                m60 m60Var3 = ((kf3) obj).a.n;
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
