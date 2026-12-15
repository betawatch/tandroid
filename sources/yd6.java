// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yd6 extends y1 {
    public final xd6 a = new xd6();
    public final int b;
    public boolean c;

    public yd6(int i) {
        this.b = i;
    }

    @Override // y1
    public final boolean b(rl0 rl0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // y1
    public final rl0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final cn2 h(js3 js3Var) {
        if (js3Var.h) {
            if (((pp6) this.a.c) == null) {
                return null;
            }
            rl0 e = js3Var.h().e();
            this.c = (e instanceof l68) || (e instanceof xd6);
            return cn2.a(js3Var.e);
        }
        int i = js3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new cn2(-1, js3Var.c + i2, false);
        }
        return null;
    }
}
