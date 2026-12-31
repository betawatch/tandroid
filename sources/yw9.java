// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class yw9 implements m8f {
    public boolean C;
    public qq4 D;
    public qq4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final tw9 a;
    public final pt3 d;
    public final mt3 e;
    public xw9 f;
    public qq4 g;
    public jt3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final te1 b = new te1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public l8f[] o = new l8f[1000];
    public final yq c = new yq(new gp9((byte) 23));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public yw9(oh2 oh2Var, pt3 pt3Var, mt3 mt3Var) {
        this.d = pt3Var;
        this.e = mt3Var;
        this.a = new tw9(oh2Var);
    }

    public final synchronized boolean A(boolean z) {
        qq4 qq4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((ww9) this.c.m(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((qq4Var = this.E) == null || qq4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        jt3 jt3Var = this.h;
        if (jt3Var == null || jt3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        jt3 jt3Var = this.h;
        if (jt3Var == null || jt3Var.e() != 1) {
            return;
        }
        it3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(qq4 qq4Var, oj3 oj3Var) {
        ht3 ht3Var;
        boolean z;
        qq4 qq4Var2;
        qq4 qq4Var3 = this.g;
        if (qq4Var3 == null) {
            z = true;
            ht3Var = null;
        } else {
            ht3Var = qq4Var3.x;
            z = false;
        }
        this.g = qq4Var;
        ht3 ht3Var2 = qq4Var.x;
        pt3 pt3Var = this.d;
        if (pt3Var != null) {
            int z2 = pt3Var.z(qq4Var);
            pq4 a = qq4Var.a();
            a.W = z2;
            qq4Var2 = new qq4(a);
        } else {
            qq4Var2 = qq4Var;
        }
        oj3Var.c = qq4Var2;
        oj3Var.b = this.h;
        if (pt3Var != null) {
            if (z || !Objects.equals(ht3Var, ht3Var2)) {
                jt3 jt3Var = this.h;
                mt3 mt3Var = this.e;
                jt3 b = pt3Var.b(mt3Var, qq4Var);
                this.h = b;
                oj3Var.b = b;
                if (jt3Var != null) {
                    jt3Var.c(mt3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(oj3 oj3Var, ia3 ia3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        te1 te1Var = this.b;
        synchronized (this) {
            ia3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    qq4 qq4Var = ((ww9) this.c.m(v)).a;
                    if (z2 || qq4Var != this.g) {
                        D(qq4Var, oj3Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            ia3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                ia3Var.addFlag(TLObject.FLAG_29);
                            }
                            ia3Var.e = this.n[w];
                            te1Var.a = this.l[w];
                            te1Var.b = this.k[w];
                            te1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            ia3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                ia3Var.setFlags(4);
                ia3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                qq4 qq4Var2 = this.E;
                if (qq4Var2 == null || (!z2 && qq4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(qq4Var2, oj3Var);
                }
            }
        }
        if (i2 == -4 && !ia3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                tw9 tw9Var = this.a;
                te1 te1Var2 = this.b;
                if (z4) {
                    tw9.f(tw9Var.e, ia3Var, te1Var2, tw9Var.c);
                } else {
                    tw9Var.e = tw9.f(tw9Var.e, ia3Var, te1Var2, tw9Var.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        tw9 tw9Var = this.a;
        yz0 yz0Var = tw9Var.d;
        if (((vk) yz0Var.c) != null) {
            oh2 oh2Var = tw9Var.a;
            synchronized (oh2Var) {
                ((fd3) oh2Var.d).c.z(yz0Var);
                yz0 yz0Var2 = yz0Var;
                while (yz0Var2 != null) {
                    vk vkVar = (vk) yz0Var2.c;
                    vkVar.getClass();
                    oh2Var.H(vkVar);
                    yz0Var2 = (yz0) yz0Var2.d;
                    if (yz0Var2 == null || ((vk) yz0Var2.c) == null) {
                        yz0Var2 = null;
                    }
                }
            }
            yz0Var.c = null;
            yz0Var.d = null;
        }
        yz0 yz0Var3 = tw9Var.d;
        int i = tw9Var.b;
        a7i.q(((vk) yz0Var3.c) == null);
        yz0Var3.a = 0L;
        yz0Var3.b = i;
        yz0 yz0Var4 = tw9Var.d;
        tw9Var.e = yz0Var4;
        tw9Var.f = yz0Var4;
        tw9Var.g = 0L;
        tw9Var.a.M();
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
        yq yqVar = this.c;
        SparseArray sparseArray = (SparseArray) yqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((gp9) yqVar.d).accept(sparseArray.valueAt(i2));
        }
        yqVar.b = -1;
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
        tw9 tw9Var = this.a;
        tw9Var.e = tw9Var.d;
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
        yw9 yw9Var;
        Throwable th;
        int w;
        long j2;
        yw9 yw9Var2;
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
                        yw9Var = this;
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
                        yw9Var2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        yw9Var2 = this;
                        j3 = j;
                        p = yw9Var2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    yw9Var2.t = j3;
                    yw9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                yw9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            yw9Var = this;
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
                a7i.f(z);
                this.s += i;
            }
        }
        z = false;
        a7i.f(z);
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
        qq4 qq4Var = this.E;
        if (qq4Var == null || (i3 = qq4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // m8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, l8f l8fVar) {
        int i4;
        if (this.C) {
            qq4 qq4Var = this.D;
            qq4Var.getClass();
            g(qq4Var);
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
                    log.g("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, l8fVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, l8fVar);
    }

    @Override // m8f
    public final void b(h48 h48Var, int i, int i2) {
        while (i > 0) {
            tw9 tw9Var = this.a;
            int c = tw9Var.c(i);
            yz0 yz0Var = tw9Var.f;
            vk vkVar = (vk) yz0Var.c;
            h48Var.k(((int) (tw9Var.g - yz0Var.a)) + vkVar.b, c, vkVar.a);
            i -= c;
            long j = tw9Var.g + c;
            tw9Var.g = j;
            yz0 yz0Var2 = tw9Var.f;
            if (j == yz0Var2.b) {
                tw9Var.f = (yz0) yz0Var2.d;
            }
        }
    }

    @Override // m8f
    public final int c(l73 l73Var, int i, boolean z) {
        tw9 tw9Var = this.a;
        int c = tw9Var.c(i);
        yz0 yz0Var = tw9Var.f;
        vk vkVar = (vk) yz0Var.c;
        int read = l73Var.read(vkVar.a, ((int) (tw9Var.g - yz0Var.a)) + vkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = tw9Var.g + read;
        tw9Var.g = j;
        yz0 yz0Var2 = tw9Var.f;
        if (j == yz0Var2.b) {
            tw9Var.f = (yz0) yz0Var2.d;
        }
        return read;
    }

    @Override // m8f
    public final /* synthetic */ void e(int i, h48 h48Var) {
        loa.f(this, h48Var, i);
    }

    @Override // m8f
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override // m8f
    public final void g(qq4 qq4Var) {
        qq4 q = q(qq4Var);
        boolean z = false;
        this.C = false;
        this.D = qq4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((ww9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((ww9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (rj7.h(str) != 1 && rj7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (rj7.h(str2) != 1 && rj7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        xw9 xw9Var = this.f;
        if (xw9Var == null || !z) {
            return;
        }
        xw9Var.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((ww9) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, l8f l8fVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            a7i.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = l8fVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        qq4 qq4Var = this.E;
        qq4Var.getClass();
        pt3 pt3Var = this.d;
        ot3 e = pt3Var != null ? pt3Var.e(this.e, qq4Var) : ot3.t;
        yq yqVar = this.c;
        int z = z();
        ww9 ww9Var = new ww9(qq4Var, e);
        SparseArray sparseArray2 = (SparseArray) yqVar.c;
        if (yqVar.b == -1) {
            a7i.q(sparseArray2.size() == 0);
            yqVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            a7i.f(z >= keyAt);
            if (keyAt == z) {
                ((gp9) yqVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, ww9Var);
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
            l8f[] l8fVarArr = new l8f[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, l8fVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, l8fVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = l8fVarArr;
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
        yq yqVar = this.c;
        SparseArray sparseArray = (SparseArray) yqVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((gp9) yqVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = yqVar.b;
            if (i8 > 0) {
                yqVar.b = i8 - 1;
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
        yw9 yw9Var;
        long j2;
        tw9 tw9Var = this.a;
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
                                    yw9Var = this;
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
                    yw9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        tw9Var.b(j2);
    }

    public final void l() {
        long j;
        tw9 tw9Var = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        tw9Var.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        a7i.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        a7i.f(z >= 0 && z <= this.p - this.s);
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
        yq yqVar = this.c;
        SparseArray sparseArray = (SparseArray) yqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((gp9) yqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        yqVar.b = sparseArray.size() > 0 ? Math.min(yqVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        yz0 yz0Var;
        tw9 tw9Var = this.a;
        long n = n(i);
        int i2 = tw9Var.b;
        a7i.f(n <= tw9Var.g);
        tw9Var.g = n;
        if (n != 0) {
            yz0 yz0Var2 = tw9Var.d;
            if (n != yz0Var2.a) {
                while (true) {
                    long j = tw9Var.g;
                    long j2 = yz0Var2.b;
                    yz0Var = (yz0) yz0Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        yz0Var2 = yz0Var;
                    }
                }
                yz0Var.getClass();
                if (((vk) yz0Var.c) != null) {
                    oh2 oh2Var = tw9Var.a;
                    synchronized (oh2Var) {
                        ((fd3) oh2Var.d).c.z(yz0Var);
                        yz0 yz0Var3 = yz0Var;
                        while (yz0Var3 != null) {
                            vk vkVar = (vk) yz0Var3.c;
                            vkVar.getClass();
                            oh2Var.H(vkVar);
                            yz0Var3 = (yz0) yz0Var3.d;
                            if (yz0Var3 == null || ((vk) yz0Var3.c) == null) {
                                yz0Var3 = null;
                            }
                        }
                    }
                    yz0Var.c = null;
                    yz0Var.d = null;
                }
                yz0 yz0Var4 = new yz0(yz0Var2.b, i2);
                yz0Var2.d = yz0Var4;
                if (tw9Var.g == yz0Var2.b) {
                    yz0Var2 = yz0Var4;
                }
                tw9Var.f = yz0Var2;
                if (tw9Var.e == yz0Var) {
                    tw9Var.e = yz0Var4;
                    return;
                }
                return;
            }
        }
        tw9Var.a(tw9Var.d);
        yz0 yz0Var5 = new yz0(tw9Var.g, i2);
        tw9Var.d = yz0Var5;
        tw9Var.e = yz0Var5;
        tw9Var.f = yz0Var5;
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

    public qq4 q(qq4 qq4Var) {
        if (this.I == 0 || qq4Var.y == Long.MAX_VALUE) {
            return qq4Var;
        }
        pq4 a = qq4Var.a();
        a.x = qq4Var.y + this.I;
        return new qq4(a);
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

    public final synchronized qq4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // m8f
    public final void d(long j) {
    }
}
