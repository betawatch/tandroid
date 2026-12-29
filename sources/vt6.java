// default package

import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vt6 implements b9a {
    public final nj2 a;
    public final SparseArray b;
    public final long c;
    public final int d;

    public vt6(SparseArray sparseArray, long j, int i, long j2, long j3) {
        nj2 nj2Var;
        int i2;
        this.b = sparseArray;
        this.c = j;
        this.d = i;
        List list = (List) sparseArray.get(i);
        if (list == null || list.isEmpty()) {
            nj2Var = null;
        } else {
            int size = list.size();
            int[] iArr = new int[size];
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            long[] jArr3 = new long[size];
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                ut6 ut6Var = (ut6) list.get(i4);
                jArr3[i4] = ut6Var.a;
                jArr[i4] = ut6Var.b;
            }
            while (true) {
                i2 = size - 1;
                if (i3 >= i2) {
                    break;
                }
                int i5 = i3 + 1;
                iArr[i3] = (int) (jArr[i5] - jArr[i3]);
                jArr2[i3] = jArr3[i5] - jArr3[i3];
                i3 = i5;
            }
            int i6 = i2;
            while (i6 > 0 && jArr3[i6] >= j) {
                i6--;
            }
            iArr[i6] = (int) ((j2 + j3) - jArr[i6]);
            jArr2[i6] = j - jArr3[i6];
            if (i6 < i2) {
                tgg.g("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i7 = i6 + 1;
                iArr = Arrays.copyOf(iArr, i7);
                jArr = Arrays.copyOf(jArr, i7);
                jArr2 = Arrays.copyOf(jArr2, i7);
                jArr3 = Arrays.copyOf(jArr3, i7);
            }
            nj2Var = new nj2(iArr, jArr, jArr2, jArr3);
        }
        this.a = nj2Var;
    }

    @Override // b9a
    public final boolean d() {
        List list = (List) this.b.get(this.d);
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // b9a
    public final boolean e() {
        return false;
    }

    @Override // b9a
    public final a9a f(long j) {
        nj2 nj2Var = this.a;
        if (nj2Var != null) {
            return nj2Var.f(j);
        }
        d9a d9aVar = d9a.c;
        return new a9a(d9aVar, d9aVar);
    }

    @Override // b9a
    public final long h() {
        return this.c;
    }
}
