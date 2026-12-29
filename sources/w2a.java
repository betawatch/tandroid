// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class w2a implements e0f {
    public boolean C;
    public et4 D;
    public et4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final r2a a;
    public final fv3 d;
    public final cv3 e;
    public v2a f;
    public et4 g;
    public zu3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final if1 b = new if1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public d0f[] o = new d0f[1000];
    public final wq c = new wq(new yu9((byte) 23));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public w2a(cl2 cl2Var, fv3 fv3Var, cv3 cv3Var) {
        this.d = fv3Var;
        this.e = cv3Var;
        this.a = new r2a(cl2Var);
    }

    public final synchronized boolean A(boolean z) {
        et4 et4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((u2a) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((et4Var = this.E) == null || et4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        zu3 zu3Var = this.h;
        if (zu3Var == null || zu3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        zu3 zu3Var = this.h;
        if (zu3Var == null || zu3Var.e() != 1) {
            return;
        }
        yu3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(et4 et4Var, ey3 ey3Var) {
        xu3 xu3Var;
        boolean z;
        et4 et4Var2;
        et4 et4Var3 = this.g;
        if (et4Var3 == null) {
            z = true;
            xu3Var = null;
        } else {
            xu3Var = et4Var3.x;
            z = false;
        }
        this.g = et4Var;
        xu3 xu3Var2 = et4Var.x;
        fv3 fv3Var = this.d;
        if (fv3Var != null) {
            int v = fv3Var.v(et4Var);
            dt4 a = et4Var.a();
            a.W = v;
            et4Var2 = new et4(a);
        } else {
            et4Var2 = et4Var;
        }
        ey3Var.c = et4Var2;
        ey3Var.b = this.h;
        if (fv3Var != null) {
            if (z || !Objects.equals(xu3Var, xu3Var2)) {
                zu3 zu3Var = this.h;
                cv3 cv3Var = this.e;
                zu3 b = fv3Var.b(cv3Var, et4Var);
                this.h = b;
                ey3Var.b = b;
                if (zu3Var != null) {
                    zu3Var.c(cv3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(ey3 ey3Var, xb3 xb3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        if1 if1Var = this.b;
        synchronized (this) {
            xb3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    et4 et4Var = ((u2a) this.c.l(v)).a;
                    if (z2 || et4Var != this.g) {
                        D(et4Var, ey3Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            xb3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                xb3Var.addFlag(TLObject.FLAG_29);
                            }
                            xb3Var.e = this.n[w];
                            if1Var.a = this.l[w];
                            if1Var.b = this.k[w];
                            if1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            xb3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                xb3Var.setFlags(4);
                xb3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                et4 et4Var2 = this.E;
                if (et4Var2 == null || (!z2 && et4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(et4Var2, ey3Var);
                }
            }
        }
        if (i2 == -4 && !xb3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                r2a r2aVar = this.a;
                if1 if1Var2 = this.b;
                if (z4) {
                    r2a.f(r2aVar.e, xb3Var, if1Var2, r2aVar.c);
                } else {
                    r2aVar.e = r2a.f(r2aVar.e, xb3Var, if1Var2, r2aVar.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        r2a r2aVar = this.a;
        j01 j01Var = r2aVar.d;
        if (((tk) j01Var.c) != null) {
            cl2 cl2Var = r2aVar.a;
            synchronized (cl2Var) {
                ((we3) cl2Var.d).c.z(j01Var);
                j01 j01Var2 = j01Var;
                while (j01Var2 != null) {
                    tk tkVar = (tk) j01Var2.c;
                    tkVar.getClass();
                    cl2Var.G(tkVar);
                    j01Var2 = (j01) j01Var2.d;
                    if (j01Var2 == null || ((tk) j01Var2.c) == null) {
                        j01Var2 = null;
                    }
                }
            }
            j01Var.c = null;
            j01Var.d = null;
        }
        j01 j01Var3 = r2aVar.d;
        int i = r2aVar.b;
        wyh.q(((tk) j01Var3.c) == null);
        j01Var3.a = 0L;
        j01Var3.b = i;
        j01 j01Var4 = r2aVar.d;
        r2aVar.e = j01Var4;
        r2aVar.f = j01Var4;
        r2aVar.g = 0L;
        r2aVar.a.J();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = -1;
        this.y = -1;
        this.A = true;
        this.t = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.z = false;
        wq wqVar = this.c;
        SparseArray sparseArray = (SparseArray) wqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((yu9) wqVar.d).accept(sparseArray.valueAt(i2));
        }
        wqVar.b = -1;
        sparseArray.clear();
        if (z) {
            this.D = null;
            this.E = null;
            this.B = true;
            this.G = true;
        }
    }

    public final synchronized void H() {
        this.s = 0;
        r2a r2aVar = this.a;
        r2aVar.e = r2aVar.d;
    }

    public final synchronized boolean I(int i) {
        H();
        int i2 = this.q;
        if (i < i2 || i > this.p + i2) {
            return false;
        }
        int i3 = this.x;
        if (i3 != -1 && i >= i3) {
            return false;
        }
        int i4 = this.y;
        if (i4 != -1 && i >= i4) {
            return false;
        }
        this.t = Long.MIN_VALUE;
        this.s = i - i2;
        return true;
    }

    public final synchronized boolean J(long j, boolean z) {
        w2a w2aVar;
        Throwable th;
        int w;
        long j2;
        w2a w2aVar2;
        long j3;
        int p;
        try {
            try {
                H();
                w = w(this.s);
                long j4 = this.u;
                j2 = this.w;
                if (j4 != Long.MIN_VALUE) {
                    try {
                        j2 = Math.min(j2, j4);
                    } catch (Throwable th2) {
                        th = th2;
                        w2aVar = this;
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
            try {
                int i = this.s;
                int i2 = this.p;
                if ((i != i2) && j >= this.n[w] && (j <= j2 || z)) {
                    if (this.G) {
                        int i3 = i2 - i;
                        int i4 = 0;
                        while (true) {
                            if (i4 < i3) {
                                if (this.n[w] >= j) {
                                    i3 = i4;
                                    break;
                                }
                                w++;
                                if (w == this.i) {
                                    w = 0;
                                }
                                i4++;
                            } else if (!z) {
                                i3 = -1;
                            }
                        }
                        int i5 = i3;
                        w2aVar2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        w2aVar2 = this;
                        j3 = j;
                        p = w2aVar2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    w2aVar2.t = j3;
                    w2aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                w2aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            w2aVar = this;
            th = th;
            throw th;
        }
        return false;
    }

    public final synchronized void K(long j) {
        if (j == this.u) {
            return;
        }
        this.u = j;
        this.x = -1;
        this.y = -1;
        if (j != Long.MIN_VALUE && j <= this.w) {
            for (int i = 0; i < this.p; i++) {
                int w = w(i);
                M(this.q + i, this.m[w], this.n[w]);
                if (this.x != -1) {
                    break;
                }
            }
        }
    }

    public final synchronized void L(int i) {
        boolean z;
        if (i >= 0) {
            if (this.s + i <= this.p) {
                z = true;
                wyh.f(z);
                this.s += i;
            }
        }
        z = false;
        wyh.f(z);
        this.s += i;
    }

    public final void M(int i, int i2, long j) {
        int i3;
        long j2 = this.u;
        if (j2 == Long.MIN_VALUE || this.x != -1) {
            return;
        }
        if (j < j2) {
            this.y = -1;
            return;
        }
        int i4 = this.y;
        if (i4 == -1) {
            this.y = i;
            i4 = i;
        }
        int i5 = (i - i4) + 1;
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & TLObject.FLAG_29) != 0;
        et4 et4Var = this.E;
        if (et4Var == null || (i3 = et4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // e0f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, d0f d0fVar) {
        int i4;
        if (this.C) {
            et4 et4Var = this.D;
            et4Var.getClass();
            g(et4Var);
        }
        int i5 = i & 1;
        boolean z = i5 != 0;
        if (this.A) {
            if (!z) {
                return;
            } else {
                this.A = false;
            }
        }
        long j2 = this.I + j;
        if (this.G) {
            if (j2 < this.t) {
                return;
            }
            if (i5 == 0) {
                if (!this.H) {
                    tgg.g("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
                    this.H = true;
                }
                i4 = i | 1;
                if (this.J) {
                    if (!z) {
                        return;
                    }
                    synchronized (this) {
                        if (this.p == 0) {
                            r3 = j2 > this.v;
                        } else if (t() >= j2) {
                            r3 = false;
                        } else {
                            n(this.q + i(j2));
                        }
                    }
                    if (!r3) {
                        return;
                    } else {
                        this.J = false;
                    }
                }
                h(j2, i4, (this.a.g - i2) - i3, i2, d0fVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, d0fVar);
    }

    @Override // e0f
    public final void b(r88 r88Var, int i, int i2) {
        while (i > 0) {
            r2a r2aVar = this.a;
            int c = r2aVar.c(i);
            j01 j01Var = r2aVar.f;
            tk tkVar = (tk) j01Var.c;
            r88Var.k(((int) (r2aVar.g - j01Var.a)) + tkVar.b, c, tkVar.a);
            i -= c;
            long j = r2aVar.g + c;
            r2aVar.g = j;
            j01 j01Var2 = r2aVar.f;
            if (j == j01Var2.b) {
                r2aVar.f = (j01) j01Var2.d;
            }
        }
    }

    @Override // e0f
    public final int c(a93 a93Var, int i, boolean z) {
        r2a r2aVar = this.a;
        int c = r2aVar.c(i);
        j01 j01Var = r2aVar.f;
        tk tkVar = (tk) j01Var.c;
        int read = a93Var.read(tkVar.a, ((int) (r2aVar.g - j01Var.a)) + tkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = r2aVar.g + read;
        r2aVar.g = j;
        j01 j01Var2 = r2aVar.f;
        if (j == j01Var2.b) {
            r2aVar.f = (j01) j01Var2.d;
        }
        return read;
    }

    @Override // e0f
    public final /* synthetic */ void e(int i, r88 r88Var) {
        mob.f(this, r88Var, i);
    }

    @Override // e0f
    public final int f(a93 a93Var, int i, boolean z) {
        return c(a93Var, i, z);
    }

    @Override // e0f
    public final void g(et4 et4Var) {
        et4 q = q(et4Var);
        boolean z = false;
        this.C = false;
        this.D = et4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((u2a) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((u2a) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (xn7.h(str) != 1 && xn7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (xn7.h(str2) != 1 && xn7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        v2a v2aVar = this.f;
        if (v2aVar == null || !z) {
            return;
        }
        v2aVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((u2a) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, d0f d0fVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            wyh.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = d0fVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        et4 et4Var = this.E;
        et4Var.getClass();
        fv3 fv3Var = this.d;
        ev3 d = fv3Var != null ? fv3Var.d(this.e, et4Var) : ev3.t;
        wq wqVar = this.c;
        int z = z();
        u2a u2aVar = new u2a(et4Var, d);
        SparseArray sparseArray2 = (SparseArray) wqVar.c;
        if (wqVar.b == -1) {
            wyh.q(sparseArray2.size() == 0);
            wqVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            wyh.f(z >= keyAt);
            if (keyAt == z) {
                ((yu9) wqVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, u2aVar);
        int i4 = this.p + 1;
        this.p = i4;
        int i5 = this.i;
        if (i4 == i5) {
            int i6 = i5 + 1000;
            long[] jArr = new long[i6];
            long[] jArr2 = new long[i6];
            long[] jArr3 = new long[i6];
            int[] iArr = new int[i6];
            int[] iArr2 = new int[i6];
            d0f[] d0fVarArr = new d0f[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, d0fVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, d0fVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = d0fVarArr;
            this.j = jArr;
            this.r = 0;
            this.i = i6;
        }
    }

    public final int i(long j) {
        int i = this.p;
        int w = w(i - 1);
        while (i > this.s && this.n[w] >= j) {
            i--;
            w--;
            if (w == -1) {
                w = this.i - 1;
            }
        }
        return i;
    }

    public final long j(int i) {
        this.v = Math.max(this.v, u(i));
        this.p -= i;
        int i2 = this.q + i;
        this.q = i2;
        int i3 = this.r + i;
        this.r = i3;
        int i4 = this.i;
        if (i3 >= i4) {
            this.r = i3 - i4;
        }
        int i5 = this.s - i;
        this.s = i5;
        int i6 = 0;
        if (i5 < 0) {
            this.s = 0;
        }
        wq wqVar = this.c;
        SparseArray sparseArray = (SparseArray) wqVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((yu9) wqVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = wqVar.b;
            if (i8 > 0) {
                wqVar.b = i8 - 1;
            }
            i6 = i7;
        }
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i9 = this.r;
        if (i9 == 0) {
            i9 = this.i;
        }
        return this.k[i9 - 1] + this.l[r7];
    }

    public final void k(long j, boolean z) {
        Throwable th;
        w2a w2aVar;
        long j2;
        r2a r2aVar = this.a;
        synchronized (this) {
            try {
                try {
                    int i = this.p;
                    j2 = -1;
                    if (i != 0) {
                        long[] jArr = this.n;
                        int i2 = this.r;
                        if (j >= jArr[i2]) {
                            if (z) {
                                try {
                                    int i3 = this.s;
                                    if (i3 != i) {
                                        i = i3 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    w2aVar = this;
                                    throw th;
                                }
                            }
                            int p = p(i2, i, j, false);
                            if (p != -1) {
                                j2 = j(p);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    w2aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        r2aVar.b(j2);
    }

    public final void l() {
        long j;
        r2a r2aVar = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        r2aVar.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        wyh.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        wyh.f(z >= 0 && z <= this.p - this.s);
        int i2 = this.p - z;
        this.p = i2;
        this.w = Math.max(this.v, u(i2));
        if (z == 0 && this.z) {
            z2 = true;
        }
        this.z = z2;
        int i3 = this.x;
        if (i3 != -1 && i < i3) {
            this.x = -1;
        }
        int i4 = this.y;
        if (i4 != -1 && i < i4) {
            this.y = -1;
        }
        wq wqVar = this.c;
        SparseArray sparseArray = (SparseArray) wqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((yu9) wqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        wqVar.b = sparseArray.size() > 0 ? Math.min(wqVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        j01 j01Var;
        r2a r2aVar = this.a;
        long n = n(i);
        int i2 = r2aVar.b;
        wyh.f(n <= r2aVar.g);
        r2aVar.g = n;
        if (n != 0) {
            j01 j01Var2 = r2aVar.d;
            if (n != j01Var2.a) {
                while (true) {
                    long j = r2aVar.g;
                    long j2 = j01Var2.b;
                    j01Var = (j01) j01Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        j01Var2 = j01Var;
                    }
                }
                j01Var.getClass();
                if (((tk) j01Var.c) != null) {
                    cl2 cl2Var = r2aVar.a;
                    synchronized (cl2Var) {
                        ((we3) cl2Var.d).c.z(j01Var);
                        j01 j01Var3 = j01Var;
                        while (j01Var3 != null) {
                            tk tkVar = (tk) j01Var3.c;
                            tkVar.getClass();
                            cl2Var.G(tkVar);
                            j01Var3 = (j01) j01Var3.d;
                            if (j01Var3 == null || ((tk) j01Var3.c) == null) {
                                j01Var3 = null;
                            }
                        }
                    }
                    j01Var.c = null;
                    j01Var.d = null;
                }
                j01 j01Var4 = new j01(j01Var2.b, i2);
                j01Var2.d = j01Var4;
                if (r2aVar.g == j01Var2.b) {
                    j01Var2 = j01Var4;
                }
                r2aVar.f = j01Var2;
                if (r2aVar.e == j01Var) {
                    r2aVar.e = j01Var4;
                    return;
                }
                return;
            }
        }
        r2aVar.a(r2aVar.d);
        j01 j01Var5 = new j01(r2aVar.g, i2);
        r2aVar.d = j01Var5;
        r2aVar.e = j01Var5;
        r2aVar.f = j01Var5;
    }

    public final int p(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public et4 q(et4 et4Var) {
        if (this.I == 0 || et4Var.y == Long.MAX_VALUE) {
            return et4Var;
        }
        dt4 a = et4Var.a();
        a.x = et4Var.y + this.I;
        return new et4(a);
    }

    public final synchronized long r() {
        return this.p == 0 ? Long.MIN_VALUE : this.n[this.r];
    }

    public final synchronized long s() {
        return this.w;
    }

    public final synchronized long t() {
        return Math.max(this.v, u(this.s));
    }

    public final long u(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int w = w(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.n[w]);
            if ((this.m[w] & 1) != 0) {
                return j;
            }
            w--;
            if (w == -1) {
                w = this.i - 1;
            }
        }
        return j;
    }

    public final int v() {
        return this.q + this.s;
    }

    public final int w(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized int x(long j, boolean z) {
        try {
            try {
                int w = w(this.s);
                int i = this.s;
                int i2 = this.p;
                if (!(i != i2) || j < this.n[w]) {
                    return 0;
                }
                if (j > this.w && z) {
                    return i2 - i;
                }
                int p = p(w, i2 - i, j, true);
                if (p == -1) {
                    return 0;
                }
                return p;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized et4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // e0f
    public final void d(long j) {
    }
}
