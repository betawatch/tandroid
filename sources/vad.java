// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vad {
    public uad a;

    public vad(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new tad(cf3.b(i, interpolator, j));
        } else {
            this.a = new rad(i, interpolator, j);
        }
    }
}
