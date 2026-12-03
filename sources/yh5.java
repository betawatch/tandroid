// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yh5 implements dx3 {
    public final y4a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public u7c j;
    public xh5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final zn7 d = new zn7(7);
    public final zn7 e = new zn7(8);
    public final zn7 f = new zn7(6);
    public long m = -9223372036854775807L;
    public final c38 o = new c38();

    public yh5(y4a y4aVar, boolean z, boolean z2) {
        this.a = y4aVar;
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
        zn7 zn7Var;
        xh5 xh5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        ix4 ix4Var = this.a.d;
        if (!this.l || this.k.c) {
            zn7 zn7Var2 = this.d;
            zn7Var2.b(i2);
            zn7 zn7Var3 = this.e;
            zn7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = zn7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    ho7 k = kmd.k(3, zn7Var2.e, zn7Var2.d);
                    ix4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    zn7Var2.c();
                } else if (zn7Var3.c) {
                    bw4 bw4Var = new bw4(zn7Var3.d, 4, zn7Var3.e);
                    int g = bw4Var.g();
                    int g2 = bw4Var.g();
                    bw4Var.k();
                    this.k.e.append(g, new go7(g, g2, bw4Var.e()));
                    zn7Var3.c();
                }
            } else if (z8 && zn7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(zn7Var2.d, zn7Var2.e));
                arrayList.add(Arrays.copyOf(zn7Var3.d, zn7Var3.e));
                ho7 k2 = kmd.k(3, zn7Var2.e, zn7Var2.d);
                int i6 = k2.s;
                bw4 bw4Var2 = new bw4(zn7Var3.d, 4, zn7Var3.e);
                int g3 = bw4Var2.g();
                int g4 = bw4Var2.g();
                bw4Var2.k();
                i3 = 2;
                go7 go7Var = new go7(g3, g4, bw4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = im2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                u7c u7cVar = this.j;
                br4 br4Var = new br4();
                br4Var.a = this.i;
                br4Var.r = ik7.n("video/mp2t");
                br4Var.s = ik7.n("video/avc");
                br4Var.k = format;
                br4Var.z = k2.e;
                br4Var.A = k2.f;
                br4Var.K = new sn2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                br4Var.H = k2.g;
                br4Var.v = arrayList;
                br4Var.u = i6;
                ttb.v(br4Var, u7cVar);
                this.l = true;
                ix4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, go7Var);
                zn7Var2.c();
                zn7Var3.c();
            }
            zn7Var = this.f;
            if (zn7Var.b(i2)) {
                int m = kmd.m(zn7Var.e, zn7Var.d);
                byte[] bArr2 = zn7Var.d;
                c38 c38Var = this.o;
                c38Var.L(m, bArr2);
                c38Var.N(4);
                ix4Var.a(j2, c38Var);
            }
            xh5Var = this.k;
            z2 = this.l;
            if (xh5Var.i != 9) {
                if (xh5Var.c) {
                    wh5 wh5Var = xh5Var.n;
                    wh5 wh5Var2 = xh5Var.m;
                    if (wh5Var.a) {
                        if (wh5Var2.a) {
                            ho7 ho7Var = wh5Var.c;
                            ho7Var.getClass();
                            ho7 ho7Var2 = wh5Var2.c;
                            ho7Var2.getClass();
                            int i10 = ho7Var2.m;
                            if (wh5Var.f == wh5Var2.f) {
                                if (wh5Var.g == wh5Var2.g) {
                                    if (wh5Var.h == wh5Var2.h) {
                                        if (wh5Var.i) {
                                            if (wh5Var2.i) {
                                            }
                                        }
                                        int i11 = wh5Var.d;
                                        int i12 = wh5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = ho7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (wh5Var.m == wh5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (wh5Var.o == wh5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = wh5Var.k;
                                        if (z9 == wh5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (xh5Var.b) {
                    wh5 wh5Var3 = xh5Var.n;
                    z3 = wh5Var3.b && ((i5 = wh5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = xh5Var.s;
                }
                boolean z10 = xh5Var.r;
                i4 = xh5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    xh5Var.r = z5;
                    xh5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                xh5Var.r = z5;
                xh5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && xh5Var.o) {
                long j4 = xh5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = xh5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = xh5Var.p;
                    if (j4 != j5) {
                        xh5Var.a.a(j3, xh5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            xh5Var.p = xh5Var.j;
            xh5Var.q = xh5Var.l;
            xh5Var.r = z;
            xh5Var.o = true;
            if (xh5Var.b) {
            }
            boolean z102 = xh5Var.r;
            i4 = xh5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            xh5Var.r = z5;
            xh5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        zn7Var = this.f;
        if (zn7Var.b(i2)) {
        }
        xh5Var = this.k;
        z2 = this.l;
        if (xh5Var.i != 9) {
        }
        if (z2) {
            long j42 = xh5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = xh5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        xh5Var.p = xh5Var.j;
        xh5Var.q = xh5Var.l;
        xh5Var.r = z;
        xh5Var.o = true;
        if (xh5Var.b) {
        }
        boolean z1022 = xh5Var.r;
        i4 = xh5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        xh5Var.r = z5;
        xh5Var.i = 24;
        if (z5) {
        }
    }

    @Override // dx3
    public final void b(c38 c38Var) {
        int i;
        this.j.getClass();
        String str = gic.a;
        int i2 = c38Var.b;
        int i3 = c38Var.c;
        byte[] bArr = c38Var.a;
        this.g += c38Var.a();
        this.j.e(c38Var.a(), c38Var);
        while (true) {
            int b = kmd.b(bArr, i2, i3, this.h);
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
        xh5 xh5Var = this.k;
        SparseArray sparseArray = xh5Var.e;
        bw4 bw4Var = xh5Var.f;
        if (xh5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = xh5Var.g;
            int length = bArr2.length;
            int i9 = xh5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                xh5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, xh5Var.h, i8);
            int i10 = xh5Var.h + i8;
            xh5Var.h = i10;
            bw4Var.e = xh5Var.g;
            bw4Var.b = 0;
            bw4Var.c = 0;
            bw4Var.a = i10;
            bw4Var.d = 0;
            bw4Var.b();
            if (bw4Var.c(8)) {
                bw4Var.k();
                int f = bw4Var.f(2);
                bw4Var.l(5);
                if (bw4Var.d()) {
                    bw4Var.g();
                    if (bw4Var.d()) {
                        int g = bw4Var.g();
                        if (!xh5Var.c) {
                            xh5Var.k = false;
                            wh5 wh5Var = xh5Var.n;
                            wh5Var.e = g;
                            wh5Var.b = true;
                            return;
                        }
                        if (bw4Var.d()) {
                            int g2 = bw4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                xh5Var.k = false;
                                return;
                            }
                            go7 go7Var = (go7) sparseArray.get(g2);
                            SparseArray sparseArray2 = xh5Var.d;
                            int i11 = go7Var.a;
                            boolean z5 = go7Var.b;
                            ho7 ho7Var = (ho7) sparseArray2.get(i11);
                            boolean z6 = ho7Var.j;
                            int i12 = ho7Var.n;
                            int i13 = ho7Var.l;
                            if (z6) {
                                if (!bw4Var.c(2)) {
                                    return;
                                } else {
                                    bw4Var.l(2);
                                }
                            }
                            if (bw4Var.c(i13)) {
                                int f2 = bw4Var.f(i13);
                                if (ho7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!bw4Var.c(1)) {
                                        return;
                                    }
                                    z = bw4Var.e();
                                    if (z) {
                                        if (bw4Var.c(1)) {
                                            z2 = bw4Var.e();
                                            z3 = true;
                                            z4 = xh5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!bw4Var.d()) {
                                                return;
                                            } else {
                                                i3 = bw4Var.g();
                                            }
                                            i4 = ho7Var.m;
                                            if (i4 != 0) {
                                                if (!bw4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = bw4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (bw4Var.d()) {
                                                        i7 = bw4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        wh5 wh5Var2 = xh5Var.n;
                                                        wh5Var2.c = ho7Var;
                                                        wh5Var2.d = f;
                                                        wh5Var2.e = g;
                                                        wh5Var2.f = f2;
                                                        wh5Var2.g = g2;
                                                        wh5Var2.h = z;
                                                        wh5Var2.i = z3;
                                                        wh5Var2.j = z2;
                                                        wh5Var2.k = z4;
                                                        wh5Var2.l = i3;
                                                        wh5Var2.m = i5;
                                                        wh5Var2.n = i7;
                                                        wh5Var2.o = i6;
                                                        wh5Var2.p = h;
                                                        wh5Var2.a = true;
                                                        wh5Var2.b = true;
                                                        xh5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !ho7Var.o) {
                                                    if (bw4Var.d()) {
                                                        int h2 = bw4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            wh5 wh5Var22 = xh5Var.n;
                                                            wh5Var22.c = ho7Var;
                                                            wh5Var22.d = f;
                                                            wh5Var22.e = g;
                                                            wh5Var22.f = f2;
                                                            wh5Var22.g = g2;
                                                            wh5Var22.h = z;
                                                            wh5Var22.i = z3;
                                                            wh5Var22.j = z2;
                                                            wh5Var22.k = z4;
                                                            wh5Var22.l = i3;
                                                            wh5Var22.m = i5;
                                                            wh5Var22.n = i7;
                                                            wh5Var22.o = i6;
                                                            wh5Var22.p = h;
                                                            wh5Var22.a = true;
                                                            wh5Var22.b = true;
                                                            xh5Var.k = false;
                                                        }
                                                        if (bw4Var.d()) {
                                                            h = bw4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            wh5 wh5Var222 = xh5Var.n;
                                                            wh5Var222.c = ho7Var;
                                                            wh5Var222.d = f;
                                                            wh5Var222.e = g;
                                                            wh5Var222.f = f2;
                                                            wh5Var222.g = g2;
                                                            wh5Var222.h = z;
                                                            wh5Var222.i = z3;
                                                            wh5Var222.j = z2;
                                                            wh5Var222.k = z4;
                                                            wh5Var222.l = i3;
                                                            wh5Var222.m = i5;
                                                            wh5Var222.n = i7;
                                                            wh5Var222.o = i6;
                                                            wh5Var222.p = h;
                                                            wh5Var222.a = true;
                                                            wh5Var222.b = true;
                                                            xh5Var.k = false;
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
                                            wh5 wh5Var2222 = xh5Var.n;
                                            wh5Var2222.c = ho7Var;
                                            wh5Var2222.d = f;
                                            wh5Var2222.e = g;
                                            wh5Var2222.f = f2;
                                            wh5Var2222.g = g2;
                                            wh5Var2222.h = z;
                                            wh5Var2222.i = z3;
                                            wh5Var2222.j = z2;
                                            wh5Var2222.k = z4;
                                            wh5Var2222.l = i3;
                                            wh5Var2222.m = i5;
                                            wh5Var2222.n = i7;
                                            wh5Var2222.o = i6;
                                            wh5Var2222.p = h;
                                            wh5Var2222.a = true;
                                            wh5Var2222.b = true;
                                            xh5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (xh5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = ho7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                wh5 wh5Var22222 = xh5Var.n;
                                wh5Var22222.c = ho7Var;
                                wh5Var22222.d = f;
                                wh5Var22222.e = g;
                                wh5Var22222.f = f2;
                                wh5Var22222.g = g2;
                                wh5Var22222.h = z;
                                wh5Var22222.i = z3;
                                wh5Var22222.j = z2;
                                wh5Var22222.k = z4;
                                wh5Var22222.l = i3;
                                wh5Var22222.m = i5;
                                wh5Var22222.n = i7;
                                wh5Var22222.o = i6;
                                wh5Var22222.p = h;
                                wh5Var22222.a = true;
                                wh5Var22222.b = true;
                                xh5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // dx3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        kmd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        xh5 xh5Var = this.k;
        if (xh5Var != null) {
            xh5Var.k = false;
            xh5Var.o = false;
            wh5 wh5Var = xh5Var.n;
            wh5Var.b = false;
            wh5Var.a = false;
        }
    }

    @Override // dx3
    public final void f() {
        this.j.getClass();
        String str = gic.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // dx3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // dx3
    public final void h(ga4 ga4Var, icc iccVar) {
        iccVar.a();
        iccVar.b();
        this.i = iccVar.e;
        iccVar.b();
        u7c e0 = ga4Var.e0(iccVar.d, 2);
        this.j = e0;
        this.k = new xh5(e0, this.b, this.c);
        this.a.b(ga4Var, iccVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        xh5 xh5Var = this.k;
        boolean z = this.n;
        xh5Var.i = i;
        xh5Var.l = j2;
        xh5Var.j = j;
        xh5Var.s = z;
        if (!xh5Var.b || i != 1) {
            if (!xh5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        wh5 wh5Var = xh5Var.m;
        xh5Var.m = xh5Var.n;
        xh5Var.n = wh5Var;
        wh5Var.b = false;
        wh5Var.a = false;
        xh5Var.h = 0;
        xh5Var.k = true;
    }

    @Override // dx3
    public final void e() {
    }
}
