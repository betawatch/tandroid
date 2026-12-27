// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x17 extends m17 {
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

    @Override // m17
    public final String a() {
        if (this.L != null) {
            hk4.I(mfe.w0);
            return hk4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return nz5.w(this.C).getAbsolutePath();
        }
        hk4.I(mfe.w0);
        return hk4.M(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final x17 clone() {
        x17 x17Var = new x17();
        x17Var.B = this.B;
        x17Var.C = this.C;
        x17Var.D = this.D;
        x17Var.E = this.E;
        x17Var.F = this.F;
        x17Var.G = this.G;
        x17Var.H = this.H;
        x17Var.I = this.I;
        x17Var.J = this.J;
        x17Var.K = this.K;
        x17Var.L = this.L;
        x17Var.M = this.M;
        x17Var.N = this.N;
        x17Var.O = this.O;
        return x17Var;
    }

    public final String g() {
        if (this.L != null) {
            hk4.I(mfe.w0);
            return hk4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        hk4.I(mfe.w0);
        return hk4.M(this.J, null, true, true).getAbsolutePath();
    }
}
