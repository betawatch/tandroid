// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y66 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ g76 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y66(g76 g76Var, Context context, h8c h8cVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, h8cVar, context);
        this.a0 = g76Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        g76 g76Var = this.a0;
        if (this == g76Var.H && (i3 = g76Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
