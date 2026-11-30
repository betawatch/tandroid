// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class z8c implements n84 {
    public final byte a;
    public final int b;
    public final List c;
    public final b08 d;
    public final SparseIntArray e;
    public final dd f;
    public final ghb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final wz8 k;
    public zk4 l;
    public p84 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public c9c r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public z8c(int i, int i2, ghb ghbVar, kvb kvbVar, dd ddVar) {
        this.f = ddVar;
        this.a = i;
        this.b = i2;
        this.g = ghbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(kvbVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(kvbVar);
        }
        this.d = new b08(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new wz8((byte) 1);
        this.m = p84.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (c9c) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new x0a(new z9b(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // n84
    public final int b(o84 o84Var, w11 w11Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((lb3) o84Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            wz8 wz8Var = this.k;
            if (j2 != -1 && !z2 && !wz8Var.d) {
                int i = this.t;
                kvb kvbVar = wz8Var.b;
                b08 b08Var = wz8Var.c;
                if (i <= 0) {
                    wz8Var.a((lb3) o84Var);
                    return 0;
                }
                if (wz8Var.f) {
                    if (wz8Var.h == -9223372036854775807L) {
                        wz8Var.a((lb3) o84Var);
                        return 0;
                    }
                    if (wz8Var.e) {
                        long j4 = wz8Var.g;
                        if (j4 == -9223372036854775807L) {
                            wz8Var.a((lb3) o84Var);
                            return 0;
                        }
                        wz8Var.i = kvbVar.c(wz8Var.h) - kvbVar.b(j4);
                        wz8Var.a((lb3) o84Var);
                        return 0;
                    }
                    lb3 lb3Var = (lb3) o84Var;
                    int min = (int) Math.min(112800L, lb3Var.c);
                    if (lb3Var.d != 0) {
                        w11Var.a = 0L;
                        return 1;
                    }
                    b08Var.K(min);
                    lb3Var.f = 0;
                    lb3Var.d(b08Var.a, 0, min, false);
                    int i2 = b08Var.b;
                    int i3 = b08Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (b08Var.a[i2] == 71) {
                            j = p3f.a(b08Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    wz8Var.g = j;
                    wz8Var.e = true;
                    return 0;
                }
                lb3 lb3Var2 = (lb3) o84Var;
                long j5 = lb3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (lb3Var2.d != j6) {
                    w11Var.a = j6;
                    return 1;
                }
                b08Var.K(min2);
                lb3Var2.f = 0;
                lb3Var2.d(b08Var.a, 0, min2, false);
                int i4 = b08Var.b;
                int i5 = b08Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = b08Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * ep7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = p3f.a(b08Var, i6, i);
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
                wz8Var.h = j3;
                wz8Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = wz8Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    zk4 zk4Var = new zk4(new pde(), new kp(this.t, wz8Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = zk4Var;
                    this.m.m0(zk4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.m0(new qc0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((lb3) o84Var).d != 0) {
                    w11Var.a = 0L;
                    return b;
                }
            }
            zk4 zk4Var2 = this.l;
            r2 = z;
            if (zk4Var2 != null) {
                r2 = z;
                if (zk4Var2.c != null) {
                    return zk4Var2.a((lb3) o84Var, w11Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        b08 b08Var2 = this.d;
        byte[] bArr2 = b08Var2.a;
        if (9400 - b08Var2.b < 188) {
            int a2 = b08Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, b08Var2.b, bArr2, r2, a2);
            }
            b08Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = b08Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = b08Var2.b;
                int i11 = b08Var2.c;
                byte[] bArr3 = b08Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                b08Var2.N(i12);
                int i13 = i12 + ep7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw e08.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = b08Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = b08Var2.m();
                if ((8388608 & m) != 0) {
                    b08Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                c9c c9cVar = (m & 16) != 0 ? (c9c) sparseArray.get(i17) : null;
                if (c9cVar == null) {
                    b08Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        b08Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        c9cVar.d();
                    }
                }
                if (z3) {
                    int A = b08Var2.A();
                    i16 |= (b08Var2.A() & 64) != 0 ? b4 : r2;
                    b08Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    b08Var2.M(i13);
                    c9cVar.a(i16, b08Var2);
                    b08Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                b08Var2.N(i13);
                return r2;
            }
            int i20 = b08Var2.c;
            int read = ((lb3) o84Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    c9c c9cVar2 = (c9c) sparseArray.valueAt(i21);
                    if (c9cVar2 instanceof b98) {
                        b98 b98Var = (b98) c9cVar2;
                        byte b6 = (!z2 || b98Var.e()) ? b : r2;
                        byte b7 = b98Var.c;
                        if (((b7 == 3 && b98Var.j == -1) || b7 == b) && ((!z2 || !(b98Var.a instanceof xe5)) && b6 != 0)) {
                            b98Var.a(1, new b08());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            b08Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(o84 o84Var) {
        byte[] bArr = this.d.a;
        lb3 lb3Var = (lb3) o84Var;
        lb3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * ep7.R2) + i] != 71) {
                    break;
                }
            }
            lb3Var.m(i, false);
            return true;
        }
        return false;
    }

    @Override // n84
    public final void d(long j, long j2) {
        zk4 zk4Var;
        yye.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            kvb kvbVar = (kvb) list.get(i);
            boolean z = kvbVar.e() == -9223372036854775807L;
            if (!z) {
                long d = kvbVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                kvbVar.g(j2);
            }
        }
        if (j2 != 0 && (zk4Var = this.l) != null) {
            zk4Var.d(j2);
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
                ((c9c) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        if ((this.b & 1) == 0) {
            p84Var = new si4(p84Var, this.g);
        }
        this.m = p84Var;
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
