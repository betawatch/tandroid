// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yz8 implements n84 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public zk4 i;
    public p84 j;
    public boolean k;
    public final kvb a = new kvb(0);
    public final b08 c = new b08(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final wz8 d = new wz8((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // n84
    public final int b(o84 o84Var, w11 w11Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        jv3 jv3Var;
        wz8 wz8Var = this.d;
        kvb kvbVar = wz8Var.b;
        this.j.getClass();
        long j3 = ((lb3) o84Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !wz8Var.d) {
            b08 b08Var = wz8Var.c;
            if (!wz8Var.f) {
                lb3 lb3Var = (lb3) o84Var;
                long j5 = lb3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (lb3Var.d != j6) {
                    w11Var.a = j6;
                    return 1;
                }
                b08Var.K(min);
                lb3Var.f = 0;
                lb3Var.d(b08Var.a, 0, min, false);
                int i = b08Var.b;
                int i2 = b08Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (wz8.b(i2, b08Var.a) == 442) {
                        b08Var.N(i2 + 4);
                        long c = wz8.c(b08Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                wz8Var.h = j4;
                wz8Var.f = true;
                return 0;
            }
            if (wz8Var.h == -9223372036854775807L) {
                wz8Var.a((lb3) o84Var);
                return 0;
            }
            if (wz8Var.e) {
                long j7 = wz8Var.g;
                if (j7 == -9223372036854775807L) {
                    wz8Var.a((lb3) o84Var);
                    return 0;
                }
                wz8Var.i = kvbVar.c(wz8Var.h) - kvbVar.b(j7);
                wz8Var.a((lb3) o84Var);
                return 0;
            }
            lb3 lb3Var2 = (lb3) o84Var;
            int min2 = (int) Math.min(20000L, lb3Var2.c);
            if (lb3Var2.d != 0) {
                w11Var.a = 0L;
                return 1;
            }
            b08Var.K(min2);
            lb3Var2.f = 0;
            lb3Var2.d(b08Var.a, 0, min2, false);
            int i3 = b08Var.b;
            int i4 = b08Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (wz8.b(i3, b08Var.a) == 442) {
                    b08Var.N(i3 + 4);
                    long c2 = wz8.c(b08Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            wz8Var.g = j4;
            wz8Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = wz8Var.i;
            if (j8 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                zk4 zk4Var = new zk4(new pde(), new vn4(kvbVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = zk4Var;
                this.j.m0(zk4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.m0(new qc0(j8));
            }
        }
        zk4 zk4Var2 = this.i;
        if (zk4Var2 != null && zk4Var2.c != null) {
            return zk4Var2.a((lb3) o84Var, w11Var);
        }
        lb3 lb3Var3 = (lb3) o84Var;
        lb3Var3.f = r2;
        long e = j3 != -1 ? j3 - lb3Var3.e() : -1L;
        if (e != -1 && e < 4) {
            g();
            return -1;
        }
        b08 b08Var2 = this.c;
        if (!lb3Var3.d(b08Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        b08Var2.N(r2);
        int m = b08Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            lb3Var3.d(b08Var2.a, r2, 10, r2);
            b08Var2.N(9);
            lb3Var3.m((b08Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            lb3Var3.d(b08Var2.a, r2, 2, r2);
            b08Var2.N(r2);
            lb3Var3.m(b08Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            lb3Var3.m(r3, r2);
            return r2;
        }
        int i5 = m & ep7.d4;
        SparseArray sparseArray = this.b;
        xz8 xz8Var = (xz8) sparseArray.get(i5);
        if (!this.e) {
            if (xz8Var == null) {
                if (i5 == 189) {
                    jv3Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = lb3Var3.d;
                } else if ((m & ep7.A3) == 192) {
                    jv3Var = new lj7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = lb3Var3.d;
                } else if ((m & ep7.O3) == 224) {
                    jv3Var = new xe5(null, "video/mp2p");
                    this.g = r3;
                    this.h = lb3Var3.d;
                } else {
                    jv3Var = null;
                }
                if (jv3Var != null) {
                    jv3Var.h(this.j, new b9c(i5, 256));
                    xz8Var = new xz8(jv3Var, this.a);
                    sparseArray.put(i5, xz8Var);
                }
            }
            if (lb3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.D();
            }
        }
        lb3Var3.d(b08Var2.a, r2, 2, r2);
        b08Var2.N(r2);
        int H = b08Var2.H() + 6;
        if (xz8Var == null) {
            lb3Var3.m(H, r2);
            return r2;
        }
        b08Var2.K(H);
        lb3Var3.c(b08Var2.a, r2, H, r2);
        b08Var2.N(6);
        jv3 jv3Var2 = xz8Var.a;
        be1 be1Var = xz8Var.c;
        b08Var2.k(r2, 3, be1Var.b);
        be1Var.l(r2);
        be1Var.n(8);
        xz8Var.d = be1Var.e();
        xz8Var.e = be1Var.e();
        be1Var.n(6);
        b08Var2.k(r2, be1Var.f(8), be1Var.b);
        be1Var.l(r2);
        kvb kvbVar2 = xz8Var.b;
        if (xz8Var.d) {
            be1Var.n(4);
            be1Var.n(r3);
            be1Var.n(r3);
            long f = (be1Var.f(3) << 30) | (be1Var.f(15) << 15) | be1Var.f(15);
            be1Var.n(r3);
            if (!xz8Var.f && xz8Var.e) {
                be1Var.n(4);
                be1Var.n(r3);
                be1Var.n(r3);
                be1Var.n(r3);
                kvbVar2.b((be1Var.f(3) << 30) | (be1Var.f(15) << 15) | be1Var.f(15));
                xz8Var.f = r3;
            }
            j2 = kvbVar2.b(f);
        } else {
            j2 = j;
        }
        jv3Var2.g(4, j2);
        jv3Var2.b(b08Var2);
        jv3Var2.e();
        b08Var2.M(b08Var2.a.length);
        return r2;
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        byte[] bArr = new byte[14];
        lb3 lb3Var = (lb3) o84Var;
        lb3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            lb3Var.a(bArr[13] & 7, false);
            lb3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // n84
    public final void d(long j, long j2) {
        kvb kvbVar = this.a;
        boolean z = kvbVar.e() == -9223372036854775807L;
        if (!z) {
            long d = kvbVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            kvbVar.g(j2);
        }
        zk4 zk4Var = this.i;
        if (zk4Var != null) {
            zk4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            xz8 xz8Var = (xz8) sparseArray.valueAt(i);
            xz8Var.f = false;
            xz8Var.a.d();
            i++;
        }
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.j = p84Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((xz8) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
