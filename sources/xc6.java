// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class xc6 {
    public final kv7 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ cn7 d;

    public xc6(cn7 cn7Var, kv7 kv7Var) {
        this.d = cn7Var;
        this.a = kv7Var;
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

    public boolean d(k66 k66Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
