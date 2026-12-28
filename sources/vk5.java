// default package

import java.util.Collections;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vk5 implements yy3 {
    public final w7a a;
    public String b;
    public axe c;
    public uk5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final uq7 g = new uq7(32);
    public final uq7 h = new uq7(33);
    public final uq7 i = new uq7(34);
    public final uq7 j = new uq7(39);
    public final uq7 k = new uq7(40);
    public long m = -9223372036854775807L;
    public final z68 n = new z68();

    public vk5(w7a w7aVar) {
        this.a = w7aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        sz4 sz4Var = this.a.d;
        uk5 uk5Var = this.d;
        boolean z = this.e;
        if (uk5Var.j && uk5Var.g) {
            uk5Var.m = uk5Var.c;
            uk5Var.j = false;
        } else if (uk5Var.h || uk5Var.g) {
            if (z && uk5Var.i) {
                uk5Var.a(i + ((int) (j - uk5Var.b)));
            }
            uk5Var.k = uk5Var.b;
            uk5Var.l = uk5Var.e;
            uk5Var.m = uk5Var.c;
            uk5Var.i = true;
        }
        if (!this.e) {
            uq7 uq7Var = this.g;
            uq7Var.b(i2);
            uq7 uq7Var2 = this.h;
            uq7Var2.b(i2);
            uq7 uq7Var3 = this.i;
            uq7Var3.b(i2);
            if (uq7Var.c && uq7Var2.c && uq7Var3.c) {
                String str = this.b;
                int i3 = uq7Var.e;
                byte[] bArr = new byte[uq7Var2.e + i3 + uq7Var3.e];
                System.arraycopy(uq7Var.d, 0, bArr, 0, i3);
                System.arraycopy(uq7Var2.d, 0, bArr, uq7Var.e, uq7Var2.e);
                System.arraycopy(uq7Var3.d, 0, bArr, uq7Var.e + uq7Var2.e, uq7Var3.e);
                String str2 = null;
                zq7 i4 = aeg.i(uq7Var2.d, 3, uq7Var2.e, null);
                wq7 wq7Var = i4.b;
                if (wq7Var != null) {
                    str2 = lm2.a(wq7Var.a, wq7Var.c, wq7Var.d, wq7Var.f, wq7Var.b, wq7Var.e);
                }
                ct4 ct4Var = new ct4();
                ct4Var.a = str;
                ct4Var.r = sm7.n("video/mp2t");
                ct4Var.s = sm7.n("video/hevc");
                ct4Var.k = str2;
                ct4Var.z = i4.f;
                ct4Var.A = i4.g;
                ct4Var.C = i4.h;
                ct4Var.D = i4.i;
                ct4Var.K = new wn2(i4.l, i4.m, i4.n, null, i4.d + 8, i4.e + 8);
                ct4Var.H = i4.j;
                ct4Var.u = i4.k;
                ct4Var.L = i4.a + 1;
                ct4Var.v = Collections.singletonList(bArr);
                dt4 dt4Var = new dt4(ct4Var);
                this.c.g(dt4Var);
                int i5 = dt4Var.v;
                evh.q(i5 != -1);
                sz4Var.o(i5);
                this.e = true;
            }
        }
        uq7 uq7Var4 = this.j;
        boolean b = uq7Var4.b(i2);
        z68 z68Var = this.n;
        if (b) {
            z68Var.L(aeg.m(uq7Var4.e, uq7Var4.d), uq7Var4.d);
            z68Var.O(5);
            sz4Var.a(j2, z68Var);
        }
        uq7 uq7Var5 = this.k;
        if (uq7Var5.b(i2)) {
            z68Var.L(aeg.m(uq7Var5.e, uq7Var5.d), uq7Var5.d);
            z68Var.O(5);
            sz4Var.a(j2, z68Var);
        }
    }

    public final void b(int i, int i2, byte[] bArr) {
        uk5 uk5Var = this.d;
        if (uk5Var.f) {
            int i3 = uk5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                uk5Var.g = (bArr[i4] & 128) != 0;
                uk5Var.f = false;
            } else {
                uk5Var.d = (i2 - i) + i3;
            }
        }
        if (!this.e) {
            this.g.a(i, i2, bArr);
            this.h.a(i, i2, bArr);
            this.i.a(i, i2, bArr);
        }
        this.j.a(i, i2, bArr);
        this.k.a(i, i2, bArr);
    }

    public final void c(int i, int i2, long j, long j2) {
        uk5 uk5Var = this.d;
        boolean z = this.e;
        uk5Var.g = false;
        uk5Var.h = false;
        uk5Var.e = j2;
        uk5Var.d = 0;
        uk5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (uk5Var.i && !uk5Var.j) {
                if (z) {
                    uk5Var.a(i);
                }
                uk5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                uk5Var.h = !uk5Var.j;
                uk5Var.j = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        uk5Var.c = z2;
        uk5Var.f = z2 || i2 <= 9;
        if (!this.e) {
            this.g.d(i2);
            this.h.d(i2);
            this.i.d(i2);
        }
        this.j.d(i2);
        this.k.d(i2);
    }

    @Override // yy3
    public final void e(z68 z68Var) {
        int i;
        this.c.getClass();
        String str = t7f.a;
        while (z68Var.a() > 0) {
            int i2 = z68Var.b;
            int i3 = z68Var.c;
            byte[] bArr = z68Var.a;
            this.l += z68Var.a();
            this.c.e(z68Var.a(), z68Var);
            while (i2 < i3) {
                int b = aeg.b(bArr, i2, i3, this.f);
                if (b == i3) {
                    b(i2, i3, bArr);
                    return;
                }
                int i4 = (bArr[b + 3] & 126) >> 1;
                if (b <= 0 || bArr[b - 1] != 0) {
                    i = 3;
                } else {
                    b--;
                    i = 4;
                }
                int i5 = b;
                int i6 = i;
                int i7 = i5 - i2;
                if (i7 > 0) {
                    b(i2, i5, bArr);
                }
                int i8 = i3 - i5;
                long j = this.l - i8;
                a(i8, i7 < 0 ? -i7 : 0, j, this.m);
                c(i8, i4, j, this.m);
                i2 = i5 + i6;
            }
        }
    }

    @Override // yy3
    public final void g() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        aeg.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        uk5 uk5Var = this.d;
        if (uk5Var != null) {
            uk5Var.f = false;
            uk5Var.g = false;
            uk5Var.h = false;
            uk5Var.i = false;
            uk5Var.j = false;
        }
    }

    @Override // yy3
    public final void i() {
        this.c.getClass();
        String str = t7f.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        c(0, 48, this.l, this.m);
    }

    @Override // yy3
    public final void j(int i, long j) {
        this.m = j;
    }

    @Override // yy3
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.b = o1fVar.e;
        o1fVar.b();
        axe X0 = yb4Var.X0(o1fVar.d, 2);
        this.c = X0;
        this.d = new uk5(X0);
        this.a.b(yb4Var, o1fVar);
    }

    @Override // yy3
    public final void h() {
    }
}
