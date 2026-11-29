// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class x53 implements ihb {
    public static final d61 c = new d61(new p41(3), vm7.b);
    public final kq5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x53(bc9 bc9Var) {
        long j;
        int i = bc9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            iq5 listIterator = bc9Var.listIterator(0);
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
            w53 w53Var = (w53) next;
            long j3 = w53Var.b;
            long j4 = w53Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            kq5 kq5Var = w53Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = kq5.u(kq5Var);
                this.b = new long[]{j5};
                return;
            } else {
                iq5 iq5Var = kq5.b;
                this.a = kq5.v(kq5Var, bc9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        bc9 w = kq5.w(c, bc9Var);
        int i3 = 0;
        while (i2 < w.d) {
            w53 w53Var2 = (w53) w.get(i2);
            long j6 = w53Var2.b;
            long j7 = w53Var2.c;
            kq5 kq5Var2 = w53Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((kq5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, kq5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        rid.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, kq5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(bc9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(kq5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = kq5.q(arrayList);
    }

    @Override // ihb
    public final int b(long j) {
        int b = ifc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // ihb
    public final long i(int i) {
        kze.f(i < this.a.size());
        return this.b[i];
    }

    @Override // ihb
    public final List m(long j) {
        int f = ifc.f(this.b, j, false);
        if (f != -1) {
            return (kq5) this.a.get(f);
        }
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // ihb
    public final int q() {
        return this.a.size();
    }
}
