// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vc5 extends of5 {
    @Override // of5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (ol.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
