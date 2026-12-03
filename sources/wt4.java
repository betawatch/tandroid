// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wt4 implements j4a {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public wt4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // j4a
    public final boolean c() {
        return true;
    }

    @Override // j4a
    public final boolean d() {
        return false;
    }

    @Override // j4a
    public final i4a e(long j) {
        SparseArray sparseArray = this.a;
        int i = this.e;
        long[] jArr = (long[]) sparseArray.get(i);
        SparseArray sparseArray2 = this.b;
        long[] jArr2 = (long[]) sparseArray2.get(i);
        if (jArr == null || jArr2 == null) {
            jArr = (long[]) sparseArray.get(i);
            jArr2 = (long[]) sparseArray2.get(i);
            if (jArr == null || jArr2 == null) {
                jArr = (long[]) sparseArray.valueAt(0);
                jArr2 = (long[]) sparseArray2.valueAt(0);
            }
        }
        if (jArr.length == 0 || j < jArr[0]) {
            l4a l4aVar = new l4a(0L, this.d);
            return new i4a(l4aVar, l4aVar);
        }
        int f = gic.f(jArr, j, true);
        l4a l4aVar2 = new l4a(jArr[f], jArr2[f]);
        return new i4a(l4aVar2, l4aVar2);
    }

    @Override // j4a
    public final long h() {
        return this.c;
    }
}
