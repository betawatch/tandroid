// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vd6 extends y1 {
    public final td6 a;
    public boolean b;
    public int c;

    public vd6(td6 td6Var) {
        this.a = td6Var;
    }

    @Override // y1
    public final boolean b(rl0 rl0Var) {
        if (!(rl0Var instanceof ae6)) {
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
