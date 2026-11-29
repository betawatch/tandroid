// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class x1e {
    public static pd6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new pd6(new sd6(li0.i(configuration))) : pd6.a(configuration.locale);
    }
}
