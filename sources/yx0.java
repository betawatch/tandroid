// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class yx0 extends nq0 {
    public final /* synthetic */ cy0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx0(cy0 cy0Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.s = cy0Var;
    }

    @Override // nq0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && pm.S1() && !pm.E && !pm.R1()) {
            Point point = pm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
