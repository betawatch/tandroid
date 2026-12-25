// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class x0f {
    public static wo6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new wo6(new zo6(gk0.j(configuration))) : wo6.a(configuration.locale);
    }
}
