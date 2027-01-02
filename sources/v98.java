// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v98 implements mdf {
    public final wv3 a;
    public final ue1 b = new ue1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public c0f e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public v98(wv3 wv3Var) {
        this.a = wv3Var;
    }

    @Override // mdf
    public final void a(int i, r18 r18Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        wv3 wv3Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    dog.g("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        fce.a();
                        return;
                    }
                    if (this.j != -1) {
                        dog.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    wv3Var.c();
                }
            }
            if (r18Var.c == 0) {
                wv3Var.d();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (r18Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                ue1 ue1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (c(r18Var, ue1Var.b, 9)) {
                        this.c = d() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (c(r18Var, ue1Var.b, Math.min(10, this.i)) && c(r18Var, null, this.i)) {
                        ue1Var.l(i5);
                        if (this.f) {
                            ue1Var.n(4);
                            ue1Var.n(1);
                            ue1Var.n(1);
                            long f = (ue1Var.f(b3) << 30) | (ue1Var.f(15) << 15) | ue1Var.f(15);
                            ue1Var.n(1);
                            if (!this.h && this.g) {
                                ue1Var.n(4);
                                ue1Var.n(1);
                                ue1Var.n(1);
                                ue1Var.n(1);
                                this.e.b((ue1Var.f(b3) << 30) | (ue1Var.f(15) << 15) | ue1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        wv3Var.e(i6, j);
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
                        fce.a();
                        return;
                    }
                    int a = r18Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        r18Var.M(r18Var.b + a);
                    }
                    wv3Var.a(r18Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            wv3Var.c();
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
                r18Var.O(r18Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    @Override // mdf
    public final void b() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.b();
    }

    public final boolean c(r18 r18Var, byte[] bArr, int i) {
        int min = Math.min(r18Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            r18Var.O(min);
        } else {
            r18Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    public final boolean d() {
        ue1 ue1Var = this.b;
        ue1Var.l(0);
        int f = ue1Var.f(24);
        if (f != 1) {
            qm8.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        ue1Var.n(8);
        int f2 = ue1Var.f(16);
        ue1Var.n(5);
        this.k = ue1Var.e();
        ue1Var.n(2);
        this.f = ue1Var.e();
        this.g = ue1Var.e();
        ue1Var.n(6);
        int f3 = ue1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            dog.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }

    @Override // mdf
    public final void e(c0f c0fVar, g84 g84Var, ldf ldfVar) {
        this.e = c0fVar;
        this.a.f(g84Var, ldfVar);
    }
}
