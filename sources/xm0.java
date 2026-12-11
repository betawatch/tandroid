// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class xm0 implements um0 {
    public final ewb a;
    public wm0 b;
    public wm0 c;
    public wm0 d;
    public wm0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public xm0(ewb ewbVar) {
        this.a = ewbVar;
        float O = am.O(1.0f);
        float O2 = am.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = am.O(1.0f);
        float O4 = am.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override // um0
    public float B0() {
        return this.r;
    }

    @Override // jm0
    public int F0() {
        return a(this.d);
    }

    @Override // jm0
    public int F1() {
        return a(this.b);
    }

    @Override // jm0
    public final float H0() {
        return -1.0f;
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // jm0
    public int U() {
        return a(this.c);
    }

    @Override // um0
    public final float W() {
        return this.h;
    }

    public final int a(wm0 wm0Var) {
        boolean z = false;
        if (wm0Var == null) {
            return 0;
        }
        ewb ewbVar = this.a;
        if ((ewbVar instanceof e83) || (ewbVar == null ? jwb.I.o() : ewbVar.b())) {
            z = true;
        }
        return wm0Var.m(ewbVar, z);
    }

    public final void b(int i, int i2) {
        this.b = new vm0(i2, i, (byte) 0);
    }

    @Override // jm0
    public final int b2() {
        return a(this.e);
    }

    public final void c(int i, int i2) {
        this.d = new vm0(i2, i, (byte) 0);
    }

    public final void d(int i, int i2) {
        this.c = new vm0(i2, i, (byte) 0);
    }

    @Override // um0
    public final float e0() {
        return 0.0f;
    }

    @Override // um0
    public float i1() {
        return this.n;
    }

    @Override // um0
    public final float l0() {
        return this.f;
    }

    @Override // jm0
    public float r1() {
        return 0.0f;
    }

    @Override // jm0
    public int s1() {
        return 0;
    }

    @Override // jm0
    public int t0() {
        return 0;
    }
}
