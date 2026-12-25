// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class xm6 {
    public final n68 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ bx7 d;

    public xm6(bx7 bx7Var, n68 n68Var) {
        this.d = bx7Var;
        this.a = n68Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            bx7 bx7Var = this.d;
            int i2 = bx7Var.c;
            bx7Var.c = i + i2;
            if (!bx7Var.d) {
                bx7Var.d = true;
                while (true) {
                    try {
                        int i3 = bx7Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            bx7Var.e();
                        } else if (z3) {
                            bx7Var.f();
                        }
                        i2 = i3;
                    } finally {
                        bx7Var.d = false;
                    }
                }
            }
            if (this.b) {
                bx7Var.c(this);
            }
        }
    }

    public boolean d(kg6 kg6Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
