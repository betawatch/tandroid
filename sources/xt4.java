// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xt4 implements k4a {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public xt4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // k4a
    public final boolean c() {
        return true;
    }

    @Override // k4a
    public final boolean d() {
        return false;
    }

    @Override // k4a
    public final j4a e(long j) {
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
            m4a m4aVar = new m4a(0L, this.d);
            return new j4a(m4aVar, m4aVar);
        }
        int f = hic.f(jArr, j, true);
        m4a m4aVar2 = new m4a(jArr[f], jArr2[f]);
        return new j4a(m4aVar2, m4aVar2);
    }

    @Override // k4a
    public final long h() {
        return this.c;
    }
}
