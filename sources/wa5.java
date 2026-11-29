// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wa5 extends lb5 {
    @Override // lb5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (hm.O1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
