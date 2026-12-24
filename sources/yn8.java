// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yn8 implements src {
    public final e24 a;
    public final dh1 b = new dh1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public udc e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public yn8(e24 e24Var) {
        this.a = e24Var;
    }

    @Override // src
    public final void a(int i, ye8 ye8Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        e24 e24Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    j3e.g("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        w5c.e();
                        return;
                    }
                    if (this.j != -1) {
                        j3e.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    e24Var.d();
                }
            }
            if (ye8Var.c == 0) {
                e24Var.e();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (ye8Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                dh1 dh1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (d(ye8Var, dh1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (d(ye8Var, dh1Var.b, Math.min(10, this.i)) && d(ye8Var, null, this.i)) {
                        dh1Var.l(i5);
                        if (this.f) {
                            dh1Var.n(4);
                            dh1Var.n(1);
                            dh1Var.n(1);
                            long f = (dh1Var.f(b3) << 30) | (dh1Var.f(15) << 15) | dh1Var.f(15);
                            dh1Var.n(1);
                            if (!this.h && this.g) {
                                dh1Var.n(4);
                                dh1Var.n(1);
                                dh1Var.n(1);
                                dh1Var.n(1);
                                this.e.b((dh1Var.f(b3) << 30) | (dh1Var.f(15) << 15) | dh1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        e24Var.f(i6, j);
                        this.c = (byte) 3;
                        this.d = 0;
                        b3 = 3;
                        i4 = -1;
                        b2 = 2;
                        i5 = 0;
                    } else {
                        b = b3;
                        i2 = i5;
                    }
                } else {
                    if (b5 != b3) {
                        w5c.e();
                        return;
                    }
                    int a = ye8Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        ye8Var.M(ye8Var.b + a);
                    }
                    e24Var.a(ye8Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            e24Var.d();
                            this.c = (byte) 1;
                            this.d = i5;
                        }
                    }
                    i2 = i5;
                    b = b3;
                }
            } else {
                i2 = i5;
                b = b3;
                ye8Var.O(ye8Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    @Override // src
    public final void b(udc udcVar, vf4 vf4Var, rrc rrcVar) {
        this.e = udcVar;
        this.a.g(vf4Var, rrcVar);
    }

    @Override // src
    public final void c() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.c();
    }

    public final boolean d(ye8 ye8Var, byte[] bArr, int i) {
        int min = Math.min(ye8Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            ye8Var.O(min);
        } else {
            ye8Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    public final boolean e() {
        dh1 dh1Var = this.b;
        dh1Var.l(0);
        int f = dh1Var.f(24);
        if (f != 1) {
            j19.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        dh1Var.n(8);
        int f2 = dh1Var.f(16);
        dh1Var.n(5);
        this.k = dh1Var.e();
        dh1Var.n(2);
        this.f = dh1Var.e();
        this.g = dh1Var.e();
        dh1Var.n(6);
        int f3 = dh1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            j3e.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
