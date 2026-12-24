// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zs4 {
    public final fl0 a;
    public final jl0 b;
    public gl0 c;
    public final int d;

    public zs4(hl0 hl0Var, jl0 jl0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = jl0Var;
        this.d = i;
        this.a = new fl0(hl0Var, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(xg3 xg3Var, long j, w41 w41Var) {
        if (j == xg3Var.d) {
            return 0;
        }
        w41Var.a = j;
        return 1;
    }

    public final int a(xg3 xg3Var, w41 w41Var) {
        boolean z;
        while (true) {
            gl0 gl0Var = this.c;
            gl0Var.getClass();
            long j = gl0Var.f;
            long j2 = gl0Var.g;
            long j3 = gl0Var.h;
            long j4 = j2 - j;
            long j5 = this.d;
            jl0 jl0Var = this.b;
            if (j4 <= j5) {
                this.c = null;
                jl0Var.c();
                return c(xg3Var, j, w41Var);
            }
            long j6 = j3 - xg3Var.d;
            if (j6 < 0 || j6 > 262144) {
                z = false;
            } else {
                xg3Var.i((int) j6, false);
                z = true;
            }
            if (!z) {
                return c(xg3Var, j3, w41Var);
            }
            xg3Var.f = 0;
            il0 b = jl0Var.b(xg3Var, gl0Var.b);
            int i = b.a;
            long j7 = b.b;
            long j8 = b.c;
            if (i == -3) {
                this.c = null;
                jl0Var.c();
                return c(xg3Var, j3, w41Var);
            }
            if (i == -2) {
                gl0Var.d = j7;
                gl0Var.f = j8;
                gl0Var.h = gl0.a(gl0Var.b, j7, gl0Var.e, j8, gl0Var.g, gl0Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        w5c.h("Invalid case");
                        return 0;
                    }
                    long j9 = j8 - xg3Var.d;
                    if (j9 >= 0 && j9 <= 262144) {
                        xg3Var.i((int) j9, false);
                    }
                    this.c = null;
                    jl0Var.c();
                    return c(xg3Var, j8, w41Var);
                }
                gl0Var.e = j7;
                gl0Var.g = j8;
                gl0Var.h = gl0.a(gl0Var.b, gl0Var.d, j7, gl0Var.f, j8, gl0Var.c);
            }
        }
    }

    public final void d(long j) {
        gl0 gl0Var = this.c;
        if (gl0Var == null || gl0Var.a != j) {
            fl0 fl0Var = this.a;
            this.c = new gl0(j, fl0Var.a.c(j), fl0Var.c, fl0Var.d, fl0Var.e, fl0Var.f);
        }
    }
}
