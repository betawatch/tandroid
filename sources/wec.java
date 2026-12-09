// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wec implements ma4 {
    public final byte a;
    public final int b;
    public final List c;
    public final z58 d;
    public final SparseIntArray e;
    public final qd f;
    public final dnb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final a69 k;
    public ln4 l;
    public oa4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public zec r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public wec(int i, int i2, dnb dnbVar, i1c i1cVar, qd qdVar) {
        this.f = qdVar;
        this.a = i;
        this.b = i2;
        this.g = dnbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(i1cVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(i1cVar);
        }
        this.d = new z58(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new a69((byte) 1);
        this.m = oa4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (zec) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new j6a(new vec(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // ma4
    public final int b(na4 na4Var, e31 e31Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((md3) na4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            a69 a69Var = this.k;
            if (j2 != -1 && !z2 && !a69Var.d) {
                int i = this.t;
                i1c i1cVar = a69Var.b;
                z58 z58Var = a69Var.c;
                if (i <= 0) {
                    a69Var.a((md3) na4Var);
                    return 0;
                }
                if (a69Var.f) {
                    if (a69Var.h == -9223372036854775807L) {
                        a69Var.a((md3) na4Var);
                        return 0;
                    }
                    if (a69Var.e) {
                        long j4 = a69Var.g;
                        if (j4 == -9223372036854775807L) {
                            a69Var.a((md3) na4Var);
                            return 0;
                        }
                        a69Var.i = i1cVar.c(a69Var.h) - i1cVar.b(j4);
                        a69Var.a((md3) na4Var);
                        return 0;
                    }
                    md3 md3Var = (md3) na4Var;
                    int min = (int) Math.min(112800L, md3Var.c);
                    if (md3Var.d != 0) {
                        e31Var.a = 0L;
                        return 1;
                    }
                    z58Var.K(min);
                    md3Var.f = 0;
                    md3Var.d(z58Var.a, 0, min, false);
                    int i2 = z58Var.b;
                    int i3 = z58Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (z58Var.a[i2] == 71) {
                            j = cbf.a(z58Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    a69Var.g = j;
                    a69Var.e = true;
                    return 0;
                }
                md3 md3Var2 = (md3) na4Var;
                long j5 = md3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (md3Var2.d != j6) {
                    e31Var.a = j6;
                    return 1;
                }
                z58Var.K(min2);
                md3Var2.f = 0;
                md3Var2.d(z58Var.a, 0, min2, false);
                int i4 = z58Var.b;
                int i5 = z58Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = z58Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * dv7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = cbf.a(z58Var, i6, i);
                                if (a != -9223372036854775807L) {
                                    j3 = a;
                                    break;
                                }
                            }
                        }
                        i7++;
                    }
                    i6--;
                }
                a69Var.h = j3;
                a69Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = a69Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    ln4 ln4Var = new ln4(new yje(), new jq(this.t, a69Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = ln4Var;
                    this.m.x0(ln4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.x0(new yd0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((md3) na4Var).d != 0) {
                    e31Var.a = 0L;
                    return b;
                }
            }
            ln4 ln4Var2 = this.l;
            r2 = z;
            if (ln4Var2 != null) {
                r2 = z;
                if (ln4Var2.c != null) {
                    return ln4Var2.a((md3) na4Var, e31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        z58 z58Var2 = this.d;
        byte[] bArr2 = z58Var2.a;
        if (9400 - z58Var2.b < 188) {
            int a2 = z58Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, z58Var2.b, bArr2, r2, a2);
            }
            z58Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = z58Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = z58Var2.b;
                int i11 = z58Var2.c;
                byte[] bArr3 = z58Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                z58Var2.N(i12);
                int i13 = i12 + dv7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw c68.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = z58Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = z58Var2.m();
                if ((8388608 & m) != 0) {
                    z58Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                zec zecVar = (m & 16) != 0 ? (zec) sparseArray.get(i17) : null;
                if (zecVar == null) {
                    z58Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        z58Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        zecVar.d();
                    }
                }
                if (z3) {
                    int A = z58Var2.A();
                    i16 |= (z58Var2.A() & 64) != 0 ? b4 : r2;
                    z58Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    z58Var2.M(i13);
                    zecVar.a(i16, z58Var2);
                    z58Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                z58Var2.N(i13);
                return r2;
            }
            int i20 = z58Var2.c;
            int read = ((md3) na4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    zec zecVar2 = (zec) sparseArray.valueAt(i21);
                    if (zecVar2 instanceof xe8) {
                        xe8 xe8Var = (xe8) zecVar2;
                        byte b6 = (!z2 || xe8Var.e()) ? b : r2;
                        byte b7 = xe8Var.c;
                        if (((b7 == 3 && xe8Var.j == -1) || b7 == b) && ((!z2 || !(xe8Var.a instanceof mj5)) && b6 != 0)) {
                            xe8Var.a(1, new z58());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            z58Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(na4 na4Var) {
        byte[] bArr = this.d.a;
        md3 md3Var = (md3) na4Var;
        md3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * dv7.R2) + i] != 71) {
                    break;
                }
            }
            md3Var.l(i, false);
            return true;
        }
        return false;
    }

    @Override // ma4
    public final void d(long j, long j2) {
        ln4 ln4Var;
        p5f.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            i1c i1cVar = (i1c) list.get(i);
            boolean z = i1cVar.e() == -9223372036854775807L;
            if (!z) {
                long d = i1cVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                i1cVar.g(j2);
            }
        }
        if (j2 != 0 && (ln4Var = this.l) != null) {
            ln4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 >= sparseArray.size()) {
                this.s = 0;
                return;
            } else {
                ((zec) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        if ((this.b & 1) == 0) {
            oa4Var = new hl4(oa4Var, this.g);
        }
        this.m = oa4Var;
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
