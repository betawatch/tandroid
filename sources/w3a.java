// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class w3a implements jcc {
    public final v3a a;
    public final c38 b = new c38(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public w3a(v3a v3aVar) {
        this.a = v3aVar;
    }

    @Override // jcc
    public final void a(int i, c38 c38Var) {
        boolean z = (i & 1) != 0;
        int A = z ? c38Var.b + c38Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            c38Var.N(A);
            this.d = 0;
        }
        while (c38Var.a() > 0) {
            int i2 = this.d;
            c38 c38Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = c38Var.A();
                    c38Var.N(c38Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(c38Var.a(), 3 - this.d);
                c38Var.k(this.d, min, c38Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    c38Var2.N(0);
                    c38Var2.M(3);
                    c38Var2.O(1);
                    int A3 = c38Var2.A();
                    int A4 = c38Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = c38Var2.a;
                    if (bArr.length < i4) {
                        c38Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(c38Var.a(), this.c - this.d);
                c38Var.k(this.d, min2, c38Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        c38Var2.M(i6);
                    } else {
                        if (gic.p(0, i6, -1, c38Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        c38Var2.M(this.c - 4);
                    }
                    c38Var2.N(0);
                    this.a.b(c38Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // jcc
    public final void c(ryb rybVar, ga4 ga4Var, icc iccVar) {
        this.a.c(rybVar, ga4Var, iccVar);
        this.f = true;
    }

    @Override // jcc
    public final void d() {
        this.f = true;
    }
}
