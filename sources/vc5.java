// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vc5 extends tf5 {
    public final /* synthetic */ yc5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc5(yc5 yc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = yc5Var;
    }

    @Override // tf5
    public final void d(tf5 tf5Var) {
        dd5 dd5Var = this.h0.N;
        dd5 dd5Var2 = dd5.o5;
        dd5Var.v1(tf5Var);
    }

    @Override // tf5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (ol.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
