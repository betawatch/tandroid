// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class v4i {
    public static int a(ue1 ue1Var, int i, int i2, int i3) {
        d7i.f(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        long j = i4 + i5;
        long j2 = (int) j;
        if (j != j2) {
            throw new ArithmeticException();
        }
        if (j2 + (1 << i3) != ((int) r5)) {
            throw new ArithmeticException();
        }
        if (ue1Var.b() < i) {
            return -1;
        }
        int f = ue1Var.f(i);
        if (f == i4) {
            if (ue1Var.b() < i2) {
                return -1;
            }
            int f2 = ue1Var.f(i2);
            f += f2;
            if (f2 == i5) {
                if (ue1Var.b() < i3) {
                    return -1;
                }
                return ue1Var.f(i3) + f;
            }
        }
        return f;
    }

    public static void b(ue1 ue1Var) {
        ue1Var.n(3);
        ue1Var.n(8);
        boolean e = ue1Var.e();
        boolean e2 = ue1Var.e();
        if (e) {
            ue1Var.n(5);
        }
        if (e2) {
            ue1Var.n(6);
        }
    }

    public static void c(ue1 ue1Var) {
        int i;
        int f;
        int f2 = ue1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            ue1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(ue1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            ue1Var.n(a * 7);
            return;
        }
        if (f2 == 2) {
            if (ue1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (ue1Var.e()) {
                    ue1Var.n(7);
                    f = 0;
                } else {
                    if (ue1Var.f(2) == 3 && ue1Var.f(i3) * i != 0) {
                        ue1Var.m();
                    }
                    f = ue1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        ue1Var.m();
                    }
                    ue1Var.m();
                }
                if (f != 0 && f != 180 && ue1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}
