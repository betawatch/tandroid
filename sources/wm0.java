// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class wm0 implements tm0 {
    public final iwb a;
    public vm0 b;
    public vm0 c;
    public vm0 d;
    public vm0 e;
    public float f;
    public float h;
    public float n;
    public float r;

    public wm0(iwb iwbVar) {
        this.a = iwbVar;
        float O = bm.O(1.0f);
        float O2 = bm.O(0.33333334f);
        this.n = O;
        this.r = O2;
        float O3 = bm.O(1.0f);
        float O4 = bm.O(0.6666667f);
        this.f = O3;
        this.h = O4;
    }

    @Override // im0
    public int C0() {
        return a(this.d);
    }

    @Override // im0
    public int E1() {
        return a(this.b);
    }

    @Override // im0
    public final float G0() {
        return -1.0f;
    }

    @Override // im0
    public final float I0() {
        return -1.0f;
    }

    @Override // im0
    public int U() {
        return a(this.c);
    }

    @Override // tm0
    public final float W() {
        return this.h;
    }

    @Override // im0
    public final int Z1() {
        return a(this.e);
    }

    public final int a(vm0 vm0Var) {
        boolean z = false;
        if (vm0Var == null) {
            return 0;
        }
        iwb iwbVar = this.a;
        if ((iwbVar instanceof g83) || (iwbVar == null ? nwb.I.o() : iwbVar.b())) {
            z = true;
        }
        return vm0Var.l(iwbVar, z);
    }

    public final void b(int i, int i2) {
        this.b = new um0(i2, i, (byte) 0);
    }

    @Override // tm0
    public final float b0() {
        return 0.0f;
    }

    public final void c(int i, int i2) {
        this.d = new um0(i2, i, (byte) 0);
    }

    public final void d(int i, int i2) {
        this.c = new um0(i2, i, (byte) 0);
    }

    @Override // tm0
    public final float f0() {
        return this.f;
    }

    @Override // tm0
    public float h1() {
        return this.n;
    }

    @Override // im0
    public int p0() {
        return 0;
    }

    @Override // im0
    public float q1() {
        return 0.0f;
    }

    @Override // im0
    public int r1() {
        return 0;
    }

    @Override // tm0
    public float t0() {
        return this.r;
    }
}
