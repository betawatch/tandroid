// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class wx0 extends cq0 {
    public final /* synthetic */ ay0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx0(ay0 ay0Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.s = ay0Var;
    }

    @Override // cq0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && ul.Q1() && !ul.E && !ul.P1()) {
            Point point = ul.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
