// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ypf {
    public static qbg a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        qbg h = qbg.h(null, rootWindowInsets);
        nbg nbgVar = h.a;
        nbgVar.r(h);
        nbgVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
