// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vp6 extends kp6 {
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

    @Override // kp6
    public final String a() {
        if (this.L != null) {
            tc4.H(pdc.t0);
            return tc4.K(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return ho5.w(this.C).getAbsolutePath();
        }
        tc4.H(pdc.t0);
        return tc4.K(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final vp6 clone() {
        vp6 vp6Var = new vp6();
        vp6Var.B = this.B;
        vp6Var.C = this.C;
        vp6Var.D = this.D;
        vp6Var.E = this.E;
        vp6Var.F = this.F;
        vp6Var.G = this.G;
        vp6Var.H = this.H;
        vp6Var.I = this.I;
        vp6Var.J = this.J;
        vp6Var.K = this.K;
        vp6Var.L = this.L;
        vp6Var.M = this.M;
        vp6Var.N = this.N;
        vp6Var.O = this.O;
        return vp6Var;
    }

    public final String g() {
        if (this.L != null) {
            tc4.H(pdc.t0);
            return tc4.K(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        tc4.H(pdc.t0);
        return tc4.K(this.J, null, true, true).getAbsolutePath();
    }
}
