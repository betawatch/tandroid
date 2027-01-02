// default package

import android.content.res.Configuration;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class wph {
    public static od6 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? new od6(new rd6(dj0.p(configuration))) : od6.a(configuration.locale);
    }
}
