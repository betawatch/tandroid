// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zu5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ gv5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu5(gv5 gv5Var, Context context, kqb kqbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, kqbVar, context);
        this.U = gv5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        gv5 gv5Var = this.U;
        if (this == gv5Var.F && (i3 = gv5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
