// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ym8 implements jqc {
    public final d24 a;
    public final bh1 b = new bh1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public kcc e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public ym8(d24 d24Var) {
        this.a = d24Var;
    }

    @Override // jqc
    public final void a(int i, yd8 yd8Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        d24 d24Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    b2e.g("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        qac.e();
                        return;
                    }
                    if (this.j != -1) {
                        b2e.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    d24Var.d();
                }
            }
            if (yd8Var.c == 0) {
                d24Var.e();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (yd8Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                bh1 bh1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (d(yd8Var, bh1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (d(yd8Var, bh1Var.b, Math.min(10, this.i)) && d(yd8Var, null, this.i)) {
                        bh1Var.l(i5);
                        if (this.f) {
                            bh1Var.n(4);
                            bh1Var.n(1);
                            bh1Var.n(1);
                            long f = (bh1Var.f(b3) << 30) | (bh1Var.f(15) << 15) | bh1Var.f(15);
                            bh1Var.n(1);
                            if (!this.h && this.g) {
                                bh1Var.n(4);
                                bh1Var.n(1);
                                bh1Var.n(1);
                                bh1Var.n(1);
                                this.e.b((bh1Var.f(b3) << 30) | (bh1Var.f(15) << 15) | bh1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        d24Var.f(i6, j);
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
                        qac.e();
                        return;
                    }
                    int a = yd8Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        yd8Var.M(yd8Var.b + a);
                    }
                    d24Var.a(yd8Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            d24Var.d();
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
                yd8Var.O(yd8Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    @Override // jqc
    public final void b(kcc kccVar, tf4 tf4Var, iqc iqcVar) {
        this.e = kccVar;
        this.a.g(tf4Var, iqcVar);
    }

    @Override // jqc
    public final void c() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.c();
    }

    public final boolean d(yd8 yd8Var, byte[] bArr, int i) {
        int min = Math.min(yd8Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            yd8Var.O(min);
        } else {
            yd8Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    public final boolean e() {
        bh1 bh1Var = this.b;
        bh1Var.l(0);
        int f = bh1Var.f(24);
        if (f != 1) {
            k09.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        bh1Var.n(8);
        int f2 = bh1Var.f(16);
        bh1Var.n(5);
        this.k = bh1Var.e();
        bh1Var.n(2);
        this.f = bh1Var.e();
        this.g = bh1Var.e();
        bh1Var.n(6);
        int f3 = bh1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            b2e.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
