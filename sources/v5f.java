// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class v5f {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = px3.d;
        int i2 = rx3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = px3.d;
        int i2 = rx3.a;
        return j2;
    }

    public static final long c(int i, tx3 tx3Var) {
        if (tx3Var.compareTo(tx3.d) > 0) {
            return d(i, tx3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, tx3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, tx3 tx3Var) {
        TimeUnit timeUnit = tx3Var.a;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long convert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-convert) <= j && j <= convert) {
            return b(timeUnit2.convert(j, timeUnit));
        }
        long convert2 = TimeUnit.MILLISECONDS.convert(j, timeUnit);
        long j2 = convert2 >= -4611686018427387903L ? 4611686018427387903L : -4611686018427387903L;
        convert2 = j2;
        return a(convert2);
    }
}
