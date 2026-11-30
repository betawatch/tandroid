// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zk4 {
    public final ki0 a;
    public final oi0 b;
    public li0 c;
    public final int d;

    public zk4(mi0 mi0Var, oi0 oi0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = oi0Var;
        this.d = i;
        this.a = new ki0(mi0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(lb3 lb3Var, long j, w11 w11Var) {
        if (j == lb3Var.d) {
            return 0;
        }
        w11Var.a = j;
        return 1;
    }

    public final int a(lb3 lb3Var, w11 w11Var) {
        boolean z;
        while (true) {
            li0 li0Var = this.c;
            li0Var.getClass();
            long j = li0Var.f;
            long j2 = li0Var.g;
            long j3 = li0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            oi0 oi0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                oi0Var.f();
                return c(lb3Var, j, w11Var);
            }
            long j6 = j3 - lb3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                lb3Var.m((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(lb3Var, j3, w11Var);
            }
            lb3Var.f = 0;
            ni0 c = oi0Var.c(lb3Var, li0Var.b);
            int i = c.a;
            long j7 = c.b;
            long j8 = c.c;
            if (i == -3) {
                this.c = null;
                oi0Var.f();
                return c(lb3Var, j3, w11Var);
            }
            if (i == -2) {
                li0Var.d = j7;
                li0Var.f = j8;
                li0Var.h = li0.a(li0Var.b, j7, li0Var.e, j8, li0Var.g, li0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        wtb.i("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - lb3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        lb3Var.m((int) j9, false);
                    }
                    this.c = null;
                    oi0Var.f();
                    return c(lb3Var, j8, w11Var);
                }
                li0Var.e = j7;
                li0Var.g = j8;
                li0Var.h = li0.a(li0Var.b, li0Var.d, j7, li0Var.f, j8, li0Var.c);
            }
        }
    }

    public final void d(long j) {
        li0 li0Var = this.c;
        if (li0Var == null || li0Var.a != j) {
            ki0 ki0Var = this.a;
            this.c = new li0(j, ki0Var.a.c(j), ki0Var.c, ki0Var.d, ki0Var.e, ki0Var.f);
        }
    }
}
