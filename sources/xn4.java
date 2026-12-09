// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xn4 extends ImageView implements yn4 {
    @Override // yn4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(vo2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
