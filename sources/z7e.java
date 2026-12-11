// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class z7e {
    public static lh6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new lh6(new oh6(ui0.j(configuration))) : lh6.a(configuration.locale);
    }
}
