// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class y68 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = z68.d;
        boolean z = true;
        if (!iqg.a("robolectric", Build.FINGERPRINT) && (((classLoader = z68.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}
