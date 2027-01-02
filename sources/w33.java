// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w33 implements ccb {
    public static final f61 c = new f61(new p41(3), wl7.b);
    public final xp5 a;
    public final long[] b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w33(da9 da9Var) {
        long j;
        int i = da9Var.d;
        long j2 = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            sn4 listIterator = da9Var.listIterator(0);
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
            v33 v33Var = (v33) next;
            long j3 = v33Var.b;
            long j4 = v33Var.c;
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            xp5 xp5Var = v33Var.a;
            if (j4 == -9223372036854775807L) {
                this.a = xp5.u(xp5Var);
                this.b = new long[]{j5};
                return;
            } else {
                sn4 sn4Var = xp5.b;
                this.a = xp5.v(xp5Var, da9.e);
                this.b = new long[]{j5, j4 + j5};
                return;
            }
        }
        long[] jArr = new long[i << 1];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        da9 x = xp5.x(c, da9Var);
        int i3 = 0;
        while (i2 < x.d) {
            v33 v33Var2 = (v33) x.get(i2);
            long j6 = v33Var2.b;
            long j7 = v33Var2.c;
            xp5 xp5Var2 = v33Var2.a;
            j6 = j6 == j2 ? 0L : j6;
            long j8 = j6 + j7;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j9 = this.b[i4];
                if (j9 >= j6) {
                    if (j9 == j6 && ((xp5) arrayList.get(i4)).isEmpty()) {
                        arrayList.set(i4, xp5Var2);
                        j = j2;
                    } else {
                        j = j2;
                        dog.g("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.b[i4] = j6;
                        arrayList.set(i4, xp5Var2);
                    }
                    if (j7 == j) {
                        this.b[i3] = j8;
                        arrayList.add(da9.e);
                        i3++;
                    }
                    i2++;
                    j2 = j;
                }
            }
            j = j2;
            this.b[i3] = j6;
            arrayList.add(xp5Var2);
            i3++;
            if (j7 == j) {
            }
            i2++;
            j2 = j;
        }
        this.a = xp5.q(arrayList);
    }

    @Override // ccb
    public final List Q(long j) {
        int f = ojf.f(this.b, j, false);
        if (f != -1) {
            return (xp5) this.a.get(f);
        }
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // ccb
    public final int T() {
        return this.a.size();
    }

    @Override // ccb
    public final int a(long j) {
        int b = ojf.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override // ccb
    public final long v(int i) {
        d7i.f(i < this.a.size());
        return this.b[i];
    }
}
