// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vm4 extends ImageView implements wm4 {
    @Override // wm4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(en2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
