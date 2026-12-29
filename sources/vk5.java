// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vk5 implements zy3 {
    public final r9a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public e0f j;
    public uk5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final zr7 d = new zr7(7);
    public final zr7 e = new zr7(8);
    public final zr7 f = new zr7(6);
    public long m = -9223372036854775807L;
    public final r88 o = new r88();

    public vk5(r9a r9aVar, boolean z, boolean z2) {
        this.a = r9aVar;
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
        zr7 zr7Var;
        uk5 uk5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        tz4 tz4Var = this.a.d;
        if (!this.l || this.k.c) {
            zr7 zr7Var2 = this.d;
            zr7Var2.b(i2);
            zr7 zr7Var3 = this.e;
            zr7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = zr7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    hs7 k = thg.k(3, zr7Var2.e, zr7Var2.d);
                    tz4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    zr7Var2.c();
                } else if (zr7Var3.c) {
                    ny4 ny4Var = new ny4(zr7Var3.d, 4, zr7Var3.e);
                    int i6 = ny4Var.i();
                    int i7 = ny4Var.i();
                    ny4Var.m();
                    this.k.e.append(i6, new gs7(i6, i7, ny4Var.g()));
                    zr7Var3.c();
                }
            } else if (z8 && zr7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(zr7Var2.d, zr7Var2.e));
                arrayList.add(Arrays.copyOf(zr7Var3.d, zr7Var3.e));
                hs7 k2 = thg.k(3, zr7Var2.e, zr7Var2.d);
                int i8 = k2.s;
                ny4 ny4Var2 = new ny4(zr7Var3.d, 4, zr7Var3.e);
                int i9 = ny4Var2.i();
                int i10 = ny4Var2.i();
                ny4Var2.m();
                i3 = 2;
                gs7 gs7Var = new gs7(i9, i10, ny4Var2.g());
                int i11 = k2.a;
                int i12 = k2.b;
                z = false;
                int i13 = k2.c;
                byte[] bArr = mm2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
                e0f e0fVar = this.j;
                dt4 dt4Var = new dt4();
                dt4Var.a = this.i;
                dt4Var.r = xn7.n("video/mp2t");
                dt4Var.s = xn7.n("video/avc");
                dt4Var.k = format;
                dt4Var.z = k2.e;
                dt4Var.A = k2.f;
                dt4Var.K = new xn2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                dt4Var.H = k2.g;
                dt4Var.v = arrayList;
                dt4Var.u = i8;
                mob.u(dt4Var, e0fVar);
                this.l = true;
                tz4Var.o(i8);
                this.k.d.append(k2.d, k2);
                this.k.e.append(i9, gs7Var);
                zr7Var2.c();
                zr7Var3.c();
            }
            zr7Var = this.f;
            if (zr7Var.b(i2)) {
                int m = thg.m(zr7Var.e, zr7Var.d);
                byte[] bArr2 = zr7Var.d;
                r88 r88Var = this.o;
                r88Var.L(m, bArr2);
                r88Var.N(4);
                tz4Var.a(j2, r88Var);
            }
            uk5Var = this.k;
            z2 = this.l;
            if (uk5Var.i != 9) {
                if (uk5Var.c) {
                    tk5 tk5Var = uk5Var.n;
                    tk5 tk5Var2 = uk5Var.m;
                    if (tk5Var.a) {
                        if (tk5Var2.a) {
                            hs7 hs7Var = tk5Var.c;
                            hs7Var.getClass();
                            hs7 hs7Var2 = tk5Var2.c;
                            hs7Var2.getClass();
                            int i14 = hs7Var2.m;
                            if (tk5Var.f == tk5Var2.f) {
                                if (tk5Var.g == tk5Var2.g) {
                                    if (tk5Var.h == tk5Var2.h) {
                                        if (tk5Var.i) {
                                            if (tk5Var2.i) {
                                            }
                                        }
                                        int i15 = tk5Var.d;
                                        int i16 = tk5Var2.d;
                                        if (i15 != i16) {
                                            if (i15 != 0) {
                                            }
                                        }
                                        int i17 = hs7Var.m;
                                        if (i17 == 0) {
                                            if (i14 == 0) {
                                                if (tk5Var.m == tk5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i17 == 1) {
                                            if (i14 == 1) {
                                                if (tk5Var.o == tk5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = tk5Var.k;
                                        if (z9 == tk5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (uk5Var.b) {
                    tk5 tk5Var3 = uk5Var.n;
                    z3 = tk5Var3.b && ((i5 = tk5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = uk5Var.s;
                }
                boolean z10 = uk5Var.r;
                i4 = uk5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    uk5Var.r = z5;
                    uk5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                uk5Var.r = z5;
                uk5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && uk5Var.o) {
                long j4 = uk5Var.j;
                int i18 = i + ((int) (j - j4));
                j3 = uk5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = uk5Var.p;
                    if (j4 != j5) {
                        uk5Var.a.a(j3, uk5Var.r ? 1 : 0, (int) (j4 - j5), i18, null);
                    }
                }
            }
            uk5Var.p = uk5Var.j;
            uk5Var.q = uk5Var.l;
            uk5Var.r = z;
            uk5Var.o = true;
            if (uk5Var.b) {
            }
            boolean z102 = uk5Var.r;
            i4 = uk5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            uk5Var.r = z5;
            uk5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        zr7Var = this.f;
        if (zr7Var.b(i2)) {
        }
        uk5Var = this.k;
        z2 = this.l;
        if (uk5Var.i != 9) {
        }
        if (z2) {
            long j42 = uk5Var.j;
            int i182 = i + ((int) (j - j42));
            j3 = uk5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        uk5Var.p = uk5Var.j;
        uk5Var.q = uk5Var.l;
        uk5Var.r = z;
        uk5Var.o = true;
        if (uk5Var.b) {
        }
        boolean z1022 = uk5Var.r;
        i4 = uk5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        uk5Var.r = z5;
        uk5Var.i = 24;
        if (z5) {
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
    public final void b(int i, int i2, byte[] bArr) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int j;
        int i7;
        if (!this.l || this.k.c) {
            this.d.a(i, i2, bArr);
            this.e.a(i, i2, bArr);
        }
        this.f.a(i, i2, bArr);
        uk5 uk5Var = this.k;
        SparseArray sparseArray = uk5Var.e;
        ny4 ny4Var = uk5Var.f;
        if (uk5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = uk5Var.g;
            int length = bArr2.length;
            int i9 = uk5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                uk5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, uk5Var.h, i8);
            int i10 = uk5Var.h + i8;
            uk5Var.h = i10;
            ny4Var.e = uk5Var.g;
            ny4Var.b = 0;
            ny4Var.c = 0;
            ny4Var.a = i10;
            ny4Var.d = 0;
            ny4Var.c();
            if (ny4Var.d(8)) {
                ny4Var.m();
                int h = ny4Var.h(2);
                ny4Var.n(5);
                if (ny4Var.e()) {
                    ny4Var.i();
                    if (ny4Var.e()) {
                        int i11 = ny4Var.i();
                        if (!uk5Var.c) {
                            uk5Var.k = false;
                            tk5 tk5Var = uk5Var.n;
                            tk5Var.e = i11;
                            tk5Var.b = true;
                            return;
                        }
                        if (ny4Var.e()) {
                            int i12 = ny4Var.i();
                            if (sparseArray.indexOfKey(i12) < 0) {
                                uk5Var.k = false;
                                return;
                            }
                            gs7 gs7Var = (gs7) sparseArray.get(i12);
                            SparseArray sparseArray2 = uk5Var.d;
                            int i13 = gs7Var.a;
                            boolean z5 = gs7Var.b;
                            hs7 hs7Var = (hs7) sparseArray2.get(i13);
                            boolean z6 = hs7Var.j;
                            int i14 = hs7Var.n;
                            int i15 = hs7Var.l;
                            if (z6) {
                                if (!ny4Var.d(2)) {
                                    return;
                                } else {
                                    ny4Var.n(2);
                                }
                            }
                            if (ny4Var.d(i15)) {
                                int h2 = ny4Var.h(i15);
                                if (hs7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!ny4Var.d(1)) {
                                        return;
                                    }
                                    z = ny4Var.g();
                                    if (z) {
                                        if (ny4Var.d(1)) {
                                            z2 = ny4Var.g();
                                            z3 = true;
                                            z4 = uk5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!ny4Var.e()) {
                                                return;
                                            } else {
                                                i3 = ny4Var.i();
                                            }
                                            i4 = hs7Var.m;
                                            if (i4 != 0) {
                                                if (!ny4Var.d(i14)) {
                                                    return;
                                                }
                                                i5 = ny4Var.h(i14);
                                                if (z5 && !z) {
                                                    if (ny4Var.e()) {
                                                        i7 = ny4Var.j();
                                                        i6 = 0;
                                                        j = 0;
                                                        tk5 tk5Var2 = uk5Var.n;
                                                        tk5Var2.c = hs7Var;
                                                        tk5Var2.d = h;
                                                        tk5Var2.e = i11;
                                                        tk5Var2.f = h2;
                                                        tk5Var2.g = i12;
                                                        tk5Var2.h = z;
                                                        tk5Var2.i = z3;
                                                        tk5Var2.j = z2;
                                                        tk5Var2.k = z4;
                                                        tk5Var2.l = i3;
                                                        tk5Var2.m = i5;
                                                        tk5Var2.n = i7;
                                                        tk5Var2.o = i6;
                                                        tk5Var2.p = j;
                                                        tk5Var2.a = true;
                                                        tk5Var2.b = true;
                                                        uk5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !hs7Var.o) {
                                                    if (ny4Var.e()) {
                                                        int j2 = ny4Var.j();
                                                        if (!z5 || z) {
                                                            i6 = j2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            j = 0;
                                                            tk5 tk5Var22 = uk5Var.n;
                                                            tk5Var22.c = hs7Var;
                                                            tk5Var22.d = h;
                                                            tk5Var22.e = i11;
                                                            tk5Var22.f = h2;
                                                            tk5Var22.g = i12;
                                                            tk5Var22.h = z;
                                                            tk5Var22.i = z3;
                                                            tk5Var22.j = z2;
                                                            tk5Var22.k = z4;
                                                            tk5Var22.l = i3;
                                                            tk5Var22.m = i5;
                                                            tk5Var22.n = i7;
                                                            tk5Var22.o = i6;
                                                            tk5Var22.p = j;
                                                            tk5Var22.a = true;
                                                            tk5Var22.b = true;
                                                            uk5Var.k = false;
                                                        }
                                                        if (ny4Var.e()) {
                                                            j = ny4Var.j();
                                                            i7 = 0;
                                                            i6 = j2;
                                                            i5 = 0;
                                                            tk5 tk5Var222 = uk5Var.n;
                                                            tk5Var222.c = hs7Var;
                                                            tk5Var222.d = h;
                                                            tk5Var222.e = i11;
                                                            tk5Var222.f = h2;
                                                            tk5Var222.g = i12;
                                                            tk5Var222.h = z;
                                                            tk5Var222.i = z3;
                                                            tk5Var222.j = z2;
                                                            tk5Var222.k = z4;
                                                            tk5Var222.l = i3;
                                                            tk5Var222.m = i5;
                                                            tk5Var222.n = i7;
                                                            tk5Var222.o = i6;
                                                            tk5Var222.p = j;
                                                            tk5Var222.a = true;
                                                            tk5Var222.b = true;
                                                            uk5Var.k = false;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                i5 = 0;
                                            }
                                            i6 = 0;
                                            i7 = 0;
                                            j = 0;
                                            tk5 tk5Var2222 = uk5Var.n;
                                            tk5Var2222.c = hs7Var;
                                            tk5Var2222.d = h;
                                            tk5Var2222.e = i11;
                                            tk5Var2222.f = h2;
                                            tk5Var2222.g = i12;
                                            tk5Var2222.h = z;
                                            tk5Var2222.i = z3;
                                            tk5Var2222.j = z2;
                                            tk5Var2222.k = z4;
                                            tk5Var2222.l = i3;
                                            tk5Var2222.m = i5;
                                            tk5Var2222.n = i7;
                                            tk5Var2222.o = i6;
                                            tk5Var2222.p = j;
                                            tk5Var2222.a = true;
                                            tk5Var2222.b = true;
                                            uk5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (uk5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = hs7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                j = 0;
                                tk5 tk5Var22222 = uk5Var.n;
                                tk5Var22222.c = hs7Var;
                                tk5Var22222.d = h;
                                tk5Var22222.e = i11;
                                tk5Var22222.f = h2;
                                tk5Var22222.g = i12;
                                tk5Var22222.h = z;
                                tk5Var22222.i = z3;
                                tk5Var22222.j = z2;
                                tk5Var22222.k = z4;
                                tk5Var22222.l = i3;
                                tk5Var22222.m = i5;
                                tk5Var22222.n = i7;
                                tk5Var22222.o = i6;
                                tk5Var22222.p = j;
                                tk5Var22222.a = true;
                                tk5Var22222.b = true;
                                uk5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        uk5 uk5Var = this.k;
        boolean z = this.n;
        uk5Var.i = i;
        uk5Var.l = j2;
        uk5Var.j = j;
        uk5Var.s = z;
        if (!uk5Var.b || i != 1) {
            if (!uk5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        tk5 tk5Var = uk5Var.m;
        uk5Var.m = uk5Var.n;
        uk5Var.n = tk5Var;
        tk5Var.b = false;
        tk5Var.a = false;
        uk5Var.h = 0;
        uk5Var.k = true;
    }

    @Override // zy3
    public final void e(r88 r88Var) {
        int i;
        this.j.getClass();
        String str = lbf.a;
        int i2 = r88Var.b;
        int i3 = r88Var.c;
        byte[] bArr = r88Var.a;
        this.g += r88Var.a();
        this.j.e(r88Var.a(), r88Var);
        while (true) {
            int b = thg.b(bArr, i2, i3, this.h);
            if (b == i3) {
                b(i2, i3, bArr);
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
                b(i2, i5, bArr);
            }
            int i8 = i3 - i5;
            long j = this.g - i8;
            a(i8, i7 < 0 ? -i7 : 0, j, this.m);
            c(j, i4, this.m);
            i2 = i5 + i6;
        }
    }

    @Override // zy3
    public final void g() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        thg.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        uk5 uk5Var = this.k;
        if (uk5Var != null) {
            uk5Var.k = false;
            uk5Var.o = false;
            tk5 tk5Var = uk5Var.n;
            tk5Var.b = false;
            tk5Var.a = false;
        }
    }

    @Override // zy3
    public final void i() {
        this.j.getClass();
        String str = lbf.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        c(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // zy3
    public final void j(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // zy3
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.i = g5fVar.e;
        g5fVar.b();
        e0f Z0 = zb4Var.Z0(g5fVar.d, 2);
        this.j = Z0;
        this.k = new uk5(Z0, this.b, this.c);
        this.a.b(zb4Var, g5fVar);
    }

    @Override // zy3
    public final void h() {
    }
}
