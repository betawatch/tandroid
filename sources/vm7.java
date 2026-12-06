// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vm7 implements jx3 {
    public final r48 a;
    public final wm7 b;
    public final String c;
    public final int d;
    public final String e;
    public p9c f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public vm7(String str, int i, String str2) {
        r48 r48Var = new r48(4);
        this.a = r48Var;
        r48Var.a[0] = -1;
        this.b = new wm7();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // jx3
    public final void b(r48 r48Var) {
        this.f.getClass();
        while (r48Var.a() > 0) {
            byte b = this.h;
            r48 r48Var2 = this.a;
            if (b == 0) {
                byte[] bArr = r48Var.a;
                int i = r48Var.b;
                int i2 = r48Var.c;
                while (true) {
                    if (i >= i2) {
                        r48Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        r48Var.N(i + 1);
                        this.k = false;
                        r48Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(r48Var.a(), 4 - this.i);
                r48Var.k(this.i, min, r48Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    r48Var2.N(0);
                    int m = r48Var2.m();
                    wm7 wm7Var = this.b;
                    if (wm7Var.a(m)) {
                        this.m = wm7Var.c;
                        if (!this.j) {
                            this.l = (wm7Var.g * 1000000) / wm7Var.d;
                            nr4 nr4Var = new nr4();
                            nr4Var.a = this.g;
                            nr4Var.r = al7.n(this.e);
                            nr4Var.s = al7.n(wm7Var.b);
                            nr4Var.t = TLObject.FLAG_12;
                            nr4Var.M = wm7Var.e;
                            nr4Var.O = wm7Var.d;
                            nr4Var.d = this.c;
                            nr4Var.f = this.d;
                            this.f.g(new or4(nr4Var));
                            this.j = true;
                        }
                        r48Var2.N(0);
                        this.f.e(4, r48Var2);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    fpb.b();
                    return;
                }
                int min2 = Math.min(r48Var.a(), this.m - this.i);
                this.f.e(min2, r48Var);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    u4f.p(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // jx3
    public final void d() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // jx3
    public final void g(int i, long j) {
        this.n = j;
    }

    @Override // jx3
    public final void h(ka4 ka4Var, eec eecVar) {
        eecVar.a();
        eecVar.b();
        this.g = eecVar.e;
        eecVar.b();
        this.f = ka4Var.a0(eecVar.d, 1);
    }

    @Override // jx3
    public final void e() {
    }

    @Override // jx3
    public final void f() {
    }
}
