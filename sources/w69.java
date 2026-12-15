// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class w69 implements bb4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public ao4 i;
    public db4 j;
    public boolean k;
    public final c3c a = new c3c(0);
    public final s68 c = new s68(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final u69 d = new u69((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // bb4
    public final int b(cb4 cb4Var, e31 e31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        by3 by3Var;
        u69 u69Var = this.d;
        c3c c3cVar = u69Var.b;
        this.j.getClass();
        long j3 = ((yd3) cb4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !u69Var.d) {
            s68 s68Var = u69Var.c;
            if (!u69Var.f) {
                yd3 yd3Var = (yd3) cb4Var;
                long j5 = yd3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (yd3Var.d != j6) {
                    e31Var.a = j6;
                    return 1;
                }
                s68Var.K(min);
                yd3Var.f = 0;
                yd3Var.f(s68Var.a, 0, min, false);
                int i = s68Var.b;
                int i2 = s68Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (u69.b(i2, s68Var.a) == 442) {
                        s68Var.N(i2 + 4);
                        long c = u69.c(s68Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                u69Var.h = j4;
                u69Var.f = true;
                return 0;
            }
            if (u69Var.h == -9223372036854775807L) {
                u69Var.a((yd3) cb4Var);
                return 0;
            }
            if (u69Var.e) {
                long j7 = u69Var.g;
                if (j7 == -9223372036854775807L) {
                    u69Var.a((yd3) cb4Var);
                    return 0;
                }
                u69Var.i = c3cVar.c(u69Var.h) - c3cVar.b(j7);
                u69Var.a((yd3) cb4Var);
                return 0;
            }
            yd3 yd3Var2 = (yd3) cb4Var;
            int min2 = (int) Math.min(20000L, yd3Var2.c);
            if (yd3Var2.d != 0) {
                e31Var.a = 0L;
                return 1;
            }
            s68Var.K(min2);
            yd3Var2.f = 0;
            yd3Var2.f(s68Var.a, 0, min2, false);
            int i3 = s68Var.b;
            int i4 = s68Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (u69.b(i3, s68Var.a) == 442) {
                    s68Var.N(i3 + 4);
                    long c2 = u69.c(s68Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            u69Var.g = j4;
            u69Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = u69Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                ao4 ao4Var = new ao4(new ule(), new xt4(c3cVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = ao4Var;
                this.j.w0(ao4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.w0(new zd0(j8));
            }
        }
        ao4 ao4Var2 = this.i;
        if (ao4Var2 != null && ao4Var2.c != null) {
            return ao4Var2.a((yd3) cb4Var, e31Var);
        }
        yd3 yd3Var3 = (yd3) cb4Var;
        yd3Var3.f = r2;
        long g = j3 != -1 ? j3 - yd3Var3.g() : -1L;
        if (g != -1 && g < 4) {
            g();
            return -1;
        }
        s68 s68Var2 = this.c;
        if (!yd3Var3.f(s68Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        s68Var2.N(r2);
        int m = s68Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            yd3Var3.f(s68Var2.a, r2, 10, r2);
            s68Var2.N(9);
            yd3Var3.l((s68Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            yd3Var3.f(s68Var2.a, r2, 2, r2);
            s68Var2.N(r2);
            yd3Var3.l(s68Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            yd3Var3.l(r3, r2);
            return r2;
        }
        int i5 = m & rv7.d4;
        SparseArray sparseArray = this.b;
        v69 v69Var = (v69) sparseArray.get(i5);
        if (!this.e) {
            if (v69Var == null) {
                if (i5 == 189) {
                    by3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = yd3Var3.d;
                } else if ((m & rv7.A3) == 192) {
                    by3Var = new oo7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = yd3Var3.d;
                } else if ((m & rv7.O3) == 224) {
                    by3Var = new ik5(null, "video/mp2p");
                    this.g = r3;
                    this.h = yd3Var3.d;
                } else {
                    by3Var = null;
                }
                if (by3Var != null) {
                    by3Var.h(this.j, new tgc(i5, 256));
                    v69Var = new v69(by3Var, this.a);
                    sparseArray.put(i5, v69Var);
                }
            }
            if (yd3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.C();
            }
        }
        yd3Var3.f(s68Var2.a, r2, 2, r2);
        s68Var2.N(r2);
        int H = s68Var2.H() + 6;
        if (v69Var == null) {
            yd3Var3.l(H, r2);
            return r2;
        }
        s68Var2.K(H);
        yd3Var3.d(s68Var2.a, r2, H, r2);
        s68Var2.N(6);
        by3 by3Var2 = v69Var.a;
        nf1 nf1Var = v69Var.c;
        s68Var2.k(r2, 3, nf1Var.b);
        nf1Var.l(r2);
        nf1Var.n(8);
        v69Var.d = nf1Var.e();
        v69Var.e = nf1Var.e();
        nf1Var.n(6);
        s68Var2.k(r2, nf1Var.f(8), nf1Var.b);
        nf1Var.l(r2);
        c3c c3cVar2 = v69Var.b;
        if (v69Var.d) {
            nf1Var.n(4);
            nf1Var.n(r3);
            nf1Var.n(r3);
            long f = (nf1Var.f(3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15);
            nf1Var.n(r3);
            if (!v69Var.f && v69Var.e) {
                nf1Var.n(4);
                nf1Var.n(r3);
                nf1Var.n(r3);
                nf1Var.n(r3);
                c3cVar2.b((nf1Var.f(3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15));
                v69Var.f = r3;
            }
            j2 = c3cVar2.b(f);
        } else {
            j2 = j;
        }
        by3Var2.g(4, j2);
        by3Var2.b(s68Var2);
        by3Var2.e();
        s68Var2.M(s68Var2.a.length);
        return r2;
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        byte[] bArr = new byte[14];
        yd3 yd3Var = (yd3) cb4Var;
        yd3Var.f(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            yd3Var.a(bArr[13] & 7, false);
            yd3Var.f(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // bb4
    public final void d(long j, long j2) {
        c3c c3cVar = this.a;
        boolean z = c3cVar.e() == -9223372036854775807L;
        if (!z) {
            long d = c3cVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            c3cVar.g(j2);
        }
        ao4 ao4Var = this.i;
        if (ao4Var != null) {
            ao4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            v69 v69Var = (v69) sparseArray.valueAt(i);
            v69Var.f = false;
            v69Var.a.d();
            i++;
        }
    }

    @Override // bb4
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        this.j = db4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((v69) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // bb4
    public final bb4 a() {
        return this;
    }

    @Override // bb4
    public final void release() {
    }
}
