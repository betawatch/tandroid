// default package

import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zf5 implements wv3 {
    public final gz9 a;
    public String b;
    public p8f c;
    public yf5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final fl7 g = new fl7(32);
    public final fl7 h = new fl7(33);
    public final fl7 i = new fl7(34);
    public final fl7 j = new fl7(39);
    public final fl7 k = new fl7(40);
    public long m = -9223372036854775807L;
    public final r18 n = new r18();

    public zf5(gz9 gz9Var) {
        this.a = gz9Var;
    }

    @Override // wv3
    public final void a(r18 r18Var) {
        int i;
        this.c.getClass();
        String str = ojf.a;
        while (r18Var.a() > 0) {
            int i2 = r18Var.b;
            int i3 = r18Var.c;
            byte[] bArr = r18Var.a;
            this.l += r18Var.a();
            this.c.e(r18Var.a(), r18Var);
            while (i2 < i3) {
                int b = dpg.b(bArr, i2, i3, this.f);
                if (b == i3) {
                    h(i2, i3, bArr);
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
                    h(i2, i5, bArr);
                }
                int i8 = i3 - i5;
                long j = this.l - i8;
                g(i8, i7 < 0 ? -i7 : 0, j, this.m);
                i(i8, i4, j, this.m);
                i2 = i5 + i6;
            }
        }
    }

    @Override // wv3
    public final void b() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        dpg.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        yf5 yf5Var = this.d;
        if (yf5Var != null) {
            yf5Var.f = false;
            yf5Var.g = false;
            yf5Var.h = false;
            yf5Var.i = false;
            yf5Var.j = false;
        }
    }

    @Override // wv3
    public final void d() {
        this.c.getClass();
        String str = ojf.a;
        this.a.d.d(0);
        g(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override // wv3
    public final void e(int i, long j) {
        this.m = j;
    }

    @Override // wv3
    public final void f(g84 g84Var, ldf ldfVar) {
        ldfVar.a();
        ldfVar.b();
        this.b = ldfVar.e;
        ldfVar.b();
        p8f D1 = g84Var.D1(ldfVar.d, 2);
        this.c = D1;
        this.d = new yf5(D1);
        this.a.b(g84Var, ldfVar);
    }

    public final void g(int i, int i2, long j, long j2) {
        jv4 jv4Var = this.a.d;
        yf5 yf5Var = this.d;
        boolean z = this.e;
        if (yf5Var.j && yf5Var.g) {
            yf5Var.m = yf5Var.c;
            yf5Var.j = false;
        } else if (yf5Var.h || yf5Var.g) {
            if (z && yf5Var.i) {
                yf5Var.a(i + ((int) (j - yf5Var.b)));
            }
            yf5Var.k = yf5Var.b;
            yf5Var.l = yf5Var.e;
            yf5Var.m = yf5Var.c;
            yf5Var.i = true;
        }
        if (!this.e) {
            fl7 fl7Var = this.g;
            fl7Var.b(i2);
            fl7 fl7Var2 = this.h;
            fl7Var2.b(i2);
            fl7 fl7Var3 = this.i;
            fl7Var3.b(i2);
            if (fl7Var.c && fl7Var2.c && fl7Var3.c) {
                String str = this.b;
                int i3 = fl7Var.e;
                byte[] bArr = new byte[fl7Var2.e + i3 + fl7Var3.e];
                System.arraycopy(fl7Var.d, 0, bArr, 0, i3);
                System.arraycopy(fl7Var2.d, 0, bArr, fl7Var.e, fl7Var2.e);
                System.arraycopy(fl7Var3.d, 0, bArr, fl7Var.e + fl7Var2.e, fl7Var3.e);
                String str2 = null;
                kl7 i4 = dpg.i(fl7Var2.d, 3, fl7Var2.e, null);
                hl7 hl7Var = i4.b;
                if (hl7Var != null) {
                    str2 = dk2.a(hl7Var.a, hl7Var.c, hl7Var.d, hl7Var.f, hl7Var.b, hl7Var.e);
                }
                vo4 vo4Var = new vo4();
                vo4Var.a = str;
                vo4Var.r = ch7.n("video/mp2t");
                vo4Var.s = ch7.n("video/hevc");
                vo4Var.k = str2;
                vo4Var.z = i4.f;
                vo4Var.A = i4.g;
                vo4Var.C = i4.h;
                vo4Var.D = i4.i;
                vo4Var.K = new nl2(i4.l, i4.m, i4.n, null, i4.d + 8, i4.e + 8);
                vo4Var.H = i4.j;
                vo4Var.u = i4.k;
                vo4Var.L = i4.a + 1;
                vo4Var.v = Collections.singletonList(bArr);
                wo4 wo4Var = new wo4(vo4Var);
                this.c.g(wo4Var);
                int i5 = wo4Var.v;
                d7i.q(i5 != -1);
                jv4Var.o(i5);
                this.e = true;
            }
        }
        fl7 fl7Var4 = this.j;
        boolean b = fl7Var4.b(i2);
        r18 r18Var = this.n;
        if (b) {
            r18Var.L(dpg.m(fl7Var4.e, fl7Var4.d), fl7Var4.d);
            r18Var.O(5);
            jv4Var.a(j2, r18Var);
        }
        fl7 fl7Var5 = this.k;
        if (fl7Var5.b(i2)) {
            r18Var.L(dpg.m(fl7Var5.e, fl7Var5.d), fl7Var5.d);
            r18Var.O(5);
            jv4Var.a(j2, r18Var);
        }
    }

    public final void h(int i, int i2, byte[] bArr) {
        yf5 yf5Var = this.d;
        if (yf5Var.f) {
            int i3 = yf5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                yf5Var.g = (bArr[i4] & 128) != 0;
                yf5Var.f = false;
            } else {
                yf5Var.d = (i2 - i) + i3;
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

    public final void i(int i, int i2, long j, long j2) {
        yf5 yf5Var = this.d;
        boolean z = this.e;
        yf5Var.g = false;
        yf5Var.h = false;
        yf5Var.e = j2;
        yf5Var.d = 0;
        yf5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (yf5Var.i && !yf5Var.j) {
                if (z) {
                    yf5Var.a(i);
                }
                yf5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                yf5Var.h = !yf5Var.j;
                yf5Var.j = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        yf5Var.c = z2;
        yf5Var.f = z2 || i2 <= 9;
        if (!this.e) {
            this.g.d(i2);
            this.h.d(i2);
            this.i.d(i2);
        }
        this.j.d(i2);
        this.k.d(i2);
    }

    @Override // wv3
    public final void c() {
    }
}
