// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wr5 implements lf4 {
    public nf4 b;
    public og3 c;
    public fl2 d;
    public zu7 e;
    public int g;
    public long h;
    public int i;
    public final td8 a = new td8(16);
    public long j = -1;
    public byte f = 0;

    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        while (true) {
            byte b = this.f;
            if (b == 0) {
                int i = this.i;
                td8 td8Var = this.a;
                if (i == 0) {
                    if (!((og3) mf4Var).d(td8Var.a, 0, 8, true)) {
                        nf4 nf4Var = this.b;
                        nf4Var.getClass();
                        nf4Var.S();
                        this.b.E0(new if0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    td8Var.N(0);
                    this.h = td8Var.C();
                    this.g = td8Var.m();
                }
                long j = this.h;
                if (j == 1) {
                    ((og3) mf4Var).d(td8Var.a, 8, 8, false);
                    this.i += 8;
                    j = td8Var.G();
                    this.h = j;
                }
                if (this.g == 1836086884) {
                    long j2 = ((og3) mf4Var).d;
                    this.j = j2;
                    long j3 = this.i;
                    ou7 ou7Var = new ou7(0L, j2 - j3, -9223372036854775807L, j2, j - j3);
                    nf4 nf4Var2 = this.b;
                    nf4Var2.getClass();
                    m4e D0 = nf4Var2.D0(1024, 4);
                    ax4 ax4Var = new ax4();
                    ax4Var.r = ht7.n("image/heic");
                    ax4Var.l = new ys7(ou7Var);
                    uwb.t(ax4Var, D0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            } else if (b == 1) {
                ((og3) mf4Var).j((int) (this.h - this.i), false);
                this.i = 0;
                this.f = (byte) 0;
            } else {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            return -1;
                        }
                        ujd.a();
                        return 0;
                    }
                    if (this.d == null || mf4Var != this.c) {
                        og3 og3Var = (og3) mf4Var;
                        this.c = og3Var;
                        this.d = new fl2(og3Var, this.j);
                    }
                    zu7 zu7Var = this.e;
                    zu7Var.getClass();
                    int b2 = zu7Var.b(this.d, p41Var);
                    if (b2 == 1) {
                        p41Var.a += this.j;
                    }
                    return b2;
                }
                if (this.e == null) {
                    this.e = new zu7(lxb.E, 8);
                }
                fl2 fl2Var = new fl2((og3) mf4Var, this.j);
                this.d = fl2Var;
                if (this.e.c(fl2Var)) {
                    zu7 zu7Var2 = this.e;
                    long j4 = this.j;
                    nf4 nf4Var3 = this.b;
                    nf4Var3.getClass();
                    zu7Var2.f(new fl2(j4, nf4Var3, (byte) 10));
                    this.f = (byte) 3;
                } else {
                    nf4 nf4Var4 = this.b;
                    nf4Var4.getClass();
                    nf4Var4.S();
                    this.b.E0(new if0(-9223372036854775807L));
                    this.f = (byte) 4;
                }
            }
        }
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        return xug.a((og3) mf4Var, true);
    }

    @Override // lf4
    public final void d(long j, long j2) {
        if (j != 0) {
            if (this.f == 3) {
                zu7 zu7Var = this.e;
                zu7Var.getClass();
                zu7Var.d(j, j2);
                return;
            }
            return;
        }
        this.f = (byte) 0;
        this.i = 0;
        this.j = -1L;
        if (this.e != null) {
            this.e = null;
        }
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.b = nf4Var;
    }

    @Override // lf4
    public final void release() {
        zu7 zu7Var = this.e;
        if (zu7Var != null) {
            zu7Var.getClass();
            this.e = null;
        }
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }
}
