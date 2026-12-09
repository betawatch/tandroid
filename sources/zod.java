// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class zod {
    public static final lod a;

    static {
        lod lodVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            lodVar = new lod((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            lodVar = new lod((byte) 1);
        }
        a = lodVar;
    }
}
