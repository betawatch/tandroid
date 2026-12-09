// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yk9 extends c8 {
    public final int b0;
    public long c0;
    public wk9 d0;

    public yk9(int i, iwb iwbVar, Context context) {
        super(0, iwbVar, context, false, false);
        this.b0 = i;
        setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        int i2 = nwb.E8;
        int i3 = nwb.F8;
        c(i2, i3);
        h(nwb.w0(i3, iwbVar), PorterDuff.Mode.SRC_IN);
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
