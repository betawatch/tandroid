// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class xe8 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = ye8.d;
        boolean z = true;
        if (!mge.a("robolectric", Build.FINGERPRINT) && (((classLoader = ye8.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}
