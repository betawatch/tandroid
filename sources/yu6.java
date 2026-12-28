// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yu6 extends ou6 {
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
    public frb N;
    public HashMap O;

    @Override // ou6
    public final String a() {
        if (this.L != null) {
            og4.I(b6f.w0);
            return og4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return xt5.w(this.C).getAbsolutePath();
        }
        og4.I(b6f.w0);
        return og4.M(this.J, null, true, true).getAbsolutePath();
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
            og4.I(b6f.w0);
            return og4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        og4.I(b6f.w0);
        return og4.M(this.J, null, true, true).getAbsolutePath();
    }
}
