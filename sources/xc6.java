// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xc6 extends y1 {
    public final vc6 a;
    public boolean b;
    public int c;

    public xc6(vc6 vc6Var) {
        this.a = vc6Var;
    }

    @Override // y1
    public final boolean b(ql0 ql0Var) {
        if (!(ql0Var instanceof cd6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override // y1
    public final ql0 e() {
        return this.a;
    }

    @Override // y1
    public final boolean f() {
        return true;
    }

    @Override // y1
    public final qm2 h(xr3 xr3Var) {
        if (xr3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return qm2.a(xr3Var.b);
    }
}
