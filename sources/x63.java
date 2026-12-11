// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class x63 implements rmb {
    public static final m61 c = new m61(new y41(3), eq7.b);
    public final bu5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x63(dh9 dh9Var) {
        long j;
        int i = dh9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            zt5 listIterator = dh9Var.listIterator(0);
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
            w63 w63Var = (w63) next;
            long j3 = w63Var.b;
            long j4 = w63Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            bu5 bu5Var = w63Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = bu5.u(bu5Var);
                this.b = new long[]{j5};
                return;
            } else {
                zt5 zt5Var = bu5.b;
                this.a = bu5.v(bu5Var, dh9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        dh9 w = bu5.w(c, dh9Var);
        int i3 = 0;
        while (i2 < w.d) {
            w63 w63Var2 = (w63) w.get(i2);
            long j6 = w63Var2.b;
            long j7 = w63Var2.c;
            bu5 bu5Var2 = w63Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((bu5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, bu5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        hod.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, bu5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(dh9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(bu5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = bu5.q(arrayList);
    }

    @Override // rmb
    public final int g(long j) {
        int b = nkc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // rmb
    public final long i(int i) {
        g5f.f(i < this.a.size());
        return this.b[i];
    }

    @Override // rmb
    public final List n(long j) {
        int f = nkc.f(this.b, j, false);
        if (f != -1) {
            return (bu5) this.a.get(f);
        }
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // rmb
    public final int s() {
        return this.a.size();
    }
}
