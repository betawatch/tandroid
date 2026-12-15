// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xu6 extends lu6 {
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

    @Override // lu6
    public final String a() {
        if (this.L != null) {
            wf4.H(dlc.t0);
            return wf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return rt5.w(this.C).getAbsolutePath();
        }
        wf4.H(dlc.t0);
        return wf4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final xu6 clone() {
        xu6 xu6Var = new xu6();
        xu6Var.B = this.B;
        xu6Var.C = this.C;
        xu6Var.D = this.D;
        xu6Var.E = this.E;
        xu6Var.F = this.F;
        xu6Var.G = this.G;
        xu6Var.H = this.H;
        xu6Var.I = this.I;
        xu6Var.J = this.J;
        xu6Var.K = this.K;
        xu6Var.L = this.L;
        xu6Var.M = this.M;
        xu6Var.N = this.N;
        xu6Var.O = this.O;
        return xu6Var;
    }

    public final String g() {
        if (this.L != null) {
            wf4.H(dlc.t0);
            return wf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        wf4.H(dlc.t0);
        return wf4.L(this.J, null, true, true).getAbsolutePath();
    }
}
