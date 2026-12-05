// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wdc implements ea4 {
    public final byte a;
    public final int b;
    public final List c;
    public final l48 d;
    public final SparseIntArray e;
    public final md f;
    public final zlb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final i49 k;
    public fn4 l;
    public ga4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public zdc r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public wdc(int i, int i2, zlb zlbVar, h0c h0cVar, md mdVar) {
        this.f = mdVar;
        this.a = i;
        this.b = i2;
        this.g = zlbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(h0cVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(h0cVar);
        }
        this.d = new l48(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new i49((byte) 1);
        this.m = ga4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (zdc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new f5a(new dkb(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // ea4
    public final int b(fa4 fa4Var, u21 u21Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((bd3) fa4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            i49 i49Var = this.k;
            if (j2 != -1 && !z2 && !i49Var.d) {
                int i = this.t;
                h0c h0cVar = i49Var.b;
                l48 l48Var = i49Var.c;
                if (i <= 0) {
                    i49Var.a((bd3) fa4Var);
                    return 0;
                }
                if (i49Var.f) {
                    if (i49Var.h == -9223372036854775807L) {
                        i49Var.a((bd3) fa4Var);
                        return 0;
                    }
                    if (i49Var.e) {
                        long j4 = i49Var.g;
                        if (j4 == -9223372036854775807L) {
                            i49Var.a((bd3) fa4Var);
                            return 0;
                        }
                        i49Var.i = h0cVar.c(i49Var.h) - h0cVar.b(j4);
                        i49Var.a((bd3) fa4Var);
                        return 0;
                    }
                    bd3 bd3Var = (bd3) fa4Var;
                    int min = (int) Math.min(112800L, bd3Var.c);
                    if (bd3Var.d != 0) {
                        u21Var.a = 0L;
                        return 1;
                    }
                    l48Var.K(min);
                    bd3Var.f = 0;
                    bd3Var.d(l48Var.a, 0, min, false);
                    int i2 = l48Var.b;
                    int i3 = l48Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (l48Var.a[i2] == 71) {
                            j = aaf.a(l48Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    i49Var.g = j;
                    i49Var.e = true;
                    return 0;
                }
                bd3 bd3Var2 = (bd3) fa4Var;
                long j5 = bd3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (bd3Var2.d != j6) {
                    u21Var.a = j6;
                    return 1;
                }
                l48Var.K(min2);
                bd3Var2.f = 0;
                bd3Var2.d(l48Var.a, 0, min2, false);
                int i4 = l48Var.b;
                int i5 = l48Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = l48Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * rt7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = aaf.a(l48Var, i6, i);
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
                i49Var.h = j3;
                i49Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = i49Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    fn4 fn4Var = new fn4(new aje(), new xp(this.t, i49Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = fn4Var;
                    this.m.m0(fn4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.m0(new od0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((bd3) fa4Var).d != 0) {
                    u21Var.a = 0L;
                    return b;
                }
            }
            fn4 fn4Var2 = this.l;
            r2 = z;
            if (fn4Var2 != null) {
                r2 = z;
                if (fn4Var2.c != null) {
                    return fn4Var2.a((bd3) fa4Var, u21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        l48 l48Var2 = this.d;
        byte[] bArr2 = l48Var2.a;
        if (9400 - l48Var2.b < 188) {
            int a2 = l48Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, l48Var2.b, bArr2, r2, a2);
            }
            l48Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = l48Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = l48Var2.b;
                int i11 = l48Var2.c;
                byte[] bArr3 = l48Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                l48Var2.N(i12);
                int i13 = i12 + rt7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw o48.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = l48Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = l48Var2.m();
                if ((8388608 & m) != 0) {
                    l48Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                zdc zdcVar = (m & 16) != 0 ? (zdc) sparseArray.get(i17) : null;
                if (zdcVar == null) {
                    l48Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        l48Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        zdcVar.d();
                    }
                }
                if (z3) {
                    int A = l48Var2.A();
                    i16 |= (l48Var2.A() & 64) != 0 ? b4 : r2;
                    l48Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    l48Var2.M(i13);
                    zdcVar.a(i16, l48Var2);
                    l48Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                l48Var2.N(i13);
                return r2;
            }
            int i20 = l48Var2.c;
            int read = ((bd3) fa4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    zdc zdcVar2 = (zdc) sparseArray.valueAt(i21);
                    if (zdcVar2 instanceof ld8) {
                        ld8 ld8Var = (ld8) zdcVar2;
                        byte b6 = (!z2 || ld8Var.e()) ? b : r2;
                        byte b7 = ld8Var.c;
                        if (((b7 == 3 && ld8Var.j == -1) || b7 == b) && ((!z2 || !(ld8Var.a instanceof ci5)) && b6 != 0)) {
                            ld8Var.a(1, new l48());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            l48Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(fa4 fa4Var) {
        byte[] bArr = this.d.a;
        bd3 bd3Var = (bd3) fa4Var;
        bd3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * rt7.R2) + i] != 71) {
                    break;
                }
            }
            bd3Var.l(i, false);
            return true;
        }
        return false;
    }

    @Override // ea4
    public final void d(long j, long j2) {
        fn4 fn4Var;
        q4f.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            h0c h0cVar = (h0c) list.get(i);
            boolean z = h0cVar.e() == -9223372036854775807L;
            if (!z) {
                long d = h0cVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                h0cVar.g(j2);
            }
        }
        if (j2 != 0 && (fn4Var = this.l) != null) {
            fn4Var.d(j2);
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
                ((zdc) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // ea4
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        if ((this.b & 1) == 0) {
            ga4Var = new bl4(ga4Var, this.g);
        }
        this.m = ga4Var;
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
