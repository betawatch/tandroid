// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zp6 extends pp6 {
    public String B;
    public String C;
    public String D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public CharSequence I;
    public dsb J;
    public TLRPC.Photo K;
    public qnc L;
    public qnc M;
    public ghb N;
    public HashMap O;

    @Override // pp6
    public final String a() {
        if (this.L != null) {
            sc4.I(yhf.w0);
            return sc4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return uo5.w(this.C).getAbsolutePath();
        }
        sc4.I(yhf.w0);
        return sc4.M(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zp6 clone() {
        zp6 zp6Var = new zp6();
        zp6Var.B = this.B;
        zp6Var.C = this.C;
        zp6Var.D = this.D;
        zp6Var.E = this.E;
        zp6Var.F = this.F;
        zp6Var.G = this.G;
        zp6Var.H = this.H;
        zp6Var.I = this.I;
        zp6Var.J = this.J;
        zp6Var.K = this.K;
        zp6Var.L = this.L;
        zp6Var.M = this.M;
        zp6Var.N = this.N;
        zp6Var.O = this.O;
        return zp6Var;
    }

    public final String g() {
        if (this.L != null) {
            sc4.I(yhf.w0);
            return sc4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        sc4.I(yhf.w0);
        return sc4.M(this.J, null, true, true).getAbsolutePath();
    }
}
