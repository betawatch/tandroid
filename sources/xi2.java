// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xi2 implements tx9 {
    public final yi2 a;
    public final rx9 b;
    public final int c;
    public boolean d;
    public final /* synthetic */ yi2 e;

    public xi2(yi2 yi2Var, yi2 yi2Var2, rx9 rx9Var, int i) {
        this.e = yi2Var;
        this.a = yi2Var2;
        this.b = rx9Var;
        this.c = i;
    }

    @Override // tx9
    public final int a() {
        return 0;
    }

    public final void b() {
        if (this.d) {
            return;
        }
        yi2 yi2Var = this.e;
        jp jpVar = yi2Var.h;
        int[] iArr = yi2Var.b;
        int i = this.c;
        jpVar.i(iArr[i], yi2Var.c[i], 0, null, yi2Var.K);
        this.d = true;
    }

    @Override // tx9
    public final boolean i() {
        yi2 yi2Var = this.e;
        return !yi2Var.y() && this.b.A(yi2Var.S);
    }

    @Override // tx9
    public final int m(long j) {
        yi2 yi2Var = this.e;
        if (yi2Var.y()) {
            return 0;
        }
        boolean z = yi2Var.S;
        rx9 rx9Var = this.b;
        int x = rx9Var.x(j, z);
        ah0 ah0Var = yi2Var.M;
        if (ah0Var != null) {
            x = Math.min(x, ah0Var.d(this.c + 1) - rx9Var.v());
        }
        rx9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override // tx9
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        yi2 yi2Var = this.e;
        if (yi2Var.y()) {
            return -3;
        }
        ah0 ah0Var = yi2Var.M;
        rx9 rx9Var = this.b;
        if (ah0Var != null && ah0Var.d(this.c + 1) <= rx9Var.v()) {
            return -3;
        }
        b();
        return rx9Var.F(jl4Var, ya3Var, i, yi2Var.S);
    }

    @Override // tx9
    public final void g() {
    }
}
