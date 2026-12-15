// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xd6 extends y1 {
    public final vd6 a;
    public boolean b;
    public int c;

    public xd6(vd6 vd6Var) {
        this.a = vd6Var;
    }

    @Override // y1
    public final boolean b(rl0 rl0Var) {
        if (!(rl0Var instanceof ce6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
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
    public final cn2 h(ms3 ms3Var) {
        if (ms3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return cn2.a(ms3Var.b);
    }
}
