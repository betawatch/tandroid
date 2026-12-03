// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xc5 extends md5 {
    @Override // md5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (ol.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
