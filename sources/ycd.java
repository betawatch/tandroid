// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ycd {
    public xcd a;

    public ycd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new wcd(pf3.b(i, interpolator, j));
        } else {
            this.a = new ucd(i, interpolator, j);
        }
    }
}
