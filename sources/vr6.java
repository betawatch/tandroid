// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vr6 extends kr6 {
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

    @Override // kr6
    public final String a() {
        if (this.L != null) {
            ud4.H(dgc.t0);
            return ud4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return hq5.w(this.C).getAbsolutePath();
        }
        ud4.H(dgc.t0);
        return ud4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final vr6 clone() {
        vr6 vr6Var = new vr6();
        vr6Var.B = this.B;
        vr6Var.C = this.C;
        vr6Var.D = this.D;
        vr6Var.E = this.E;
        vr6Var.F = this.F;
        vr6Var.G = this.G;
        vr6Var.H = this.H;
        vr6Var.I = this.I;
        vr6Var.J = this.J;
        vr6Var.K = this.K;
        vr6Var.L = this.L;
        vr6Var.M = this.M;
        vr6Var.N = this.N;
        vr6Var.O = this.O;
        return vr6Var;
    }

    public final String g() {
        if (this.L != null) {
            ud4.H(dgc.t0);
            return ud4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        ud4.H(dgc.t0);
        return ud4.L(this.J, null, true, true).getAbsolutePath();
    }
}
