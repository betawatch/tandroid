// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yf5 implements fw3 {
    public final h2a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public y4c j;
    public xf5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final dm7 d = new dm7(7);
    public final dm7 e = new dm7(8);
    public final dm7 f = new dm7(6);
    public long m = -9223372036854775807L;
    public final n08 o = new n08();

    public yf5(h2a h2aVar, boolean z, boolean z2) {
        this.a = h2aVar;
        this.b = z;
        this.c = z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x01b4, code lost:
    
        if (r3.j == r4.j) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x01be, code lost:
    
        if (r8 != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01d0, code lost:
    
        if (r3.n == r4.n) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01e1, code lost:
    
        if (r3.p == r4.p) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01ef, code lost:
    
        if (r3.l == r4.l) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x024b, code lost:
    
        if (r3 != 1) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i, int i2, long j, long j2) {
        int i3;
        boolean z;
        dm7 dm7Var;
        xf5 xf5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        sv4 sv4Var = this.a.d;
        if (!this.l || this.k.c) {
            dm7 dm7Var2 = this.d;
            dm7Var2.b(i2);
            dm7 dm7Var3 = this.e;
            dm7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = dm7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    lm7 k = bjd.k(3, dm7Var2.e, dm7Var2.d);
                    sv4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    dm7Var2.c();
                } else if (dm7Var3.c) {
                    mu4 mu4Var = new mu4(dm7Var3.d, 4, dm7Var3.e);
                    int g = mu4Var.g();
                    int g2 = mu4Var.g();
                    mu4Var.k();
                    this.k.e.append(g, new km7(g, g2, mu4Var.e()));
                    dm7Var3.c();
                }
            } else if (z8 && dm7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(dm7Var2.d, dm7Var2.e));
                arrayList.add(Arrays.copyOf(dm7Var3.d, dm7Var3.e));
                lm7 k2 = bjd.k(3, dm7Var2.e, dm7Var2.d);
                int i6 = k2.s;
                mu4 mu4Var2 = new mu4(dm7Var3.d, 4, dm7Var3.e);
                int g3 = mu4Var2.g();
                int g4 = mu4Var2.g();
                mu4Var2.k();
                i3 = 2;
                km7 km7Var = new km7(g3, g4, mu4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = yl2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                y4c y4cVar = this.j;
                mp4 mp4Var = new mp4();
                mp4Var.a = this.i;
                mp4Var.r = hi7.n("video/mp2t");
                mp4Var.s = hi7.n("video/avc");
                mp4Var.k = format;
                mp4Var.z = k2.e;
                mp4Var.A = k2.f;
                mp4Var.K = new in2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                mp4Var.H = k2.g;
                mp4Var.v = arrayList;
                mp4Var.u = i6;
                yqb.v(mp4Var, y4cVar);
                this.l = true;
                sv4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, km7Var);
                dm7Var2.c();
                dm7Var3.c();
            }
            dm7Var = this.f;
            if (dm7Var.b(i2)) {
                int m = bjd.m(dm7Var.e, dm7Var.d);
                byte[] bArr2 = dm7Var.d;
                n08 n08Var = this.o;
                n08Var.L(m, bArr2);
                n08Var.N(4);
                sv4Var.a(j2, n08Var);
            }
            xf5Var = this.k;
            z2 = this.l;
            if (xf5Var.i != 9) {
                if (xf5Var.c) {
                    wf5 wf5Var = xf5Var.n;
                    wf5 wf5Var2 = xf5Var.m;
                    if (wf5Var.a) {
                        if (wf5Var2.a) {
                            lm7 lm7Var = wf5Var.c;
                            lm7Var.getClass();
                            lm7 lm7Var2 = wf5Var2.c;
                            lm7Var2.getClass();
                            int i10 = lm7Var2.m;
                            if (wf5Var.f == wf5Var2.f) {
                                if (wf5Var.g == wf5Var2.g) {
                                    if (wf5Var.h == wf5Var2.h) {
                                        if (wf5Var.i) {
                                            if (wf5Var2.i) {
                                            }
                                        }
                                        int i11 = wf5Var.d;
                                        int i12 = wf5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = lm7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (wf5Var.m == wf5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (wf5Var.o == wf5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = wf5Var.k;
                                        if (z9 == wf5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (xf5Var.b) {
                    wf5 wf5Var3 = xf5Var.n;
                    z3 = wf5Var3.b && ((i5 = wf5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = xf5Var.s;
                }
                boolean z10 = xf5Var.r;
                i4 = xf5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    xf5Var.r = z5;
                    xf5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                xf5Var.r = z5;
                xf5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && xf5Var.o) {
                long j4 = xf5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = xf5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = xf5Var.p;
                    if (j4 != j5) {
                        xf5Var.a.a(j3, xf5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            xf5Var.p = xf5Var.j;
            xf5Var.q = xf5Var.l;
            xf5Var.r = z;
            xf5Var.o = true;
            if (xf5Var.b) {
            }
            boolean z102 = xf5Var.r;
            i4 = xf5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            xf5Var.r = z5;
            xf5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        dm7Var = this.f;
        if (dm7Var.b(i2)) {
        }
        xf5Var = this.k;
        z2 = this.l;
        if (xf5Var.i != 9) {
        }
        if (z2) {
            long j42 = xf5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = xf5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        xf5Var.p = xf5Var.j;
        xf5Var.q = xf5Var.l;
        xf5Var.r = z;
        xf5Var.o = true;
        if (xf5Var.b) {
        }
        boolean z1022 = xf5Var.r;
        i4 = xf5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        xf5Var.r = z5;
        xf5Var.i = 24;
        if (z5) {
        }
    }

    @Override // fw3
    public final void b(n08 n08Var) {
        int i;
        this.j.getClass();
        String str = ifc.a;
        int i2 = n08Var.b;
        int i3 = n08Var.c;
        byte[] bArr = n08Var.a;
        this.g += n08Var.a();
        this.j.e(n08Var.a(), n08Var);
        while (true) {
            int b = bjd.b(bArr, i2, i3, this.h);
            if (b == i3) {
                c(i2, i3, bArr);
                return;
            }
            int i4 = bArr[b + 3] & 31;
            if (b <= 0 || bArr[b - 1] != 0) {
                i = 3;
            } else {
                b--;
                i = 4;
            }
            int i5 = b;
            int i6 = i;
            int i7 = i5 - i2;
            if (i7 > 0) {
                c(i2, i5, bArr);
            }
            int i8 = i3 - i5;
            long j = this.g - i8;
            a(i8, i7 < 0 ? -i7 : 0, j, this.m);
            i(j, i4, this.m);
            i2 = i5 + i6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Type inference failed for: r2v2, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, int i2, byte[] bArr) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int h;
        int i7;
        if (!this.l || this.k.c) {
            this.d.a(i, i2, bArr);
            this.e.a(i, i2, bArr);
        }
        this.f.a(i, i2, bArr);
        xf5 xf5Var = this.k;
        SparseArray sparseArray = xf5Var.e;
        mu4 mu4Var = xf5Var.f;
        if (xf5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = xf5Var.g;
            int length = bArr2.length;
            int i9 = xf5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                xf5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, xf5Var.h, i8);
            int i10 = xf5Var.h + i8;
            xf5Var.h = i10;
            mu4Var.e = xf5Var.g;
            mu4Var.b = 0;
            mu4Var.c = 0;
            mu4Var.a = i10;
            mu4Var.d = 0;
            mu4Var.b();
            if (mu4Var.c(8)) {
                mu4Var.k();
                int f = mu4Var.f(2);
                mu4Var.l(5);
                if (mu4Var.d()) {
                    mu4Var.g();
                    if (mu4Var.d()) {
                        int g = mu4Var.g();
                        if (!xf5Var.c) {
                            xf5Var.k = false;
                            wf5 wf5Var = xf5Var.n;
                            wf5Var.e = g;
                            wf5Var.b = true;
                            return;
                        }
                        if (mu4Var.d()) {
                            int g2 = mu4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                xf5Var.k = false;
                                return;
                            }
                            km7 km7Var = (km7) sparseArray.get(g2);
                            SparseArray sparseArray2 = xf5Var.d;
                            int i11 = km7Var.a;
                            boolean z5 = km7Var.b;
                            lm7 lm7Var = (lm7) sparseArray2.get(i11);
                            boolean z6 = lm7Var.j;
                            int i12 = lm7Var.n;
                            int i13 = lm7Var.l;
                            if (z6) {
                                if (!mu4Var.c(2)) {
                                    return;
                                } else {
                                    mu4Var.l(2);
                                }
                            }
                            if (mu4Var.c(i13)) {
                                int f2 = mu4Var.f(i13);
                                if (lm7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!mu4Var.c(1)) {
                                        return;
                                    }
                                    z = mu4Var.e();
                                    if (z) {
                                        if (mu4Var.c(1)) {
                                            z2 = mu4Var.e();
                                            z3 = true;
                                            z4 = xf5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!mu4Var.d()) {
                                                return;
                                            } else {
                                                i3 = mu4Var.g();
                                            }
                                            i4 = lm7Var.m;
                                            if (i4 != 0) {
                                                if (!mu4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = mu4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (mu4Var.d()) {
                                                        i7 = mu4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        wf5 wf5Var2 = xf5Var.n;
                                                        wf5Var2.c = lm7Var;
                                                        wf5Var2.d = f;
                                                        wf5Var2.e = g;
                                                        wf5Var2.f = f2;
                                                        wf5Var2.g = g2;
                                                        wf5Var2.h = z;
                                                        wf5Var2.i = z3;
                                                        wf5Var2.j = z2;
                                                        wf5Var2.k = z4;
                                                        wf5Var2.l = i3;
                                                        wf5Var2.m = i5;
                                                        wf5Var2.n = i7;
                                                        wf5Var2.o = i6;
                                                        wf5Var2.p = h;
                                                        wf5Var2.a = true;
                                                        wf5Var2.b = true;
                                                        xf5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !lm7Var.o) {
                                                    if (mu4Var.d()) {
                                                        int h2 = mu4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            wf5 wf5Var22 = xf5Var.n;
                                                            wf5Var22.c = lm7Var;
                                                            wf5Var22.d = f;
                                                            wf5Var22.e = g;
                                                            wf5Var22.f = f2;
                                                            wf5Var22.g = g2;
                                                            wf5Var22.h = z;
                                                            wf5Var22.i = z3;
                                                            wf5Var22.j = z2;
                                                            wf5Var22.k = z4;
                                                            wf5Var22.l = i3;
                                                            wf5Var22.m = i5;
                                                            wf5Var22.n = i7;
                                                            wf5Var22.o = i6;
                                                            wf5Var22.p = h;
                                                            wf5Var22.a = true;
                                                            wf5Var22.b = true;
                                                            xf5Var.k = false;
                                                        }
                                                        if (mu4Var.d()) {
                                                            h = mu4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            wf5 wf5Var222 = xf5Var.n;
                                                            wf5Var222.c = lm7Var;
                                                            wf5Var222.d = f;
                                                            wf5Var222.e = g;
                                                            wf5Var222.f = f2;
                                                            wf5Var222.g = g2;
                                                            wf5Var222.h = z;
                                                            wf5Var222.i = z3;
                                                            wf5Var222.j = z2;
                                                            wf5Var222.k = z4;
                                                            wf5Var222.l = i3;
                                                            wf5Var222.m = i5;
                                                            wf5Var222.n = i7;
                                                            wf5Var222.o = i6;
                                                            wf5Var222.p = h;
                                                            wf5Var222.a = true;
                                                            wf5Var222.b = true;
                                                            xf5Var.k = false;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                i5 = 0;
                                            }
                                            i6 = 0;
                                            i7 = 0;
                                            h = 0;
                                            wf5 wf5Var2222 = xf5Var.n;
                                            wf5Var2222.c = lm7Var;
                                            wf5Var2222.d = f;
                                            wf5Var2222.e = g;
                                            wf5Var2222.f = f2;
                                            wf5Var2222.g = g2;
                                            wf5Var2222.h = z;
                                            wf5Var2222.i = z3;
                                            wf5Var2222.j = z2;
                                            wf5Var2222.k = z4;
                                            wf5Var2222.l = i3;
                                            wf5Var2222.m = i5;
                                            wf5Var2222.n = i7;
                                            wf5Var2222.o = i6;
                                            wf5Var2222.p = h;
                                            wf5Var2222.a = true;
                                            wf5Var2222.b = true;
                                            xf5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (xf5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = lm7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                wf5 wf5Var22222 = xf5Var.n;
                                wf5Var22222.c = lm7Var;
                                wf5Var22222.d = f;
                                wf5Var22222.e = g;
                                wf5Var22222.f = f2;
                                wf5Var22222.g = g2;
                                wf5Var22222.h = z;
                                wf5Var22222.i = z3;
                                wf5Var22222.j = z2;
                                wf5Var22222.k = z4;
                                wf5Var22222.l = i3;
                                wf5Var22222.m = i5;
                                wf5Var22222.n = i7;
                                wf5Var22222.o = i6;
                                wf5Var22222.p = h;
                                wf5Var22222.a = true;
                                wf5Var22222.b = true;
                                xf5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // fw3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        bjd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        xf5 xf5Var = this.k;
        if (xf5Var != null) {
            xf5Var.k = false;
            xf5Var.o = false;
            wf5 wf5Var = xf5Var.n;
            wf5Var.b = false;
            wf5Var.a = false;
        }
    }

    @Override // fw3
    public final void f() {
        this.j.getClass();
        String str = ifc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // fw3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // fw3
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.i = m9cVar.e;
        m9cVar.b();
        y4c e0 = j94Var.e0(m9cVar.d, 2);
        this.j = e0;
        this.k = new xf5(e0, this.b, this.c);
        this.a.b(j94Var, m9cVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        xf5 xf5Var = this.k;
        boolean z = this.n;
        xf5Var.i = i;
        xf5Var.l = j2;
        xf5Var.j = j;
        xf5Var.s = z;
        if (!xf5Var.b || i != 1) {
            if (!xf5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        wf5 wf5Var = xf5Var.m;
        xf5Var.m = xf5Var.n;
        xf5Var.n = wf5Var;
        wf5Var.b = false;
        wf5Var.a = false;
        xf5Var.h = 0;
        xf5Var.k = true;
    }

    @Override // fw3
    public final void e() {
    }
}
