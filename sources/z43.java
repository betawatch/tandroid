// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class z43 implements ygb {
    public static final e51 c = new e51(new q31(3), am7.b);
    public final op5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z43(rb9 rb9Var) {
        long j;
        int i = rb9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            mp5 listIterator = rb9Var.listIterator(0);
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
            y43 y43Var = (y43) next;
            long j3 = y43Var.b;
            long j4 = y43Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            op5 op5Var = y43Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = op5.u(op5Var);
                this.b = new long[]{j5};
                return;
            } else {
                mp5 mp5Var = op5.b;
                this.a = op5.v(op5Var, rb9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        rb9 w = op5.w(c, rb9Var);
        int i3 = 0;
        while (i2 < w.d) {
            y43 y43Var2 = (y43) w.get(i2);
            long j6 = y43Var2.b;
            long j7 = y43Var2.c;
            op5 op5Var2 = y43Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((op5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, op5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        bid.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, op5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(rb9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(op5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = op5.q(arrayList);
    }

    @Override // ygb
    public final int b(long j) {
        int b = xec.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // ygb
    public final long i(int i) {
        yye.f(i < this.a.size());
        return this.b[i];
    }

    @Override // ygb
    public final List l(long j) {
        int f = xec.f(this.b, j, false);
        if (f != -1) {
            return (op5) this.a.get(f);
        }
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // ygb
    public final int q() {
        return this.a.size();
    }
}
