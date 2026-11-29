// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class va5 extends td5 {
    public final /* synthetic */ ya5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va5(ya5 ya5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = ya5Var;
    }

    @Override // td5
    public final void d(td5 td5Var) {
        db5 db5Var = this.h0.N;
        db5 db5Var2 = db5.s5;
        db5Var.B1(td5Var);
    }

    @Override // td5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (hm.O1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
