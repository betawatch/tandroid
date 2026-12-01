// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class w53 implements kjb {
    public static final p51 c = new p51(new b41(3), co7.b);
    public final pr5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w53(ce9 ce9Var) {
        long j;
        int i = ce9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            nr5 listIterator = ce9Var.listIterator(0);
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
            v53 v53Var = (v53) next;
            long j3 = v53Var.b;
            long j4 = v53Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            pr5 pr5Var = v53Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = pr5.u(pr5Var);
                this.b = new long[]{j5};
                return;
            } else {
                nr5 nr5Var = pr5.b;
                this.a = pr5.v(pr5Var, ce9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        ce9 w = pr5.w(c, ce9Var);
        int i3 = 0;
        while (i2 < w.d) {
            v53 v53Var2 = (v53) w.get(i2);
            long j6 = v53Var2.b;
            long j7 = v53Var2.c;
            pr5 pr5Var2 = v53Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((pr5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, pr5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        ald.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, pr5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(ce9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(pr5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = pr5.q(arrayList);
    }

    @Override // kjb
    public final int h(long j) {
        int b = jhc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // kjb
    public final long u(int i) {
        x1f.f(i < this.a.size());
        return this.b[i];
    }

    @Override // kjb
    public final List w(long j) {
        int f = jhc.f(this.b, j, false);
        if (f != -1) {
            return (pr5) this.a.get(f);
        }
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // kjb
    public final int y() {
        return this.a.size();
    }
}
