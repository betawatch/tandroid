// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yq6 extends nq6 {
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

    @Override // nq6
    public final String a() {
        if (this.L != null) {
            zc4.H(wec.t0);
            return zc4.K(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return lp5.w(this.C).getAbsolutePath();
        }
        zc4.H(wec.t0);
        return zc4.K(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final yq6 clone() {
        yq6 yq6Var = new yq6();
        yq6Var.B = this.B;
        yq6Var.C = this.C;
        yq6Var.D = this.D;
        yq6Var.E = this.E;
        yq6Var.F = this.F;
        yq6Var.G = this.G;
        yq6Var.H = this.H;
        yq6Var.I = this.I;
        yq6Var.J = this.J;
        yq6Var.K = this.K;
        yq6Var.L = this.L;
        yq6Var.M = this.M;
        yq6Var.N = this.N;
        yq6Var.O = this.O;
        return yq6Var;
    }

    public final String g() {
        if (this.L != null) {
            zc4.H(wec.t0);
            return zc4.K(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        zc4.H(wec.t0);
        return zc4.K(this.J, null, true, true).getAbsolutePath();
    }
}
