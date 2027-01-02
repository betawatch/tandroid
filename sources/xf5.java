// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xf5 implements wv3 {
    public final gz9 a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public p8f j;
    public wf5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final fl7 d = new fl7(7);
    public final fl7 e = new fl7(8);
    public final fl7 f = new fl7(6);
    public long m = -9223372036854775807L;
    public final r18 o = new r18();

    public xf5(gz9 gz9Var, boolean z, boolean z2) {
        this.a = gz9Var;
        this.b = z;
        this.c = z2;
    }

    @Override // wv3
    public final void a(r18 r18Var) {
        int i;
        this.j.getClass();
        String str = ojf.a;
        int i2 = r18Var.b;
        int i3 = r18Var.c;
        byte[] bArr = r18Var.a;
        this.g += r18Var.a();
        this.j.e(r18Var.a(), r18Var);
        while (true) {
            int b = dpg.b(bArr, i2, i3, this.h);
            if (b == i3) {
                h(i2, i3, bArr);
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
                h(i2, i5, bArr);
            }
            int i8 = i3 - i5;
            long j = this.g - i8;
            g(i8, i7 < 0 ? -i7 : 0, j, this.m);
            i(j, i4, this.m);
            i2 = i5 + i6;
        }
    }

    @Override // wv3
    public final void b() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        dpg.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        wf5 wf5Var = this.k;
        if (wf5Var != null) {
            wf5Var.k = false;
            wf5Var.o = false;
            vf5 vf5Var = wf5Var.n;
            vf5Var.b = false;
            vf5Var.a = false;
        }
    }

    @Override // wv3
    public final void d() {
        this.j.getClass();
        String str = ojf.a;
        this.a.d.d(0);
        g(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        g(0, 0, this.g, this.m);
    }

    @Override // wv3
    public final void e(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // wv3
    public final void f(g84 g84Var, ldf ldfVar) {
        ldfVar.a();
        ldfVar.b();
        this.i = ldfVar.e;
        ldfVar.b();
        p8f D1 = g84Var.D1(ldfVar.d, 2);
        this.j = D1;
        this.k = new wf5(D1, this.b, this.c);
        this.a.b(g84Var, ldfVar);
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
    public final void g(int i, int i2, long j, long j2) {
        int i3;
        boolean z;
        fl7 fl7Var;
        wf5 wf5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        jv4 jv4Var = this.a.d;
        if (!this.l || this.k.c) {
            fl7 fl7Var2 = this.d;
            fl7Var2.b(i2);
            fl7 fl7Var3 = this.e;
            fl7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = fl7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    nl7 k = dpg.k(3, fl7Var2.e, fl7Var2.d);
                    jv4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    fl7Var2.c();
                } else if (fl7Var3.c) {
                    du4 du4Var = new du4(fl7Var3.d, 4, fl7Var3.e);
                    int i6 = du4Var.i();
                    int i7 = du4Var.i();
                    du4Var.m();
                    this.k.e.append(i6, new ml7(i6, i7, du4Var.g()));
                    fl7Var3.c();
                }
            } else if (z8 && fl7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(fl7Var2.d, fl7Var2.e));
                arrayList.add(Arrays.copyOf(fl7Var3.d, fl7Var3.e));
                nl7 k2 = dpg.k(3, fl7Var2.e, fl7Var2.d);
                int i8 = k2.s;
                du4 du4Var2 = new du4(fl7Var3.d, 4, fl7Var3.e);
                int i9 = du4Var2.i();
                int i10 = du4Var2.i();
                du4Var2.m();
                i3 = 2;
                ml7 ml7Var = new ml7(i9, i10, du4Var2.g());
                int i11 = k2.a;
                int i12 = k2.b;
                z = false;
                int i13 = k2.c;
                byte[] bArr = dk2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
                p8f p8fVar = this.j;
                vo4 vo4Var = new vo4();
                vo4Var.a = this.i;
                vo4Var.r = ch7.n("video/mp2t");
                vo4Var.s = ch7.n("video/avc");
                vo4Var.k = format;
                vo4Var.z = k2.e;
                vo4Var.A = k2.f;
                vo4Var.K = new nl2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                vo4Var.H = k2.g;
                vo4Var.v = arrayList;
                vo4Var.u = i8;
                dja.s(vo4Var, p8fVar);
                this.l = true;
                jv4Var.o(i8);
                this.k.d.append(k2.d, k2);
                this.k.e.append(i9, ml7Var);
                fl7Var2.c();
                fl7Var3.c();
            }
            fl7Var = this.f;
            if (fl7Var.b(i2)) {
                int m = dpg.m(fl7Var.e, fl7Var.d);
                byte[] bArr2 = fl7Var.d;
                r18 r18Var = this.o;
                r18Var.L(m, bArr2);
                r18Var.N(4);
                jv4Var.a(j2, r18Var);
            }
            wf5Var = this.k;
            z2 = this.l;
            if (wf5Var.i != 9) {
                if (wf5Var.c) {
                    vf5 vf5Var = wf5Var.n;
                    vf5 vf5Var2 = wf5Var.m;
                    if (vf5Var.a) {
                        if (vf5Var2.a) {
                            nl7 nl7Var = vf5Var.c;
                            nl7Var.getClass();
                            nl7 nl7Var2 = vf5Var2.c;
                            nl7Var2.getClass();
                            int i14 = nl7Var2.m;
                            if (vf5Var.f == vf5Var2.f) {
                                if (vf5Var.g == vf5Var2.g) {
                                    if (vf5Var.h == vf5Var2.h) {
                                        if (vf5Var.i) {
                                            if (vf5Var2.i) {
                                            }
                                        }
                                        int i15 = vf5Var.d;
                                        int i16 = vf5Var2.d;
                                        if (i15 != i16) {
                                            if (i15 != 0) {
                                            }
                                        }
                                        int i17 = nl7Var.m;
                                        if (i17 == 0) {
                                            if (i14 == 0) {
                                                if (vf5Var.m == vf5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i17 == 1) {
                                            if (i14 == 1) {
                                                if (vf5Var.o == vf5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = vf5Var.k;
                                        if (z9 == vf5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (wf5Var.b) {
                    vf5 vf5Var3 = wf5Var.n;
                    z3 = vf5Var3.b && ((i5 = vf5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = wf5Var.s;
                }
                boolean z10 = wf5Var.r;
                i4 = wf5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    wf5Var.r = z5;
                    wf5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                wf5Var.r = z5;
                wf5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && wf5Var.o) {
                long j4 = wf5Var.j;
                int i18 = i + ((int) (j - j4));
                j3 = wf5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = wf5Var.p;
                    if (j4 != j5) {
                        wf5Var.a.a(j3, wf5Var.r ? 1 : 0, (int) (j4 - j5), i18, null);
                    }
                }
            }
            wf5Var.p = wf5Var.j;
            wf5Var.q = wf5Var.l;
            wf5Var.r = z;
            wf5Var.o = true;
            if (wf5Var.b) {
            }
            boolean z102 = wf5Var.r;
            i4 = wf5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            wf5Var.r = z5;
            wf5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        fl7Var = this.f;
        if (fl7Var.b(i2)) {
        }
        wf5Var = this.k;
        z2 = this.l;
        if (wf5Var.i != 9) {
        }
        if (z2) {
            long j42 = wf5Var.j;
            int i182 = i + ((int) (j - j42));
            j3 = wf5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        wf5Var.p = wf5Var.j;
        wf5Var.q = wf5Var.l;
        wf5Var.r = z;
        wf5Var.o = true;
        if (wf5Var.b) {
        }
        boolean z1022 = wf5Var.r;
        i4 = wf5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        wf5Var.r = z5;
        wf5Var.i = 24;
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
    public final void h(int i, int i2, byte[] bArr) {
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
        wf5 wf5Var = this.k;
        SparseArray sparseArray = wf5Var.e;
        du4 du4Var = wf5Var.f;
        if (wf5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = wf5Var.g;
            int length = bArr2.length;
            int i9 = wf5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                wf5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, wf5Var.h, i8);
            int i10 = wf5Var.h + i8;
            wf5Var.h = i10;
            du4Var.e = wf5Var.g;
            du4Var.b = 0;
            du4Var.c = 0;
            du4Var.a = i10;
            du4Var.d = 0;
            du4Var.c();
            if (du4Var.d(8)) {
                du4Var.m();
                int h = du4Var.h(2);
                du4Var.n(5);
                if (du4Var.e()) {
                    du4Var.i();
                    if (du4Var.e()) {
                        int i11 = du4Var.i();
                        if (!wf5Var.c) {
                            wf5Var.k = false;
                            vf5 vf5Var = wf5Var.n;
                            vf5Var.e = i11;
                            vf5Var.b = true;
                            return;
                        }
                        if (du4Var.e()) {
                            int i12 = du4Var.i();
                            if (sparseArray.indexOfKey(i12) < 0) {
                                wf5Var.k = false;
                                return;
                            }
                            ml7 ml7Var = (ml7) sparseArray.get(i12);
                            SparseArray sparseArray2 = wf5Var.d;
                            int i13 = ml7Var.a;
                            boolean z5 = ml7Var.b;
                            nl7 nl7Var = (nl7) sparseArray2.get(i13);
                            boolean z6 = nl7Var.j;
                            int i14 = nl7Var.n;
                            int i15 = nl7Var.l;
                            if (z6) {
                                if (!du4Var.d(2)) {
                                    return;
                                } else {
                                    du4Var.n(2);
                                }
                            }
                            if (du4Var.d(i15)) {
                                int h2 = du4Var.h(i15);
                                if (nl7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!du4Var.d(1)) {
                                        return;
                                    }
                                    z = du4Var.g();
                                    if (z) {
                                        if (du4Var.d(1)) {
                                            z2 = du4Var.g();
                                            z3 = true;
                                            z4 = wf5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!du4Var.e()) {
                                                return;
                                            } else {
                                                i3 = du4Var.i();
                                            }
                                            i4 = nl7Var.m;
                                            if (i4 != 0) {
                                                if (!du4Var.d(i14)) {
                                                    return;
                                                }
                                                i5 = du4Var.h(i14);
                                                if (z5 && !z) {
                                                    if (du4Var.e()) {
                                                        i7 = du4Var.j();
                                                        i6 = 0;
                                                        j = 0;
                                                        vf5 vf5Var2 = wf5Var.n;
                                                        vf5Var2.c = nl7Var;
                                                        vf5Var2.d = h;
                                                        vf5Var2.e = i11;
                                                        vf5Var2.f = h2;
                                                        vf5Var2.g = i12;
                                                        vf5Var2.h = z;
                                                        vf5Var2.i = z3;
                                                        vf5Var2.j = z2;
                                                        vf5Var2.k = z4;
                                                        vf5Var2.l = i3;
                                                        vf5Var2.m = i5;
                                                        vf5Var2.n = i7;
                                                        vf5Var2.o = i6;
                                                        vf5Var2.p = j;
                                                        vf5Var2.a = true;
                                                        vf5Var2.b = true;
                                                        wf5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !nl7Var.o) {
                                                    if (du4Var.e()) {
                                                        int j2 = du4Var.j();
                                                        if (!z5 || z) {
                                                            i6 = j2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            j = 0;
                                                            vf5 vf5Var22 = wf5Var.n;
                                                            vf5Var22.c = nl7Var;
                                                            vf5Var22.d = h;
                                                            vf5Var22.e = i11;
                                                            vf5Var22.f = h2;
                                                            vf5Var22.g = i12;
                                                            vf5Var22.h = z;
                                                            vf5Var22.i = z3;
                                                            vf5Var22.j = z2;
                                                            vf5Var22.k = z4;
                                                            vf5Var22.l = i3;
                                                            vf5Var22.m = i5;
                                                            vf5Var22.n = i7;
                                                            vf5Var22.o = i6;
                                                            vf5Var22.p = j;
                                                            vf5Var22.a = true;
                                                            vf5Var22.b = true;
                                                            wf5Var.k = false;
                                                        }
                                                        if (du4Var.e()) {
                                                            j = du4Var.j();
                                                            i7 = 0;
                                                            i6 = j2;
                                                            i5 = 0;
                                                            vf5 vf5Var222 = wf5Var.n;
                                                            vf5Var222.c = nl7Var;
                                                            vf5Var222.d = h;
                                                            vf5Var222.e = i11;
                                                            vf5Var222.f = h2;
                                                            vf5Var222.g = i12;
                                                            vf5Var222.h = z;
                                                            vf5Var222.i = z3;
                                                            vf5Var222.j = z2;
                                                            vf5Var222.k = z4;
                                                            vf5Var222.l = i3;
                                                            vf5Var222.m = i5;
                                                            vf5Var222.n = i7;
                                                            vf5Var222.o = i6;
                                                            vf5Var222.p = j;
                                                            vf5Var222.a = true;
                                                            vf5Var222.b = true;
                                                            wf5Var.k = false;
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
                                            vf5 vf5Var2222 = wf5Var.n;
                                            vf5Var2222.c = nl7Var;
                                            vf5Var2222.d = h;
                                            vf5Var2222.e = i11;
                                            vf5Var2222.f = h2;
                                            vf5Var2222.g = i12;
                                            vf5Var2222.h = z;
                                            vf5Var2222.i = z3;
                                            vf5Var2222.j = z2;
                                            vf5Var2222.k = z4;
                                            vf5Var2222.l = i3;
                                            vf5Var2222.m = i5;
                                            vf5Var2222.n = i7;
                                            vf5Var2222.o = i6;
                                            vf5Var2222.p = j;
                                            vf5Var2222.a = true;
                                            vf5Var2222.b = true;
                                            wf5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (wf5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = nl7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                j = 0;
                                vf5 vf5Var22222 = wf5Var.n;
                                vf5Var22222.c = nl7Var;
                                vf5Var22222.d = h;
                                vf5Var22222.e = i11;
                                vf5Var22222.f = h2;
                                vf5Var22222.g = i12;
                                vf5Var22222.h = z;
                                vf5Var22222.i = z3;
                                vf5Var22222.j = z2;
                                vf5Var22222.k = z4;
                                vf5Var22222.l = i3;
                                vf5Var22222.m = i5;
                                vf5Var22222.n = i7;
                                vf5Var22222.o = i6;
                                vf5Var22222.p = j;
                                vf5Var22222.a = true;
                                vf5Var22222.b = true;
                                wf5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        wf5 wf5Var = this.k;
        boolean z = this.n;
        wf5Var.i = i;
        wf5Var.l = j2;
        wf5Var.j = j;
        wf5Var.s = z;
        if (!wf5Var.b || i != 1) {
            if (!wf5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        vf5 vf5Var = wf5Var.m;
        wf5Var.m = wf5Var.n;
        wf5Var.n = vf5Var;
        vf5Var.b = false;
        vf5Var.a = false;
        wf5Var.h = 0;
        wf5Var.k = true;
    }

    @Override // wv3
    public final void c() {
    }
}
