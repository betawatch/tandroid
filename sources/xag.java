// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xag {
    public wag a;

    public xag(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new vag(uc3.b(i, interpolator, j));
        } else {
            this.a = new sag(i, interpolator, j);
        }
    }
}
