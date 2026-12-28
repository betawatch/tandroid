// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class y06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ g16 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y06(g16 g16Var, Context context, wie wieVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, wieVar, context);
        this.a0 = g16Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        g16 g16Var = this.a0;
        if (this == g16Var.H && (i3 = g16Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
