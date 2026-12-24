// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class vo {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();

    static {
        new DecelerateInterpolator(1.78f);
        new OvershootInterpolator(3.2f);
    }
}
