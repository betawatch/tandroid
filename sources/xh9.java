// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xh9 extends a8 {
    public final int W;
    public long a0;
    public vh9 b0;

    public xh9(int i, atb atbVar, Context context) {
        super(0, atbVar, context, false, false);
        this.W = i;
        setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        int i2 = etb.E8;
        int i3 = etb.F8;
        c(i2, i3);
        g(etb.v0(i3, atbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(gl.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new wc(this, (byte) 17));
    }

    @Override // a8, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = gl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }
}
