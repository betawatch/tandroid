// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zt6 extends ot6 {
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

    @Override // ot6
    public final String a() {
        if (this.L != null) {
            gf4.H(djc.t0);
            return gf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return us5.w(this.C).getAbsolutePath();
        }
        gf4.H(djc.t0);
        return gf4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zt6 clone() {
        zt6 zt6Var = new zt6();
        zt6Var.B = this.B;
        zt6Var.C = this.C;
        zt6Var.D = this.D;
        zt6Var.E = this.E;
        zt6Var.F = this.F;
        zt6Var.G = this.G;
        zt6Var.H = this.H;
        zt6Var.I = this.I;
        zt6Var.J = this.J;
        zt6Var.K = this.K;
        zt6Var.L = this.L;
        zt6Var.M = this.M;
        zt6Var.N = this.N;
        zt6Var.O = this.O;
        return zt6Var;
    }

    public final String g() {
        if (this.L != null) {
            gf4.H(djc.t0);
            return gf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        gf4.H(djc.t0);
        return gf4.L(this.J, null, true, true).getAbsolutePath();
    }
}
