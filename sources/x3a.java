// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class x3a implements kcc {
    public final w3a a;
    public final d38 b = new d38(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public x3a(w3a w3aVar) {
        this.a = w3aVar;
    }

    @Override // kcc
    public final void a(int i, d38 d38Var) {
        boolean z = (i & 1) != 0;
        int A = z ? d38Var.b + d38Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            d38Var.N(A);
            this.d = 0;
        }
        while (d38Var.a() > 0) {
            int i2 = this.d;
            d38 d38Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = d38Var.A();
                    d38Var.N(d38Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(d38Var.a(), 3 - this.d);
                d38Var.k(this.d, min, d38Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    d38Var2.N(0);
                    d38Var2.M(3);
                    d38Var2.O(1);
                    int A3 = d38Var2.A();
                    int A4 = d38Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = d38Var2.a;
                    if (bArr.length < i4) {
                        d38Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(d38Var.a(), this.c - this.d);
                d38Var.k(this.d, min2, d38Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        d38Var2.M(i6);
                    } else {
                        if (hic.p(0, i6, -1, d38Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        d38Var2.M(this.c - 4);
                    }
                    d38Var2.N(0);
                    this.a.b(d38Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // kcc
    public final void c(syb sybVar, ha4 ha4Var, jcc jccVar) {
        this.a.c(sybVar, ha4Var, jccVar);
        this.f = true;
    }

    @Override // kcc
    public final void d() {
        this.f = true;
    }
}
