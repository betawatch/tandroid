// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class y58 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = z58.d;
        boolean z = true;
        if (!t0e.a("robolectric", Build.FINGERPRINT) && (((classLoader = z58.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}
