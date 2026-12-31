// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class wph {
    public static tf6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new tf6(new wf6(ej0.j(configuration))) : tf6.a(configuration.locale);
    }
}
