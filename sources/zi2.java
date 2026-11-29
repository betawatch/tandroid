// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zi2 implements s1a {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public zi2(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length <= 0) {
            this.f = 0L;
        } else {
            int i = length - 1;
            this.f = jArr2[i] + jArr3[i];
        }
    }

    @Override // s1a
    public final boolean c() {
        return true;
    }

    @Override // s1a
    public final boolean d() {
        return false;
    }

    @Override // s1a
    public final r1a e(long j) {
        long[] jArr = this.e;
        int f = ifc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.c;
        u1a u1aVar = new u1a(j2, jArr2[f]);
        if (j2 >= j || f == this.a - 1) {
            return new r1a(u1aVar, u1aVar);
        }
        int i = f + 1;
        return new r1a(u1aVar, new u1a(jArr[i], jArr2[i]));
    }

    @Override // s1a
    public final long h() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
