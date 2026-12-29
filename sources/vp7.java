// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vp7 implements zy3 {
    public final r88 a;
    public final wp7 b;
    public final String c;
    public final int d;
    public final String e;
    public e0f f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public vp7(String str, int i, String str2) {
        r88 r88Var = new r88(4);
        this.a = r88Var;
        r88Var.a[0] = -1;
        this.b = new wp7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // zy3
    public final void e(r88 r88Var) {
        this.f.getClass();
        while (r88Var.a() > 0) {
            byte b = this.h;
            r88 r88Var2 = this.a;
            if (b == 0) {
                byte[] bArr = r88Var.a;
                int i = r88Var.b;
                int i2 = r88Var.c;
                while (true) {
                    if (i >= i2) {
                        r88Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        r88Var.N(i + 1);
                        this.k = false;
                        r88Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(r88Var.a(), 4 - this.i);
                r88Var.k(this.i, min, r88Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    r88Var2.N(0);
                    int m = r88Var2.m();
                    wp7 wp7Var = this.b;
                    if (wp7Var.a(m)) {
                        this.m = wp7Var.c;
                        if (!this.j) {
                            this.l = (wp7Var.g * 1000000) / wp7Var.d;
                            dt4 dt4Var = new dt4();
                            dt4Var.a = this.g;
                            dt4Var.r = xn7.n(this.e);
                            dt4Var.s = xn7.n(wp7Var.b);
                            dt4Var.t = TLObject.FLAG_12;
                            dt4Var.M = wp7Var.e;
                            dt4Var.O = wp7Var.d;
                            dt4Var.d = this.c;
                            dt4Var.f = this.d;
                            this.f.g(new et4(dt4Var));
                            this.j = true;
                        }
                        r88Var2.N(0);
                        this.f.e(4, r88Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    rfe.a();
                    return;
                }
                int min2 = Math.min(r88Var.a(), this.m - this.i);
                this.f.e(min2, r88Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    wyh.q(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // zy3
    public final void g() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // zy3
    public final void j(int i, long j) {
        this.n = j;
    }

    @Override // zy3
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.g = g5fVar.e;
        g5fVar.b();
        this.f = zb4Var.Z0(g5fVar.d, 1);
    }

    @Override // zy3
    public final void h() {
    }

    @Override // zy3
    public final void i() {
    }
}
