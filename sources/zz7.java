// default package

import java.io.EOFException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zz7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[yv7.d4];
    public final z68 g = new z68(yv7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(sd3 sd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        z68 z68Var = this.g;
        z68Var.K(27);
        try {
            z2 = sd3Var.i(z68Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && z68Var.C() == 1332176723) {
            if (z68Var.A() == 0) {
                this.a = z68Var.A();
                this.b = z68Var.p();
                z68Var.r();
                z68Var.r();
                z68Var.r();
                ?? A = z68Var.A();
                this.c = A;
                this.d = A + 27;
                z68Var.K(A);
                try {
                    z3 = sd3Var.i(z68Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = z68Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw c78.d("unsupported bit stream revision");
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        if (r10 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        if (r9.d >= r10) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r9.f(1) != (-1)) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(sd3 sd3Var, long j) {
        boolean z;
        evh.f(sd3Var.d == sd3Var.l());
        z68 z68Var = this.g;
        z68Var.K(4);
        while (true) {
            if (j != -1 && sd3Var.d + 4 >= j) {
                break;
            }
            try {
                z = sd3Var.i(z68Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            z68Var.N(0);
            if (z68Var.C() == 1332176723) {
                sd3Var.f = 0;
                return true;
            }
            sd3Var.h(1, false);
        }
    }
}
