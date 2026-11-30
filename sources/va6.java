// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class va6 {
    public final xs7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ al7 d;

    public va6(al7 al7Var, xs7 xs7Var) {
        this.d = al7Var;
        this.a = xs7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            al7 al7Var = this.d;
            int i2 = al7Var.c;
            al7Var.c = i + i2;
            if (!al7Var.d) {
                al7Var.d = true;
                while (true) {
                    try {
                        int i3 = al7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            al7Var.e();
                        } else if (z3) {
                            al7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        al7Var.d = false;
                    }
                }
            }
            if (this.b) {
                al7Var.c(this);
            }
        }
    }

    public boolean d(k46 k46Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
