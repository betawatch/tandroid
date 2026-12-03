// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wc5 extends uf5 {
    public final /* synthetic */ zc5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc5(zc5 zc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = zc5Var;
    }

    @Override // uf5
    public final void d(uf5 uf5Var) {
        ed5 ed5Var = this.h0.N;
        ed5 ed5Var2 = ed5.o5;
        ed5Var.v1(uf5Var);
    }

    @Override // uf5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (ol.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
