// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class zl0 implements ml0 {
    public final ysb a;
    public yl0 b;
    public yl0 c;
    public yl0 d;
    public yl0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public zl0(ysb ysbVar) {
        this.a = ysbVar;
        float O = gl.O(1.0f);
        float O2 = gl.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = gl.O(1.0f);
        float O4 = gl.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override // ml0
    public final int K1() {
        return a(this.e);
    }

    @Override // ml0
    public int V() {
        return a(this.c);
    }

    public final int a(yl0 yl0Var) {
        boolean z = false;
        if (yl0Var == null) {
            return 0;
        }
        ysb ysbVar = this.a;
        if ((ysbVar instanceof d73) || (ysbVar == null ? ctb.I.o() : ysbVar.b())) {
            z = true;
        }
        return yl0Var.l(ysbVar, z);
    }

    public float b() {
        return this.r;
    }

    public float c() {
        return this.n;
    }

    public final void d(int i, int i2) {
        this.b = new xl0(i2, i, (byte) 0);
    }

    public final void e(int i, int i2) {
        this.d = new xl0(i2, i, (byte) 0);
    }

    public final void f(int i, int i2) {
        this.c = new xl0(i2, i, (byte) 0);
    }

    @Override // ml0
    public int g0() {
        return 0;
    }

    @Override // ml0
    public float g1() {
        return 0.0f;
    }

    @Override // ml0
    public int h1() {
        return 0;
    }

    @Override // ml0
    public int r1() {
        return a(this.b);
    }

    @Override // ml0
    public int u0() {
        return a(this.d);
    }

    @Override // ml0
    public final float w0() {
        return -1.0f;
    }

    @Override // ml0
    public final float y0() {
        return -1.0f;
    }
}
