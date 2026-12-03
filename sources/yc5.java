// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yc5 extends nd5 {
    @Override // nd5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (pl.Q1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
