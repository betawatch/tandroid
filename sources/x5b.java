// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x5b implements tf4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public vf4 f;
    public vmc g;

    public x5b(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // tf4
    public final int b(uf4 uf4Var, w41 w41Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            w5c.e();
            return 0;
        }
        vmc vmcVar = this.g;
        vmcVar.getClass();
        int f = vmcVar.f(uf4Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        int i = this.b;
        int i2 = this.a;
        alf.q((i2 == -1 || i == -1) ? false : true);
        ye8 ye8Var = new ye8(i);
        ((xg3) uf4Var).h(ye8Var.a, 0, i, false);
        return ye8Var.H() == i2;
    }

    @Override // tf4
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.f = vf4Var;
        vmc n1 = vf4Var.n1(1024, 4);
        this.g = n1;
        hx4 hx4Var = new hx4();
        String str = this.c;
        hx4Var.r = zt7.n(str);
        hx4Var.s = zt7.n(str);
        xyb.t(hx4Var, n1);
        this.f.a0();
        this.f.A1(new z5b());
        this.e = (byte) 1;
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
