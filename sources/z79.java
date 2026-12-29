// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z79 implements xb4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public wo4 i;
    public zb4 j;
    public boolean k;
    public final bre a = new bre(0);
    public final r88 c = new r88(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final x79 d = new x79((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // xb4
    public final int b(yb4 yb4Var, p31 p31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        zy3 zy3Var;
        x79 x79Var = this.d;
        bre breVar = x79Var.b;
        this.j.getClass();
        long j3 = ((td3) yb4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !x79Var.d) {
            r88 r88Var = x79Var.c;
            if (!x79Var.f) {
                td3 td3Var = (td3) yb4Var;
                long j5 = td3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (td3Var.d != j6) {
                    p31Var.a = j6;
                    return 1;
                }
                r88Var.K(min);
                td3Var.f = 0;
                td3Var.i(r88Var.a, 0, min, false);
                int i = r88Var.b;
                int i2 = r88Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (x79.b(i2, r88Var.a) == 442) {
                        r88Var.N(i2 + 4);
                        long c = x79.c(r88Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                x79Var.h = j4;
                x79Var.f = true;
                return 0;
            }
            if (x79Var.h == -9223372036854775807L) {
                x79Var.a((td3) yb4Var);
                return 0;
            }
            if (x79Var.e) {
                long j7 = x79Var.g;
                if (j7 == -9223372036854775807L) {
                    x79Var.a((td3) yb4Var);
                    return 0;
                }
                x79Var.i = breVar.c(x79Var.h) - breVar.b(j7);
                x79Var.a((td3) yb4Var);
                return 0;
            }
            td3 td3Var2 = (td3) yb4Var;
            int min2 = (int) Math.min(20000L, td3Var2.c);
            if (td3Var2.d != 0) {
                p31Var.a = 0L;
                return 1;
            }
            r88Var.K(min2);
            td3Var2.f = 0;
            td3Var2.i(r88Var.a, 0, min2, false);
            int i3 = r88Var.b;
            int i4 = r88Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (x79.b(i3, r88Var.a) == 442) {
                    r88Var.N(i3 + 4);
                    long c2 = x79.c(r88Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            x79Var.g = j4;
            x79Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = x79Var.i;
            if (j8 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                wo4 wo4Var = new wo4(new yji((byte) 14), new kf4(breVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = wo4Var;
                this.j.h1(wo4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.h1(new pe0(j8));
            }
        }
        wo4 wo4Var2 = this.i;
        if (wo4Var2 != null && wo4Var2.c != null) {
            return wo4Var2.a((td3) yb4Var, p31Var);
        }
        td3 td3Var3 = (td3) yb4Var;
        td3Var3.f = r2;
        long l = j3 != -1 ? j3 - td3Var3.l() : -1L;
        if (l != -1 && l < 4) {
            g();
            return -1;
        }
        r88 r88Var2 = this.c;
        if (!td3Var3.i(r88Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        r88Var2.N(r2);
        int m = r88Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            td3Var3.i(r88Var2.a, r2, 10, r2);
            r88Var2.N(9);
            td3Var3.h((r88Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            td3Var3.i(r88Var2.a, r2, 2, r2);
            r88Var2.N(r2);
            td3Var3.h(r88Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            td3Var3.h(r3, r2);
            return r2;
        }
        int i5 = m & ex7.d4;
        SparseArray sparseArray = this.b;
        y79 y79Var = (y79) sparseArray.get(i5);
        if (!this.e) {
            if (y79Var == null) {
                if (i5 == 189) {
                    zy3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = td3Var3.d;
                } else if ((m & ex7.A3) == 192) {
                    zy3Var = new vp7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = td3Var3.d;
                } else if ((m & 240) == 224) {
                    zy3Var = new pk5(null, "video/mp2p");
                    this.g = r3;
                    this.h = td3Var3.d;
                } else {
                    zy3Var = null;
                }
                if (zy3Var != null) {
                    zy3Var.k(this.j, new g5f(i5, 256));
                    y79Var = new y79(zy3Var, this.a);
                    sparseArray.put(i5, y79Var);
                }
            }
            if (td3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.z0();
            }
        }
        td3Var3.i(r88Var2.a, r2, 2, r2);
        r88Var2.N(r2);
        int H = r88Var2.H() + 6;
        if (y79Var == null) {
            td3Var3.h(H, r2);
            return r2;
        }
        r88Var2.K(H);
        td3Var3.g(r88Var2.a, r2, H, r2);
        r88Var2.N(6);
        zy3 zy3Var2 = y79Var.a;
        pf1 pf1Var = y79Var.c;
        r88Var2.k(r2, 3, pf1Var.b);
        pf1Var.l(r2);
        pf1Var.n(8);
        y79Var.d = pf1Var.e();
        y79Var.e = pf1Var.e();
        pf1Var.n(6);
        r88Var2.k(r2, pf1Var.f(8), pf1Var.b);
        pf1Var.l(r2);
        bre breVar2 = y79Var.b;
        if (y79Var.d) {
            pf1Var.n(4);
            pf1Var.n(r3);
            pf1Var.n(r3);
            long f = (pf1Var.f(3) << 30) | (pf1Var.f(15) << 15) | pf1Var.f(15);
            pf1Var.n(r3);
            if (!y79Var.f && y79Var.e) {
                pf1Var.n(4);
                pf1Var.n(r3);
                pf1Var.n(r3);
                pf1Var.n(r3);
                breVar2.b((pf1Var.f(3) << 30) | (pf1Var.f(15) << 15) | pf1Var.f(15));
                y79Var.f = r3;
            }
            j2 = breVar2.b(f);
        } else {
            j2 = j;
        }
        zy3Var2.j(4, j2);
        zy3Var2.e(r88Var2);
        zy3Var2.h();
        r88Var2.M(r88Var2.a.length);
        return r2;
    }

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        byte[] bArr = new byte[14];
        td3 td3Var = (td3) yb4Var;
        td3Var.i(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            td3Var.a(bArr[13] & 7, false);
            td3Var.i(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // xb4
    public final void d(long j, long j2) {
        bre breVar = this.a;
        boolean z = breVar.e() == -9223372036854775807L;
        if (!z) {
            long d = breVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            breVar.g(j2);
        }
        wo4 wo4Var = this.i;
        if (wo4Var != null) {
            wo4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            y79 y79Var = (y79) sparseArray.valueAt(i);
            y79Var.f = false;
            y79Var.a.g();
            i++;
        }
    }

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        this.j = zb4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((y79) sparseArray.valueAt(i)).a.i();
            i++;
        }
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }
}
