// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wl9 extends c8 {
    public final int b0;
    public long c0;
    public ul9 d0;

    public wl9(int i, ayb aybVar, Context context) {
        super(0, aybVar, context, false, false);
        this.b0 = i;
        setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        int i2 = eyb.y8;
        int i3 = eyb.z8;
        c(i2, i3);
        h(eyb.u0(i3, aybVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(bm.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new id(this, (byte) 16));
    }

    @Override // c8, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = bm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }
}
