// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xc5 extends vf5 {
    public final /* synthetic */ ad5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc5(ad5 ad5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = ad5Var;
    }

    @Override // vf5
    public final void d(vf5 vf5Var) {
        fd5 fd5Var = this.h0.N;
        fd5 fd5Var2 = fd5.o5;
        fd5Var.v1(vf5Var);
    }

    @Override // vf5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (pl.Q1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
