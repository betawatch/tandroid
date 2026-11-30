// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class x0a implements c9c {
    public final w0a a;
    public final b08 b = new b08(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public x0a(w0a w0aVar) {
        this.a = w0aVar;
    }

    @Override // c9c
    public final void a(int i, b08 b08Var) {
        boolean z = (i & 1) != 0;
        int A = z ? b08Var.b + b08Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            b08Var.N(A);
            this.d = 0;
        }
        while (b08Var.a() > 0) {
            int i2 = this.d;
            b08 b08Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = b08Var.A();
                    b08Var.N(b08Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(b08Var.a(), 3 - this.d);
                b08Var.k(this.d, min, b08Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    b08Var2.N(0);
                    b08Var2.M(3);
                    b08Var2.O(1);
                    int A3 = b08Var2.A();
                    int A4 = b08Var2.A();
                    this.e = (A3 & 128) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = b08Var2.a;
                    if (bArr.length < i4) {
                        b08Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(b08Var.a(), this.c - this.d);
                b08Var.k(this.d, min2, b08Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        b08Var2.M(i6);
                    } else {
                        if (xec.p(0, i6, -1, b08Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        b08Var2.M(this.c - 4);
                    }
                    b08Var2.N(0);
                    this.a.b(b08Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // c9c
    public final void c(kvb kvbVar, p84 p84Var, b9c b9cVar) {
        this.a.c(kvbVar, p84Var, b9cVar);
        this.f = true;
    }

    @Override // c9c
    public final void d() {
        this.f = true;
    }
}
