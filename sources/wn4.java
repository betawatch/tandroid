// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wn4 extends ImageView implements xn4 {
    @Override // xn4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(vo2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
