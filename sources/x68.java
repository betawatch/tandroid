// default package

import java.io.EOFException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x68 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[v28.d4];
    public final yd8 g = new yd8(v28.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(vg3 vg3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        yd8 yd8Var = this.g;
        yd8Var.K(27);
        try {
            z2 = vg3Var.h(yd8Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && yd8Var.C() == 1332176723) {
            if (yd8Var.A() == 0) {
                this.a = yd8Var.A();
                this.b = yd8Var.p();
                yd8Var.r();
                yd8Var.r();
                yd8Var.r();
                ?? A = yd8Var.A();
                this.c = A;
                this.d = A + 27;
                yd8Var.K(A);
                try {
                    z3 = vg3Var.h(yd8Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = yd8Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw be8.d("unsupported bit stream revision");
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
    
        if (r9.g(1) != (-1)) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(vg3 vg3Var, long j) {
        boolean z;
        tjf.f(vg3Var.d == vg3Var.m());
        yd8 yd8Var = this.g;
        yd8Var.K(4);
        while (true) {
            if (j != -1 && vg3Var.d + 4 >= j) {
                break;
            }
            try {
                z = vg3Var.h(yd8Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            yd8Var.N(0);
            if (yd8Var.C() == 1332176723) {
                vg3Var.f = 0;
                return true;
            }
            vg3Var.i(1, false);
        }
    }
}
