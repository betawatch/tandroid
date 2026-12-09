// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class zse {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = nu3.d;
        int i2 = pu3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = nu3.d;
        int i2 = pu3.a;
        return j2;
    }

    public static final long c(int i, ru3 ru3Var) {
        if (ru3Var.compareTo(ru3.d) > 0) {
            return d(i, ru3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, ru3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, ru3 ru3Var) {
        TimeUnit timeUnit = ru3Var.a;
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
