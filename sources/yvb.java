// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yvb extends nx3 {
    public final /* synthetic */ awb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yvb(awb awbVar, Context context) {
        super(context);
        this.i2 = awbVar;
    }

    @Override // cx3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        g74 g74Var = this.i2.J;
        if (g74Var == null || g74Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // cx3, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i2.m();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i2.m();
    }
}
