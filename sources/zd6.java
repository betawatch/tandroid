// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zd6 extends x1 {
    public final xd6 a;
    public boolean b;
    public int c;

    public zd6(xd6 xd6Var) {
        this.a = xd6Var;
    }

    @Override // x1
    public final boolean b(im0 im0Var) {
        if (!(im0Var instanceof ee6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override // x1
    public final im0 e() {
        return this.a;
    }

    @Override // x1
    public final boolean f() {
        return true;
    }

    @Override // x1
    public final km2 h(bt3 bt3Var) {
        if (bt3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return km2.a(bt3Var.b);
    }
}
