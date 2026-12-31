// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z43 implements khb {
    public static final l61 c = new l61(new v41(3), ko7.b);
    public final vr5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z43(wd9 wd9Var) {
        long j;
        int i = wd9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            mp4 listIterator = wd9Var.listIterator(0);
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
            vr5 vr5Var = y43Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = vr5.u(vr5Var);
                this.b = new long[]{j5};
                return;
            } else {
                mp4 mp4Var = vr5.b;
                this.a = vr5.v(vr5Var, wd9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        wd9 x = vr5.x(c, wd9Var);
        int i3 = 0;
        while (i2 < x.d) {
            y43 y43Var2 = (y43) x.get(i2);
            long j6 = y43Var2.b;
            long j7 = y43Var2.c;
            vr5 vr5Var2 = y43Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((vr5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, vr5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        log.g("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, vr5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(wd9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(vr5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = vr5.q(arrayList);
    }

    @Override // khb
    public final long F(int i) {
        a7i.f(i < this.a.size());
        return this.b[i];
    }

    @Override // khb
    public final List Z(long j) {
        int f = pjf.f(this.b, j, false);
        if (f != -1) {
            return (vr5) this.a.get(f);
        }
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // khb
    public final int e(long j) {
        int b = pjf.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // khb
    public final int y0() {
        return this.a.size();
    }
}
