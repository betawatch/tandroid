// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class xx0 extends gq0 {
    public final /* synthetic */ by0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx0(by0 by0Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.s = by0Var;
    }

    @Override // gq0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && bm.S1() && !bm.E && !bm.R1()) {
            Point point = bm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
