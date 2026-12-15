// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class yqd {
    public static final kqd a;

    static {
        kqd kqdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            kqdVar = new kqd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            kqdVar = new kqd((byte) 1);
        }
        a = kqdVar;
    }
}
