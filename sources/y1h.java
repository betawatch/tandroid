// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class y1h {
    public static int a(long j, long j2) {
        if (j > 0 && j2 > 0) {
            long g0 = ghe.g0(j, 8000000L, j2, RoundingMode.HALF_UP);
            if (g0 > 0 && g0 <= 2147483647L) {
                return (int) g0;
            }
        }
        return -2147483647;
    }
}
