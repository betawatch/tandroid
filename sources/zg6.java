// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class zg6 {
    public final p08 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ hr7 d;

    public zg6(hr7 hr7Var, p08 p08Var) {
        this.d = hr7Var;
        this.a = p08Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            hr7 hr7Var = this.d;
            int i2 = hr7Var.c;
            hr7Var.c = i + i2;
            if (!hr7Var.d) {
                hr7Var.d = true;
                while (true) {
                    try {
                        int i3 = hr7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            hr7Var.e();
                        } else if (z3) {
                            hr7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        hr7Var.d = false;
                    }
                }
            }
            if (this.b) {
                hr7Var.c(this);
            }
        }
    }

    public boolean d(ma6 ma6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
