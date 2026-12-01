// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class yc6 {
    public final jv7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ cn7 d;

    public yc6(cn7 cn7Var, jv7 jv7Var) {
        this.d = cn7Var;
        this.a = jv7Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            cn7 cn7Var = this.d;
            int i2 = cn7Var.c;
            cn7Var.c = i + i2;
            if (!cn7Var.d) {
                cn7Var.d = true;
                while (true) {
                    try {
                        int i3 = cn7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            cn7Var.e();
                        } else if (z3) {
                            cn7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        cn7Var.d = false;
                    }
                }
            }
            if (this.b) {
                cn7Var.c(this);
            }
        }
    }

    public boolean d(l66 l66Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
