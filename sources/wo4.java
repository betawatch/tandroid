// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wo4 {
    public final ik0 a;
    public final mk0 b;
    public jk0 c;
    public final int d;

    public wo4(kk0 kk0Var, mk0 mk0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = mk0Var;
        this.d = i;
        this.a = new ik0(kk0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(td3 td3Var, long j, p31 p31Var) {
        if (j == td3Var.d) {
            return 0;
        }
        p31Var.a = j;
        return 1;
    }

    public final int a(td3 td3Var, p31 p31Var) {
        boolean z;
        while (true) {
            jk0 jk0Var = this.c;
            jk0Var.getClass();
            long j = jk0Var.f;
            long j2 = jk0Var.g;
            long j3 = jk0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            mk0 mk0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                mk0Var.p();
                return c(td3Var, j, p31Var);
            }
            long j6 = j3 - td3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                td3Var.h((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(td3Var, j3, p31Var);
            }
            td3Var.f = 0;
            lk0 a = mk0Var.a(td3Var, jk0Var.b);
            int i = a.a;
            long j7 = a.b;
            long j8 = a.c;
            if (i == -3) {
                this.c = null;
                mk0Var.p();
                return c(td3Var, j3, p31Var);
            }
            if (i == -2) {
                jk0Var.d = j7;
                jk0Var.f = j8;
                jk0Var.h = jk0.a(jk0Var.b, j7, jk0Var.e, j8, jk0Var.g, jk0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        rfe.b("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - td3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        td3Var.h((int) j9, false);
                    }
                    this.c = null;
                    mk0Var.p();
                    return c(td3Var, j8, p31Var);
                }
                jk0Var.e = j7;
                jk0Var.g = j8;
                jk0Var.h = jk0.a(jk0Var.b, jk0Var.d, j7, jk0Var.f, j8, jk0Var.c);
            }
        }
    }

    public final void d(long j) {
        jk0 jk0Var = this.c;
        if (jk0Var == null || jk0Var.a != j) {
            ik0 ik0Var = this.a;
            this.c = new jk0(j, ik0Var.a.g(j), ik0Var.c, ik0Var.d, ik0Var.e, ik0Var.f);
        }
    }
}
