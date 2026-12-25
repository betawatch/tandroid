// default package

import android.app.ActivityManager;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class xd8 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = yd8.d;
        boolean z = true;
        if (!ife.a("robolectric", Build.FINGERPRINT) && (((classLoader = yd8.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}
