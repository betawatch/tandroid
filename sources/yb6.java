// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yb6 extends y1 {
    public final xb6 a = new xb6();
    public final int b;
    public boolean c;

    public yb6(int i) {
        this.b = i;
    }

    @Override // y1
    public final boolean b(ll0 ll0Var) {
        if (!this.c) {
            return true;
        }
        return true;
    }

    @Override // y1
    public final ll0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final lm2 h(tr3 tr3Var) {
        if (tr3Var.h) {
            if (((pn6) this.a.c) == null) {
                return null;
            }
            ll0 e = tr3Var.h().e();
            this.c = (e instanceof n48) || (e instanceof xb6);
            return lm2.a(tr3Var.e);
        }
        int i = tr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new lm2(-1, tr3Var.c + i2, false);
        }
        return null;
    }
}
