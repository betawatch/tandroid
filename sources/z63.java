// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z63 implements vmb {
    public static final m61 c = new m61(new y41(3), rq7.b);
    public final cu5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z63(mh9 mh9Var) {
        long j;
        int i = mh9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            au5 listIterator = mh9Var.listIterator(0);
            Object next = listIterator.next();
            if (listIterator.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i2 < 4 && listIterator.hasNext()) {
                    sb.append(", ");
                    sb.append(listIterator.next());
                    i2++;
                }
                if (listIterator.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            y63 y63Var = (y63) next;
            long j3 = y63Var.b;
            long j4 = y63Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            cu5 cu5Var = y63Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = cu5.u(cu5Var);
                this.b = new long[]{j5};
                return;
            } else {
                au5 au5Var = cu5.b;
                this.a = cu5.v(cu5Var, mh9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        mh9 w = cu5.w(c, mh9Var);
        int i3 = 0;
        while (i2 < w.d) {
            y63 y63Var2 = (y63) w.get(i2);
            long j6 = y63Var2.b;
            long j7 = y63Var2.c;
            cu5 cu5Var2 = y63Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((cu5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, cu5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        ood.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, cu5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(mh9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(cu5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = cu5.q(arrayList);
    }

    @Override // vmb
    public final int g(long j) {
        int b = wkc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // vmb
    public final long i(int i) {
        p5f.f(i < this.a.size());
        return this.b[i];
    }

    @Override // vmb
    public final List m(long j) {
        int f = wkc.f(this.b, j, false);
        if (f != -1) {
            return (cu5) this.a.get(f);
        }
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // vmb
    public final int q() {
        return this.a.size();
    }
}
