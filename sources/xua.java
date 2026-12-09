// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xua implements ma4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public oa4 f;
    public jac g;

    public xua(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // ma4
    public final int b(na4 na4Var, e31 e31Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            bqb.b();
            return 0;
        }
        jac jacVar = this.g;
        jacVar.getClass();
        int f = jacVar.f(na4Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        int i = this.b;
        int i2 = this.a;
        p5f.p((i2 == -1 || i == -1) ? false : true);
        z58 z58Var = new z58(i);
        ((md3) na4Var).d(z58Var.a, 0, i, false);
        return z58Var.H() == i2;
    }

    @Override // ma4
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.f = oa4Var;
        jac m0 = oa4Var.m0(1024, 4);
        this.g = m0;
        tr4 tr4Var = new tr4();
        String str = this.c;
        tr4Var.r = gm7.n(str);
        tr4Var.s = gm7.n(str);
        kwb.v(tr4Var, m0);
        this.f.A();
        this.f.x0(new zua());
        this.e = (byte) 1;
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
