// default package

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class y93 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (y93.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (y93.class) {
        }
    }

    public static synchronized void c() {
        synchronized (y93.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (y93.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}
