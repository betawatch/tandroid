// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class wm4 {
    public final ij0 a;
    public final mj0 b;
    public jj0 c;
    public final int d;

    public wm4(kj0 kj0Var, mj0 mj0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = mj0Var;
        this.d = i;
        this.a = new ij0(kj0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(bd3 bd3Var, long j, t21 t21Var) {
        if (j == bd3Var.d) {
            return 0;
        }
        t21Var.a = j;
        return 1;
    }

    public final int a(bd3 bd3Var, t21 t21Var) {
        boolean z;
        while (true) {
            jj0 jj0Var = this.c;
            jj0Var.getClass();
            long j = jj0Var.f;
            long j2 = jj0Var.g;
            long j3 = jj0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            mj0 mj0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                mj0Var.d();
                return c(bd3Var, j, t21Var);
            }
            long j6 = j3 - bd3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                bd3Var.l((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(bd3Var, j3, t21Var);
            }
            bd3Var.f = 0;
            lj0 b = mj0Var.b(bd3Var, jj0Var.b);
            int i = b.a;
            long j7 = b.b;
            long j8 = b.c;
            if (i == -3) {
                this.c = null;
                mj0Var.d();
                return c(bd3Var, j3, t21Var);
            }
            if (i == -2) {
                jj0Var.d = j7;
                jj0Var.f = j8;
                jj0Var.h = jj0.a(jj0Var.b, j7, jj0Var.e, j8, jj0Var.g, jj0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        knb.g("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - bd3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        bd3Var.l((int) j9, false);
                    }
                    this.c = null;
                    mj0Var.d();
                    return c(bd3Var, j8, t21Var);
                }
                jj0Var.e = j7;
                jj0Var.g = j8;
                jj0Var.h = jj0.a(jj0Var.b, jj0Var.d, j7, jj0Var.f, j8, jj0Var.c);
            }
        }
    }

    public final void d(long j) {
        jj0 jj0Var = this.c;
        if (jj0Var == null || jj0Var.a != j) {
            ij0 ij0Var = this.a;
            this.c = new jj0(j, ij0Var.a.d(j), ij0Var.c, ij0Var.d, ij0Var.e, ij0Var.f);
        }
    }
}
