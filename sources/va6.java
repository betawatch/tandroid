// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class va6 extends x1 {
    public final ua6 a = new ua6();
    public final int b;
    public boolean c;

    public va6(int i) {
        this.b = i;
    }

    @Override // x1
    public final boolean b(cm0 cm0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // x1
    public final cm0 e() {
        return this.a;
    }

    @Override // x1
    public final boolean f() {
        return true;
    }

    @Override // x1
    public final yk2 h(mr3 mr3Var) {
        if (mr3Var.h) {
            if (((an6) this.a.c) == null) {
                return null;
            }
            cm0 e = mr3Var.h().e();
            this.c = (e instanceof d48) || (e instanceof ua6);
            return yk2.a(mr3Var.e);
        }
        int i = mr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new yk2(-1, mr3Var.c + i2, false);
        }
        return null;
    }
}
