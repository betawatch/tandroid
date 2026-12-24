// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class y06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ g16 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y06(g16 g16Var, Context context, k0c k0cVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, k0cVar, context);
        this.U = g16Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        g16 g16Var = this.U;
        if (this == g16Var.H && (i3 = g16Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
