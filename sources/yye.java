// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class yye {
    public static int a(ae1 ae1Var, int i, int i2, int i3) {
        u0f.f(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        oue.a(oue.a(i4, i5), 1 << i3);
        if (ae1Var.b() < i) {
            return -1;
        }
        int f = ae1Var.f(i);
        if (f == i4) {
            if (ae1Var.b() < i2) {
                return -1;
            }
            int f2 = ae1Var.f(i2);
            f += f2;
            if (f2 == i5) {
                if (ae1Var.b() < i3) {
                    return -1;
                }
                return ae1Var.f(i3) + f;
            }
        }
        return f;
    }

    public static void b(ae1 ae1Var) {
        ae1Var.n(3);
        ae1Var.n(8);
        boolean e = ae1Var.e();
        boolean e2 = ae1Var.e();
        if (e) {
            ae1Var.n(5);
        }
        if (e2) {
            ae1Var.n(6);
        }
    }

    public static void c(ae1 ae1Var) {
        int i;
        int f;
        int f2 = ae1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            ae1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(ae1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            ae1Var.n(a * 7);
            return;
        }
        if (f2 == 2) {
            if (ae1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (ae1Var.e()) {
                    ae1Var.n(7);
                    f = 0;
                } else {
                    if (ae1Var.f(2) == 3 && ae1Var.f(i3) * i != 0) {
                        ae1Var.m();
                    }
                    f = ae1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        ae1Var.m();
                    }
                    ae1Var.m();
                }
                if (f != 0 && f != 180 && ae1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}
