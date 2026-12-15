// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yu6 extends mu6 {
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

    @Override // mu6
    public final String a() {
        if (this.L != null) {
            xf4.H(glc.t0);
            return xf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return st5.w(this.C).getAbsolutePath();
        }
        xf4.H(glc.t0);
        return xf4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final yu6 clone() {
        yu6 yu6Var = new yu6();
        yu6Var.B = this.B;
        yu6Var.C = this.C;
        yu6Var.D = this.D;
        yu6Var.E = this.E;
        yu6Var.F = this.F;
        yu6Var.G = this.G;
        yu6Var.H = this.H;
        yu6Var.I = this.I;
        yu6Var.J = this.J;
        yu6Var.K = this.K;
        yu6Var.L = this.L;
        yu6Var.M = this.M;
        yu6Var.N = this.N;
        yu6Var.O = this.O;
        return yu6Var;
    }

    public final String g() {
        if (this.L != null) {
            xf4.H(glc.t0);
            return xf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        xf4.H(glc.t0);
        return xf4.L(this.J, null, true, true).getAbsolutePath();
    }
}
