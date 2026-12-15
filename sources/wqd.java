// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class wqd {
    public static final iqd a;

    static {
        iqd iqdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            iqdVar = new iqd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            iqdVar = new iqd((byte) 1);
        }
        a = iqdVar;
    }
}
