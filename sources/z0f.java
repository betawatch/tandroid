// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class z0f {
    public static int a(ze1 ze1Var, int i, int i2, int i3) {
        v2f.f(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        pwe.a(pwe.a(i4, i5), 1 << i3);
        if (ze1Var.b() < i) {
            return -1;
        }
        int f = ze1Var.f(i);
        if (f == i4) {
            if (ze1Var.b() < i2) {
                return -1;
            }
            int f2 = ze1Var.f(i2);
            f += f2;
            if (f2 == i5) {
                if (ze1Var.b() < i3) {
                    return -1;
                }
                return ze1Var.f(i3) + f;
            }
        }
        return f;
    }

    public static void b(ze1 ze1Var) {
        ze1Var.n(3);
        ze1Var.n(8);
        boolean e = ze1Var.e();
        boolean e2 = ze1Var.e();
        if (e) {
            ze1Var.n(5);
        }
        if (e2) {
            ze1Var.n(6);
        }
    }

    public static void c(ze1 ze1Var) {
        int i;
        int f;
        int f2 = ze1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            ze1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(ze1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            ze1Var.n(a * 7);
            return;
        }
        if (f2 == 2) {
            if (ze1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (ze1Var.e()) {
                    ze1Var.n(7);
                    f = 0;
                } else {
                    if (ze1Var.f(2) == 3 && ze1Var.f(i3) * i != 0) {
                        ze1Var.m();
                    }
                    f = ze1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        ze1Var.m();
                    }
                    ze1Var.m();
                }
                if (f != 0 && f != 180 && ze1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}
