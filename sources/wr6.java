// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wr6 extends lr6 {
    public String B;
    public String C;
    public String D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public CharSequence I;
    public TLRPC.Document J;
    public TLRPC.Photo K;
    public TLRPC.PhotoSize L;
    public TLRPC.PhotoSize M;
    public TLRPC.BotInlineResult N;
    public HashMap O;

    @Override // lr6
    public final String a() {
        if (this.L != null) {
            vd4.H(bgc.t0);
            return vd4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return iq5.w(this.C).getAbsolutePath();
        }
        vd4.H(bgc.t0);
        return vd4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final wr6 clone() {
        wr6 wr6Var = new wr6();
        wr6Var.B = this.B;
        wr6Var.C = this.C;
        wr6Var.D = this.D;
        wr6Var.E = this.E;
        wr6Var.F = this.F;
        wr6Var.G = this.G;
        wr6Var.H = this.H;
        wr6Var.I = this.I;
        wr6Var.J = this.J;
        wr6Var.K = this.K;
        wr6Var.L = this.L;
        wr6Var.M = this.M;
        wr6Var.N = this.N;
        wr6Var.O = this.O;
        return wr6Var;
    }

    public final String g() {
        if (this.L != null) {
            vd4.H(bgc.t0);
            return vd4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        vd4.H(bgc.t0);
        return vd4.L(this.J, null, true, true).getAbsolutePath();
    }
}
